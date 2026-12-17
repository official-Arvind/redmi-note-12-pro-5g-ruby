> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.android.uwb.resources`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Resources runtime components.

- **Package Identifier**: `com.android.uwb.resources`
- **Application UID / AppID**: `10246`
- **Installation Path**: `/apex/com.android.uwb/priv-app/ServiceUwbResources@UP1A.231005.007/ServiceUwbResources.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `T-initial` (`1`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- android.app.Activity
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.uwb.resources
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.uwb.resources
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.uwb/priv-app/ServiceUwbResources@UP1A.231005.007/ServiceUwbResources.apk .` and decompile using `jadx -d out com.android.uwb.resources.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.uwb.resources` or shared UID `10246`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s resources:V`
