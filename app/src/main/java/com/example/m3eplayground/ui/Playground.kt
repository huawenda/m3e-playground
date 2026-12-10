package com.example.m3eplayground.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.WideNavigationRail
import androidx.compose.material3.rememberWideNavigationRailState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private data class Dest(val label: String, val icon: ImageVector)

private val destinations = listOf(
    Dest("Components", Icons.Filled.Home),
    Dest("Shapes", Icons.Filled.Favorite),
    Dest("Search", Icons.Filled.Search),
)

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
    var saved by remember { mutableIntStateOf(0) }

    Box(modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 28.dp, bottom = 40.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item { Header() }
            item { ButtonGroupCard(onSave = { saved++ }, saved = saved) }
            item { SplitButtonCard() }
            item { ShapeScaleCard() }
            item { LoadingCard() }
            item { ButtonsSection() }
            item { IconButtonsSection() }
            item { InputSection() }
            item { ProgressSection() }
            item { ContainersSection() }
            item { OverlaysSection() }
            item { SearchSection() }
            item { TabsSection() }
            item { AppBarSection() }
            item { SheetSection() }
            item { ListSection() }
            item { TooltipSection() }
            item { ToolbarCard(onSave = { saved++ }) }
        }
    }
}

@Composable
private fun ToolbarCard(onSave: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Floating toolbar", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        Text(
            "这里把它排进内容流，避免浮层压住卡片；真实项目里它通常叠在内容上，配 scrolling 收起。",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Surface(
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceContainer,
            tonalElevation = 3.dp,
            shadowElevation = 6.dp,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            Row(
                Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                FilledTonalButton(onClick = onSave) { Text("Save") }
                FilledTonalButton(onClick = {}) { Text("Share") }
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

@Composable
private fun ButtonGroupCard(onSave: () -> Unit, saved: Int) {
    DemoCard(title = "Button 声明组", subtitle = "取代旧的 SegmentedButton；点击保存计数 $saved") {
        ButtonGroup(
            overflowIndicator = { _ -> Icon(Icons.Filled.MoreVert, contentDescription = "More") },
        ) {
            clickableItem(onClick = onSave, label = "Save", icon = { Icon(Icons.Filled.Add, null) })
            clickableItem(onClick = {}, label = "Edit", icon = { Icon(Icons.Filled.Edit, null) })
            clickableItem(onClick = {}, label = "Share", icon = { Icon(Icons.Filled.Share, null) })
        }
    }
}

@Composable
private fun SplitButtonCard() {
    DemoCard(title = "Split button", subtitle = "主操作 + 次级菜单，两半各自独立") {
        SplitButtonLayout(
            leadingButton = {
                SplitButtonDefaults.LeadingButton(onClick = {}) {
                    Text("Generate")
                }
            },
            trailingButton = {
                SplitButtonDefaults.TrailingButton(onClick = {}) {
                    Icon(Icons.Filled.MoreVert, contentDescription = "More options")
                }
            },
        )
    }
}

@Composable
private fun ShapeScaleCard() {
    val shapes = MaterialTheme.shapes
    DemoCard(title = "Shape scale", subtitle = "M3 五档 + M3E 新增三档，圆角从 4dp 到 32dp") {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf(
                shapes.extraSmall, shapes.small, shapes.medium,
                shapes.large, shapes.extraLarge,
            ).forEach { shape ->
                Surface(
                    modifier = Modifier.size(44.dp),
                    shape = shape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {}
            }
            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.tertiaryContainer,
            ) {}
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LoadingCard() {
    DemoCard(title = "Loading indicator", subtitle = "M3E 用多形状变形代替转圈进度") {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LoadingIndicator()
            Text(
                "replace CircularProgressIndicator",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun DemoCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit,
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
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

@Preview(showBackground = true, widthDp = 412, heightDp = 900)
@Composable
private fun PreviewCompact() {
    com.example.m3eplayground.theme.AppTheme { PlaygroundApp() }
}

@Preview(showBackground = true, widthDp = 1280, heightDp = 900)
@Composable
private fun PreviewExpanded() {
    com.example.m3eplayground.theme.AppTheme { PlaygroundApp() }
}
