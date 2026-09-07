# `com.google.android.cellbroadcastreceiver`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `37` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Cellbroadcastreceiver runtime components.

- **Package Identifier**: `com.google.android.cellbroadcastreceiver`
- **Application UID / AppID**: `10263`
- **Installation Path**: `/apex/com.android.cellbroadcast/priv-app/GoogleCellBroadcastApp@372733500/GoogleCellBroadcastApp.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `R-initial` (`300000000`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.cellbroadcastreceiver.CellBroadcastAlertDialog
- com.android.cellbroadcastreceiver.CellBroadcastListActivity
- com.android.cellbroadcastreceiver.CellBroadcastListLauncherActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.cellbroadcastreceiver.CellBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.cellbroadcastreceiver.CellBroadcastContentProvider
- com.android.cellbroadcastreceiver.CellBroadcastSearchIndexableProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.cellbroadcastreceiver.module.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.RECEIVE_SMS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_CONNECT: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.READ_CELL_BROADCASTS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.android.cellbroadcastreceiver.CellBroadcastListLauncherActivity
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.cellbroadcastreceiver
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.cellbroadcastreceiver
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /apex/com.android.cellbroadcast/priv-app/GoogleCellBroadcastApp@372733500/GoogleCellBroadcastApp.apk .` and decompile using `jadx -d out com.google.android.cellbroadcastreceiver.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.cellbroadcastreceiver` or shared UID `10263`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s cellbroadcastreceiver:V`
