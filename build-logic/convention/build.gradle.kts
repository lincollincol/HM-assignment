import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `base`
    `kotlin-dsl`
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    // Plugin libs is required for *Extension configuration classes
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
    // Workaround for access to version catalog libs in the convention plugins
    compileOnly(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "hmassignment.application"
            implementationClass = "ApplicationPlugin"
        }
        register("androidLibrary") {
            id = "hmassignment.library"
            implementationClass = "LibraryPlugin"
        }
        register("androidHilt") {
            id = "hmassignment.hilt"
            implementationClass = "HiltPlugin"
        }
        register("androidCompose") {
            id = "hmassignment.compose"
            implementationClass = "ComposePlugin"
        }
        register("androidFeature") {
            id = "hmassignment.feature"
            implementationClass = "FeaturePlugin"
        }
    }
}
