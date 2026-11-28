plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "app.dubstudio"
    compileSdk = 35

    defaultConfig {
        applicationId = "app.dubstudio"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
    packaging {
        // sherpa-onnx ships its own .so files; keep them uncompressed-free and avoid duplicate notices
        resources.excludes += setOf("/META-INF/{AL2.0,LGPL2.1}", "/META-INF/DEPENDENCIES")
        jniLibs.pickFirsts += "**/libonnxruntime.so"
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.09.03"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.6")
    implementation("androidx.core:core-ktx:1.13.1")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    // .await() on Play-services Tasks, used by ML Kit translation
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.9.0")

    // On-device translation (models download once, then run offline on the phone)
    implementation("com.google.mlkit:translate:17.0.3")
    // Offline OPUS-MT fallback; sherpa-onnx AAR also packages ONNX Runtime's native library.
    implementation("com.microsoft.onnxruntime:onnxruntime-android:1.20.0")

    // .tar.bz2 model archives
    implementation("org.apache.commons:commons-compress:1.27.1")

    // Speech recognition + speech synthesis, fully on-device.
    // Run scripts/fetch_runtime.sh once to place the AAR in app/libs/.
    implementation(files("libs/sherpa-onnx.aar"))
}
