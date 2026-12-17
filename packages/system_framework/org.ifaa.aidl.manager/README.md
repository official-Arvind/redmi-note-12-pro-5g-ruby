> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`8` classes, `128` methods, `0` native libs)

# `org.ifaa.aidl.manager`

> **Category**: `system_framework` | **Partition**: `vendor` | **Target SDK**: `32` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Manager support services.

- **Package Identifier**: `org.ifaa.aidl.manager`
- **Application UID / AppID**: `10125`
- **Installation Path**: `/vendor/app/IFAAService/IFAAService.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `12` (`31`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `32` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE VENDOR PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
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
- .IfaaService
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 org.ifaa.aidl.manager
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable org.ifaa.aidl.manager
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /vendor/app/IFAAService/IFAAService.apk .` and decompile using `jadx -d out org.ifaa.aidl.manager.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `org.ifaa.aidl.manager` or shared UID `10125`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s manager:V`
