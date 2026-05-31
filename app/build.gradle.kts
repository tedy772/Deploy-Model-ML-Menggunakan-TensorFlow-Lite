plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.dicoding.imageclassification"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.dicoding.imageclassification"
        minSdk = 25
        targetSdk = 34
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
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    androidResources {
        noCompress.add("tflite")
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Tambahkan Library TensorFlow Lite
    implementation("org.tensorflow:tensorflow-lite:2.14.0")
    // Tambahkan Library TensorFlow Lite Support (untuk TensorImage)
    implementation("org.tensorflow:tensorflow-lite-support:0.4.4")
}