package io.github.huawenda.consumercheck

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard
import io.github.huawenda.m3e.components.M3ESectionGroup
import io.github.huawenda.m3e.components.chip.FilterChipItem
import io.github.huawenda.m3e.components.chip.M3EFilterChipRow
import io.github.huawenda.m3e.components.list.M3ESettingRow
import io.github.huawenda.m3e.components.toggle.M3EToggleButtonGroup
import io.github.huawenda.m3e.components.toggle.ToggleGroupItem
import io.github.huawenda.m3e.core.theme.M3ETheme

/**
 * 只为「能编译」而存在的文件：把库里每个 public API 都调用一次。
 *
 * 如果某个版本漏发了 AAR、丢了 sources、或把 Compose 依赖错写成 `implementation`，
 * 这里会直接编译失败，而不是等使用者踩到。
 */
@Composable
fun ConsumerSmoke() {
    var selected by remember { mutableStateOf(setOf("list")) }
    var chips by remember { mutableStateOf(setOf("ios")) }
    var enabled by remember { mutableStateOf(true) }

    M3ETheme {
        M3ESectionGroup(title = "Smoke", note = "消费方编译验证") {
            M3EContentCard(title = "Toggle", description = "单选/多选") {
                M3EToggleButtonGroup(
                    items = listOf(
                        ToggleGroupItem("list", "列表"),
                        ToggleGroupItem("grid", "网格"),
                    ),
                    selectedIds = selected,
                    onSelectionChange = { selected = it },
                    multiSelect = true,
                )
            }
            M3EContentCard(title = "Chips", description = "多选筛选") {
                M3EFilterChipRow(
                    items = listOf(FilterChipItem("ios", "iOS"), FilterChipItem("web", "Web")),
                    selectedIds = chips,
                    onToggle = { id -> chips = if (id in chips) chips - id else chips + id },
                )
                Column(Modifier.padding(top = 8.dp)) {
                    M3ESettingRow(label = "Enabled") {
                        Switch(checked = enabled, onCheckedChange = { enabled = it })
                    }
                    Text("selected=$selected chips=$chips enabled=$enabled")
                }
            }
        }
    }
}
