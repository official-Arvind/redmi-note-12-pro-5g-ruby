> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,119` classes, `12,416` methods, `0` native libs)

# `com.facebook.system`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing System support services.

- **Package Identifier**: `com.facebook.system`
- **Application UID / AppID**: `10103`
- **Installation Path**: `/data/app/~~oAkMzbxh53r_t7ckp4SuSw==/com.facebook.system-6vFa_3i9yoPampRppZz3LA==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `141.0.76` (`1115698525`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.appmanager, com.facebook.services, com.facebook.system, com.meta.attribution, com.facebook.stub, com.facebook.katana.stub, com.facebook.lite.stub, com.facebook.mlite.stub...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `6` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.facebook.oxygen.installer.crashhandler.CrashRedirectActivity
- com.facebook.oxygen.installer.ui.AppDetailsActivity
```

### Background & IPC Services
```
- com.facebook.secure.packagefinder.PackageFinderService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.facebook.oxygen.installer.metamorph.service.MetamorphBootReceiver
- com.facebook.oxygen.installer.storage.PeriodicCleanupReceiver
- com.facebook.oxygen.installer.storage.StorageLowReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.facebook.oxygen.installer.api.AppManagerApiProvider
- com.facebook.oxygen.installer.api.StubApiProvider
- com.facebook.oxygen.installer.audit.provider.InstallerAuditDataApiProvider
- com.facebook.oxygen.installer.metamorph.service.InstallerApiProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.facebook.system.ACCESS` | `signature` |
| `com.facebook.system.stub.ENABLE_APPMANAGER` | `normal` |
| `com.facebook.system.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.REAL_GET_TASKS: granted=true
- android.permission.INSTALL_PACKAGES: granted=true
- android.permission.CHANGE_COMPONENT_ENABLED_STATE: granted=true
- android.permission.FOREGROUND_SERVICE: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.GET_TASKS: granted=true
- com.facebook.system.ACCESS: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- com.facebook.system.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.WAKE_LOCK: granted=true
- android.permission.DELETE_PACKAGES: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.facebook.system
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.facebook.system
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~oAkMzbxh53r_t7ckp4SuSw==/com.facebook.system-6vFa_3i9yoPampRppZz3LA==/base.apk .` and decompile using `jadx -d out com.facebook.system.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.facebook.system` or shared UID `10103`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s system:V`
