plugins {
    id("com.android.library")
    id("maven-publish")
}

android {
    namespace = "com.infiniteturtles.trident" // Keep whatever Android Studio generated here
    compileSdk = 34

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    publishing{
        singleVariant("release"){
            withSourcesJar()
        }
    }
}

dependencies {
    compileOnly("org.firstinspires.ftc:RobotCore:10.1.1")
    compileOnly("org.firstinspires.ftc:Hardware:10.1.1")
    compileOnly("org.firstinspires.ftc:FtcCommon:10.1.1")

    api("org.ftclib.ftclib:core:2.1.1")
}
afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.SP8260"
                artifactId = "trident"
                version = "1.0.0"
            }
        }
    }
}