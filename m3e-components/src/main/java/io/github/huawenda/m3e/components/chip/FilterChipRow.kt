package io.github.huawenda.m3e.components.chip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** [M3EFilterChipRow] 的一项。 */
data class FilterChipItem(
    val id: String,
    val label: String,
)

/**
 * 多选筛选条，状态外提。
 *
 * 只使用 `FilterChip`：M3E 里 assist / suggestion chip 已停推，
 * 需要「辅助动作」的语义请直接用 XS 按钮（`Button` + `ButtonDefaults.ExtraSmallContainerHeight`）。
 *
 * ```
 * M3EFilterChipRow(
 *     items = listOf(FilterChipItem("ios", "iOS"), FilterChipItem("android", "Android")),
 *     selectedIds = selected,
 *     onToggle = { id -> selected = if (id in selected) selected - id else selected + id },
 * )
 * ```
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun M3EFilterChipRow(
    items: List<FilterChipItem>,
    selectedIds: Set<String>,
    onToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items.forEach { item ->
            val selected = item.id in selectedIds
            FilterChip(
                selected = selected,
                onClick = { onToggle(item.id) },
                enabled = enabled,
                label = { Text(item.label) },
                leadingIcon = if (selected) {
                    { Icon(Icons.Filled.Check, contentDescription = null) }
                } else {
                    null
                },
            )
        }
    }
}
