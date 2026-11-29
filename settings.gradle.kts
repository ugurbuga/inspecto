rootProject.name = "InspectoDemo"

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":androidApp")
include(":desktopApp")
include(":inspecto-core")
include(":inspecto-ktor")
include(":inspecto-okhttp")
include(":inspecto-apollo")
include(":inspecto-ios")
include(":inspecto-core-no-op")
include(":inspecto-ktor-no-op")
include(":inspecto-okhttp-no-op")
include(":inspecto-apollo-no-op")
include(":inspecto-ios-no-op")
include(":shared")
include(":webApp")
