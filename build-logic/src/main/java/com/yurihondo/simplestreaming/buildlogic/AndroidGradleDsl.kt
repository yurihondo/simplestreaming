package com.yurihondo.simplestreaming.buildlogic

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

fun Project.androidApplication(action: ApplicationExtension.() -> Unit) {
    extensions.configure(action)
}

fun Project.androidLibrary(action: LibraryExtension.() -> Unit) {
    extensions.configure(action)
}

fun Project.android(action: CommonExtension.() -> Unit) {
    extensions.configure(action)
}

fun Project.configureAndroid() {
    android {
        // Recent AndroidX / Compose releases require compiling against API 37.1.
        compileSdk = 37
        compileSdkMinor = 1

        defaultConfig.apply {
            minSdk = 33
        }

        compileOptions.apply {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
            isCoreLibraryDesugaringEnabled = true
        }

        testOptions.apply {
            unitTests.isIncludeAndroidResources = true
        }
    }
    dependencies {
        add("coreLibraryDesugaring", libs.findLibrary("androidDesugarJdkLibs").get())
    }
}
