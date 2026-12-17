> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`85` classes, `592` methods, `0` native libs)

# `com.google.android.printservice.recommendation`

> **Category**: `google_services` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Recommendation integration on Android 14.

- **Package Identifier**: `com.google.android.printservice.recommendation`
- **Application UID / AppID**: `10115`
- **Installation Path**: `/system/app/GooglePrintRecommendationService/GooglePrintRecommendationService.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.3.0` (`4`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- com.android.printservice.recommendation.RecommendationServiceImpl
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.printservice.recommendation.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.CHANGE_WIFI_MULTICAST_STATE: granted=true
- android.permission.INTERNET: granted=true
- com.android.printservice.recommendation.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.printservice.recommendation
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.printservice.recommendation
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/GooglePrintRecommendationService/GooglePrintRecommendationService.apk .` and decompile using `jadx -d out com.google.android.printservice.recommendation.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.printservice.recommendation` or shared UID `10115`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s recommendation:V`
