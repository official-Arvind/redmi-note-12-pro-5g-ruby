> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,122` classes, `43,269` methods, `1` native libs)

# `com.miui.guardprovider`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Guardprovider functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.guardprovider`
- **Application UID / AppID**: `10183`
- **Installation Path**: `/data/app/~~3oStey7u0Aj2WB6eTG4IaQ==/com.miui.guardprovider-YnPvDnW7qa2GMSV2ze0mXQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `3.0.1-20260708.1` (`301`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .manager.SecurityService
- .server.VirusScanService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .GuardProvider
- .server.db.VirusScanContentProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.guardprovider.permission.Guard_Provider` | `signature|privileged` |
| `com.miui.guardprovider.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.miui.guardprovider.permission.VirusScanNG` | `signature|privileged` |

### Install Permissions
```
- com.android.settings.permission.CLOUD_SETTINGS_PROVIDER: granted=true
- com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE: granted=true
- android.permission.MANAGE_EXTERNAL_STORAGE: granted=true
- com.miui.securitycenter.permission.ACCESS_SECURITY_CENTER_PROVIDER: granted=true
- miui.permission.READ_AND_WIRTE_PERMISSION_MANAGER: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.PEERS_MAC_ADDRESS: granted=true
- android.permission.ACCESS_ADSERVICES_AD_ID: granted=true
- android.permission.INTERNET: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- com.miui.guardprovider.permission.VirusScanNG: granted=true
- android.permission.ACCESS_MTP: granted=true
- android.permission.INTERACT_ACROSS_USERS: granted=true
- android.permission.ACCESS_ADSERVICES_ATTRIBUTION: granted=true
- com.miui.guardprovider.permission.Guard_Provider: granted=true
... and 4 more install permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.guardprovider
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.guardprovider
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~3oStey7u0Aj2WB6eTG4IaQ==/com.miui.guardprovider-YnPvDnW7qa2GMSV2ze0mXQ==/base.apk .` and decompile using `jadx -d out com.miui.guardprovider.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.guardprovider` or shared UID `10183`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s guardprovider:V`
