// build.gradle.kts (del proyecto)
plugins {
    // Declaramos que estos plugins existen para que los módulos los puedan aplicar
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.hilt.android) apply false
    alias(libs.plugins.ksp) apply false
    // ... otros plugins
}