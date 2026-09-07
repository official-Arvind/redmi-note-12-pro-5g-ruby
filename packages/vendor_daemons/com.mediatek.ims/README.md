# MediaTek IMS Service

- **Package Name**: `com.mediatek.ims`
- **Category**: `vendor_daemons`
- **APK Location**: `/system_ext/priv-app/ImsService/ImsService.apk`

---

## 1. Overview & Architectural Role
VoLTE (Voice over LTE), VoWiFi (Voice over Wi-Fi), and ViLTE (Video over LTE) IP Multimedia Subsystem protocol stack.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Service` | `com.mediatek.ims.ImsService` | Implements `android.telephony.ims.ImsService` |
| `Service` | `com.mediatek.wificalling.WifiCallingService` | VoWiFi session and handover controller |

---

## 3. IPC & System Interfaces
Interacts with MediaTek baseband modem firmware (`md1img`) and Android Telephony framework.

---

## 4. Reverse Engineering & Modification Notes
Critical component for custom ROMs; missing or mismatched IMS vendor blobs result in loss of VoLTE/VoWiFi on Indian and global carriers.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
