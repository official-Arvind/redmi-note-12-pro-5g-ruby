# Xiaomi Mobile Services Framework (XMSF)

- **Package Name**: `com.xiaomi.xmsf`
- **Category**: `miui_core`
- **APK Location**: `/system/app/XiaomiServiceFramework/XiaomiServiceFramework.apk`

---

## 1. Overview & Architectural Role
Core account authentication, Xiaomi Push (MiPush), Mi Cloud sync, and GetApps store licensing service.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Service` | `com.xiaomi.xmsf.push.service.XMPushService` | Persistent TCP push notification connection to Xiaomi servers |
| `Service` | `com.xiaomi.xmsf.account.AccountService` | Mi Account OAuth login and token refresh provider |

---

## 3. IPC & System Interfaces
Provides AIDL interfaces for all Xiaomi apps to send and receive MiPush notification messages without Google Play Services.

---

## 4. Reverse Engineering & Modification Notes
Monitored or decoupled on AOSP custom ROMs where MiPush is replaced with unified push or microG.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
