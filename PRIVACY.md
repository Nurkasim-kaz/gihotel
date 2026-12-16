# Privacy Policy — Citrus Hotel

**Last updated:** 2026-12-17  
**Application ID:** `kz.citrus.hotel.lab8`  
**Repository:** https://github.com/Nurkasim-kaz/citrus-hotel-lab8

## 1. Data Stored Locally on Device
Citrus Hotel is an offline hotel room & guest registration study app. All room statuses, guest names, phone numbers, stay dates, and notes entered by the user are stored **exclusively on the local device** inside a private Android SQLite database (`citrus_hotel.db`).

## 2. Data Collection and Sharing
- The application **does not request** internet, camera, microphone, location, or contacts permissions (`android:allowBackup="false"`).
- No personal data is transmitted to external servers, third-party analytics, or advertising networks in the published release build.
- Optional Firebase Crashlytics/Analytics hooks are compiled only if the developer explicitly supplies their own `google-services.json` file.

## 3. Data Deletion
Users can remove any guest record at any time via **«Выселить»** / **«Снять бронь»**, or clear all data via Android System Settings → Apps → Citrus Hotel → Clear storage, or by uninstalling the app.

## 4. Contact
For privacy questions or support requests, please open an issue in the public GitHub repository: https://github.com/Nurkasim-kaz/citrus-hotel-lab8/issues.
