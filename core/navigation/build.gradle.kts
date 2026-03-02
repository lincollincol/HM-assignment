plugins {
    alias(libs.plugins.hmassignment.library)
    alias(libs.plugins.kotlin.serialization)
}

dependencies {
    api(libs.androidx.navigation3.ui)
    api(libs.androidx.navigation3.runtime)
}