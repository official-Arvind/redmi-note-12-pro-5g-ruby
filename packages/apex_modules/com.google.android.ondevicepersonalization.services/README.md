> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,441` classes, `14,986` methods, `0` native libs)

# `com.google.android.ondevicepersonalization.services`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Services runtime components.

- **Package Identifier**: `com.google.android.ondevicepersonalization.services`
- **Application UID / AppID**: `10265`
- **Installation Path**: `/apex/com.android.ondevicepersonalization/priv-app/OnDevicePersonalizationGoogle@351525000/OnDevicePersonalizationGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `15` (`360499999`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- com.android.ondevicepersonalization.services.OnDevicePersonalizationDebugServiceImpl
- com.android.ondevicepersonalization.services.OnDevicePersonalizationManagingServiceImpl
- com.android.ondevicepersonalization.services.federatedcompute.OdpExampleStoreService
- com.android.ondevicepersonalization.services.federatedcompute.OdpResultHandlingService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.ondevicepersonalization.services.OnDevicePersonalizationBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.ondevicepersonalization.MODIFY_ONDEVICEPERSONALIZATION_STATE` | `signature|privileged` |
| `android.permission.ondevicepersonalization.NOTIFY_MEASUREMENT_EVENT` | `signature|privileged` |
| `android.permission.ondevicepersonalization.ACCESS_SYSTEM_SERVER_SERVICE` | `signature` |
| `com.android.ondevicepersonalization.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.ondevicepersonalization.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.ACCESS_ADSERVICES_STATE: granted=false
- android.permission.INTERNET: granted=true
- android.permission.ondevicepersonalization.ACCESS_SYSTEM_SERVER_SERVICE: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.READ_BASIC_PHONE_STATE: granted=true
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
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.ondevicepersonalization.services
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.ondevicepersonalization.services
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.ondevicepersonalization/priv-app/OnDevicePersonalizationGoogle@351525000/OnDevicePersonalizationGoogle.apk .` and decompile using `jadx -d out com.google.android.ondevicepersonalization.services.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.ondevicepersonalization.services` or shared UID `10265`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s services:V`
