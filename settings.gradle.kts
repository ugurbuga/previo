import java.io.File

val homeDir = System.getProperty("user.home")
val defaultSharedLibsPath = "$homeDir/shared-libs"
val sharedLibsPath = providers.gradleProperty("sharedLibsPath").orNull ?: defaultSharedLibsPath
val sharedLibsDir = File(sharedLibsPath)
val sharedLibsVersionFile = File(sharedLibsDir, "libs.versions.toml")
val projectLibsVersionFile = file("gradle/libs.versions.toml")

if (sharedLibsVersionFile.exists()) {
    sharedLibsVersionFile.copyTo(projectLibsVersionFile, true)
}

rootProject.name = "Previo"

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
        maven { url = uri(sharedLibsDir) }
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
include(":shared")
include(":webApp")
include(":previo-runtime")
include(":previo-processor")
