package io.github.huawenda.m3e.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.expressiveLightColorScheme
import androidx.compose.runtime.Composable

/** 亮色：M3E 的 expressive 配色（强调色更饱和、容器色更分层）。 */
private val LightScheme = expressiveLightColorScheme()

/** 暗色：暂用 M3 标准暗色板，避免 M3E 暗色 token 尚未稳定带来的色偏。 */
private val DarkScheme = darkColorScheme()

/**
 * 库的根主题。
 *
 * 宿主用法：
 * ```
 * M3ETheme { App() }
 * ```
 * 与 `MaterialTheme` 的区别：这里额外注入 `MotionScheme.expressive()`，
 * M3E 组件的 morph / spring 动画依赖它，用普通 `MaterialTheme` 会退回默认动效。
 *
 * 需要自定义配色时，调用方在外层再套一层 `MaterialTheme` 覆盖即可，本主题不会重置颜色。
 */
@Composable
fun M3ETheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialExpressiveTheme(
        colorScheme = if (darkTheme) DarkScheme else LightScheme,
        motionScheme = MotionScheme.expressive(),
        content = content,
    )
}
