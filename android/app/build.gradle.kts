plugins {
    id("com.android.application")
}

val appVersionCode = providers.gradleProperty("versionCode").orElse("1").get().toInt()

android {
    namespace = "com.boltgaming.gridloom"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.boltgaming.gridloom"
        minSdk = 23
        targetSdk = 34
        versionCode = appVersionCode
        versionName = "1.0.$appVersionCode"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

// Always package the root HTML file so the Android app runs the same game
// that is served by the browser version. No second, manually maintained copy.
val copyGameHtml by tasks.registering(Copy::class) {
    from(rootProject.layout.projectDirectory.file("../index.html"))
    into(layout.projectDirectory.dir("src/main/assets"))
    rename { "index.html" }
}

tasks.named("preBuild").configure {
    dependsOn(copyGameHtml)
}
