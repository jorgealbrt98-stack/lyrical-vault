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

    sourceSets.getByName("main").assets.srcDir(
        layout.buildDirectory.dir("generated/webAssets")
    )
}

val copyWebAssets = tasks.register<Copy>("copyWebAssets") {
    from(rootProject.file("../")) {
        include("index.html", "manifest.json", "sw.js", "icon.png")
    }
    into(layout.buildDirectory.dir("generated/webAssets"))
}

tasks.named("preBuild").configure {
    dependsOn(copyWebAssets)
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
}
