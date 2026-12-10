package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 按钮家族：toggle button、toggle FAB、icon button 四种容器、extended / large FAB。 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ButtonsCards() {
    var checked by remember { mutableStateOf(true) }
    var fabChecked by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "Toggle button",
            description = "按下态用 pressedShape 变形，不是只换颜色",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToggleButton(checked = checked, onCheckedChange = { checked = it }) {
                    Icon(Icons.Filled.Favorite, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Like")
                }
                FilledTonalToggleButton(checked = !checked, onCheckedChange = { checked = !it }) {
                    Text("Tonal")
                }
                ToggleButton(checked = false, onCheckedChange = {}, enabled = false) {
                    Text("Disabled")
                }
            }
        }

        M3EContentCard(
            title = "Toggle FAB",
            description = "容器尺寸、圆角、颜色随动画进度连续 morph，不是二值切换",
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ToggleFloatingActionButton(
                    checked = fabChecked,
                    onCheckedChange = { fabChecked = it },
                ) {
                    Icon(
                        if (fabChecked) Icons.Filled.Check else Icons.Filled.PlayArrow,
                        contentDescription = "toggle",
                    )
                }
                Text(
                    if (fabChecked) "checked = true" else "checked = false",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        M3EContentCard(
            title = "Icon buttons",
            description = "Standard / Filled / Filled tonal / Outlined 四种；旧 token 集已废弃",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconButton(onClick = {}) { Icon(Icons.Filled.Search, contentDescription = "search") }
                FilledIconButton(onClick = {}) { Icon(Icons.Filled.Edit, contentDescription = "edit") }
                FilledTonalIconButton(onClick = {}) {
                    Icon(Icons.Filled.Favorite, contentDescription = "favorite")
                }
                OutlinedIconButton(onClick = {}) { Icon(Icons.Filled.Add, contentDescription = "add") }
            }
        }

        M3EContentCard(
            title = "FAB 家族",
            description = "尺寸 56 / 80 / 96dp；baseline extended 与 surface 变体都已停推，按尺寸分档",
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ExtendedFloatingActionButton(
                    onClick = {},
                    icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                    text = { Text("Compose") },
                )
                LargeFloatingActionButton(onClick = {}) {
                    Icon(Icons.Filled.Edit, contentDescription = "edit")
                }
            }
        }
    }
}
