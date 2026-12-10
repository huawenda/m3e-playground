package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/**
 * 正确写法与常见错法的并列对照。
 *
 * 错法全部来自真实踩坑：官方已停推、或编译期不报错但语义错。
 * 新增一条的标准是「错法能编译通过」——否则不需要放进对照页。
 */
@Composable
fun DoDontCards() {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        PairCard(
            title = "Chip：辅助动作怎么表达",
            reason = "官方原文：Assist and suggestion chips are no longer recommended, " +
                "and should be replaced with extra-small buttons.",
            standard = {
            Button(
                onClick = {},
                contentPadding = PaddingValues(horizontal = 12.dp),
                modifier = Modifier.height(ButtonDefaults.ExtraSmallContainerHeight),
            ) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Add to album")
            }
        },
            wrong = {
            AssistChip(
                onClick = {},
                label = { Text("Add to album") },
                leadingIcon = { Icon(Icons.Filled.Add, contentDescription = null) },
            )
        },
        )

        PairCard(
            title = "FAB：尺寸档怎么选",
            reason = "官方原文：Small FAB size is no longer recommended；" +
                "FAB variants are based on size, not color。",
            standard = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Filled.Add, contentDescription = null)
            }
        },
            wrong = {
            SmallFloatingActionButton(onClick = {}) {
                Icon(Icons.Filled.Add, contentDescription = null)
            }
        },
        )
    }
}

@Composable
private fun PairCard(
    title: String,
    reason: String,
    standard: @Composable () -> Unit,
    wrong: @Composable () -> Unit,
) {
    M3EContentCard(title = title, description = reason) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    "✅ 标准",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.height(8.dp))
                standard()
            }
            Column {
                Text(
                    "❌ 反例（仍能编译）",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.error,
                )
                Spacer(Modifier.height(8.dp))
                wrong()
            }
        }
        Text(
            "反例不会编译报错，所以必须靠规则拦——见 docs/AI-GUIDE.md 黑名单。",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
