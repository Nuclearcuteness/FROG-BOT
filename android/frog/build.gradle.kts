import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Same release key as Lumen (from ~/.gradle/gradle.properties or env; never committed).
val signing = Properties().apply {
    listOf("LUMEN_STORE_FILE", "LUMEN_STORE_PASSWORD", "LUMEN_KEY_ALIAS", "LUMEN_KEY_PASSWORD").forEach { k ->
        (project.findProperty(k) as String? ?: System.getenv(k))?.let { setProperty(k, it) }
    }
}

android {
    namespace = "com.frogmode.goo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.frogmode.goo"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "2.0.0-goo"
    }

    // FrogMode plays everything through the Lumen player: share its sources, native libs and assets.
    sourceSets["main"].apply {
        java.srcDir("../app/src/main/kotlin")
        jniLibs.srcDir("../app/src/main/jniLibs")
        assets.srcDir("../app/src/main/assets")
    }

    signingConfigs {
        create("release") {
            if (signing.getProperty("LUMEN_STORE_FILE") != null) {
                storeFile = file(signing.getProperty("LUMEN_STORE_FILE"))
                storePassword = signing.getProperty("LUMEN_STORE_PASSWORD")
                keyAlias = signing.getProperty("LUMEN_KEY_ALIAS")
                keyPassword = signing.getProperty("LUMEN_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "../app/proguard-rules.pro", "proguard-rules.pro")
            signingConfig = if (signing.getProperty("LUMEN_STORE_FILE") != null) signingConfigs.getByName("release")
                            else signingConfigs.getByName("debug")
        }
    }

    splits {
        abi {
            isEnable = true
            reset()
            include("arm64-v8a", "armeabi-v7a", "x86_64", "x86")
            isUniversalApk = true
        }
    }

    packaging { jniLibs { useLegacyPackaging = false } }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
    testOptions {
        unitTests.isIncludeAndroidResources = true
        unitTests.all {
            it.systemProperty("robolectric.dependency.repo.url", "https://maven-central.storage-download.googleapis.com/maven2/")
            it.maxHeapSize = "2g"
            it.systemProperty("frog.net", (project.findProperty("frog.net") as String?) ?: "0")
            it.systemProperty("frog.shots", layout.buildDirectory.dir("shots").get().asFile.absolutePath)
            it.systemProperty("frog.fixtures", projectDir.resolve("src/test/fixtures").absolutePath)
            it.systemProperty("java.library.path", rootProject.projectDir.resolve("core/native/linux-x86_64").absolutePath)
        }
    }
    lint { abortOnError = true; checkReleaseBuilds = true; disable += setOf("GradleDependency", "AndroidGradlePluginVersion", "OldTargetApi", "MissingTranslation") }
}

dependencies {
    implementation(project(":core"))
    implementation("dev.jdtech.mpv:libmpv:1.0.0")
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    implementation("io.coil-kt:coil:2.7.0")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.14.1")
    testImplementation("androidx.test:core:1.6.1")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
}
