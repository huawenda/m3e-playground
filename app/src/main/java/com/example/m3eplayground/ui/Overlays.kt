package com.example.m3eplayground.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun OverlaysSection() {
    Column(Modifier.padding(top = 12.dp)) {
        Text("Menus & dialogs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        Text(
            "浮层类：FAB 菜单、对话框、下拉菜单、Snackbar",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Column(Modifier.padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            FabMenuCard()
            DialogCard()
            DropdownCard()
            SnackbarCard()
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun FabMenuCard() {
    var open by remember { mutableStateOf(false) }
    OverlayCard("FAB menu", "菜单项是 FloatingActionButtonMenuScope 的扩展，不是顶层函数") {
        Box {
            FloatingActionButtonMenu(
                expanded = open,
                button = {
                    FloatingActionButton(onClick = { open = !open }) {
                        Icon(Icons.Filled.Add, contentDescription = "menu")
                    }
                },
            ) {
                FloatingActionButtonMenuItem(
                    onClick = { open = false },
                    text = { Text("Photo") },
                    icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                )
                FloatingActionButtonMenuItem(
                    onClick = { open = false },
                    text = { Text("Edit") },
                    icon = { Icon(Icons.Filled.Edit, contentDescription = null) },
                )
            }
        }
    }
}

@Composable
private fun DialogCard() {
    var open by remember { mutableStateOf(false) }
    OverlayCard("Alert dialog", "标题 + 正文 + 两个动作，容器圆角 28dp") {
        Button(onClick = { open = true }) { Text("打开对话框") }
    }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("删除这条记录？") },
            text = { Text("删除后无法恢复。") },
            confirmButton = { TextButton(onClick = { open = false }) { Text("删除") } },
            dismissButton = { TextButton(onClick = { open = false }) { Text("取消") } },
        )
    }
}

@Composable
private fun DropdownCard() {
    var open by remember { mutableStateOf(false) }
    OverlayCard("Dropdown menu", "锚定在触发元素下方，菜单项高 48dp") {
        Box {
            OutlinedButton(onClick = { open = true }) { Text("更多操作") }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                DropdownMenuItem(text = { Text("复制") }, onClick = { open = false })
                DropdownMenuItem(text = { Text("分享") }, onClick = { open = false })
                DropdownMenuItem(text = { Text("删除") }, onClick = { open = false })
            }
        }
    }
}

@Composable
private fun SnackbarCard() {
    val hostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    OverlayCard("Snackbar", "底部提示条，默认 4 秒后自动消失") {
        Box {
            Button(onClick = { scope.launch { hostState.showSnackbar("已保存到相册") } }) {
                Text("显示 Snackbar")
            }
            SnackbarHost(
                hostState = hostState,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}

@Composable
private fun OverlayCard(title: String, subtitle: String, content: @Composable () -> Unit) {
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
