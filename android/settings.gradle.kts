pluginManagement {
    repositories { google(); maven("https://maven-central.storage-download.googleapis.com/maven2/")   // Google-hosted Maven Central mirror (no rate limits)
        mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); maven("https://maven-central.storage-download.googleapis.com/maven2/")   // Google-hosted Maven Central mirror (no rate limits)
        mavenCentral() }
}
rootProject.name = "Lumen"
include(":core", ":app", ":frog")
