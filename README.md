# Complete Namaz – Islamic Guide

A native Android (Kotlin + Jetpack Compose) offline Islamic prayer guide featuring luxury emerald-and-gold design, smooth animations, **zero permissions**, **zero ads**, **zero internet**, and built-in **permission-free on-device Text-to-Speech** speaker buttons.

## Quick Overview
- **App Name:** Complete Namaz (`Complete Namaz: Islamic Guide` for Play Store)
- **Developer:** Wren Developer
- **Support Email:** `zakaking436@gmail.com`
- **Package Name (`applicationId`):** `com.wrendeveloper.completenamaz`
- **Tech Stack:** Kotlin • Jetpack Compose • Material 3 • Navigation Compose • DataStore Preferences • On-device `TextToSpeech`
- **Permissions Requested:** **ZERO** (no `INTERNET`, no runtime permissions; verified via Robolectric test)
- **Bundled Offline Fonts:** `Amiri` (Arabic Naskh), `Noto Nastaliq Urdu`, `Playfair Display`, `Plus Jakarta Sans`

## Clean Project & Release Folder Structure
```text
CompleteNamaz/
├── app/                                  # Complete Android Studio app module (source, res, assets, tests)
├── Signing_Keys/                         # Upload keystore (.jks), SHA-256 certificate info & Gradle signing ref
├── Google_Play_Release/                  # Ready-to-upload Play Console kit (SORTED)
│   ├── README_PLAY_CONSOLE_GUIDE.md      # Exact step-by-step Play Console clicks & selections
│   ├── 01_App_Icon/                      # ic_play_store_512.png (512×512 PNG)
│   ├── 02_Feature_Graphic/               # feature_graphic_1024x500.png (1024×500 PNG)
│   ├── 03_Screenshots/                   # Checklist for capturing 8 real screenshots
│   ├── 04_Store_Text/                    # Copy-paste short/full descriptions & release notes
│   ├── 05_Privacy_And_Policy/            # Privacy Policy & exact Data Safety form answers
│   └── 06_Scholarly_Review/              # Qualified Islamic scholar review checklist
├── Release/                              # Build outputs (SORTED)
│   ├── README_BUILD_AND_SIGN.md          # Keystore, signing & Play upload instructions
│   ├── 01_Debug_Testing/                 # CompleteNamaz-debug.apk & .aab
│   ├── 02_Signed_Release_AAB/            # Signed CompleteNamaz-release.aab (Play Console upload)
│   ├── 03_Signed_Release_APK/            # Signed CompleteNamaz-release.apk (direct install)
│   └── 05_R8_Mapping/                    # Mapping folder (if R8 minify enabled)
└── README.md                             # You are here
```

## Features Included
- **Complete Namaz Guide (Hanafi):** Fajr, Zuhr, Asr, Maghrib, Isha, 2/3/4 Rakats, Farz, Sunnah, Witr, Nafl, Tahajjud, Ishraq & Chasht, Jumu'ah, Eid, Men's & Women's posture guides with vector posture illustrations.
- **Namaz Rules:** Sharaait, Farz, Wajibat, Sunnatein, and Mufsidat.
- **Six Kalmas:** Full RTL Arabic, Nastaliq Urdu, Roman Urdu, English, and explanations.
- **Namaz-e-Janaza (Hanafi):** 4-Takbeer method with Niyyat, Sana, Durood-e-Ibrahimi, adult male/female dua, minor boy dua, minor girl dua, and Salam.
- **Wuzu, Ghusl & Tayammum:** Fard essentials, complete steps, and nullifiers.
- **Ayat-ul-Kursi, Four Quls & Daily Duas:** Searchable offline library with bookmarks.
- **Zero-Permission Offline Speaker:** Animated speaker button next to Arabic, Urdu, and English wordings using Android's built-in on-device Text-to-Speech engine.
- **Digital Tasbeeh Counter:** Tactile emerald/gold animated dial with dual rotating mandalas, pulse ripple, rolling digits, preset Zikr, and persistent lifetime counts.
- **Islamic Glossary, Favorites & Settings:** Light/Dark/System themes, Men/Women default posture, script toggles, font scale slider, Privacy Policy, and About.

## Build & Test Commands
```bash
# Run Robolectric unit tests (including zero-permission check)
./gradlew :app:testDebugUnitTest

# Build debug APK & AAB for device testing
./gradlew :app:assembleDebug :app:bundleDebug

# Build signed release AAB (set KEYSTORE_PATH, STORE_PASSWORD, KEY_PASSWORD first)
./gradlew :app:bundleRelease
```

## Where to Start Next
1. Open **`Google_Play_Release/README_PLAY_CONSOLE_GUIDE.md`** for exact step-by-step Play Console upload instructions.
2. Open **`Release/README_BUILD_AND_SIGN.md`** for signing your final release `.aab`/`.apk`.
3. Have a qualified Islamic scholar review **`Google_Play_Release/06_Scholarly_Review/scholarly_verification_checklist.md`** before publishing publicly.
