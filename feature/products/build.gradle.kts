plugins {
    alias(libs.plugins.hmassignment.feature)
}

dependencies {
    implementation(projects.core.common)
    implementation(projects.domain.products)
    implementation("io.coil-kt.coil3:coil-compose:3.0.4")
    implementation("io.coil-kt.coil3:coil-network-okhttp:3.0.4")
}