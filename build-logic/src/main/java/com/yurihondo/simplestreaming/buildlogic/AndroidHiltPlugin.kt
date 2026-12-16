package com.yurihondo.simplestreaming.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

@Suppress("unused")
class AndroidHiltPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.google.devtools.ksp")
                apply("dagger.hilt.android.plugin")
            }

            android {
                packaging.resources.excludes += "META-INF/gradle/incremental.annotation.processors"
            }
            dependencies {
                implementation(libs.findLibrary("daggerHiltAndroid"))
                ksp(libs.findLibrary("daggerHiltAndroidCompiler"))
                // Hilt 2.61 bundles kotlin-metadata-jvm that reads Kotlin metadata only up to 2.4.
                // Remove once Hilt supports the Kotlin version in use.
                ksp(libs.findLibrary("kotlinMetadataJvm"))
                testImplementation(libs.findLibrary("daggerHiltAndroidTesting"))
                kspTest(libs.findLibrary("daggerHiltAndroidCompiler"))
            }
        }
    }
}
