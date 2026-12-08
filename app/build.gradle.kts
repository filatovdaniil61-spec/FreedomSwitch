
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "ru.freedomswitch.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.freedomswitch.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-alpha01"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
