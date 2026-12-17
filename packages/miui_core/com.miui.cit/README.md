> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`1,829` classes, `16,884` methods, `2` native libs)

# `com.miui.cit`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Cit functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.cit`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/MiuiCit/MiuiCit.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.8.0` (`180`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .auxiliary.AuxiliaryActivity
- .auxiliary.CitHistoryTestResultActivity
- .home.HomeActivity
```

### Broadcast Receivers
```
- .receiver.CitBroadcastReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.cit.permission.LAUNCH_AUTO_TEST` | `dangerous` |
| `com.miui.cit.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.cit
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.cit
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MiuiCit/MiuiCit.apk .` and decompile using `jadx -d out com.miui.cit.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.cit` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s cit:V`
