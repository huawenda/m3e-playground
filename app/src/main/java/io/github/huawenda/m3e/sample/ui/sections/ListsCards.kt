package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Badge
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 容器类：分隔线、徽标、列表项三档密度。 */
@Composable
fun ListsCards() {
    var on by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(title = "Divider & Badge", description = "HorizontalDivider 有 thickness；Badge 支持圆点与数字") {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                HorizontalDivider()
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Badge { Text("99+") }
                    Badge()
                    Text("badge 两种形态", style = MaterialTheme.typography.bodyMedium)
                }
                HorizontalDivider(thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
            }
        }

        M3EContentCard(
            title = "ListItem 三种密度",
            description = "单行 56dp / 双行 72dp / 三行 88dp；baseline 列表规范已停推，用 expressive 版本",
        ) {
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
