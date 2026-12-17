> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,141` classes, `15,985` methods, `0` native libs)

# `com.android.intentresolver`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Intentresolver support services.

- **Package Identifier**: `com.android.intentresolver`
- **Application UID / AppID**: `10096`
- **Installation Path**: `/system/priv-app/IntentResolver/IntentResolver.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `2021-11` (`0`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ChooserActivity
```

### Broadcast Receivers
```
- .ChooserActivityReEnabler
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.intentresolver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.START_ACTIVITY_AS_CALLER: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.BIND_RESOLVER_RANKER_SERVICE: granted=true
- com.android.intentresolver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.INTERACT_ACROSS_USERS_FULL: granted=true
- android.permission.PACKAGE_USAGE_STATS: granted=true
- android.permission.MANAGE_APP_PREDICTIONS: granted=true
- android.permission.UNLIMITED_SHORTCUTS_API_CALLS: granted=true
- android.permission.MANAGE_USERS: granted=true
- android.permission.GET_ANY_PROVIDER_TYPE: granted=true
- android.permission.ACCESS_SHORTCUTS: granted=true
- android.permission.QUERY_CLONED_APPS: granted=true
- android.permission.SET_CLIP_SOURCE: granted=true
- android.permission.QUERY_ALL_PACKAGES: granted=true
- android.permission.READ_DEVICE_CONFIG: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.intentresolver
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.intentresolver
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/IntentResolver/IntentResolver.apk .` and decompile using `jadx -d out com.android.intentresolver.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.intentresolver` or shared UID `10096`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s intentresolver:V`
