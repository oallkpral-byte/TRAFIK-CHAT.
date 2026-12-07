plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.trafikchat.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.trafikchat.app"
        minSdk = 23
        targetSdk = 34
        versionCode = 3
        versionName = "0.3"
    }

    // В репозитории исходники и манифест пока лежат в корне, а модуль сборки — в app/.
    sourceSets {
        getByName("main") {
            manifest.srcFile("../AndroidManifest.xml")
            java.setSrcDirs(listOf(".."))
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
