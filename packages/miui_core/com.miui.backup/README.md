> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`11,523` classes, `105,792` methods, `0` native libs)

# `com.miui.backup`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Backup functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.backup`
- **Application UID / AppID**: `6100`
- **Shared User Setting**: `SharedUserSetting{b2df6ef android.uid.backup/6100}`
- **Installation Path**: `/data/app/~~RCdLS50xXshO3Wl3d9487A==/com.miui.backup-rclUNai-T-GYvPBHBfy8rQ==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `6.5.5.9-OS2` (`6559`)
- **SDK Compatibility**: Min SDK `21` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .local.LocalHomeActivity
- .pc.PCBackupActivity
- .settings.MoreSettingsActivity
- .usb.UsbHomeActivity
```

### Background & IPC Services
```
- .service.MiAsistService
```

### Broadcast Receivers
```
- .auto.AutoBackupReceiver
```

### Content Providers
```
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.BACKUP_PROXY` | `signature|privileged` |
| `miui.permission.BACKUP_FILE_SERVER` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.backup
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.backup
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~RCdLS50xXshO3Wl3d9487A==/com.miui.backup-rclUNai-T-GYvPBHBfy8rQ==/base.apk .` and decompile using `jadx -d out com.miui.backup.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.backup` or shared UID `6100`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s backup:V`
