plugins {
    alias(libs.plugins.hmassignment.library)
}

dependencies {
    implementation(projects.domain.entity)
    implementation(projects.domain.products)
}