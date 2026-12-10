package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard
import io.github.huawenda.m3e.components.chip.FilterChipItem
import io.github.huawenda.m3e.components.chip.M3EFilterChipRow
import io.github.huawenda.m3e.components.list.M3ESettingRow

/** 输入类：chip 家族、开关组、滑块、文本框。 */
@Composable
fun InputCards() {
    var query by remember { mutableStateOf("") }
    var assistOn by remember { mutableStateOf(false) }
    var selectedTags by remember { mutableStateOf(setOf("ios")) }
    var soundOn by remember { mutableStateOf(true) }
    var wifiOn by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "M3EFilterChipRow（库组件）",
            description = "多选筛选，状态外提；chip 只剩 Filter / Input 两类",
        ) {
            M3EFilterChipRow(
                items = listOf(
                    FilterChipItem("ios", "iOS"),
                    FilterChipItem("android", "Android"),
                    FilterChipItem("web", "Web"),
                ),
                selectedIds = selectedTags,
                onToggle = { id ->
                    selectedTags = if (id in selectedTags) selectedTags - id else selectedTags + id
                },
            )
            Text(
                "已选：${selectedTags.joinToString().ifEmpty { "（无）" }}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        M3EContentCard(
            title = "Assist / Suggestion 的替代品",
            description = "两种 chip 已停推，官方要求改用 extra-small button（32dp）",
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { assistOn = !assistOn },
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier.height(ButtonDefaults.ExtraSmallContainerHeight),
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (assistOn) "已添加" else "Add to album")
                }
                Button(
                    onClick = {},
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier.height(ButtonDefaults.ExtraSmallContainerHeight),
                ) { Text("Suggestion") }
            }
        }

        M3EContentCard(
            title = "M3ESettingRow（库组件）",
            description = "左侧文案 + 右侧任意控件；有副标题时行高 72dp，无则 56dp",
        ) {
            Column {
                M3ESettingRow(label = "Wi-Fi", supportingText = "已连接办公网络") {
                    Switch(checked = wifiOn, onCheckedChange = { wifiOn = it })
                }
                M3ESettingRow(label = "Sound") {
                    Checkbox(checked = soundOn, onCheckedChange = { soundOn = it })
                }
                M3ESettingRow(label = "单选示例") {
                    RadioButton(selected = true, onClick = {})
                }
            }
        }

        M3EContentCard(
            title = "Slider",
            description = "拖动手柄用 M3E 的新形状；用 SliderState 而不是旧的 value 重载",
        ) {
            val sliderState = rememberSliderState(value = 0.4f)
            Column {
                Slider(state = sliderState, onValueChange = {})
                Text(
                    "volume = ${(sliderState.value * 100).toInt()}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        M3EContentCard(title = "Text field", description = "OutlinedTextField 双向绑定") {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("搜索组件") },
                placeholder = { Text("例如 breakpoint") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
