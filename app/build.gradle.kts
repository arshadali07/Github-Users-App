plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.devtools.ksp)
    alias(libs.plugins.hilt.android.plugin)
    alias(libs.plugins.jetbrains.kotlin.serialization)
}

android {
    namespace = "com.githubusers"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.githubusers"
        minSdk = 23
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            buildConfigField(type = "String", name = "API_BASE_URL", value = "\"https://api.github.com\"")
        }
        debug {
            buildConfigField(type = "String", name = "API_BASE_URL", value = "\"https://api.github.com\"")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // -- Google Gson
    implementation(libs.google.gson)
    // -- Google Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    // -- Retrofit
    implementation(libs.bundles.retrofit)

    // -- OkHttp
    implementation(platform(libs.okhttp.bom))
    implementation(libs.bundles.okhttp)

    // -- Navigation3 Compose
    implementation(libs.bundles.navigation3.compose)

    // -- Kotlinx Serialization
    implementation(libs.bundles.kotlinx.serialization)

    // -- Navigation ViewModel
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)

    // -- Coil Compose
    implementation(libs.bundles.coil.compose)

    // -- Paging
    implementation(libs.bundles.paging)
}