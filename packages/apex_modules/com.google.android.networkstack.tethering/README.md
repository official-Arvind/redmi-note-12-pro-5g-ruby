> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`599` classes, `4,807` methods, `2` native libs)

# `com.google.android.networkstack.tethering`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Tethering runtime components.

- **Package Identifier**: `com.google.android.networkstack.tethering`
- **Application UID / AppID**: `1073`
- **Shared User Setting**: `SharedUserSetting{54d2e1b android.uid.networkstack/1073}`
- **Installation Path**: `/apex/com.android.tethering/priv-app/TetheringGoogle@351510080/TetheringGoogle.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15` (`35`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- com.android.networkstack.tethering.TetheringService
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.networkstack.tethering
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.networkstack.tethering
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.tethering/priv-app/TetheringGoogle@351510080/TetheringGoogle.apk .` and decompile using `jadx -d out com.google.android.networkstack.tethering.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.networkstack.tethering` or shared UID `1073`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s tethering:V`
