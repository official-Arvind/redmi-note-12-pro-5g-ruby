> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,190` classes, `24,984` methods, `0` native libs)

# `com.android.traceur`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Traceur support services.

- **Package Identifier**: `com.android.traceur`
- **Application UID / AppID**: `10120`
- **Installation Path**: `/system/app/Traceur/Traceur.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.0` (`2`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .MainActivity
- .MainTvActivity
```

### Background & IPC Services
```
- .QsService
```

### Broadcast Receivers
```
- .AppReceiver
- .CamReceiver
- .Receiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .SearchProvider
- .StorageProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.traceur.DUMP_TRACE` | `signature|privileged` |
| `com.android.traceur.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- disabledComponents:
- com.android.traceur.QsService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.traceur
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.traceur
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/Traceur/Traceur.apk .` and decompile using `jadx -d out com.android.traceur.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.traceur` or shared UID `10120`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s traceur:V`
