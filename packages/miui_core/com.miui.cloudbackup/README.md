# `com.miui.cloudbackup`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Cloudbackup functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.cloudbackup`
- **Application UID / AppID**: `10142`
- **Installation Path**: `/product/priv-app/MIUICloudBackupGlobal/MIUICloudBackupGlobal.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.12.1.6.25.0` (`1120106250`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `7` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ui.CloudBackupDetailActivity
- .ui.ManageSpaceActivity
- .ui.ProvisionRestoreActivity
- .ui.SystemRestoreActivity
```

### Background & IPC Services
```
- .miuisettings.SettingsBackupDebugService
```

### Broadcast Receivers
```
- .receiver.AccountChangedReceiver
- .receiver.AppDataRecordDumpReceiver
- .receiver.BootCompletedOrLauncherReadyReceiver
- .receiver.CreateShortcutReceiver
- .receiver.MemberStatusUpdateReceiver
- .receiver.RestoreControlReceiver
- .receiver.SyncStatusReceiver
```

### Content Providers
```
- .provider.CloudBackupProvider
- .provider.RestoreAppStorage
- com.miui.bugreport.logprovider.DumpLogProvider
- miui.cloud.common.DumpFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.cloudbackup.permission.RESTORE_SESSION_RECEIVER` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- enabledComponents:
- com.miui.cloudbackup.receiver.BootCompletedOrLauncherReadyReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.cloudbackup
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.cloudbackup
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/MIUICloudBackupGlobal/MIUICloudBackupGlobal.apk .` and decompile using `jadx -d out com.miui.cloudbackup.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.cloudbackup` or shared UID `10142`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s cloudbackup:V`
