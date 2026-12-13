plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.appnutbam"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.appnutbam"
        minSdk = 24
        // Giữ 35: nếu nâng lên 36, thanh trạng thái sẽ không còn màu tím (xem res/values/themes.xml)
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
}
