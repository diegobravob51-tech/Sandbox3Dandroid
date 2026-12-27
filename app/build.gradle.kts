plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.sandbox3d"

    compileSdk = 35

    defaultConfig {
        // Tu configuración actual
    }

    // PEGA ESTO DENTRO DE ANDROID
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
