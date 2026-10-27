plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.claudewatch.wear"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.claudewatch.app"
        minSdk = 31
        targetSdk = 35
        versionCode = 3
        versionName = "1.0.2"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Wear Compose
    implementation(platform(libs.compose.bom))
    implementation(libs.wear.compose.material)
    implementation(libs.wear.compose.foundation)
    implementation(libs.compose.ui)
    implementation(libs.compose.activity)

    // AndroidX Core (needed for NotificationCompat)
    implementation(libs.core.ktx)

    // Wearable Data Layer
    implementation(libs.play.services.wearable)

    // Selector del sistema con voz, teclado, escritura a mano y frases guardadas
    implementation(libs.wear.input)

    // Tiles
    implementation(libs.tiles)
    implementation(libs.tiles.material)

    // Coroutines
    implementation(libs.coroutines.android)
    implementation(libs.coroutines.play.services)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.10.1")

    // Red y almacenamiento para preguntar a Claude
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.datastore.preferences)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.lifecycle.runtime.compose)
}
