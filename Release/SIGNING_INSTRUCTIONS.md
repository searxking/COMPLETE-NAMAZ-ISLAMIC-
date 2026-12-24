# Release Signing & Build Instructions

> **Security Notice:** No production upload keystore (`.jks`), private passwords, or signed release binaries (`.apk`/`.aab`) are fabricated or hardcoded in this repository. Generate your production keystore exclusively on your own secure local workstation and back it up safely.

## 1. Generate a Real Upload Keystore (.jks)
Run on your secure local machine (requires JDK `keytool`):
```bash
keytool -genkeypair -v \
  -keystore Release/Keystore/complete-namaz-upload.jks \
  -alias upload \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000
```

## 2. Obtain Your SHA-256 Certificate Fingerprint
```bash
keytool -list -v \
  -keystore Release/Keystore/complete-namaz-upload.jks \
  -alias upload
```

## 3. Configure Signing via Environment Variables (Never Hardcode!)
On macOS/Linux:
```bash
export KEYSTORE_PATH="$PWD/Release/Keystore/complete-namaz-upload.jks"
export STORE_PASSWORD="<your-secure-store-password>"
export KEY_PASSWORD="<your-secure-key-password>"
```

## 4. Build Signed Release AAB & APK
```bash
./gradlew :app:bundleRelease :app:assembleRelease
```
Outputs will be located at:
- `app/build/outputs/bundle/release/app-release.aab` → copy to `Release/AAB/`
- `app/build/outputs/apk/release/app-release.apk` → copy to `Release/APK/`
- `app/build/outputs/mapping/release/mapping.txt` (when `isMinifyEnabled = true`) → copy to `Release/Mapping/`

## 5. Verify Zero Permissions in Merged Release Manifest
Inspect the final merged manifest before uploading:
```bash
cat app/build/intermediates/merged_manifest/release/processReleaseMainManifest/AndroidManifest.xml | grep "uses-permission"
```
Expected output: **empty** (zero permissions).
