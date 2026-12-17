> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`811` classes, `4,922` methods, `0` native libs)

# `com.miui.analytics`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS internal subsystem component responsible for Analytics functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.analytics`
- **Application UID / AppID**: `10169`
- **Installation Path**: `/data/app/~~zm_G-ofl2UJk15pVOOqIkA==/com.miui.analytics-nNk9PqVQ4MGSN1ZfioGLlQ==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `6.33.0` (`2026091500`)
- **SDK Compatibility**: Min SDK `19` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .AnalyticsService
- .AppenderService
- .onetrack.OneTrackService
- .onetrack.TrackService
```

### Broadcast Receivers
```
- .AnalyticsReceiver
- .internal.ApkReceiver
```

### Content Providers
```
- .AnalyticsProvider
- .onetrack.db.OneTrackProvider
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.analytics.permission.REPORT_HYBRID_STATE` | `signature` |
| `com.miui.analytics.onetrack.TRACK_EVENT` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_BACKGROUND_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.analytics
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.analytics
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~zm_G-ofl2UJk15pVOOqIkA==/com.miui.analytics-nNk9PqVQ4MGSN1ZfioGLlQ==/base.apk .` and decompile using `jadx -d out com.miui.analytics.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.analytics` or shared UID `10169`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s analytics:V`
