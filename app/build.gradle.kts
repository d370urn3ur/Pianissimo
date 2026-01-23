import org.jetbrains.kotlin.konan.properties.hasProperty
import java.io.FileInputStream
import java.util.Properties
import kotlin.apply

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

//val keystoreProperties = try {
//    val keystorePropertiesFile = rootProject.file("keystore.properties")
//    Properties().apply {
//        load(FileInputStream(keystorePropertiesFile))
//    }
//} catch (t: Throwable) {
//    Properties()
//}

android {

    namespace = "the.autarch.pianissimo"

    compileSdk {
        version = release(36)
    }
    defaultConfig {
        applicationId = "the.autarch.pianissimo"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "0.0.7"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
//    signingConfigs {
//
//        val keystorePath = if (keystoreProperties.hasProperty("storeFile")) {
//            keystoreProperties["storeFile"] as String
//        } else {
//            ""
//        }
//
//        create("release") {
//            storeFile = file(System.getProperty("user.home") + File.separator + keystorePath)
//            storePassword = keystoreProperties["storePassword"] as? String ?: System.getenv("SIGNING_STORE_PASSWORD")
//            keyAlias = keystoreProperties["keyAlias"]  as? String ?: System.getenv("SIGNING_KEY_ALIAS")
//            keyPassword = keystoreProperties["keyPassword"] as? String ?: System.getenv("SIGNING_KEY_PASSWORD")
//        }
//    }
    buildTypes {
        release {
            isShrinkResources = true
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
//            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.material3)

    implementation(libs.material.kolor)

    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)

    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}