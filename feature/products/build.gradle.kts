plugins {
    alias(libs.plugins.hmassignment.feature)
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.domain.products)
    implementation(libs.coil.compose)
    implementation(libs.coil.network)
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
}