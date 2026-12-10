package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 首屏四张招牌卡片：ButtonGroup、SplitButton、Shape scale、Loading indicator。 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CoreShowcaseCards() {
    var saved by remember { mutableIntStateOf(0) }

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "Button 声明组",
            description = "取代旧的 SegmentedButton；点击保存计数 $saved",
        ) {
            ButtonGroup(
                overflowIndicator = { _ ->
                    Icon(Icons.Filled.MoreVert, contentDescription = "More")
                },
            ) {
                clickableItem(
                    onClick = { saved++ },
                    label = "Save",
                    icon = { Icon(Icons.Filled.Add, null) },
                )
                clickableItem(onClick = {}, label = "Edit", icon = { Icon(Icons.Filled.Edit, null) })
                clickableItem(onClick = {}, label = "Share", icon = { Icon(Icons.Filled.Share, null) })
            }
        }

        M3EContentCard(title = "Split button", description = "主操作 + 次级菜单，两半各自独立") {
            SplitButtonLayout(
                leadingButton = {
                    SplitButtonDefaults.LeadingButton(onClick = {}) { Text("Generate") }
                },
                trailingButton = {
                    SplitButtonDefaults.TrailingButton(onClick = {}) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More options")
                    }
                },
            )
        }

        M3EContentCard(title = "Shape scale", description = "M3 五档 + M3E 新增三档，圆角从 4dp 到 32dp") {
            val shapes = MaterialTheme.shapes
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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

        M3EContentCard(title = "Loading indicator", description = "M3E 用多形状变形代替转圈进度") {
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
}
