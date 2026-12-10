# M3E Playground

一个最小可跑的 **Material 3 Expressive** Android 脚手架，用来验证 M3E 的组件与主题行为。

## 版本栈

| 项 | 版本 | 说明 |
|---|---|---|
| `androidx.compose.material3` | **1.5.0** | M3E 稳定线（2026-11-18 转正） |
| AGP | 9.1.0 | 内置 Kotlin 支持：**不要再加** `org.jetbrains.kotlin.android` 插件，否则报 "extension already registered with that name" |
| Gradle | 9.3.1 | AGP 9.1 强制要求 ≥ 9.3.1 |
| Kotlin | 2.2.0（AGP 内置） | 只额外应用 `org.jetbrains.kotlin.plugin.compose` |
| compileSdk / targetSdk | 37 | runtime 1.12 要求编译到 API 37 |
| minSdk | 24 | |

> 这几个版本是**绑死的**：material3 1.5.0 → compose runtime 1.12 → compileSdk 37 + AGP 9.1。
> 想留在 compileSdk 36 / AGP 8.x 就必须把 material3 降到 1.4.0，代价是 `WideNavigationRail`、
> `ButtonGroup`、`SplitButtonLayout`、`ShortNavigationBar` 这些 M3E 组件全部没有。

## 运行

**Android Studio**：`File → Open` 选本目录，等 sync 完，选设备点 Run。

**命令行**（已带 wrapper，只需 JDK 17+ 与 `ANDROID_HOME`）：

```bash
export ANDROID_HOME="$LOCALAPPDATA/Android/Sdk"
./gradlew assembleDebug          # 产物 app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

已构建好的 APK 就在 `app/build/outputs/apk/debug/app-debug.apk`（13 MB），可直接拷到手机安装。

## 界面里有什么

| 位置 | 演示 | 对应 M3E 变化 |
|---|---|---|
| 左侧 / 底部导航 | `WideNavigationRail`（≥840dp）、`ShortNavigationBar`（<840dp） | 替代 `NavigationRail` / `NavigationBar`；抽屉已被宽轨取代 |
| 卡片 1 | `ButtonGroup` + `clickableItem` | 替代已停推的 `SegmentedButton` |
| 卡片 2 | `SplitButtonLayout` + `SplitButtonDefaults.Leading/TrailingButton` | 注意：**没有** `SplitButton` 这个 composable |
| 卡片 3 | `MaterialTheme.shapes` 五档 + 圆形 | M3E 的 shape 从 5 档变 8 档（多 `largeIncreased`、`extraLargeIncreased`、`extraExtraLarge`） |
| 卡片 4 | `LoadingIndicator` | 多形状变形，替代 `CircularProgressIndicator` |
| 底部悬浮 | `HorizontalFloatingToolbar` | 声明在内容之前并 `zIndex(1f)`，避免焦点落在折叠态按钮上 |

### 第二批（Buttons / Input / Progress / Containers / Overlays）

| 区块 | 组件 |
|---|---|
| Buttons & toggles | `ToggleButton`、`FilledTonalToggleButton`、`ToggleFloatingActionButton`（尺寸/圆角/颜色连续 morph） |
| Input | `AssistChip`、`FilterChip`、`InputChip`、`SuggestionChip`、`Switch`、`Checkbox`、`RadioButton`、`Slider`、`OutlinedTextField` |
| Progress | `ContainedLoadingIndicator(progress = { … })`、`LinearWavyProgressIndicator`、`CircularWavyProgressIndicator` |
| Containers | `HorizontalDivider`、`Badge`（数字 / 圆点） |
| Menus & dialogs | `FloatingActionButtonMenu` + `FloatingActionButtonMenuItem`、`AlertDialog`、`DropdownMenu`、`Snackbar` |

> `LoadingIndicator` / `ContainedLoadingIndicator` 仍是实验性 API，需要 `@OptIn(ExperimentalMaterial3ExpressiveApi::class)`；
> 其余 M3E 组件（ButtonGroup、SplitButtonLayout、WideNavigationRail、ShortNavigationBar、ToggleButton 等）在 1.5.0 已转正，不需要 opt-in。

主题在 `theme/Theme.kt`：`MaterialExpressiveTheme` + `expressiveLightColorScheme()` / `darkColorScheme()` + `MotionScheme.expressive()`。

## 已验证 / 未验证

- 已验证：`assembleDebug` 通过（编译 + 资源打包）。
- 未验证：真机/模拟器运行外观。本机没有 AVD，需要你建一个或插设备。

## 下一步可以加什么

- 用 `scripts/generate_theme.py`（在 `~/.workbuddy/skills/m3e/` 下）从品牌色生成 `Color.kt`
- `FloatingActionButtonMenu`、`ToggleFloatingActionButton`
- `ScrollField`、`AppBarWithSearch`
- 自适应布局换成 `NavigationSuiteScaffold`
