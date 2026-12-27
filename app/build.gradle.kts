plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.sandbox3d.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.sandbox3d.android"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
