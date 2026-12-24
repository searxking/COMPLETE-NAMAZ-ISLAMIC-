# Google Play Console Release Package

## 1. Store Listing Metadata
- **App Title (29 chars, <=30 limit):** `Complete Namaz: Islamic Guide`
- **Short Description (78 chars, <=80 limit):** `100% offline Namaz, Six Kalmas, Janaza, Wuzu, Duas & Tasbeeh. Zero permissions.`
- **Full Description:**
  Complete Namaz: Islamic Guide is a calm, beautifully crafted, 100% offline Islamic prayer companion built for daily learning and remembrance—with zero advertisements, zero tracking, zero sign-in, and zero Android permissions.

  **What's Inside:**
  • **Complete Namaz Guide (Hanafi Method):** Step-by-step instructions for Fajr, Zuhr, Asr, Maghrib, and Isha, plus 2, 3, and 4 Rakat guides, Farz, Sunnah, Witr, Nafl, Tahajjud, Ishraq & Chasht, Jumu'ah, Eid, and dedicated Men's and Women's posture guides with clean vector posture illustrations.
  • **Namaz Rules:** Clear breakdowns of Sharaait (Conditions), Farz (Pillars), Wajibat, Sunnatein, and Mufsidat (acts that break prayer).
  • **Complete Six Kalmas:** Tayyab, Shahadat, Tamjeed, Tauheed, Astaghfar, and Radde Kufr with RTL Arabic (Amiri), Urdu (Nastaliq), Roman Urdu, English translation, and explanations.
  • **Namaz-e-Janaza:** Complete 4-Takbeer Hanafi guide including Niyyat, Sana, Durood-e-Ibrahimi, Adult Male/Female dua, Minor Boy dua, Minor Girl dua, and final Salam.
  • **Wuzu, Ghusl & Tayammum:** Fard essentials, step-by-step instructions, and nullifiers.
  • **Ayat-ul-Kursi, Four Quls & Daily Duas:** Searchable offline library with bookmarking.
  • **Digital Tasbeeh Counter:** Smooth emerald & gold animated counter with haptics, presets, target goals, and persistent local counts.
  • **Customization:** Light, Dark, and System themes, Arabic/Urdu/Roman Urdu/English toggles, and font size slider.

  **Privacy First:**
  Works entirely in Airplane Mode. No internet access, no cloud servers, no analytics, no ads, and no personal data collection.

  *Note: Content follows Hanafi jurisprudence with notes where recognized schools differ. Consult a qualified local scholar for personal religious rulings.*

## 2. Store Listing Graphic Assets
- `Store_Listing_Assets/ic_play_store_512.png` — 512 × 512 PNG generated from app icon.
- `Store_Listing_Assets/feature_graphic_1024x500.png` — 1024 × 500 PNG generated from hero mosque arch artwork.
- **Screenshots (Still Needed from Real Device/Emulator):** Capture at least 8 genuine screenshots (Home, Onboarding, Namaz Step-by-Step Men, Namaz Step-by-Step Women, Six Kalmas, Namaz-e-Janaza, Wuzu & Ghusl, Tasbeeh Counter / Dark Mode) directly from an installed build on Android Studio Emulator or physical device.

## 3. Privacy Policy (Draft — Verify Dependency Audit Before Publishing)
**Effective Date:** December 24, 2026
**App:** Complete Namaz: Islamic Guide (`com.completenamaz.islamicguide`)

Complete Namaz operates 100% offline. Based on our manifest and dependency audit:
- The app requests **zero Android permissions** (including NO `INTERNET` permission).
- We do **not** collect, transmit, store remotely, sell, or share any personal or device data.
- We do **not** include advertisements, analytics SDKs, crash reporting services, or user accounts.
- User preferences (theme, font scale, language toggles), saved bookmarks, and Tasbeeh counts are stored strictly locally inside private Android app storage (`DataStore`) on your device and can be cleared at any time by clearing app storage or uninstalling the app.

## 4. Data Safety Form Answers
- Does your app collect or share any of the required user data types? **No** (verified: zero permissions, zero network libraries).
- Is all user data encrypted in transit? **Not applicable** (no data leaves the device).
- Do you provide a way for users to request data deletion? **Not applicable** (no remote data; uninstall clears local DataStore).

## 5. Category, Rating & Target Audience
- **Category:** Books & Reference (or Education)
- **Content Rating (IARC):** Everyone / PEGI 3 (purely educational religious text, no violence, no ads, no user-generated content, no location sharing).
- **Target Audience:** General audience (ages 13+ or All Ages — note: if selecting under-13, comply with Google Play Families Policy; no ads/tracking already satisfies technical requirements).
- **Release Notes (v1.0):** Initial release of Complete Namaz: Islamic Guide — 100% offline, zero-permission prayer guide featuring Five Daily Prayers, Six Kalmas, Namaz-e-Janaza, Wuzu/Ghusl/Tayammum, Ayat-ul-Kursi, Four Quls, Daily Duas, Tasbeeh Counter, and Islamic Glossary.

## 6. Testing Instructions for Play Console Reviewers
1. Enable Airplane Mode before launching the app.
2. Tap "Begin Reading" on the onboarding screen.
3. Confirm Home, Namaz (Men's & Women's toggles), Six Kalmas (Arabic RTL & Urdu Nastaliq), Namaz-e-Janaza, Wuzu & Ghusl, Daily Duas search/bookmarks, Tasbeeh Counter persistence after app restart, and Settings Dark Mode/font scaling all work seamlessly offline.

## 7. Play Console Submission Checklist
- [ ] Complete qualified Islamic scholar review (`scholarly_verification_checklist.md`)
- [ ] Host Privacy Policy URL on a public HTTPS webpage matching this policy
- [ ] Capture minimum 8 real phone screenshots (plus tablet screenshots if targeting tablets)
- [ ] Generate secure production upload keystore locally (never commit to Git)
- [ ] Build signed release `.aab` with R8/ProGuard enabled & verify merged manifest permissions = 0
- [ ] Verify Android 8.0+ (API 26+) compatibility on physical/emulator devices
- [ ] Run Google Play Pre-Launch Report on Internal Testing track before production rollout
