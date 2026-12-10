plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.compose")
    id("maven-publish")
}

android {
    namespace = "io.github.huawenda.m3e.core"
    compileSdk = 37
    compileSdkMinor = 0

    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    // 宿主的 Composable 会直接接触这些类型，必须 api
    api("androidx.compose.material3:material3:1.5.0")
    api("androidx.compose.ui:ui:1.12.0")
    implementation("androidx.compose.material:material-icons-core:1.7.8")
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                artifactId = "m3e-core"
            }
        }
    }
}
