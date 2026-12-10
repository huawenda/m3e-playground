plugins {
    id("com.android.application") version "9.1.0" apply false
    id("com.android.library") version "9.1.0" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.0" apply false
}

// 发布版本号：JitPack 会注入 VERSION_NAME（通常是 tag 或 commit hash）
val libraryVersion: String = (System.getenv("VERSION_NAME") ?: "0.1.0")
    .removePrefix("v")   // JitPack 注入的是 tag 原文（v0.1.0），Maven 版本号不能带前缀 v
    .removeSuffix("-SNAPSHOT")

subprojects {
    group = "com.github.huawenda"
    version = libraryVersion
}
