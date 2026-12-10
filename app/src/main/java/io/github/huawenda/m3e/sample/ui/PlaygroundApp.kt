package io.github.huawenda.m3e.sample.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.WideNavigationRail
import androidx.compose.material3.rememberWideNavigationRailState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.core.theme.M3ETheme
import io.github.huawenda.m3e.components.M3ESectionGroup
import io.github.huawenda.m3e.sample.ui.registry.sections

private data class Dest(val label: String, val icon: ImageVector)

private val destinations = listOf(
    Dest("Components", Icons.Filled.Home),
    Dest("Shapes", Icons.Filled.Favorite),
    Dest("Search", Icons.Filled.Search),
)

/**
 * 应用入口：只负责“壳”——宽度断点、导航栏、内容容器。
 * 具体演示内容由 [sections] 注册表驱动，新增组件不需要改这里。
 */
@Composable
fun PlaygroundApp() {
    var selected by remember { mutableIntStateOf(0) }

    BoxWithConstraints(Modifier.fillMaxSize()) {
        val expanded = maxWidth >= 840.dp

        if (expanded) {
            Row(Modifier.fillMaxSize()) {
                WideNavigationRail(
                    state = rememberWideNavigationRailState(),
                    header = {
                        Text(
                            "M3E",
                            Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    },
                ) {
                    destinations.forEachIndexed { index, dest ->
                        NavigationRailItem(
                            selected = index == selected,
                            onClick = { selected = index },
                            icon = { Icon(dest.icon, contentDescription = dest.label) },
                            label = { Text(dest.label) },
                        )
                    }
                }
                GalleryScreen(Modifier.weight(1f))
            }
        } else {
            Scaffold(
                bottomBar = {
                    ShortNavigationBar {
                        destinations.forEachIndexed { index, dest ->
                            ShortNavigationBarItem(
                                selected = index == selected,
                                onClick = { selected = index },
                                icon = { Icon(dest.icon, contentDescription = dest.label) },
                                label = { Text(dest.label) },
                            )
                        }
                    }
                },
            ) { inner ->
                GalleryScreen(Modifier.padding(inner))
            }
        }
    }
}

@Composable
private fun GalleryScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 28.dp, bottom = 40.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        item { Header() }
        sections.forEach { section ->
            item(key = section.key) {
                M3ESectionGroup(title = section.title, note = section.note) {
                    section.content()
                }
            }
        }
    }
}

@Composable
private fun Header() {
    Column {
        Text("Material 3 Expressive", style = MaterialTheme.typography.displaySmall)
        Spacer(Modifier.height(8.dp))
        Text(
            "一个最小可跑的 M3E 脚手架：主题、自适应导航、按钮组、分离按钮、形状刻度、加载指示器与浮动工具栏。",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 900)
@Composable
private fun PreviewCompact() {
    M3ETheme { PlaygroundApp() }
}

@Preview(showBackground = true, widthDp = 1280, heightDp = 900)
@Composable
private fun PreviewExpanded() {
    M3ETheme { PlaygroundApp() }
}
