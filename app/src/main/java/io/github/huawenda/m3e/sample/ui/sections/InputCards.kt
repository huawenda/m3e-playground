package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 输入类：chip 家族、开关组、滑块、文本框。 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InputCards() {
    var query by remember { mutableStateOf("") }
    var assistOn by remember { mutableStateOf(false) }
    var filterOn by remember { mutableStateOf(true) }
    var soundOn by remember { mutableStateOf(true) }
    var wifiOn by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "Chip 家族",
            description = "Filter / Input 保留；Assist、Suggestion 已停推 → 用 extra-small button（32dp）",
        ) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // ⚠️ Assist / Suggestion chip 在 M3E 已停推，官方要求改用 XS 按钮
                Button(
                    onClick = { assistOn = !assistOn },
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier.height(ButtonDefaults.ExtraSmallContainerHeight),
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(if (assistOn) "已添加" else "Add to album")
                }
                FilterChip(
                    selected = filterOn,
                    onClick = { filterOn = !filterOn },
                    label = { Text("Filter") },
                    leadingIcon = if (filterOn) {
                        { Icon(Icons.Filled.Check, contentDescription = null) }
                    } else null,
                )
                InputChip(selected = true, onClick = {}, label = { Text("input@mail.com") })
                Button(
                    onClick = {},
                    contentPadding = PaddingValues(horizontal = 12.dp),
                    modifier = Modifier.height(ButtonDefaults.ExtraSmallContainerHeight),
                ) { Text("Suggestion") }
            }
        }

        M3EContentCard(title = "Switch / Checkbox / Radio", description = "控件本身没变，变的是容器色与状态层") {
            Column {
                SettingRow("Wi-Fi") { Switch(checked = wifiOn, onCheckedChange = { wifiOn = it }) }
                SettingRow("Sound") { Checkbox(checked = soundOn, onCheckedChange = { soundOn = it }) }
                SettingRow("Radio（选中）") { RadioButton(selected = true, onClick = {}) }
            }
        }

        M3EContentCard(title = "Slider", description = "拖动手柄用 M3E 的新形状；用 SliderState 而不是旧的 value 重载") {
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

@Composable
private fun SettingRow(label: String, control: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth().height(48.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        control()
    }
}
