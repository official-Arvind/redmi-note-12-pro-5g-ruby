> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`11` classes, `258` methods, `0` native libs)

# `com.android.externalstorage`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Externalstorage support services.

- **Package Identifier**: `com.android.externalstorage`
- **Application UID / AppID**: `10091`
- **Installation Path**: `/system/priv-app/ExternalStorageProvider/ExternalStorageProvider.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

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
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .MountReceiver
```

### Content Providers
```
- .ExternalStorageProvider
- .TestDocumentsProvider
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.externalstorage
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.externalstorage
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/ExternalStorageProvider/ExternalStorageProvider.apk .` and decompile using `jadx -d out com.android.externalstorage.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.externalstorage` or shared UID `10091`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s externalstorage:V`
