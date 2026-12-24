# Release Build, Keystore & Signing Guide

## Folder Map (Sorted & Clean)

| Folder | Purpose |
|---|---|
| `01_Debug_Testing/` | Ready-to-install `CompleteNamaz-debug.apk` (28 MB) & `CompleteNamaz-debug.aab` (22 MB) for **testing only** (NOT for Play Store upload!) |
| `02_Signed_Release_AAB/` | Place your final **signed release `.aab`** here (upload this to Play Console) |
| `03_Signed_Release_APK/` | Place your final **signed release `.apk`** here (direct sideload backup) |
| `04_Upload_Keystore/` | Place your private `complete-namaz-upload.jks` safely here (**NEVER share or push to Git!**) |
| `05_R8_Mapping/` | Place `mapping.txt` here after release build (for debugging crashes) |

---

## Option A — Export Signed APK/AAB from AI Studio (Easiest)
Use the **Settings / Export** menu inside Google AI Studio to generate and download your signed APK/AAB directly.

## Option B — Build & Sign Locally in Android Studio / Terminal

### 1. Create Your Upload Keystore (`.jks`) — One Time Only
```bash
keytool -genkeypair -v \
  -keystore Release/04_Upload_Keystore/complete-namaz-upload.jks \
  -alias upload \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000
```
Back up this `.jks` file and password safely in 2 separate secure places!

### 2. Get SHA-256 Fingerprint
```bash
keytool -list -v \
  -keystore Release/04_Upload_Keystore/complete-namaz-upload.jks \
  -alias upload
```

### 3. Set Signing Credentials via Environment Variables (Never Hardcode!)
```bash
export KEYSTORE_PATH="$PWD/Release/04_Upload_Keystore/complete-namaz-upload.jks"
export STORE_PASSWORD="<your-secure-store-password>"
export KEY_PASSWORD="<your-secure-key-password>"
```

### 4. Generate Signed Release `.aab` and `.apk`
```bash
./gradlew :app:bundleRelease :app:assembleRelease
```
Then copy outputs into the sorted folders:
```bash
cp app/build/outputs/bundle/release/app-release.aab Release/02_Signed_Release_AAB/
cp app/build/outputs/apk/release/app-release.apk Release/03_Signed_Release_APK/
```

### 5. Verify Zero Permissions Before Upload
```bash
grep -E "uses-permission" app/build/intermediates/merged_manifest/release/processReleaseMainManifest/AndroidManifest.xml
```
Only AndroidX's internal `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` should appear — **NO** `INTERNET` or any system/runtime permission.
