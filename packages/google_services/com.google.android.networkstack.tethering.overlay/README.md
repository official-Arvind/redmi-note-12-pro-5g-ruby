> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.google.android.networkstack.tethering.overlay`

> **Category**: `google_services` | **Partition**: `vendor` | **Target SDK**: `31` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Overlay integration on Android 14.

- **Package Identifier**: `com.google.android.networkstack.tethering.overlay`
- **Application UID / AppID**: `10124`
- **Installation Path**: `/vendor/app/GoogleTetheringResOverlay/GoogleTetheringResOverlay.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `12` (`31`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `31` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE VENDOR PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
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

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.networkstack.tethering.overlay
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.networkstack.tethering.overlay
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /vendor/app/GoogleTetheringResOverlay/GoogleTetheringResOverlay.apk .` and decompile using `jadx -d out com.google.android.networkstack.tethering.overlay.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.networkstack.tethering.overlay` or shared UID `10124`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s overlay:V`
