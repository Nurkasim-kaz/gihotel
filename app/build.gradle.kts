buildscript {
    if (file("google-services.json").isFile) {
        repositories {
            google()
            mavenCentral()
        }
        dependencies {
            classpath("com.google.gms:google-services:4.6.0")
            classpath("com.google.firebase:firebase-crashlytics-gradle:3.0.8")
        }
    }
}

plugins {
    alias(libs.plugins.android.application)
}

val firebase = file("google-services.json").isFile
if (firebase) {
    apply(plugin = "com.google.gms.google-services")
    apply(plugin = "com.google.firebase.crashlytics")
}

val keys = file(System.getProperty("user.home") + "/.android/hotel-lab8")
val password = System.getenv("STORE_PASSWORD")
    ?: keys.resolve("password.txt").takeIf { it.isFile }?.readText()?.trim()
val optimize = !providers.gradleProperty("noR8").isPresent

android {
    namespace = "com.example.hotel"
    compileSdk = 37
    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        applicationId = "kz.citrus.hotel.lab8"
        minSdk = 32
        targetSdk = 37
        versionCode = 10201
        versionName = "1.2.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (password != null && keys.resolve("upload.jks").isFile) {
            create("upload") {
                storeFile = keys.resolve("upload.jks")
                storePassword = password
                keyAlias = "upload"
                keyPassword = password
            }
        }
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            buildConfigField("String", "ENV_NAME", "\"DEBUG\"")
            buildConfigField("String", "DB_NAME", "\"citrus_hotel_debug.db\"")
        }
        create("staging") {
            initWith(getByName("debug"))
            applicationIdSuffix = ".staging"
            matchingFallbacks += "debug"
            buildConfigField("String", "ENV_NAME", "\"STAGING\"")
            buildConfigField("String", "DB_NAME", "\"citrus_hotel_staging.db\"")
        }
        release {
            signingConfig = signingConfigs.findByName("upload")
            isMinifyEnabled = optimize
            isShrinkResources = optimize
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            buildConfigField("String", "ENV_NAME", "\"RELEASE\"")
            buildConfigField("String", "DB_NAME", "\"citrus_hotel.db\"")
        }
    }

    sourceSets["main"].java.srcDir(if (firebase) "src/online/java" else "src/offline/java")

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
    if (firebase) {
        implementation(platform("com.google.firebase:firebase-bom:35.3.0"))
        implementation("com.google.firebase:firebase-analytics")
        implementation("com.google.firebase:firebase-crashlytics")
    }
}
