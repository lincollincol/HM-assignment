import com.lincollincol.convention.plugins
import com.lincollincol.convention.alias
import com.lincollincol.convention.debugImplementation
import com.lincollincol.convention.implementation
import com.lincollincol.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class ComposePlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        plugins {
            alias(libs.plugins.kotlin.compose)
        }
        dependencies {
            implementation(platform(libs.androidx.compose.bom))
            implementation(libs.androidx.compose.ui.asProvider())
            implementation(libs.androidx.compose.ui.graphics)
            implementation(libs.androidx.compose.ui.tooling.preview)
            implementation(libs.androidx.compose.material3)
            debugImplementation(libs.androidx.compose.ui.tooling.asProvider())
            debugImplementation(libs.androidx.compose.ui.test.manifest)
        }
    }
}

