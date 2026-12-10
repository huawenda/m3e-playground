#!/usr/bin/env python3
"""同步 m3.material.io 官方文档到仓库，并输出与上一份快照的差异。

用法：
    python tools/sync-docs/sync.py                 # 拉最新快照，写入 docs/official/<snapshot>/
    python tools/sync-docs/sync.py --dry-run       # 只看有哪些页面变了，不写文件
    python tools/sync-docs/sync.py --snapshot 2026-12-08_15-50-10   # 指定快照
    python tools/sync-docs/sync.py --with-json     # 额外保存原始 JSON（约 14MB，默认不存）

输出：
    docs/official/<snapshot>/md/<slug>.md     可读正文，供 AI 检索
    docs/official/<snapshot>/index.json       页面元数据（标题、更新时间、字数）
    docs/official/<snapshot>/diff.md          与上一份快照的差异

官网正文由前端异步加载，抓 HTML 只能拿到空壳；正确入口是内容接口：
    /_dsm/content/m3/<snapshot>/sitemap.json          → 页面清单（含 pageCanonId）
    /_dsm/content/m3/<snapshot>/<pageCanonId>.json    → 单页正文
"""
import argparse
import html
import json
import os
import re
import sys
import urllib.request
from concurrent.futures import ThreadPoolExecutor
from datetime import datetime

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
OUT_ROOT = os.path.join(ROOT, 'docs', 'official')
SITE = 'https://m3.material.io'
PROXY = os.environ.get('M3E_PROXY')  # 例如 http://127.0.0.1:7897


def opener():
    if PROXY:
        return urllib.request.build_opener(
            urllib.request.ProxyHandler({'http': PROXY, 'https': PROXY})
        )
    return urllib.request.build_opener()


def get_json(url, retries=3):
    import time
    for i in range(retries):
        try:
            req = urllib.request.Request(url, headers={'User-Agent': 'Mozilla/5.0'})
            with opener().open(req, timeout=45) as r:
                return json.loads(r.read().decode('utf-8'))
        except Exception:
            if i == retries - 1:
                raise
            time.sleep(1.5 * (i + 1))


def strip_html(h):
    h = re.sub(r'(?is)<(script|style).*?</\1>', '', h or '')
    h = re.sub(r'(?i)<br\s*/?>', '\n', h)
    h = re.sub(r'(?i)</(p|div|li|h[1-6]|tr)>', '\n', h)
    h = re.sub(r'(?i)<li[^>]*>', '- ', h)
    h = re.sub(r'<[^>]+>', '', h)
    h = html.unescape(h)
    h = re.sub(r'[ \t]+', ' ', h)
    h = re.sub(r'\n{3,}', '\n\n', h)
    return h.strip()


def render_md(page, snapshot):
    lines = [
        '# %s' % (page.get('headerTitle') or page.get('title') or ''),
        '',
        '> 来源：%s/%s' % (SITE, page.get('slug', '')),
        '> 官方更新时间：%s' % page.get('updatedTimestamp', ''),
        '> 快照：%s' % snapshot,
        '',
    ]
    desc = strip_html(page.get('description') or '')
    if desc:
        lines += [desc, '']
    for sec in page.get('sections') or []:
        name = sec.get('name') or ''
        if name:
            lines += ['## %s' % name, '']
        for blk in sec.get('contentBlocks') or []:
            for ch in blk.get('contentChunks') or []:
                kind = ch.get('contentChunkType')
                body = strip_html(ch.get('htmlValue') or '')
                if kind == 'IMAGE':
                    lines += ['![%s](%s)' % ((ch.get('altText') or '')[:80], ch.get('imageUrl') or ''), '']
                    if body:
                        lines += [body, '']
                elif kind == 'VIDEO':
                    lines += ['[视频] %s' % (ch.get('videoUrl') or ''), '']
                    if body:
                        lines += [body, '']
                elif body:
                    lines += [body, '']
    return '\n'.join(lines)


def resolve_target(explicit):
    """决定输出目录与内容接口前缀。

    默认写 `docs/official/latest/`（滚动更新，不重复占空间）；
    传 --snapshot 时归档到 `docs/official/<snapshot>/`。

    官网提供 `latest` 别名（sitemap 与单页都可用），但响应里不含真实快照号，
    所以差异判断完全依赖每页的 updatedTimestamp，与快照号无关。
    """
    if explicit:
        return explicit, '%s/_dsm/content/m3/%s' % (SITE, explicit)
    return 'latest', '%s/_dsm/content/m3/latest' % SITE


def baseline_index(current):
    """选用于对比的上一份 index.json。

    优先级：
    1. `latest/prev-index.json` —— 上一次运行留下的状态（滚动对比）
    2. 最新的归档目录（只存 index.json 的轻量快照）
    """
    if not os.path.isdir(OUT_ROOT):
        return None
    if current == 'latest':
        p = os.path.join(OUT_ROOT, 'latest', 'prev-index.json')
        if os.path.exists(p):
            return p
    archived = sorted(
        d for d in os.listdir(OUT_ROOT)
        if os.path.isdir(os.path.join(OUT_ROOT, d)) and d != current and d != 'latest'
    )
    if archived:
        p = os.path.join(OUT_ROOT, archived[-1], 'index.json')
        if os.path.exists(p):
            return p
    return None


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--snapshot', default=None)
    ap.add_argument('--dry-run', action='store_true')
    ap.add_argument('--with-json', action='store_true')
    args = ap.parse_args()

    snapshot, base = resolve_target(args.snapshot)
    print('快照：%s' % snapshot)

    sitemap = get_json('%s/sitemap.json' % base).get('sitemapArray') or []
    print('页面数：%d' % len(sitemap))

    baseline_path = baseline_index(snapshot)
    prev_index = {}
    if baseline_path:
        prev_index = {i['slug']: i for i in json.load(open(baseline_path, encoding='utf-8'))['items']}
        print('对比基准：%s（%d 页）' % (os.path.relpath(baseline_path, ROOT), len(prev_index)))

    out_dir = os.path.join(OUT_ROOT, snapshot)
    md_dir = os.path.join(out_dir, 'md')
    json_dir = os.path.join(out_dir, 'json')

    def fetch(entry):
        slug, uuid = entry.get('slug'), entry.get('pageCanonId')
        if not slug or not uuid:
            return None
        try:
            page = get_json('%s/%s.json' % (base, uuid))
        except Exception as e:
            return {'slug': slug, 'error': str(e)[:120]}
        md = render_md(page, snapshot)
        return {
            'slug': slug,
            'title': page.get('headerTitle') or page.get('title'),
            'sections': len(page.get('sections') or []),
            'chars': len(md),
            'updated': page.get('updatedTimestamp'),
            'uuid': uuid,
            '_md': md,
            '_json': page,
        }

    results = []
    with ThreadPoolExecutor(max_workers=8) as ex:
        for r in ex.map(fetch, sitemap):
            if r:
                results.append(r)
    ok = [r for r in results if 'error' not in r]
    failed = [r for r in results if 'error' in r]

    # 差异
    added = [r['slug'] for r in ok if prev_index and r['slug'] not in prev_index]
    removed = [s for s in prev_index if s not in {r['slug'] for r in ok}]
    changed = [
        (r['slug'], prev_index[r['slug']].get('updated'), r.get('updated'))
        for r in ok
        if prev_index.get(r['slug']) and prev_index[r['slug']].get('updated') != r.get('updated')
    ]

    print('抓取完成：%d 页，失败 %d' % (len(ok), len(failed)))
    print('新增 %d / 删除 %d / 更新 %d' % (len(added), len(removed), len(changed)))
    if changed:
        for slug, old, new in changed[:20]:
            print('  ~ %-34s %s → %s' % (slug, (old or '')[:10], (new or '')[:10]))

    if args.dry_run:
        print('dry-run：未写入任何文件')
        return

    os.makedirs(md_dir, exist_ok=True)
    if args.with_json:
        os.makedirs(json_dir, exist_ok=True)
    for r in ok:
        safe = re.sub(r'[^A-Za-z0-9_.-]+', '_', r['slug'])
        with open(os.path.join(md_dir, safe + '.md'), 'w', encoding='utf-8') as f:
            f.write(r['_md'])
        if args.with_json:
            with open(os.path.join(json_dir, safe + '.json'), 'w', encoding='utf-8') as f:
                json.dump(r['_json'], f, ensure_ascii=False, indent=1)

    items = [{k: v for k, v in r.items() if not k.startswith('_')} for r in ok]
    # 覆盖前先把当前 index 留作下一次运行的基线
    cur_index = os.path.join(out_dir, 'index.json')
    if os.path.exists(cur_index):
        os.replace(cur_index, os.path.join(out_dir, 'prev-index.json'))
    with open(cur_index, 'w', encoding='utf-8') as f:
        json.dump({'snapshot': snapshot, 'base': base, 'pages': len(items),
                   'failed': len(failed), 'items': items}, f, ensure_ascii=False, indent=1)

    diff = ['# 文档差异 %s' % snapshot, '']
    if baseline_path:
        diff += ['对比基准：`%s`' % os.path.relpath(baseline_path, ROOT), '',
                 '| 类型 | 数量 |', '|---|---|',
                 '| 新增页 | %d |' % len(added), '| 删除页 | %d |' % len(removed),
                 '| 内容更新 | %d |' % len(changed), '']
        if added:
            diff += ['## 新增', ''] + ['- `%s`' % s for s in added] + ['']
        if removed:
            diff += ['## 删除', ''] + ['- `%s`' % s for s in removed] + ['']
        if changed:
            diff += ['## 内容更新', '', '| 页面 | 旧 | 新 |', '|---|---|---|']
            diff += ['| `%s` | %s | %s |' % (s, (o or '')[:10], (n or '')[:10]) for s, o, n in changed]
            diff += ['']
        diff += ['> 只需复核「内容更新」的页面：把相关段落与 `.workbuddy/skills/m3e/references/` 对照，',
                 '> 有冲突时以本快照原文为准并修正 skill。']
    else:
        diff += ['首次快照，无对比基准。']
    with open(os.path.join(out_dir, 'diff.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(diff) + '\n')

    print('已写入 %s' % out_dir)


if __name__ == '__main__':
    sys.exit(main())
