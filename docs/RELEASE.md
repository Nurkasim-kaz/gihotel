# Release, Signing, CI/CD & Support Policy — Citrus Hotel

## 1. Build Variants
| Variant | Application ID | DB File | Launcher Badge | R8 |
| --- | --- | --- | --- | --- |
| `debug` | `kz.citrus.hotel.lab8.debug` | `citrus_hotel_debug.db` | DEV (blue) | Off |
| `staging` | `kz.citrus.hotel.lab8.staging` | `citrus_hotel_staging.db` | STAGE (amber) | Off |
| `release` | `kz.citrus.hotel.lab8` | `citrus_hotel.db` | Citrus Hotel (emerald) | On (`isMinifyEnabled`, `isShrinkResources`) |

## 2. Signing & Keystore Security
- Upload key: RSA 3072-bit (`CN=Citrus Hotel Lab 8`), stored outside the repository at `~/.android/hotel-lab8/upload.jks`.
- Keystore and password are excluded from Git and submission archives.
- In CI/CD, signing uses GitHub Actions Secrets (`KEYSTORE_B64`, `STORE_PASSWORD`).
- Backup policy: encrypted offline backup of `upload.jks` + password manager entry; Google Play App Signing allows upload key reset if lost.

## 3. CI / CD Pipeline
- **CI (`.github/workflows/ci.yml`):** triggers on `push` and `pull_request` on `ubuntu-24.04`, runs `lintDebug`, `testDebugUnitTest`, `assembleDebug`, and uploads `debug-apk` artifact.
- **CD (`.github/workflows/release.yml`):** triggers on `v*` tags, builds signed `.aab` & `.apk`, deploys to `internal` track and promotes to `production` with manual approval gate + 10% staged rollout via `scripts/play.py`.

## 4. Staged Rollout & Halt Criteria
- Rollout schedule: **1% → 10% → 50% → 100%** over 7 days.
- Automatic halt triggers: Crash-free users < **99.5%**, ANR rate > **0.47%**, or 1-star rating spike > 2× baseline.

## 5. Support & Lifecycle Policy
- **Minimum OS:** `minSdk = 32` (Android 12L). Raised only when active devices below threshold drop < 5%.
- **Target SDK:** updated annually per Google Play policy (currently `targetSdk = 37`).
- **SLA:** P0 critical crash — 4h response / 24h hotfix; P1 bug — 1 business day; P2 feature request — next minor release.
