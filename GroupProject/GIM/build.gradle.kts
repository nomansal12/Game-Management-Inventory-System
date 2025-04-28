// build.gradle.kts (Project-Level)
buildscript {


    dependencies {
        classpath("com.android.tools.build:gradle:8.9.1") // Example AGP version
    }
}

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
}

// this code can fix the wrapper issue when you run to boot up the project
tasks.wrapper {
    gradleVersion = "7.2"
}
