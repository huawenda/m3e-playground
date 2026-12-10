plugins {
    id("com.android.library") version "9.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.0"
}

/**
 * 消费方验证模块：故意不依赖本仓库源码，只依赖 JitPack 上的坐标。
 *
 * 用法：
 * ```
 * ./gradlew -p tools/consumer-check -Pm3eVersion=v0.2.0 assembleDebug
 * ```
 * 能编过 = 宿主拿得到 AAR、拿得到 Compose 类型、public API 可用。
 */
val m3eVersion: String = providers.gradleProperty("m3eVersion").getOrElse("v0.2.0")
val libraryGroup = "com.github.huawenda.m3e-playground"

android {
    namespace = "io.github.huawenda.consumercheck"
    compileSdk = 37
    compileSdkMinor = 0

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // 只这两行，与外部使用者的写法完全一致
    implementation("$libraryGroup:m3e-core:$m3eVersion")
    implementation("$libraryGroup:m3e-components:$m3eVersion")
}
