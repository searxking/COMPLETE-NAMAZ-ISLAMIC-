# Release Build, Keystore & Signing Guide

**App Name:** Complete Namaz – Islamic Guide  
**Package Name:** `com.wrendeveloper.completenamaz`  
**Developer:** Wren Developer (`zakaking436@gmail.com`)

## Folder Map (Sorted & Clean)

| Folder | Purpose |
|---|---|
| `Release/01_Debug_Testing/` | `CompleteNamaz-debug.apk` & `CompleteNamaz-debug.aab` for **testing only** (NOT for Play Store upload) |
| `Release/02_Signed_Release_AAB/` | **Signed release `CompleteNamaz-release.aab`** — upload this file to Google Play Console |
| `Release/03_Signed_Release_APK/` | **Signed release `CompleteNamaz-release.apk`** — direct install / sideload backup |
| `Release/05_R8_Mapping/` | Place `mapping.txt` here if R8/minify is enabled later |
| `Signing_Keys/` | Private upload keystore (`wren-completenamaz-upload.jks`), `signing_config_reference.kts`, `certificate_fingerprints.txt`, and `README_SIGNING_KEYS.md` |

> **Security Note:** `.jks` and `.keystore` files are ignored by `.gitignore`. Never commit or share your keystore or password publicly.

---

## Build & Sign Commands (Local / CI)

### 1. Set Signing Credentials via Environment Variables (Never Hardcode!)
```bash
export KEYSTORE_PATH="$PWD/Signing_Keys/wren-completenamaz-upload.jks"
export STORE_PASSWORD="<your-secure-store-password>"
export KEY_PASSWORD="<your-key-password>"
```

### 2. Generate Signed Release `.aab` and `.apk`
```bash
./gradlew :app:bundleRelease :app:assembleRelease
```
Then copy outputs into the sorted folders:
```bash
cp app/build/outputs/bundle/release/app-release.aab Release/02_Signed_Release_AAB/CompleteNamaz-release.aab
cp app/build/outputs/apk/release/app-release.apk Release/03_Signed_Release_APK/CompleteNamaz-release.apk
```

### 3. Verify Keystore Fingerprint (SHA-256)
```bash
keytool -list -v \
  -keystore Signing_Keys/wren-completenamaz-upload.jks \
  -alias upload
```

### 4. Verify Zero Permissions Before Upload
```bash
grep -E "uses-permission" app/build/intermediates/merged_manifest/release/processReleaseMainManifest/AndroidManifest.xml
```
Only AndroidX's internal `com.wrendeveloper.completenamaz.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` should appear — **NO** `INTERNET` or any system/runtime permission.
