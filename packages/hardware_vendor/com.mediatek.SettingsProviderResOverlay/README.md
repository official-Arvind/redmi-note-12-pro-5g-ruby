> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.mediatek.SettingsProviderResOverlay`

> **Category**: `hardware_vendor` | **Partition**: `vendor` | **Target SDK**: `31` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek MT6877 chipset hardware abstraction and vendor daemon for Settingsproviderresoverlay control.

- **Package Identifier**: `com.mediatek.SettingsProviderResOverlay`
- **Application UID / AppID**: `10079`
- **Installation Path**: `/vendor/overlay/SettingsProviderResOverlay/SettingsProviderResOverlay.apk`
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
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek.SettingsProviderResOverlay
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek.SettingsProviderResOverlay
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /vendor/overlay/SettingsProviderResOverlay/SettingsProviderResOverlay.apk .` and decompile using `jadx -d out com.mediatek.SettingsProviderResOverlay.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek.SettingsProviderResOverlay` or shared UID `10079`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s SettingsProviderResOverlay:V`
