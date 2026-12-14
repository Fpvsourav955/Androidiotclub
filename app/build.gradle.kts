plugins {
    alias(libs.plugins.android.application)
    id("com.google.gms.google-services")
}

android {
    namespace = "com.sourav.aiotclub1"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.sourav.aiotclub1"
        minSdk = 24
        targetSdk = 36
        versionCode = 20
        versionName = "1.1.17"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            ndk {
                debugSymbolLevel = "FULL"
            }
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        debug {
            isMinifyEnabled = false
            isShrinkResources = false

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        viewBinding = true
        dataBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    ndkVersion = "29.0.13599879 rc2"
}

dependencies {

    // AndroidX
    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.fragment:fragment-ktx:1.8.9")
    implementation("androidx.core:core:1.19.0")
    implementation(libs.androidx.drawerlayout)
    implementation(libs.androidx.preference)

    // Firebase
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.firebase.database)
    implementation(libs.firebase.firestore)
    implementation(libs.firebase.storage)
    implementation(libs.firebase.messaging)
    implementation(libs.firebase.inappmessaging.display)
    implementation(libs.firebase.appcheck.debug)

    // Google Sign In
    implementation(libs.play.services.auth)

    // ExoPlayer
    implementation("com.google.android.exoplayer:exoplayer:2.19.1")
    implementation("com.google.android.exoplayer:exoplayer-core:2.19.1")
    implementation("com.google.android.exoplayer:exoplayer-ui:2.19.1")
    implementation("com.google.android.exoplayer:exoplayer-hls:2.19.1")


    implementation("com.github.bumptech.glide:glide:5.0.9")
    annotationProcessor("com.github.bumptech.glide:compiler:5.0.9")


    implementation(libs.picasso)
    implementation(libs.circleimageview)
    implementation(libs.roundedimageview)
    implementation(libs.ucrop)

    implementation(libs.lottie)
    implementation("com.facebook.shimmer:shimmer:0.5.0")

    implementation(libs.android.spinkit)
    implementation(libs.impress)
    implementation("com.github.Foysalofficial:NafisBottomNav:5.0")

    implementation("com.google.code.gson:gson:2.14.0")

    implementation(libs.app.update)

    implementation(libs.kotlin.stdlib.jdk7)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}