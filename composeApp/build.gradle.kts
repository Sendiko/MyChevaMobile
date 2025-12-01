import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.*

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.gmsGoogleServices)
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
    alias(libs.plugins.buildConfig)
}

version = "1.0.0-rc02"
val versionCode = "10"

val localProps = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) load(file.inputStream())
}
val env = project.findProperty("env") as? String ?: "dev"
val baseUrl = localProps.getProperty("$env.baseUrl") ?: ""

buildConfig {
    // 1. Set the package name where the BuildConfig class will be generated
    packageName("org.chevalierlab.my")

    // 2. Define the source set (usually commonMain so all platforms can see it)
    useKotlinOutput { topLevelConstants = true } // Optional: makes fields top-level consts

    // 3. Create the field
    buildConfigField("String", "APP_VERSION", "\"${project.version}\"")

    // You can also add integer version codes
    buildConfigField("int", "APP_VERSION_CODE", versionCode)

    buildConfigField("BASE_URL", baseUrl)
    buildConfigField("IS_PROD", env == "prod")
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)

            /* Koin Android */
            implementation(libs.koin.android)
            implementation(libs.koin.androidx.compose)

            /* Ktor OkHttp */
            implementation(libs.ktor.client.okhttp)

            /* Camera2 + MLkit (for Android) */
            implementation(libs.camera.camera2)
            implementation(libs.camera.lifecycle)
            implementation(libs.camera.view)
            implementation(libs.accompanist.permission)
            implementation(libs.mlkit.barcode.scanning)

            /* Firebase Messaging */
            implementation(libs.firebase.messaging)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.animation)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.navigation.compose)
            implementation(libs.kotlinx.datetime)

            /* DataStore */
            api(libs.datastore)
            api(libs.datastore.preferences)

            /* Serialization Json */
            implementation(libs.kotlinx.serialization.json)

            /* Koin */
            implementation(libs.koin.compose.viewmodel)
            api(libs.koin.core)

            /* Ktor */
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.client.auth)

            /* Coil */
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)

            /* CameraK + QR Scanning (for iOS) */
            implementation(libs.camerak)
            implementation(libs.ocr.plugin)

            /* Firebase */
            implementation(project.dependencies.platform(libs.firebase.bom))

            /* Room */
            implementation(libs.room.runtime)
            implementation(libs.sqlite.bundled)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        iosMain.dependencies {
            /* CameraK + QR Scanning (for iOS) */
            implementation(libs.camerak)
            implementation(libs.ocr.plugin)

            /* Ktor Darwin */
            implementation(libs.ktor.client.darwin)
        }
    }
}

android {
    namespace = "org.chevalierlab.my"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.chevalierlab.my"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionName = "1.0.0-rc02"
        versionCode = 10
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    signingConfigs {
        register("release") {
            storeFile = file(localProps.getProperty("store.file"))
            storePassword = localProps.getProperty("store.password")
            keyAlias = localProps.getProperty("key.alias")
            keyPassword = localProps.getProperty("key.password")
        }
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    ksp(libs.room.compiler)
    debugImplementation(compose.uiTooling)
}

