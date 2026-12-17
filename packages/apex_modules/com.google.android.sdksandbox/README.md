> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`33` classes, `260` methods, `0` native libs)

# `com.google.android.sdksandbox`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Sdksandbox runtime components.

- **Package Identifier**: `com.google.android.sdksandbox`
- **Application UID / AppID**: `10251`
- **Installation Path**: `/apex/com.android.adservices/app/SdkSandboxGoogle@351524100/SdkSandboxGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `T-initial` (`1`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `35` (Android 14 / Upside Down Cake)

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
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- com.android.sdksandbox.SandboxedActivity
```

### Background & IPC Services
```
- com.android.sdksandbox.SdkSandboxServiceImpl
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.app.sdksandbox.permission.STOP_SDK_SANDBOX` | `normal` |

### Install Permissions
```
- android.permission.ACCESS_ADSERVICES_TOPICS: granted=true
- android.permission.ACCESS_ADSERVICES_AD_ID: granted=true
- android.permission.INTERNET: granted=true
- android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.ACCESS_ADSERVICES_ATTRIBUTION: granted=true
- android.permission.READ_BASIC_PHONE_STATE: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.sdksandbox
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.sdksandbox
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.adservices/app/SdkSandboxGoogle@351524100/SdkSandboxGoogle.apk .` and decompile using `jadx -d out com.google.android.sdksandbox.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.sdksandbox` or shared UID `10251`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s sdksandbox:V`
