import java.util.Properties

plugins {
    id("com.yurihondo.simplestreaming.buildlogic.android.library")
    id("com.yurihondo.simplestreaming.buildlogic.android.kotlin")
    id("com.yurihondo.simplestreaming.buildlogic.android.hilt")
}

// Google OAuth client ID (Android type). Kept out of VCS:
// set `oauth.clientId=...` in local.properties, or OAUTH_CLIENT_ID env var (e.g. CI secrets).
val oauthClientId: String = rootProject.file("local.properties")
    .takeIf { it.exists() }
    ?.let { file -> Properties().apply { file.inputStream().use(::load) } }
    ?.getProperty("oauth.clientId")
    ?: System.getenv("OAUTH_CLIENT_ID")
    ?: ""

if (oauthClientId.isBlank()) {
    logger.warn("oauth.clientId is not set in local.properties: Google login will not work.")
}

android {
    namespace = "com.yurihondo.simplestreaming.data"

    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "OAUTH_CLIENT_ID", "\"$oauthClientId\"")
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    // Modules
    implementation(projects.core.datastore)
    implementation(projects.core.model)

    // AppAuth
    implementation(libs.appAuth)

    // Google API
    implementation(libs.gson)
    implementation(libs.youtubeDataApi) {
        exclude(group = "org.apache.httpcomponents")
    }

    // DataStore
    implementation(libs.dataStore)

    implementation("com.github.pedroSG94.RootEncoder:library:2.3.1")

    // Test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidxJunit)
    androidTestImplementation(libs.espressoCore)
}
