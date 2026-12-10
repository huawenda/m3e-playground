package io.github.huawenda.m3e.components.list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 设置行：左侧文案（可带副标题），右侧任意控件。
 *
 * 用于「一行 = 一个开关」的设置页布局。控件通过 slot 传入，所以既能放 `Switch`，
 * 也能放 `Slider`、`Button`，不需要为每种组合写变体。
 *
 * ```
 * M3ESettingRow(label = "Wi-Fi", supportingText = "已连接办公网络") {
 *     Switch(checked = on, onCheckedChange = { on = it })
 * }
 * ```
 *
 * @param label 主文案
 * @param supportingText 可选的第二行说明；有值时行高从 56dp 增到 72dp
 * @param leading 可选的左侧图标
 * @param trailing 右侧控件，必填
 */
@Composable
fun M3ESettingRow(
    label: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: @Composable () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (supportingText == null) 56.dp else 72.dp)
            .padding(horizontal = 4.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leading != null) {
            leading()
        }
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.bodyLarge)
            if (supportingText != null) {
                Text(
                    supportingText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        trailing()
    }
}
