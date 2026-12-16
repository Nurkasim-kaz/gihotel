# Data Safety Declaration — Citrus Hotel

| Question | Answer |
| --- | --- |
| Does your app collect or share any required user data types? | **No** |
| Is all user data stored locally on device only? | **Yes** (`citrus_hotel.db`, private app storage) |
| Is cloud backup enabled (`android:allowBackup`)? | **No** (`false`) |
| Does the app require Internet permission? | **No** |
| Can users delete their data? | **Yes** (Check-out / Cancel booking / Clear app storage / Uninstall) |
| Third-party SDKs collecting telemetry in release build? | **None** (Firebase hooks disabled offline) |
