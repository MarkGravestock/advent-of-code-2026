plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.spotless)
    alias(libs.plugins.detekt)
    alias(libs.plugins.kover)
    alias(libs.plugins.pitest)
}

sourceSets {
    main {
        kotlin.srcDir("src/main/kotlin")
    }
    test {
        kotlin.srcDir("src/test/kotlin")
    }
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        allWarningsAsErrors = true
        extraWarnings = true
    }
}

dependencies {
    testImplementation(libs.kotest.assertions.core)
    testImplementation(libs.kotest.runner.junit6)
    testImplementation(libs.kotest.property)
    testImplementation(libs.kotest.assertions.table)
}

tasks.test {
    useJUnitPlatform()
}

// Formatting (feedforward): ktlint via Spotless, rules configured in .editorconfig so IntelliJ agrees.
spotless {
    kotlin {
        ktlint(libs.versions.ktlint.get())
    }
    kotlinGradle {
        ktlint(libs.versions.ktlint.get())
    }
}

// Linting, complexity and code health (feedback): detekt defaults plus config/detekt/detekt.yml.
detekt {
    buildUponDefaultConfig = true
    config.setFrom(files("config/detekt/detekt.yml"))
}

// Mutation testing (feedback): run on demand with `./gradlew pitest`; not part of `check`.
pitest {
    pitestVersion = libs.versions.pit.get()
    junit5PluginVersion = null
    // Sources live in the default package (AoC template layout), so target them by name.
    targetClasses = listOf("Day*", "UtilsKt")
    excludedClasses = listOf("*Test")
    targetTests = listOf("*Test")
    outputFormats = listOf("HTML", "XML")
    timestampedReports = false
}

dependencies {
    pitest(libs.kotest.extensions.pitest)
}

// Commit gate: point git at the versioned hooks in .githooks so `check` runs before every commit.
val installGitHooks =
    tasks.register<Exec>("installGitHooks") {
        description = "Configures git to use the hooks in .githooks."
        commandLine("git", "config", "core.hooksPath", ".githooks")
        isIgnoreExitValue = true // not a git checkout (e.g. source archive): nothing to install
    }

tasks {
    // Installs on any build and on IntelliJ Gradle sync, so a fresh clone is covered.
    compileKotlin { dependsOn(installGitHooks) }
    matching { it.name == "prepareKotlinBuildScriptModel" }.configureEach { dependsOn(installGitHooks) }

    wrapper {
        gradleVersion = "9.9.3"
    }
}
