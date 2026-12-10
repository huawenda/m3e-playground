package io.github.huawenda.m3e.sample.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.huawenda.m3e.components.M3EContentCard

/** 进度与加载：多形状 loading 与波浪进度。 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProgressCards(modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(20.dp)) {
        M3EContentCard(
            title = "LoadingIndicator",
            description = "不确定进度：多形状轮转；确定进度：传 () -> Float",
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                ContainedLoadingIndicator(progress = { 0.35f })
                LoadingIndicator()
                Text(
                    "contained / 自由两种",
                    style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
                    color = androidx.compose.material3.MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        M3EContentCard(title = "Wavy progress", description = "线性 + 环形，函数名必须带 Wavy") {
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
