import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

// Release signing comes from ~/.gradle/gradle.properties or env (never committed).
val signing = Properties().apply {
    listOf("LUMEN_STORE_FILE", "LUMEN_STORE_PASSWORD", "LUMEN_KEY_ALIAS", "LUMEN_KEY_PASSWORD").forEach { k ->
        (project.findProperty(k) as String? ?: System.getenv(k))?.let { setProperty(k, it) }
    }
}

android {
    namespace = "app.lumen"
    compileSdk = 36

    defaultConfig {
        applicationId = "app.lumen.player"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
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
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = if (signing.getProperty("LUMEN_STORE_FILE") != null) signingConfigs.getByName("release")
                            else signingConfigs.getByName("debug")
        }
    }

    // one lean APK per CPU family + a universal one
    splits {
        abi {
            isEnable = true
            reset()
            include("arm64-v8a", "armeabi-v7a", "x86_64", "x86")
            isUniversalApk = true
        }
    }

    packaging { jniLibs { useLegacyPackaging = false } }   // libs stay page-aligned & uncompressed: mmap'd, no extraction

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
    buildFeatures { buildConfig = true }
    testOptions {
        unitTests.isIncludeAndroidResources = true
        unitTests.all {
            it.systemProperty("robolectric.dependency.repo.url", "https://maven-central.storage-download.googleapis.com/maven2/")
            it.systemProperty("lumen.samples", rootProject.projectDir.resolve("../tests/samples").absolutePath)
            it.maxHeapSize = "2g"
            it.systemProperty("lumen.shots", layout.buildDirectory.dir("shots").get().asFile.absolutePath)
            it.systemProperty("java.library.path", rootProject.projectDir.resolve("core/native/linux-x86_64").absolutePath)
        }
    }
    lint { abortOnError = true; checkReleaseBuilds = true; disable += setOf("GradleDependency", "AndroidGradlePluginVersion", "OldTargetApi") }
}

dependencies {
    implementation(project(":core"))
    implementation("dev.jdtech.mpv:libmpv:1.0.0")          // mpv 0.41 + FFmpeg 8.1 (all decoders), MediaCodec, dav1d, libplacebo
    implementation("androidx.core:core-ktx:1.16.0")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.14.1")
    testImplementation("androidx.test:core:1.6.1")
}
