package io.github.huawenda.m3e.components.toggle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 声明式 toggle 组：单选 / 多选都支持，状态完全外提。
 *
 * ```
 * var selected by remember { mutableStateOf(setOf("list")) }
 * M3EToggleButtonGroup(
 *     items = listOf(ToggleGroupItem("list", "列表"), ToggleGroupItem("grid", "网格")),
 *     selectedIds = selected,
 *     onSelectionChange = { selected = it },
 * )
 * ```
 *
 * 官方口径：这种「同一组里互斥或可叠加」的选择器，M3E 用 toggle button，
 * 不要再用已停推的 segmented button 或 chip。
 *
 * @param selectedIds 选中的 id 集合；单选时集合里最多一个元素
 * @param allowDeselect 仅单选有效：允许把唯一选中项点掉
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalLayoutApi::class)
@Composable
fun M3EToggleButtonGroup(
    items: List<ToggleGroupItem>,
    selectedIds: Set<String>,
    onSelectionChange: (Set<String>) -> Unit,
    modifier: Modifier = Modifier,
    multiSelect: Boolean = false,
    allowDeselect: Boolean = false,
    enabled: Boolean = true,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items.forEach { item ->
            ToggleButton(
                checked = item.id in selectedIds,
                onCheckedChange = {
                    onSelectionChange(
                        nextSelection(
                            current = selectedIds,
                            id = item.id,
                            multiSelect = multiSelect,
                            allowDeselect = allowDeselect,
                        ),
                    )
                },
                enabled = enabled,
            ) {
                ItemContent(item)
            }
        }
    }
}

@Composable
private fun RowScope.ItemContent(item: ToggleGroupItem) {
    item.leadingIcon?.let { icon ->
        Icon(icon, contentDescription = null)
        Spacer(Modifier.width(6.dp))
    }
    Text(item.label)
}
