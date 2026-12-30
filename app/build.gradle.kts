
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.kotobabiyori.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kotobabiyori.app"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
