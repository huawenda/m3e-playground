plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.example.m3eplayground"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.m3eplayground"
        minSdk = 24
        targetSdk = 37
        // 每次构建按时间戳递增，避免 vivo 安装器判定“已安装相同版本”而弹框
        versionCode = (System.currentTimeMillis() / 1000L).toInt()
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
    // M3E：material3 1.5.0 稳定线（2026-11-18），需要 compose runtime 1.12 / compileSdk 37 / AGP 9.1
    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.12.0")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.compose.material:material-icons-core:1.7.8")
    debugImplementation("androidx.compose.ui:ui-tooling:1.12.0")
}
