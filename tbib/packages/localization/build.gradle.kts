plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    jvm()
    jvmToolchain(21)
    sourceSets.commonTest.dependencies { implementation(kotlin("test")) }
}
