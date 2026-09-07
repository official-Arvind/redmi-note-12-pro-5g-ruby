# HyperOS Settings

- **Package Name**: `com.android.settings`
- **Category**: `system`
- **APK Location**: `/system/priv-app/Settings/Settings.apk`

---

## 1. Overview & Architectural Role
Primary device configuration portal, displaying system settings, display/sound controls, developer options, and root management entries.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.android.settings.MainSettings` | Main settings menu activity |
| `Activity` | `com.android.settings.DevelopmentSettings` | Developer options activity (USB debugging, OEM unlock, animator scales) |

---

## 3. IPC & System Interfaces
Accesses `SettingsProvider` (`com.android.providers.settings`) to read/write `Settings.Global`, `Settings.Secure`, and `Settings.System`.

---

## 4. Reverse Engineering & Modification Notes
Patched to enable hidden settings (e.g. Memory Extension controls, AI display enhancements, High Refresh Rate forced display modes).

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
