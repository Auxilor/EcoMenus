pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenLocal()
        maven("https://repo.auxilor.io/repository/maven-public/")
    }
}

rootProject.name = "EcoMenus"

// Core
include(":eco-core")
include(":eco-core:core-plugin")
