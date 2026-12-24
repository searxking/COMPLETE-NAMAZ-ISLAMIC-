// Reference Gradle Kotlin DSL signing configuration for Complete Namaz (Wren Developer).
// Do NOT hardcode keystore passwords in build.gradle.kts or commit .jks files to Git.
// Supply KEYSTORE_PATH, STORE_PASSWORD, and KEY_PASSWORD via environment variables at build time.
//
// Example command:
//   KEYSTORE_PATH="$PWD/Signing_Keys/wren-completenamaz-upload.jks" \
//   STORE_PASSWORD="<your-store-password>" \
//   KEY_PASSWORD="<your-key-password>" \
//   ./gradlew :app:bundleRelease :app:assembleRelease
//
// Note: app/build.gradle.kts already defines this exact `release` signingConfig.

android {
    signingConfigs {
        create("release") {
            val keystorePath = System.getenv("KEYSTORE_PATH")
                ?: "${rootDir}/Signing_Keys/wren-completenamaz-upload.jks"
            storeFile = file(keystorePath)
            storePassword = System.getenv("STORE_PASSWORD")
            keyAlias = "upload"
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
        }
    }
}
