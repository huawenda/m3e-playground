# M3E Components

一个可发布的 **Material 3 Expressive** 组件库，外加一个用来验证组件的示例 App。

- 库坐标（JitPack，待打 tag 后生效）：`com.github.huawenda.m3e-playground:m3e-core` / `:m3e-components`
- 包名：`io.github.huawenda.m3e.core` / `io.github.huawenda.m3e.components`
- 示例 App：`io.github.huawenda.m3e.sample`

## 模块结构

```
├── m3e-core/          主题与 token：M3ETheme、expressive 配色、MotionScheme
├── m3e-components/    组件本体：M3EContentCard、M3ESectionHeader、M3ESectionGroup…
├── app/               示例 App：只依赖上面两个模块，不参与发布
└── .workbuddy/skills/ 内置的 m3e skill 副本（尺寸/口径参考，不参与编译）
```

依赖方向是单向的：`app → m3e-components → m3e-core`。

## 宿主如何引用

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        maven("https://jitpack.io")
    }
}

// 模块 build.gradle.kts
implementation("com.github.huawenda.m3e-playground:m3e-core:1.0.0")
implementation("com.github.huawenda.m3e-playground:m3e-components:1.0.0")
```

```kotlin
// 用法：外层套一次 M3ETheme，内部直接用组件
M3ETheme {
    M3ESectionGroup(title = "Buttons", note = "尺寸 5 档") {
        M3EContentCard(title = "Toggle button", description = "按下态变形") {
            // 你自己的内容
        }
    }
}
```

## 组件清单

### m3e-core

| API | 说明 |
|---|---|
| `M3ETheme` | `MaterialExpressiveTheme` + `MotionScheme.expressive()`；用普通 `MaterialTheme` 会丢掉 M3E 的 morph 动效 |

### m3e-components

| API | 说明 |
|---|---|
| `M3EContentCard(title, description, content)` | 带标题与说明的卡片，用作目录/设置页的一条 |
| `M3ESectionHeader(title, note)` | 区块标题 + 一句口径说明 |
| `M3ESectionGroup(title, note, content)` | 区块 = 标题 + 若干 20dp 等距卡片 |
| `M3EToggleButtonGroup(items, selectedIds, onSelectionChange, …)` | 单选/多选 toggle 组，状态外提；支持 `multiSelect`、`allowDeselect`、`enabled` |
| `M3EFilterChipRow(items, selectedIds, onToggle, …)` | 多选筛选条，只使用 `FilterChip` |
| `M3ESettingRow(label, supportingText?, leading?, trailing)` | 设置行，右侧控件用 slot 传入 |

三条统一约定：

1. **状态外提**：组件不持有选中态，`selectedIds` 进、`onSelectionChange` 出；
2. **`Modifier` 必传**：所有组件第一个可选参数都是 `modifier`；
3. **文案外部化**：不内置任何中文/英文文案，label 全部由调用方给。

## 消费方验证（consumer-check）

`tools/consumer-check` 是一个**独立 Gradle 工程**，只依赖 JitPack 上的已发布坐标，
不引用本仓库源码。它能编过，就说明外部使用者也能用。

```bash
# 验证某个已发布版本
./gradlew -p tools/consumer-check -Pm3eVersion=v0.2.0 assembleDebug

# 验证本地刚发的版本（先 publishToMavenLocal 则需把仓库换成 mavenLocal）
```

CI 里对应 `consumer` job：

- 触发条件：推送 `v*` tag，或手动 `workflow_dispatch` 指定版本
- 先轮询 `m3e-core-<version>.pom` 是否 200（JitPack 是按需构建，首次要等 1~2 分钟，最多等 10 分钟）
- 再 `--refresh-dependencies` 编译，确保没有命中旧缓存

这个 job 能拦住三类问题：漏发某个模块的 AAR、`sources` 缺失、把 Compose 依赖错写成
`implementation`（会让宿主编译失败）。

## 本地发布验证

```bash
./gradlew :m3e-core:publishToMavenLocal :m3e-components:publishToMavenLocal
# 产物：~/.m2/repository/com/github/huawenda/m3e-core/0.1.0/*.aar
```

版本号默认 `0.1.0`，CI 或 JitPack 会注入 `VERSION_NAME`。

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
./gradlew testDebugUnitTest      # JVM 单元测试（注册表约束）
./gradlew lintDebug              # 静态检查
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

已构建好的 APK 就在 `app/build/outputs/apk/debug/app-debug.apk`（13 MB），可直接拷到手机安装。

> **版本号**：`versionCode` 取 git 提交数（`1000 + commit count`），不再是构建时间戳。
> 需要临时给本地装一个更高版本号时：`./gradlew assembleDebug -PversionCode=2001`。
> 从旧的时间戳版本号迁回时，手机上已装的 `versionCode` 会大于 `1001`，需要
> `adb install -r -d …`（允许降级）或先卸载，否则会报 `INSTALL_FAILED_VERSION_DOWNGRADE`。

## 目录结构

```
app/src/main/java/com/example/m3eplayground/
├── MainActivity.kt              enableEdgeToEdge + setContent
├── theme/Theme.kt               MaterialExpressiveTheme + MotionScheme.expressive()
└── ui/
    ├── PlaygroundApp.kt         壳：宽度断点、导航栏、LazyColumn 入口
    ├── common/DemoCard.kt       SectionHeader / DemoCard / SectionGroup
    ├── registry/SectionRegistry.kt  区块注册表（新增组件只改这里）
    └── sections/                一个区块一个文件，只产出卡片
        ├── CoreShowcaseCards.kt   按钮组、分离按钮、形状刻度、加载
        ├── ButtonsCards.kt        toggle、icon button、FAB
        ├── InputCards.kt          chips、开关、滑块、文本框
        ├── SearchCards.kt         SearchBar
        ├── ProgressCards.kt       loading / wavy
        ├── ListsCards.kt          divider、badge、列表项
        ├── OverlaysCards.kt       FAB 菜单、对话框、下拉、Snackbar
        └── NavigationCards.kt     Tabs、app bar、tooltip、toolbar
```

新增一个演示区块只需两步：在 `sections/` 写一个 `XxxCards()`，在 `SectionRegistry` 加一条
`SectionSpec(key, title, note) { XxxCards() }`。`PlaygroundApp` 不用动。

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
| Input | `FilterChip`、`InputChip`（Assist/Suggestion 已停推 → XS 按钮）、`Switch`、`Checkbox`、`RadioButton`、`Slider`、`OutlinedTextField` |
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
