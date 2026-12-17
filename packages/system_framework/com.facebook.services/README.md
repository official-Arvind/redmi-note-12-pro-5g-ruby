> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,184` classes, `26,633` methods, `0` native libs)

# `com.facebook.services`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Services support services.

- **Package Identifier**: `com.facebook.services`
- **Application UID / AppID**: `10105`
- **Installation Path**: `/system/priv-app/facebook-services/facebook-services.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `98.0.18` (`508834014`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.appmanager, com.facebook.deviceowner, com.facebook.services, com.facebook.system, com.facebook.stub, com.facebook.katana.stub, com.facebook.lite.stub, com.facebook.mlite.stub...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- com.facebook.secure.packagefinder.PackageFinderService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.facebook.oxygen.common.boot.OnBootCompleteReceiver
- com.facebook.oxygen.common.packages.selfupdate.MyPackageUpdatedReceiver
- com.facebook.oxygen.services.fbns.RegisteredMqttSystemBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.facebook.oxygen.services.audit.provider.ServicesAuditDataApiProvider
- com.facebook.oxygen.services.configuration.ServicesConfigProvider
- com.facebook.oxygen.services.identity.feo2.provider.FeO2ClientProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.facebook.services.identity.FEO2` | `normal` |
| `com.facebook.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.INTERNET: granted=true
- com.facebook.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.CHANGE_DEVICE_IDLE_TEMP_WHITELIST: granted=true
- android.permission.ACCESS_WIFI_STATE: granted=true
- android.permission.WAKE_LOCK: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.facebook.services
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.facebook.services
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/facebook-services/facebook-services.apk .` and decompile using `jadx -d out com.facebook.services.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.facebook.services` or shared UID `10105`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s services:V`
