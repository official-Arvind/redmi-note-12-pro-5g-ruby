> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,055` classes, `17,665` methods, `0` native libs)

# `com.android.keychain`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Keychain support services.

- **Package Identifier**: `com.android.keychain`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system/app/KeyChain/KeyChain.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .KeyChainActivity
```

### Background & IPC Services
```
- .KeyChainService
```

### Broadcast Receivers
```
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
| `com.android.keychain.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.keychain
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.keychain
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/KeyChain/KeyChain.apk .` and decompile using `jadx -d out com.android.keychain.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.keychain` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s keychain:V`
