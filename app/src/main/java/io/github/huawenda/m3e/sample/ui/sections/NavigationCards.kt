package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFlexibleTopAppBar
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 导航与结构：Tabs、app bar、tooltip、floating toolbar。 */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun NavigationCards() {
    var primary by remember { mutableIntStateOf(0) }
    var secondary by remember { mutableIntStateOf(0) }
    val tabs = listOf("概览", "详情", "评论")

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(title = "PrimaryTabRow", description = "页面级分区，3dp 指示条；选中态由 indicator 绘制") {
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

        M3EContentCard(title = "SecondaryTabRow", description = "带图标时行高自动从 48dp 变 64dp") {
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

        M3EContentCard(
            title = "MediumFlexibleTopAppBar",
            description = "配 exitUntilCollapsedScrollBehavior，滚动时从 112dp 收到 64dp",
        ) {
            val behavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
            Box(Modifier.fillMaxWidth().height(260.dp)) {
                Column {
                    MediumFlexibleTopAppBar(
                        title = { Text("收件箱") },
                        subtitle = { Text("12 封未读") },
                        scrollBehavior = behavior,
                    )
                    LazyColumn(Modifier.fillMaxWidth().nestedScroll(behavior.nestedScrollConnection)) {
                        items((1..12).toList()) { i ->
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

        M3EContentCard(title = "PlainTooltip", description = "长按（触屏）或悬停（鼠标）才出现，别承载必要信息") {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                TooltipBox(
                    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                    tooltip = { PlainTooltip { Text("这是 plain tooltip") } },
                    state = rememberTooltipState(),
                ) {
                    IconButton(onClick = {}) { Icon(Icons.Filled.Info, contentDescription = "info") }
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

        M3EContentCard(
            title = "Floating toolbar",
            description = "这里排进内容流避免遮挡；真实项目里叠在内容上并配滚动收起",
        ) {
            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                color = MaterialTheme.colorScheme.surfaceContainer,
                tonalElevation = 3.dp,
                shadowElevation = 6.dp,
            ) {
                Row(
                    Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilledTonalButton(onClick = {}) { Text("Save") }
                    FilledTonalButton(onClick = {}) { Text("Share") }
                }
            }
        }
    }
}
