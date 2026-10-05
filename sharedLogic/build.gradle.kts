import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedLogic"
            isStatic = true
            export(project(":kmpLocalization"))
        }
    }

    jvm()

    js {
        outputModuleName = "sharedLogic"
        browser()
        binaries.library()
        generateTypeScriptDefinitions()
        compilerOptions {
            target = "es2015"
            optIn.add("kotlin.js.ExperimentalJsExport")
        }
    }

    android {
        namespace = "com.tbib.kmp_localization.sharedLogic"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            // put your Multiplatform dependencies here
            api(project(":kmpLocalization"))
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        jsMain.dependencies {
            implementation(libs.wrappers.browser)
        }
    }
}

// Automatically enforce localization key validation during every app build/run (Android Studio, Xcode, Desktop, Web)
val jvmTestTask = tasks.named("jvmTest")

tasks.matching { task ->
    (task.name == "preBuild" ||
            task.name.startsWith("embedAndSign") ||
            task.name.startsWith("assemble") ||
            task.name.startsWith("bundle") ||
            task.name.contains("Framework")) &&
            !task.name.contains("Test") &&
            !task.name.contains("test")
}.configureEach {
    dependsOn(jvmTestTask)
}
