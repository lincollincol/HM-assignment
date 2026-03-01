import com.lincollincol.convention.alias
import com.lincollincol.convention.configureApplication
import com.lincollincol.convention.configureKotlinOptions
import com.lincollincol.convention.libs
import com.lincollincol.convention.plugins
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import kotlin.jvm.kotlin

class ApplicationPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        plugins {
            alias(libs.plugins.android.application)
            alias(libs.plugins.ksp)
            alias(libs.plugins.kotlin.serialization)
            alias(libs.plugins.hmassignment.compose)
            alias(libs.plugins.hmassignment.hilt)
        }
        configureApplication {
            compileSdk = Application.compileSdk
            defaultConfig {
                minSdk = Application.minSdk
            }
            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            namespace = Application.id
            defaultConfig {
                applicationId = Application.id
                targetSdk = Application.targetSdk
                versionCode = Application.versionCode
                versionName = Application.versionName
            }
            buildTypes {
                named("debug") {
                    isMinifyEnabled = false
                    proguardFiles(
                        getDefaultProguardFile("proguard-android-optimize.txt"),
                        "proguard-rules.pro"
                    )
                }
            }
            buildFeatures {
                compose = true
            }
        }
        configureKotlinOptions()
    }
}

