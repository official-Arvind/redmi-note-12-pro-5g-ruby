# MediaTek EngineerMode

- **Package Name**: `com.mediatek.engineermode`
- **Category**: `vendor_daemons`
- **APK Location**: `/vendor/priv-app/EngineerMode/EngineerMode.apk`

---

## 1. Overview & Architectural Role
Low-level hardware diagnostics, RF testing, baseband band-locking, sensor calibration, and audio gain adjustment portal.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.mediatek.engineermode.EngineerMode` | Main diagnostic menu accessed via `*#*#3646633#*#*` |
| `Activity` | `com.mediatek.engineermode.bandselect.BandSelect` | Manual LTE / 5G NR band locking utility |

---

## 3. IPC & System Interfaces
Communicates directly with baseband modem via `mtkfusionrild` using raw AT commands (`/dev/radio/atci`).

---

## 4. Reverse Engineering & Modification Notes
Used by developers to lock 5G bands (n78, n28) and test RF signal strength without specialized test equipment.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
