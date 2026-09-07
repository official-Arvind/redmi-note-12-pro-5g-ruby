# `com.facebook.system`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing System support services.

- **Package Identifier**: `com.facebook.system`
- **Application UID / AppID**: `10104`
- **Installation Path**: `/data/app/~~ZRQfKY1bmCly-QQTALoWcQ==/com.facebook.system-6qNtzNuh1ZVrfA7prDhweg==`
- **Primary CPU Architecture**: `null`
- **Version String**: `135.0.32` (`1005722180`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.appmanager, com.facebook.services, com.facebook.system, com.meta.attribution, com.facebook.stub, com.facebook.katana.stub, com.facebook.lite.stub, com.facebook.mlite.stub...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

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
- com.facebook.oxygen.installer.storage.PeriodicCleanupReceiver
- com.facebook.oxygen.installer.storage.StorageLowReceiver
```

### Content Providers
```
- com.facebook.oxygen.installer.api.AppManagerApiProvider
- com.facebook.oxygen.installer.api.StubApiProvider
- com.facebook.oxygen.installer.audit.provider.InstallerAuditDataApiProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.facebook.system.ACCESS` | `signature` |
| `com.facebook.system.stub.ENABLE_APPMANAGER` | `normal` |

### Install Permissions
```
- android.permission.REAL_GET_TASKS: granted=true
- android.permission.INSTALL_PACKAGES: granted=true
- android.permission.CHANGE_COMPONENT_ENABLED_STATE: granted=true
- android.permission.GET_TASKS: granted=true
- com.facebook.system.ACCESS: granted=true
- android.permission.DELETE_PACKAGES: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.facebook.system
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.facebook.system
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~ZRQfKY1bmCly-QQTALoWcQ==/com.facebook.system-6qNtzNuh1ZVrfA7prDhweg== .` and decompile using `jadx -d out com.facebook.system.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.facebook.system` or shared UID `10104`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s system:V`
