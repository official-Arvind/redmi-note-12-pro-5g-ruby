# `com.google.android.modulemetadata`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Modulemetadata integration on Android 14.

- **Package Identifier**: `com.google.android.modulemetadata`
- **Application UID / AppID**: `10204`
- **Installation Path**: `/data/app/~~i4Jq9Y79_t9lflitd_6W0w==/com.google.android.modulemetadata-tG0bxnbOSTOq1PmMpAc9Vw==`
- **Primary CPU Architecture**: `null`
- **Version String**: `2026-08-01S+` (`372700640`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.modulemetadata
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.modulemetadata
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~i4Jq9Y79_t9lflitd_6W0w==/com.google.android.modulemetadata-tG0bxnbOSTOq1PmMpAc9Vw== .` and decompile using `jadx -d out com.google.android.modulemetadata.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.modulemetadata` or shared UID `10204`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s modulemetadata:V`
