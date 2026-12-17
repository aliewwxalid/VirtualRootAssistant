plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "dev.virtualrootassistant"
    compileSdk = 35
    defaultConfig {
        applicationId = "dev.virtualrootassistant"
        minSdk = 28
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}
