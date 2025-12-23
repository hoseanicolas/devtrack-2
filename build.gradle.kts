// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.dynamic.feature) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.parcelize) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.navigation.safeargs) apply false
    alias(libs.plugins.detekt)
    jacoco
}

// Detekt configuration for the entire project
detekt {
    buildUponDefaultConfig = true
    allRules = false
    config.setFrom("$projectDir/config/detekt/detekt.yml")
    baseline = file("$projectDir/config/detekt/baseline.xml")
    parallel = true
}

tasks.withType<io.gitlab.arturbosch.detekt.Detekt>().configureEach {
    reports {
        html.required.set(true)
        xml.required.set(true)
        sarif.required.set(false)
    }
}

// Jacoco configuration
jacoco {
    toolVersion = "0.8.12"
}

// Task to generate combined coverage report
tasks.register<JacocoReport>("jacocoFullReport") {
    group = "verification"
    description = "Generates combined code coverage report for all modules"

    dependsOn(
        ":app:testDebugUnitTest",
        ":core:testDebugUnitTest"
    )

    val fileFilter = listOf(
        "**/R.class",
        "**/R$*.class",
        "**/BuildConfig.*",
        "**/Manifest*.*",
        "**/*Test*.*",
        "**/Hilt_*.*",
        "**/*_HiltModules*.*",
        "**/*_Factory.*",
        "**/*_MembersInjector.*",
        "**/dagger/**",
        "**/hilt/**",
        "**/*Module_*.*",
        "**/*Directions*.*",
        "**/*Args*.*"
    )

    val debugTree = fileTree("${project(":app").layout.buildDirectory.get()}/tmp/kotlin-classes/debug") {
        exclude(fileFilter)
    }
    val coreDebugTree = fileTree("${project(":core").layout.buildDirectory.get()}/tmp/kotlin-classes/debug") {
        exclude(fileFilter)
    }

    classDirectories.setFrom(files(debugTree, coreDebugTree))

    sourceDirectories.setFrom(files(
        "${project(":app").projectDir}/src/main/java",
        "${project(":core").projectDir}/src/main/java"
    ))

    executionData.setFrom(fileTree(project.rootDir) {
        include(
            "**/build/jacoco/testDebugUnitTest.exec",
            "**/build/outputs/unit_test_code_coverage/debugUnitTest/testDebugUnitTest.exec"
        )
    })

    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
        xml.outputLocation.set(file("${layout.buildDirectory.get()}/reports/jacoco/jacocoFullReport/jacocoFullReport.xml"))
        html.outputLocation.set(file("${layout.buildDirectory.get()}/reports/jacoco/jacocoFullReport/html"))
    }
}
