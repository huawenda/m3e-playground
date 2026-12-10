pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // 关键：消费方仓库，与真实使用者一致
        maven("https://jitpack.io")
    }
}

rootProject.name = "consumer-check"
