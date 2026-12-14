        plugins {
            id("com.android.application")
            id("org.jetbrains.kotlin.android")
        }

        android {
            namespace = "com.bufallobill.pikatburungributmerdu"
            compileSdk = 36

            defaultConfig {
                applicationId = "com.bufallobill.pikatburungributmerdu"
                minSdk = 24
                targetSdk = 36
                versionCode = 1000451
                versionName = "1.4.5.1"
                multiDexEnabled = true
            }

            buildFeatures {
                viewBinding = true
                dataBinding = true
            }

            packaging {
                resources {
                    excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
                }
            }

            sourceSets {
                getByName("main") {
                    jniLibs.srcDirs("src/main/jniLibs")
                }
            }

            compileOptions {
                sourceCompatibility = JavaVersion.VERSION_17
                targetCompatibility = JavaVersion.VERSION_17
            }
            kotlinOptions {
                jvmTarget = "17"
            }
        }

        dependencies {
            implementation("androidx.core:core-ktx:1.9.0")
implementation("androidx.appcompat:appcompat:1.3.1")
implementation("com.google.android.material:material:1.5.0")
implementation("androidx.constraintlayout:constraintlayout:2.2.1")
implementation("androidx.recyclerview:recyclerview:1.2.1")
implementation("androidx.viewpager2:viewpager2:1.0.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
implementation("androidx.room:room-runtime:2.5.1")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
implementation("com.squareup.okhttp3:okhttp:4.12.0")
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.google.code.gson:gson:2.11.0")
implementation("com.airbnb.android:lottie:6.6.0")
implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
implementation("com.google.firebase:firebase-analytics")
implementation("androidx.multidex:multidex:2.0.1")
        }

        tasks.register("unpackFullResourcesIfPresent") {
            val archive = file("src/main/full-resources-archive.zip")
            if (archive.exists()) {
                doLast {
                    copy {
                        from(zipTree(archive))
                        into(file("src/main"))
                    }
                }
            }
        }
        tasks.named("preBuild") { dependsOn("unpackFullResourcesIfPresent") }
