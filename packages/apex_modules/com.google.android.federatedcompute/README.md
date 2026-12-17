> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`835` classes, `5,259` methods, `0` native libs)

# `com.google.android.federatedcompute`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Federatedcompute runtime components.

- **Package Identifier**: `com.google.android.federatedcompute`
- **Application UID / AppID**: `10266`
- **Installation Path**: `/apex/com.android.ondevicepersonalization/app/FederatedComputeGoogle@351525000/FederatedComputeGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `15` (`360499999`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- com.android.federatedcompute.services.FederatedComputeManagingServiceImpl
```

### Broadcast Receivers
```
- com.android.federatedcompute.services.FederatedComputeBroadcastReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.BIND_EXAMPLE_STORE_SERVICE` | `signature` |

### Install Permissions
```
- android.permission.BIND_EXAMPLE_STORE_SERVICE: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.INTERNET: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.QUERY_ALL_PACKAGES: granted=true
- android.permission.READ_DEVICE_CONFIG: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.federatedcompute
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.federatedcompute
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.ondevicepersonalization/app/FederatedComputeGoogle@351525000/FederatedComputeGoogle.apk .` and decompile using `jadx -d out com.google.android.federatedcompute.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.federatedcompute` or shared UID `10266`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s federatedcompute:V`
