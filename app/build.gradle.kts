// build.gradle.kts (del módulo :app)

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

    alias(libs.plugins.hilt.android)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.android_class_4"

    // ERROR CORREGIDO: Sintaxis de compileSdk
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.android_class_4"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        // CORREGIDO: Uso de JavaVersion para consistencia
        jvmTarget = JavaVersion.VERSION_11.toString()
    }
    buildFeatures {
        compose = true
    }
}

// build.gradle.kts (del módulo :app)

dependencies {
    // --- Núcleo y Lifecycle ---
    // [Error Corregido: 'core' -> 'androidx.core.ktx']
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.navigation.compose)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.viewmodel.compose)

    // --- Compose ---
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview) // Si está en tu catálogo

    // --- Networking y Serialization ---
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.moshi)
    implementation(libs.http.okhttp)
    implementation(libs.http.logging)
    implementation(libs.moshi.core)
    implementation(libs.moshi.kotlin)

    // --- Coroutines ---
    implementation(libs.coroutines.android)
    implementation(libs.coroutines.core)

    // --- Hilt ---
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)

    // --- Procesadores de Anotaciones (KSP) ---
    // [Error Corregido: 'compiler' -> 'hilt.compiler']
    ksp(libs.hilt.compiler)
    // [Error Corregido: 'codegen' -> 'moshi.codegen']
    ksp(libs.moshi.codegen)

    // --- Testing y Debug ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}