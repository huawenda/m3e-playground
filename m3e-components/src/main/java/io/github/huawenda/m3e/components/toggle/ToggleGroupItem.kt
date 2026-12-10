package io.github.huawenda.m3e.components.toggle

import androidx.compose.ui.graphics.vector.ImageVector

/** [M3EToggleButtonGroup] 的一项。 */
data class ToggleGroupItem(
    val id: String,
    val label: String,
    val leadingIcon: ImageVector? = null,
)

/**
 * 计算点击某一项后的选中集合。
 *
 * 抽成纯函数是为了能在 JVM 上直接测：`M3EToggleButtonGroup` 只负责渲染与转发事件。
 *
 * @param multiSelect 多选时按「加入 / 移出」处理；单选时整组替换
 * @param allowDeselect 仅单选有效：允许把已选项点掉，得到空集合
 */
internal fun nextSelection(
    current: Set<String>,
    id: String,
    multiSelect: Boolean,
    allowDeselect: Boolean = false,
): Set<String> = when {
    multiSelect -> if (id in current) current - id else current + id
    id in current -> if (allowDeselect) emptySet() else current
    else -> setOf(id)
}
