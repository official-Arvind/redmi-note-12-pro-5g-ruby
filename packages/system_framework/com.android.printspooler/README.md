> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,719` classes, `22,486` methods, `0` native libs)

# `com.android.printspooler`

> **Category**: `system_framework` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Printspooler support services.

- **Package Identifier**: `com.android.printspooler`
- **Application UID / AppID**: `10240`
- **Installation Path**: `/system_ext/app/MiuiPrintSpooler/MiuiPrintSpooler.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ui.MiuiPrintActivity
- .ui.PrintActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.printspooler.permission.ACCESS_ALL_PRINT_JOBS` | `signature` |
| `android.permission.START_PRINT_SERVICE_CONFIG_ACTIVITY` | `signature` |
| `com.android.printspooler.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.ACCESS_FINE_LOCATION: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.printspooler
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.printspooler
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/MiuiPrintSpooler/MiuiPrintSpooler.apk .` and decompile using `jadx -d out com.android.printspooler.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.printspooler` or shared UID `10240`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s printspooler:V`
