package com.yurihondo.simplestreaming.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

/**
 * Kotlin is built into AGP 9, so this plugin only configures the compiler and common dependencies.
 * The JVM target follows android.compileOptions.targetCompatibility.
 */
@Suppress("unused")
class AndroidKotlinPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            tasks.withType<KotlinCompile>().configureEach {
                compilerOptions {
                    // Treat all Kotlin warnings as errors (disabled by default)
                    allWarningsAsErrors.set(properties["warningsAsErrors"] as? Boolean ?: false)
                }
            }
            dependencies {
                implementation(libs.findLibrary("kotlinxCoroutinesCore"))
            }
        }
    }
}
