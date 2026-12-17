> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,095` classes, `28,399` methods, `0` native libs)

# `com.lbe.security.miui`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Miui functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.lbe.security.miui`
- **Application UID / AppID**: `10220`
- **Installation Path**: `/system_ext/priv-app/AuthManager/AuthManager.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.8.4` (`184`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.lbe.security.modelocation.ModemLocationManagerActivity
- com.lbe.security.ui.RequestPermissionActivity
```

### Background & IPC Services
```
- com.lbe.security.service.SecurityService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.lbe.security.service.BootReceiver
- com.lbe.security.service.PermissionChangeRecevier
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.lbe.security.service.provider.AutoStartManagerProvider
- com.lbe.security.service.provider.PermissionManagerProvider
- com.lbe.security.service.su.SuContentProvider
- com.miui.storagepolicy.StoragePolicyProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.READ_AND_WIRTE_PERMISSION_MANAGER` | `signature|privileged` |
| `com.miui.securitycenter.permission.modem_location` | `dangerous` |
| `androidx.fragment.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- com.miui.securitycenter.permission.modem_location: granted=false, flags=[ USER_FIXED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.lbe.security.miui
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.lbe.security.miui
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/AuthManager/AuthManager.apk .` and decompile using `jadx -d out com.lbe.security.miui.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.lbe.security.miui` or shared UID `10220`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s miui:V`
