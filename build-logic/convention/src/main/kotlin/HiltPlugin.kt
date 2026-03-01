import com.lincollincol.convention.plugins
import com.lincollincol.convention.alias
import com.lincollincol.convention.implementation
import com.lincollincol.convention.ksp
import com.lincollincol.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class HiltPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        plugins {
            alias(libs.plugins.hilt)
        }
        dependencies {
            implementation(libs.hilt.android)
            ksp(libs.hilt.compiler)
        }
    }
}

