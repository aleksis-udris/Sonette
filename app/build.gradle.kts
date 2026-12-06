plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.arcrevisor.sonette"

    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            all {
                it.jvmArgs("-XX:+EnableDynamicAgentLoading")
            }
        }
    }

    defaultConfig {
        applicationId = "com.arcrevisor.sonette"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "0.0.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
            buildConfigField("String", "BASE_URL", "\"https://wetunemusic.dpdns.org\"")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

androidComponents {
    onVariants { variant ->
        variant.outputs.forEach { output ->
            val appName = "Sonette"
            // Grabs the custom variant name (e.g., debug, release)
            val variantName = variant.name
            // Safely fetches the versionName fallback to "1.0" if unassigned
            val version = output.versionName.getOrElse("1.0")

            @Suppress("UnstableApiUsage")
            output.outputFileName.set("${appName}_v${version}_${variantName}.apk")
        }
    }
}


dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material.core)
    implementation(libs.androidx.compose.ui.text)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.media3.datasource.okhttp)
    implementation(libs.androidx.media3.inspector)
    implementation(libs.androidx.media3.session)
    implementation(libs.androidx.navigation.compose)
    //noinspection UseTomlInstead
    implementation("androidx.compose.material3:material3:1.5.0")
    implementation(libs.androidx.palette.ktx)

    implementation(libs.hilt.android)
    implementation(libs.ui.graphics)
    ksp(libs.hilt.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // Exoplayer dependencies
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.exoplayer.dash)
    implementation(libs.androidx.media3.ui)
    implementation(libs.androidx.media3.common)

    //Retrofit dependencies
    implementation(libs.retrofit)

    //Json dependencies
    implementation(libs.kotlinx.serialization.json)   // provides Json
    implementation(libs.converter.kotlinx.serialization)

    //noinspection UseTomlInstead
    implementation("androidx.graphics:graphics-shapes:1.1.0")
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.compose.material.icons.extended)
    //noinspection NewerVersionAvailable,UseTomlInstead
    implementation("com.materialkolor:material-kolor:2.0.2")
    //noinspection UseTomlInstead
    implementation("androidx.compose.ui:ui-text-google-fonts:1.12.1")
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    implementation(libs.androidx.ui.graphics)
    testImplementation(libs.junit)

    testImplementation("io.mockk:mockk:1.14.13")
    testImplementation("org.robolectric:robolectric:4.18.1")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.11.0")

    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}