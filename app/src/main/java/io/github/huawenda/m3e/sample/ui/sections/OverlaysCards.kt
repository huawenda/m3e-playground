package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard
import kotlinx.coroutines.launch

/** 浮层：FAB 菜单、对话框、下拉菜单、Snackbar、bottom sheet。 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OverlaysCards() {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        FabMenuCard()
        DialogCard()
        DropdownCard()
        SnackbarCard()
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SheetCards() {
    var open by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "ModalBottomSheet",
            description = "Compose 只有 bottom sheet；SideSheet 没有对应 API，宽屏用 WideNavigationRail 代替",
        ) {
            Button(onClick = { open = true }) { Text("打开 bottom sheet") }
        }
    }
    if (open) {
        ModalBottomSheet(
            onDismissRequest = { open = false },
            sheetState = rememberModalBottomSheetState(),
        ) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Bottom sheet", style = MaterialTheme.typography.titleLarge)
                Text(
                    "带 scrim，可下拉关闭；内容通常不超过一屏",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Button(onClick = { open = false }) { Text("关闭") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun FabMenuCard() {
    var open by remember { mutableStateOf(false) }
    M3EContentCard(
        title = "FAB menu",
        description = "菜单项是 FloatingActionButtonMenuScope 的扩展，不是顶层函数",
    ) {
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
    M3EContentCard(title = "Alert dialog", description = "标题 + 正文 + 两个动作，容器圆角 28dp") {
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
    M3EContentCard(title = "Dropdown menu", description = "锚定在触发元素下方，菜单项高 48dp") {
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
    M3EContentCard(title = "Snackbar", description = "底部提示条，默认 4 秒后自动消失") {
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
