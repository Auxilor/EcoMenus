pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenLocal()
        maven("https://repo.jpenilla.xyz/snapshots/")
        maven("https://ecohub.wiki/maven/api/")
    }
}

rootProject.name = "EcoMenus"

// Core
include(":eco-core")
include(":eco-core:core-api")
include(":eco-core:core-plugin")
