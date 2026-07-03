plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.bleskozvod.ar"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.bleskozvod.ar"
        minSdk = 26   // ARCore + SceneView Compose odporúčajú 26+
        targetSdk = 34
        versionCode = 1
        versionName = "0.1-MVP"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // SceneView – Compose-natívne ARCore + Filament
    // POZOR: API sa vyvíja rýchlo, over si presné verzie/mená na https://sceneview.github.io/
    implementation("io.github.sceneview:arsceneview:2.3.0")
}
