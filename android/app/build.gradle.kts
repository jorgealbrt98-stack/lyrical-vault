plugins {
    id("com.android.application")
}

android {
    namespace = "com.jorgealbrt98.lyricalvault"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.jorgealbrt98.lyricalvault"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    sourceSets {
        getByName("main") {
            assets.srcDir(rootProject.file("../"))
            assets.include("index.html", "manifest.json", "sw.js", "icon.png")
        }
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
