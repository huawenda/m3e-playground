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
    }
}

rootProject.name = "m3e-components"

// 库：主题与组件，发布到 JitPack
include(":m3e-core")
include(":m3e-components")
// 示例 App：只依赖库，不发布
include(":app")
