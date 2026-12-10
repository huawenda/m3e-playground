# 架构评审（2026-12-10）

> 范围：`app/` 全部源码（1,150 行 Kotlin）、构建脚本、依赖配置。
> 结论先行：**作为「M3E 组件演示场」是合格的，作为「长期维护的项目」还不够**——
> 主要缺三样：可扩展的目录结构、可回归的测试/CI、可升级的依赖与版本管理。

## 1. 现状

| 项 | 值 |
|---|---|
| 模块 | 单模块 `:app`，无 `core` / `feature` 拆分 |
| 源码 | 6 个 Kotlin 文件，1,150 行 |
| 分层 | `MainActivity` → `PlaygroundApp`（自适应壳）→ 5 个 `*Section()` + `GalleryScreen` 的内联卡片 |
| 状态 | 全部 `remember { mutableStateOf }`，无 `ViewModel`、无 `UiState` |
| 文案 | 72 处中文硬编码在 Kotlin 里，无 `strings.xml` 抽取 |
| 依赖 | 4 个直接依赖，无 version catalog，无 BOM |
| 测试 | 无 `test/`、无 `androidTest/` |
| CI | 无 |
| 构建 | AGP 9.1 / Gradle 9.3.1 / Kotlin 2.2.0（AGP 内置）/ compileSdk 37 |
| 体积 | debug APK 约 12.7 MB |

## 2. 问题清单（按修复优先级）

### P0 —— 会影响长期维护或上架

| # | 问题 | 具体表现 | 建议 |
|---|---|---|---|
| 1 | `versionCode` 用时间戳 | `(System.currentTimeMillis() / 1000L).toInt()`：每次构建都变，语义是「安装器不弹同版本框」，不是版本管理；且 2038 年后超 `Int` 上限 | 改为 `versionCode = git 提交数` 或 `+1` 的构建计数器，把「避免弹框」交给开发机设置而不是业务字段 |
| 2 | 零测试 | 组件渲染、主题切换、自适应断点都无回归手段 | 先上 `Paparazzi`/`Roborazzi` 截图测试（Compose 最适合），再补 1~2 个 UI 断言 |
| 3 | 无 CI | 每次靠本机 `assembleDebug` 验证 | GitHub Actions：`assembleDebug` + `lint` 两个 job，PR 必须绿 |

### P1 —— 会让代码越写越乱

| # | 问题 | 具体表现 | 建议 |
|---|---|---|---|
| 4 | 版本号散落在 build 脚本 | AGP / Kotlin / Compose 版本写死在两个 `build.gradle.kts` | 引入 `gradle/libs.versions.toml`（version catalog），升级只改一处 |
| 5 | 目录按「叙事顺序」而非「职责」划分 | `ui/` 下 `Playground.kt` 既放壳又放 4 个卡片，`Components.kt` 里 4 个 Section + 私有辅助 | 拆成 `ui/shell/`（自适应壳、底部导航）、`ui/section/`（一个 Section 一文件）、`ui/common/`（`DemoCard` 等复用件） |
| 6 | 卡片靠手写 `item { XSection() }` 串联 | 加 20 个组件就要改 `GalleryScreen` | 建一个 `SectionRegistry`（`data class SectionSpec(title, note, content)` 列表），`LazyColumn` 遍历注册表；后续可接导航 |
| 7 | 文案硬编码 | 72 处中文字面量，国际化与文案校对都费劲 | 抽到 `res/values/strings.xml`，Kotlin 里用 `stringResource` |
| 8 | 无状态提升 | 计数、开关状态散在各 Section 内 | 演示项目可接受；若要加「重置演示状态」「深浅色切换」等全局操作，就需要 `ViewModel` + `UiState` |

### P2 —— 打磨项

| # | 问题 | 建议 |
|---|---|---|
| 9 | 主题只用默认 shape（5 档），未展示 M3E 的 8 档 | 自定义 `Shapes`，把 `largeIncreased` / `extraLargeIncreased` / `extraExtraLarge` 赋上值 |
| 10 | 无动态取色（`dynamicLightColorScheme`） | 加一个开关对比 `expressiveLightColorScheme()` 与 dynamic |
| 11 | 无 lint / ktlint / detekt | 至少开 `lint { warningsAsErrors = false; abortOnError = true }` |
| 12 | 依赖靠传递解析 | 显式声明 Compose 版本或引入 BOM，避免升级时版本错配 |
| 13 | 未忽略 `.workbuddy/cache` 类临时物 | 当前 `.gitignore` 只忽略构建产物；skill 副本要提交，其余 `.workbuddy` 内容需甄别 |

## 3. 建议的演进顺序

1. **结构先行**（不动功能）：拆 `ui/shell`、`ui/section`、`ui/common`，引入 `SectionRegistry`；
2. **可升级**：version catalog + 显式 Compose 版本；
3. **可回归**：截图测试 + GitHub Actions；
4. **可用**：文案抽取、深浅色开关、动态取色；
5. **可扩展**：Navigation 3，一个组件一个详情页（替代当前「一条长列表」）。

## 4. 与 skill 的关系

`.workbuddy/skills/m3e/` 是项目内置的技能副本（1.4 MB / 61 个文件），与用户级
`~/.workbuddy/skills/m3e` 相互独立，**不会自动同步**。约定：

- 本项目内的改动以项目副本为准；
- 上游（用户级）有更新时，手动 `cp -rL` 覆盖并提交，diff 里能看到具体变化；
- skill 的事实基准是官方快照 `2026-12-08_15-50-10`，核对记录见 `references/AUDIT-2026-12-08.md`。
