# Complete Namaz – Islamic Guide

A native Android (Kotlin + Jetpack Compose) offline Islamic prayer guide designed for zero permissions, zero ads, zero tracking, and complete offline reliability.

## Core Specs
- **App Name:** Complete Namaz (`Complete Namaz – Islamic Guide` in Play listing — 30 chars max recommended: `Complete Namaz: Islamic Guide`)
- **Application ID / Package:** `com.completenamaz.islamicguide`
- **Source Namespace:** `com.example` (keeps Gradle R-class structure intact)
- **Language / UI:** Kotlin + Jetpack Compose + Material 3
- **Architecture:** MVVM + Repository + immutable Domain Models
- **Offline Storage:** Bundled Kotlin data models + local fonts (`res/font/`) + local drawables (`res/drawable/`) + Jetpack DataStore Preferences (private internal storage)
- **Permissions:** ZERO (verified against merged manifest)
- **Fonts Bundled Locally:** Amiri (Arabic Naskh), Noto Nastaliq Urdu, Playfair Display, Plus Jakarta Sans

## Sections Included
- **Complete Namaz Guide:** Five daily prayers (Fajr, Zuhr, Asr, Maghrib, Isha), 2/3/4 Rakat guides, Farz, Sunnah & Nafl, Witr (Hanafi), Tahajjud, Ishraq & Chasht, Jumu'ah, Eid (Hanafi), Men's & Women's posture guides with vector Canvas posture illustrations.
- **Namaz Rules:** Sharaait (7 Conditions), Farz (6 Pillars), Wajibat (Hanafi), Sunnatein, Mufsidat.
- **Six Kalmas:** Tayyab, Shahadat, Tamjeed, Tauheed, Astaghfar, Radde Kufr (Arabic RTL, Urdu Nastaliq RTL, Roman Urdu, English, explanation).
- **Namaz-e-Janaza (Hanafi):** Complete 4-Takbeer method including Niyyat, Sana, Durood-e-Ibrahimi, Adult Male/Female dua, Minor Boy dua, Minor Girl dua, and Salam.
- **Purification:** Wuzu, Ghusl, and Tayammum with Fard/Sunnah breakdown & nullifiers.
- **Duas & Quranic Protection:** Ayat-ul-Kursi, Four Quls (Al-Kafirun, Al-Ikhlas, Al-Falaq, An-Nas), and daily Masnoon supplications with offline search and bookmarks.
- **Digital Tasbeeh Counter:** Tactile emerald/gold animated dial with preset Zikr, targets (33/34/99/100), haptics, and persistent lifetime count.
- **Islamic Glossary, Favorites & Settings:** Theme (Light/Dark/System), Men/Women posture toggle, script toggles, font scale slider with live Arabic preview, Privacy Policy, and About.

## Build & Verification Commands
```bash
# Debug build
./gradlew :app:assembleDebug

# Run local JVM / Robolectric unit tests (including zero-permission check)
./gradlew :app:testDebugUnitTest

# Release App Bundle (configure keystore env vars first — see Release/SIGNING_INSTRUCTIONS.md)
./gradlew :app:bundleRelease
```

## Religious Accuracy Notice
Please complete the review checklist in `app/src/main/assets/references/scholarly_verification_checklist.md` with a qualified Islamic scholar before public release.

## Artifacts Status
- Android Studio project source, bundled offline fonts, artwork, adaptive icons, Play Store 512×512 icon, and 1024×500 feature graphic are created in this workspace.
- **Note:** Genuine 8+ device screenshots, final production upload keystore (`.jks`), and Play-signed release `.aab`/`.apk` must be generated locally in Android Studio / secure signing environment (see `Release/SIGNING_INSTRUCTIONS.md` and `Google_Play_Release/PLAY_STORE_PACKAGE.md`).
