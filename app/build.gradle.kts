plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 版本号来源：git 提交数（单调递增、可复现），而不是构建时刻。
// 需要临时给本地安装一个新版本号时：./gradlew assembleDebug -PversionCode=2001
val gitCommitCount: Int = runCatching {
    providers.exec {
        workingDir = rootProject.projectDir
        commandLine("git", "rev-list", "--count", "HEAD")
        isIgnoreExitValue = true
    }.standardOutput.asText.get().trim().toInt()
}.getOrDefault(0)

android {
    namespace = "io.github.huawenda.m3e.sample"
    compileSdk = 37
    compileSdkMinor = 0

    defaultConfig {
        applicationId = "io.github.huawenda.m3e.sample"
        minSdk = 24
        targetSdk = 37
        versionCode = providers.gradleProperty("versionCode").orNull?.toInt() ?: (1000 + gitCommitCount)
        versionName = "1.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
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
    // 示例 App 依赖本仓库的两个库模块
    implementation(project(":m3e-core"))
    implementation(project(":m3e-components"))

    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.12.0")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.material:material-icons-core:1.7.8")
    debugImplementation("androidx.compose.ui:ui-tooling:1.12.0")

    testImplementation("junit:junit:4.13.2")
}
