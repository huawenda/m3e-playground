package com.example.m3eplayground.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFlexibleTopAppBar
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.input.rememberTextFieldState

@Composable
private fun AdvSection(title: String, note: String, content: @Composable () -> Unit) {
    Column {
        Column(Modifier.padding(bottom = 16.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text(
                note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) { content() }
    }
}

@Composable
private fun AdvCard(title: String, subtitle: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            content()
        }
    }
}

/* ---------- Search ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SearchSection() {
    AdvSection("Search", "1.5.0 改成 slot + SearchBarState；旧的两参数重载已弃用") {
        AdvCard("SearchBar", "输入框由 SearchBarDefaults.InputField 提供；AppBarWithSearch 的尾部参数是 scrollBehavior，不是结果区") {
            val barState = rememberSearchBarState()
            Box(Modifier.fillMaxWidth().height(120.dp)) {
                SearchBar(
                    state = barState,
                    inputField = {
                        SearchBarDefaults.InputField(
                            searchBarState = barState,
                            textFieldState = rememberTextFieldState(),
                            onSearch = {},
                        )
                    },
                )
            }
        }
    }
}

/* ---------- Tabs ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TabsSection() {
    var primary by remember { mutableIntStateOf(0) }
    var secondary by remember { mutableIntStateOf(0) }
    val tabs = listOf("概览", "详情", "评论")

    AdvSection("Tabs", "Primary 用于页面级分区（3dp 指示条），Secondary 用于页内子分区") {
        AdvCard("PrimaryTabRow", "选中态由 indicator 绘制，不是给 Tab 加背景") {
            PrimaryTabRow(selectedTabIndex = primary) {
                tabs.forEachIndexed { i, label ->
                    Tab(
                        selected = primary == i,
                        onClick = { primary = i },
                        text = { Text(label) },
                    )
                }
            }
        }
        AdvCard("SecondaryTabRow", "带图标时高度自动从 48dp 变 64dp") {
            SecondaryTabRow(selectedTabIndex = secondary) {
                tabs.forEachIndexed { i, label ->
                    Tab(
                        selected = secondary == i,
                        onClick = { secondary = i },
                        icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                        text = { Text(label) },
                    )
                }
            }
        }
    }
}

/* ---------- App bars ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AppBarSection() {
    AdvSection("App bars", "M3E 的 Flexible 应用栏：滚动时高度收缩，MediumTopAppBar 已被它取代") {
        AdvCard(
            "MediumFlexibleTopAppBar",
            "配 exitUntilCollapsedScrollBehavior，滚动会从 112dp 收到 64dp",
        ) {
            val behavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
            Box(Modifier.fillMaxWidth().height(300.dp)) {
                Column {
                    MediumFlexibleTopAppBar(
                        title = { Text("收件箱") },
                        subtitle = { Text("12 封未读") },
                        scrollBehavior = behavior,
                    )
                    LazyColumn(
                        Modifier.fillMaxWidth().nestedScroll(behavior.nestedScrollConnection),
                    ) {
                        items((1..20).toList()) { i ->
                            ListItem(
                                headlineContent = { Text("列表项 $i") },
                                supportingContent = { Text("上下滚动看应用栏折叠") },
                            )
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }
}

/* ---------- Sheets ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SheetSection() {
    var open by remember { mutableStateOf(false) }
    AdvSection("Sheets", "Compose 只有 bottom sheet；SideSheet 没有对应 API，宽屏用 WideNavigationRail 代替") {
        AdvCard("ModalBottomSheet", "带 scrim，拖动手柄可下拉关闭") {
            Button(onClick = { open = true }) { Text("打开 bottom sheet") }
        }
        if (open) {
            ModalBottomSheet(
                onDismissRequest = { open = false },
                sheetState = rememberModalBottomSheetState(),
            ) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Bottom sheet", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "内容按需放，通常不超过一屏",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Button(onClick = { open = false }) { Text("关闭") }
                }
            }
        }
    }
}

/* ---------- Lists ---------- */

@Composable
internal fun ListSection() {
    var on by remember { mutableStateOf(false) }
    AdvSection("Lists", "ListItem 是最常用容器；Expressive 版本改了高度与间距 token") {
        AdvCard("ListItem 三种密度", "单行 56dp / 双行 72dp / 三行 88dp") {
            Column {
                ListItem(
                    headlineContent = { Text("单行列表") },
                    leadingContent = { Icon(Icons.Filled.Home, contentDescription = null) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
                HorizontalDivider()
                ListItem(
                    headlineContent = { Text("双行列表") },
                    supportingContent = { Text("支持副标题") },
                    leadingContent = { Icon(Icons.Filled.Favorite, contentDescription = null) },
                    trailingContent = { Switch(checked = on, onCheckedChange = { on = it }) },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
                HorizontalDivider()
                ListItem(
                    overlineContent = { Text("OVERLINE") },
                    headlineContent = { Text("三行列表") },
                    supportingContent = { Text("上中下三段文字") },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                )
            }
        }
    }
}

/* ---------- Tooltips ---------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TooltipSection() {
    AdvSection("Tooltips", "长按（触屏）或悬停（鼠标）才出现，别用来承载必要信息") {
        AdvCard("PlainTooltip", "TooltipBox 包住触发元素，state 控制显隐") {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                TooltipBox(
                    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                    tooltip = { PlainTooltip { Text("这是 plain tooltip") } },
                    state = rememberTooltipState(),
                ) {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Info, contentDescription = "info")
                    }
                }
                TooltipBox(
                    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                    tooltip = { PlainTooltip { Text("设置") } },
                    state = rememberTooltipState(),
                ) {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Settings, contentDescription = "settings")
                    }
                }
            }
        }
    }
}
