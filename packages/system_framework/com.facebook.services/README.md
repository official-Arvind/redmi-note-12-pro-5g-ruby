# `com.facebook.services`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Services support services.

- **Package Identifier**: `com.facebook.services`
- **Application UID / AppID**: `10105`
- **Installation Path**: `/data/app/~~Efbmrn_WjbunNkXDj8AMiQ==/com.facebook.services-u2fPzzgqx3X5t2eZXKEMzg==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `175.0.36` (`1019454527`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.appmanager, com.facebook.system, com.facebook.services, com.LogiaGroup.LogiaDeck, com.meta.attribution, com.facebook.stub, com.facebook.katana.stub, com.facebook.lite.stub...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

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
- com.facebook.oxygen.services.filestorage.provider.FileStorageProvider
- com.facebook.oxygen.services.filestorage.provider.SharedFileStorageProvider
- com.facebook.oxygen.services.identity.feo2.provider.FeO2ClientProvider
- com.facebook.oxygen.services.storage.provider.SharedStorageProvider
- com.facebook.oxygen.services.storage.provider.StorageProvider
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
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.facebook.services
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.facebook.services
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~Efbmrn_WjbunNkXDj8AMiQ==/com.facebook.services-u2fPzzgqx3X5t2eZXKEMzg== .` and decompile using `jadx -d out com.facebook.services.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.facebook.services` or shared UID `10105`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s services:V`
