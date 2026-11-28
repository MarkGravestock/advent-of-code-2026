rootProject.name = "advent-of-code-2026"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

val kotestVersion = "6.2.7"

dependencyResolutionManagement {
    versionCatalogs {
        create("libs") {
            library("kotest-runner-junit6", "io.kotest:kotest-runner-junit6-jvm:$kotestVersion")
            library("kotest-assertions-core", "io.kotest:kotest-assertions-core-jvm:$kotestVersion")
        }
    }
}