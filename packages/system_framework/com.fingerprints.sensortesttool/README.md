> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`581` classes, `5,270` methods, `0` native libs)

# `com.fingerprints.sensortesttool`

> **Category**: `system_framework` | **Partition**: `vendor` | **Target SDK**: `31` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Sensortesttool support services.

- **Package Identifier**: `com.fingerprints.sensortesttool`
- **Application UID / AppID**: `10128`
- **Installation Path**: `/vendor/app/SensorTestTool/SensorTestTool.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `3.54` (`354`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `31` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE VENDOR PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .activities.MainActivity
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/vendor/framework/com.fingerprints.extension.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.fingerprints.sensortesttool
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.fingerprints.sensortesttool
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /vendor/app/SensorTestTool/SensorTestTool.apk .` and decompile using `jadx -d out com.fingerprints.sensortesttool.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.fingerprints.sensortesttool` or shared UID `10128`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s sensortesttool:V`
