# Google Play Console — Step-by-Step Upload Guide

Follow these exact steps in order when publishing **Complete Namaz: Islamic Guide** (`com.wrendeveloper.completenamaz`) by **Wren Developer** on Google Play Console.

---

## Folder Map (Sorted & Ready)

| Folder | What's Inside | Play Console Section |
|---|---|---|
| `01_App_Icon/` | `ic_play_store_512.png` (512×512 PNG) | Grow → Main store listing → **App icon** |
| `02_Feature_Graphic/` | `feature_graphic_1024x500.png` (1024×500 PNG) | Grow → Main store listing → **Feature graphic** |
| `03_Screenshots/` | `SCREENSHOT_CHECKLIST.md` (add your 8 real PNGs here) | Grow → Main store listing → **Phone screenshots** |
| `04_Store_Text/` | `short_description.txt`, `full_description.txt`, `release_notes_v1.0.txt` | Main store listing & Production release notes |
| `05_Privacy_And_Policy/` | `privacy_policy.md`, `data_safety_answers.md` | Policy → App content |
| `06_Scholarly_Review/` | `scholarly_verification_checklist.md` | Final religious review before publishing |

Build files are neatly sorted in the root **`../Release/`** folder.

---

## Step 1: Create App
1. Open [Google Play Console](https://play.google.com/console) → click **Create app**.
2. Enter:
   - **App name:** `Complete Namaz: Islamic Guide` (29 chars, fits 30-char limit)
   - **Default language:** `English (United States)` (or your preferred primary)
   - **App or game:** Select **App**
   - **Free or paid:** Select **Free**
3. Check the Developer Program Policies & US export laws boxes → click **Create app**.

---

## Step 2: App Content (Policy & Safety Forms)
Go to **Monitor and improve → Policy and programs → App content** and complete each item:

1. **Privacy Policy:**
   - Host `05_Privacy_And_Policy/privacy_policy.md` on a free public HTTPS page (e.g., GitHub Pages or Google Sites).
   - Paste that public `https://...` URL here → **Save**.
2. **Ads:**
   - Select **No, my app does not contain ads**.
3. **App Access:**
   - Select **All functionality is available without special access** (no login/password).
4. **Content Rating (IARC):**
   - Enter your contact email → Category: **Reference, news, or educational**.
   - Answer **No** to violence, sexuality, profanity, drugs, gambling, user-generated content, location sharing, and digital purchases.
   - Expected rating: **Everyone / PEGI 3**.
5. **Target Audience & Content:**
   - Select **13–15, 16–17, and 18 and over** (general audience, simplest review — or All Ages if you also follow Families Policy; this app already has zero ads and zero tracking).
   - Appeal to children: Select based on your intended audience.
6. **Data Safety:**
   - Open `05_Privacy_And_Policy/data_safety_answers.md` and copy the exact **No** answers.
7. **Government Apps / Financial Features / Health Features / News Apps:**
   - Select **No** for all four.

---

## Step 3: Store Settings & Category
Go to **Grow users → Store presence → Store settings**:
- **App or game:** `App`
- **Category:** `Books & Reference` (or `Education`)
- **Tags (optional, pick up to 5):** `Reference`, `Education`, `Spirituality` (if available)
- **Contact email:** `zakaking436@gmail.com`

---

## Step 4: Main Store Listing (Text & Graphics)
Go to **Grow users → Store presence → Main store listing**:
1. **App name:** `Complete Namaz: Islamic Guide`
2. **Short description:** Paste from `04_Store_Text/short_description.txt`
3. **Full description:** Paste from `04_Store_Text/full_description.txt`
4. **App icon:** Upload `01_App_Icon/ic_play_store_512.png`
5. **Feature graphic:** Upload `02_Feature_Graphic/feature_graphic_1024x500.png`
6. **Phone screenshots:** Capture & upload 4–8 **genuine** screenshots from your phone or emulator (see `03_Screenshots/SCREENSHOT_CHECKLIST.md`).
7. Click **Save**.

---

## Step 5: Upload Your Signed Release `.aab`
> **Important:** Google Play requires a **signed release `.aab`** (NOT the debug file in `Release/01_Debug_Testing/`).
> Export your signed release bundle via AI Studio **Settings** menu, OR sign locally following `../Release/README_BUILD_AND_SIGN.md`.

1. Go to **Test and release → Testing → Internal testing** (recommended first!).
2. Click **Create new release**.
3. Upload your signed `app-release.aab`.
4. **Release name:** `1.0 (1)`
5. **Release notes:** Paste from `04_Store_Text/release_notes_v1.0.txt`
6. Click **Next → Save → Publish to internal testing**.
7. Test on a real Android phone in **Airplane Mode** (verify Arabic RTL, Urdu Nastaliq, offline Speaker/TTS, Tasbeeh persistence, and zero permissions in Android App Info).

---

## Step 6: Roll Out to Production
1. Check **Pre-launch report** (no crashes, no security issues).
2. Confirm a qualified Islamic scholar has reviewed `06_Scholarly_Review/scholarly_verification_checklist.md`.
3. Note: New personal Play Console accounts require a **14-day closed test with 12+ opted-in testers** before Production access is unlocked.
4. Go to **Test and release → Production → Create new release** → promote your tested bundle → **Send for review**.
