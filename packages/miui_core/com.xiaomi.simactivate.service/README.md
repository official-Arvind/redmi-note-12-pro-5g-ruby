# Xiaomi SIM Activation Service

- **Package Name**: `com.xiaomi.simactivate.service`
- **Category**: `miui_core`
- **APK Location**: `/product/app/SimActivateServiceGlobal/SimActivateServiceGlobal.apk`

---

## 1. Overview & Architectural Role
Automated cellular SIM verification service that sends silent SMS verification to Xiaomi servers for Mi Cloud Sync, Find Device, and VoWiFi.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Service` | `com.xiaomi.simactivate.service.SimActivateService` | Background SIM card state monitor and verification dispatcher |
| `Receiver` | `com.xiaomi.simactivate.service.SimStateReceiver` | Listens for SIM_STATE_CHANGED and boot events |

---

## 3. IPC & System Interfaces
Uses TelephonyManager and SubInfoManager to detect SIM IMSI/ICCID insertion.

---

## 4. Reverse Engineering & Modification Notes
Intercepted during package updates by `ban_uninstall` and `HyperCeiler` (focal point of the 13:11 deadlock incident).

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
