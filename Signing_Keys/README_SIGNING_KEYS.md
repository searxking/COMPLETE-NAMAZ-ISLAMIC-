# Signing Keys — Wren Developer (Complete Namaz)

This folder stores the upload keystore and signing reference for **Complete Namaz – Islamic Guide** (`com.wrendeveloper.completenamaz`).

## Contents
- `wren-completenamaz-upload.jks` — Release upload keystore (alias: `upload`, RSA 2048-bit, valid ~27 years). **Ignored by Git via `.gitignore`.**
- `certificate_fingerprints.txt` — Public certificate metadata (DN, validity, SHA-1, SHA-256). Safe to view.
- `signing_config_reference.kts` — Gradle Kotlin DSL snippet showing how `app/build.gradle.kts` reads signing credentials from environment variables.

## Security Rules
- **NEVER** commit `.jks` or `.keystore` files to Git or share them publicly.
- **NEVER** hardcode your keystore password in `build.gradle.kts`, source code, or text files.
- Store the keystore password safely in a password manager. If you lose the upload key, you will need to request an upload key reset inside Google Play Console.
- Before your final public Play Store launch, you may optionally generate your own private upload keystore locally on your personal machine so only you ever possess the key.

## How to Sign Release Builds Locally
Set the environment variables in your shell and run Gradle:

```bash
KEYSTORE_PATH="$PWD/Signing_Keys/wren-completenamaz-upload.jks" \
STORE_PASSWORD="<your-store-password>" \
KEY_PASSWORD="<your-key-password>" \
./gradlew :app:bundleRelease :app:assembleRelease
```

### Key Details
- **Developer:** Wren Developer
- **Contact:** zakaking436@gmail.com
- **Package Name:** `com.wrendeveloper.completenamaz`
- **Key Alias:** `upload`
