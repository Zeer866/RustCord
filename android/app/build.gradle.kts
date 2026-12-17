plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.rustcord.mobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rustcord.mobile"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    // The first mobile release intentionally targets ARM64 only.
    defaultConfig {
        ndk {
            abiFilters += "arm64-v8a"
        }
    }
}
