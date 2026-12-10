package com.example.m3eplayground.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.rememberSliderState
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/* ---------- 区块容器：标题 + 内部统一 20dp 间距 ---------- */

@Composable
private fun Section(title: String, note: String, content: @Composable () -> Unit) {
    Column {
        Column(Modifier.padding(bottom = 16.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text(
                note,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) { content() }
    }
}

@Composable
private fun ShellCard(title: String, subtitle: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            content()
        }
    }
}

/* ---------- Buttons & toggles ---------- */

@Composable
internal fun ButtonsSection() {
    var checked by remember { mutableStateOf(true) }
    var fabChecked by remember { mutableStateOf(false) }

    Section("Buttons & toggles", "M3E 的按钮尺寸统一到 5 档，ToggleButton 取代旧的过滤 Chip 语义") {
        ShellCard("Toggle button", "按下态用 pressedShape 变形，不是只换颜色") {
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

        ShellCard("Toggle FAB", "容器尺寸、圆角、颜色随动画进度连续 morph，不是二值切换") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ToggleFloatingActionButton(checked = fabChecked, onCheckedChange = { fabChecked = it }) {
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
    }
}

/* ---------- Input ---------- */

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun InputSection() {
    var query by remember { mutableStateOf("") }
    var assistOn by remember { mutableStateOf(false) }
    var filterOn by remember { mutableStateOf(true) }
    var soundOn by remember { mutableStateOf(true) }
    var wifiOn by remember { mutableStateOf(false) }

    Section("Input", "输入类组件：Chip 只剩 Filter / Input 两种，Assist / Suggestion 改用 XS 按钮") {
        ShellCard(
            "Chip 家族",
            "Filter / Input 保留；Assist、Suggestion 已停推 → 用 extra-small button（32dp）",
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

        ShellCard("Switch / Checkbox / Radio", "控件本身没变，变的是容器色与状态层") {
            Column {
                SettingRow("Wi-Fi") { Switch(checked = wifiOn, onCheckedChange = { wifiOn = it }) }
                SettingRow("Sound") { Checkbox(checked = soundOn, onCheckedChange = { soundOn = it }) }
                SettingRow("Radio（选中）") { RadioButton(selected = true, onClick = {}) }
            }
        }

        ShellCard("Slider", "拖动手柄用 M3E 的新形状；用 SliderState 而不是旧的 value 重载") {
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

        ShellCard("Text field", "OutlinedTextField 双向绑定") {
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

/* ---------- Progress ---------- */

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun ProgressSection() {
    Section("Progress & loading", "M3E 用波浪与多边形替代传统转圈") {
        ShellCard("LoadingIndicator", "不确定进度：多形状轮转；确定进度：传 () -> Float") {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                ContainedLoadingIndicator(progress = { 0.35f })
                LoadingIndicator()
            }
        }

        ShellCard("Wavy progress", "线性 + 环形，函数名必须带 Wavy") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                LinearWavyProgressIndicator()
                LinearWavyProgressIndicator(progress = { 0.6f })
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    CircularWavyProgressIndicator()
                    CircularWavyProgressIndicator(progress = { 0.6f })
                }
            }
        }
    }
}

/* ---------- Containers ---------- */

@Composable
internal fun ContainersSection() {
    Section("Containers", "分隔线、徽标这类基础件也值得看一眼尺寸") {
        ShellCard("Divider & Badge", "HorizontalDivider 有 thickness；Badge 支持圆点与数字") {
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
    }
}

@Composable
private fun SettingRow(label: String, control: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth().height(48.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        control()
    }
}
