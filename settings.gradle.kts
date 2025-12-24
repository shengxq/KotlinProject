rootProject.name = "KotlinProject"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()

        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") } // Compose Multiplatform 专属仓库
        // 国内镜像（加速下载）
        maven { url= uri("https://maven.aliyun.com/repository/public") }
        maven { url= uri( "https://maven.aliyun.com/repository/jetbrains") }
        maven { url= uri( "https://maven.aliyun.com/repository/google") } // 补充 Google 镜像

        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {

        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") } // Compose Multiplatform 专属仓库
        // 国内镜像（加速下载）
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://maven.aliyun.com/repository/jetbrains") }
        maven { url = uri("https://maven.aliyun.com/repository/google") } // 补充 Google 镜像

        maven { url = uri("https://jitpack.io") } // 备用仓库，防止个别依赖缺失
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":composeApp")