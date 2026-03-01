import com.lincollincol.convention.plugins
import com.lincollincol.convention.alias
import com.lincollincol.convention.configureLibrary
import com.lincollincol.convention.configureKotlinOptions
import com.lincollincol.convention.implementation
import com.lincollincol.convention.libs
import com.lincollincol.convention.namespaceSuffix
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import kotlin.jvm.kotlin

class LibraryPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        plugins {
            alias(libs.plugins.android.library)
            alias(libs.plugins.ksp)
            alias(libs.plugins.kotlin.serialization)
            alias(libs.plugins.hmassignment.hilt)
        }
        configureLibrary {
            compileSdk = Application.compileSdk
            defaultConfig {
                minSdk = Application.minSdk
            }
            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            namespace = "${Application.id}${target.namespaceSuffix}"
            defaultConfig {
                consumerProguardFiles("consumer-rules.pro")
            }
        }
        configureKotlinOptions()
        dependencies {
            implementation(libs.androidx.core.ktx)
            implementation(libs.kotlinx.collections.immutable)
        }
    }
}

