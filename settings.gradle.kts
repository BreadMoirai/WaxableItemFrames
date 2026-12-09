pluginManagement {
    repositories {
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
        maven("https://maven.kikugie.dev/snapshots") { name = "KikuGie Snapshots" }
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9"
}

stonecutter {
    create(rootProject) {
        versions("1.21.11", "1.21.10", "1.21.9", "1.21.8")
        // MC 26.x is un-obfuscated and runs on the JDK-25 toolchain — it cannot use the
        // normal fabric-loom-remap + Mojang-mappings path, so it gets its own build script.
        versions("26.4", "26.3", "26.2", "26.1.2", "26.1.1", "26.1").buildscript("build.unobf.gradle.kts")
        vcsVersion = "26.4"
    }
}

rootProject.name = "WaxableItemFrames"
