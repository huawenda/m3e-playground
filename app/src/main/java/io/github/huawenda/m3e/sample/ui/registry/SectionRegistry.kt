package io.github.huawenda.m3e.sample.ui.registry

import androidx.compose.runtime.Composable
import io.github.huawenda.m3e.sample.ui.sections.ButtonsCards
import io.github.huawenda.m3e.sample.ui.sections.CoreShowcaseCards
import io.github.huawenda.m3e.sample.ui.sections.DoDontCards
import io.github.huawenda.m3e.sample.ui.sections.InputCards
import io.github.huawenda.m3e.sample.ui.sections.ListsCards
import io.github.huawenda.m3e.sample.ui.sections.NavigationCards
import io.github.huawenda.m3e.sample.ui.sections.OverlaysCards
import io.github.huawenda.m3e.sample.ui.sections.ProgressCards
import io.github.huawenda.m3e.sample.ui.sections.SearchCards
import io.github.huawenda.m3e.sample.ui.sections.SheetCards

/**
 * 一个演示区块：标题 + 口径说明 + 内部若干卡片。
 *
 * 新增组件只需要在这里加一条，不需要改 [io.github.huawenda.m3e.sample.ui.PlaygroundApp] 里的列表渲染。
 */
data class SectionSpec(
    val key: String,
    val title: String,
    val note: String,
    val content: @Composable () -> Unit,
)

/**
 * 区块注册表，按阅读顺序排列。
 *
 * 约定：
 * - `key` 用 kebab-case，作为 LazyColumn 的 item key，保证重组时状态不丢；
 * - `note` 写“这条设计规则为什么这样”，而不是罗列 API 名称。
 */
val sections: List<SectionSpec> = listOf(
    SectionSpec(
        key = "core-showcase",
        title = "Core showcase",
        note = "M3E 的四张招牌：按钮组、分离按钮、形状刻度、多形状加载",
        content = { CoreShowcaseCards() },
    ),
    SectionSpec(
        key = "do-dont",
        title = "Do / Don't",
        note = "正确写法与常见错法并列；错法都能编译通过，只能靠规则拦",
        content = { DoDontCards() },
    ),
    SectionSpec(
        key = "buttons",
        title = "Buttons & toggles",
        note = "按钮尺寸 5 档、toggle 变形、icon button 四种容器、FAB 56/80/96",
        content = { ButtonsCards() },
    ),
    SectionSpec(
        key = "input",
        title = "Input",
        note = "Chip 只剩 Filter / Input；Assist、Suggestion 已停推，改用 XS 按钮",
        content = { InputCards() },
    ),
    SectionSpec(
        key = "search",
        title = "Search",
        note = "1.5.0 改为 slot + SearchBarState；样式只剩 contained",
        content = { SearchCards() },
    ),
    SectionSpec(
        key = "progress",
        title = "Progress & loading",
        note = "波浪与多边形替代传统转圈；progress 必须是 lambda",
        content = { ProgressCards() },
    ),
    SectionSpec(
        key = "lists",
        title = "Lists & containers",
        note = "分隔线、徽标、列表项三档密度；baseline 列表规范已停推",
        content = { ListsCards() },
    ),
    SectionSpec(
        key = "overlays",
        title = "Menus & dialogs",
        note = "FAB 菜单、对话框、下拉菜单、Snackbar —— 浮层类都在这里",
        content = { OverlaysCards() },
    ),
    SectionSpec(
        key = "sheets",
        title = "Sheets",
        note = "Compose 只有 bottom sheet；SideSheet 没有对应 API",
        content = { SheetCards() },
    ),
    SectionSpec(
        key = "navigation",
        title = "Navigation & structure",
        note = "Tabs、flexible app bar、tooltip、floating toolbar",
        content = { NavigationCards() },
    ),
)
