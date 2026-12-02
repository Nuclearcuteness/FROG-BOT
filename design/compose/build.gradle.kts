plugins {
    id("com.android.library") version "8.13.2"
    id("org.jetbrains.kotlin.android") version "2.2.10"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.10"
}
android { namespace = "gel"; compileSdk = 36; defaultConfig { minSdk = 26 }; buildFeatures { compose = true }; testOptions { unitTests.isIncludeAndroidResources = true; unitTests.all { it.systemProperty("robolectric.graphicsMode","NATIVE"); it.systemProperty("robolectric.pixelCopyRenderMode","hardware"); it.systemProperty("out", file("shots").absolutePath); it.maxHeapSize="2g" } }
  compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 } }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.08.00"))
    implementation("androidx.compose.material3:material3"); testImplementation("androidx.compose.ui:ui-test-junit4"); debugImplementation("androidx.compose.ui:ui-test-manifest"); testImplementation("org.robolectric:robolectric:4.14.1"); testImplementation("junit:junit:4.13.2"); implementation("androidx.activity:activity-compose"); implementation("androidx.compose.material:material-icons-extended")
}
