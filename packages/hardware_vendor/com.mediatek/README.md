> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.mediatek`

> **Category**: `hardware_vendor` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek MT6877 chipset hardware abstraction and vendor daemon for Mediatek control.

- **Package Identifier**: `com.mediatek`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/app/mediatek-res/mediatek-res.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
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

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.GLOBAL_SEARCH` | `signature|privileged` |
| `android.permission.GLOBAL_SEARCH_CONTROL` | `signature` |
| `android.permission.SET_WALLPAPER_COMPONENT` | `signature|privileged` |
| `android.permission.ADVANCED_WIDGET_API` | `normal` |
| `com.mediatek.permission.WAKE_DEVICE_SENSORHUB` | `dangerous` |
| `org.simalliance.openmobileapi.SYSTEM_TERMINAL` | `signature|privileged` |
| `org.simalliance.openmobileapi.BIND_TERMINAL` | `signature|privileged` |
| `com.mediatek.permission.CTA_CONFERENCE_CALL` | `dangerous, COSTS_MONEY` |
| `com.mediatek.permission.CTA_CALL_FORWARD` | `dangerous, COSTS_MONEY` |
| `com.mediatek.permission.CTA_SEND_MMS` | `dangerous` |
| `com.mediatek.permission.CTA_SEND_EMAIL` | `dangerous` |
| `com.mediatek.permission.MOUNT_SERVICE_WIPE` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/mediatek-res/mediatek-res.apk .` and decompile using `jadx -d out com.mediatek.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mediatek:V`
