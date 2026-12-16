package com.yurihondo.simplestreaming.buildlogic

import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.DependencyHandlerScope
import java.util.Optional

fun DependencyHandlerScope.ksp(
    artifact: Optional<Provider<MinimalExternalModuleDependency>>
) {
    add("ksp", artifact.get())
}

fun DependencyHandlerScope.kspTest(
    artifact: Optional<Provider<MinimalExternalModuleDependency>>
) {
    add("kspTest", artifact.get())
}
