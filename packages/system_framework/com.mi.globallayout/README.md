> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`463` classes, `2,916` methods, `0` native libs)

# `com.mi.globallayout`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Globallayout support services.

- **Package Identifier**: `com.mi.globallayout`
- **Application UID / AppID**: `10181`
- **Installation Path**: `/product/app/MIUIGlobalLayout/MIUIGlobalLayout.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `3.1.0.60` (`3010060`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `7` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
```

### Content Providers
```
- .KLayoutProvider
- .remote.provider.DownloadFileProvider
```

## 4. Permissions Architecture

### Install Permissions
```
- android.permission.WRITE_SETTINGS: granted=true
- android.permission.FOREGROUND_SERVICE: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.INTERNET: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.WAKE_LOCK: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mi.globallayout
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mi.globallayout
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUIGlobalLayout/MIUIGlobalLayout.apk .` and decompile using `jadx -d out com.mi.globallayout.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mi.globallayout` or shared UID `10181`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s globallayout:V`
