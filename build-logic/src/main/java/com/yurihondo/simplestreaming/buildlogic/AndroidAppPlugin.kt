package com.yurihondo.simplestreaming.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidAppPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.application")
            }
            configureAndroid()
            androidApplication {
                defaultConfig.targetSdk = 37
            }
        }
    }
}
