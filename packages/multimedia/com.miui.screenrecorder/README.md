# `com.miui.screenrecorder`

> **Category**: `multimedia` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS media subsystem component for audio/video processing and Screenrecorder services.

- **Package Identifier**: `com.miui.screenrecorder`
- **Application UID / AppID**: `10282`
- **Installation Path**: `/data/app/~~UmxZjfDm5uAMySnqZq3G4Q==/com.miui.screenrecorder-9mKiM-4daHZrwUhEaVOB-g==`
- **Primary CPU Architecture**: `null`
- **Version String**: `4.15.2.9.1` (`41502091`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `No`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .activity.NativePermissionRequestActivity
- .activity.ScreenRecorderSettingActivity
- .activity.ScreenRecorderSettingActivity2
```

### Background & IPC Services
```
- .backup.SettingsCloudBackupService
- .service.MiuiScreenRecorderCoreService
- .service.QuickService
- .service.RecorderService
```

### Broadcast Receivers
```
- .receiver.LanguageReceiver
```

### Content Providers
```
- .data.ScreenRecorderProvider
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Install Permissions
```
- android.permission.WRITE_SETTINGS: granted=true
- android.permission.MODIFY_AUDIO_SETTINGS: granted=true
- android.permission.SYSTEM_ALERT_WINDOW: granted=true
- android.permission.INTERNAL_SYSTEM_WINDOW: granted=true
- android.permission.FOREGROUND_SERVICE: granted=true
- android.permission.BLUETOOTH: granted=true
- android.permission.WRITE_MEDIA_STORAGE: granted=true
- android.permission.ACCESS_SURFACE_FLINGER: granted=true
- android.permission.INTERNET: granted=true
- android.permission.SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE: granted=true
- android.permission.CAPTURE_VOICE_COMMUNICATION_OUTPUT: granted=true
- android.permission.MOUNT_UNMOUNT_FILESYSTEMS: granted=true
- android.permission.WRITE_SECURE_SETTINGS: granted=true
- android.permission.READ_PRIVILEGED_PHONE_STATE: granted=true
- android.permission.MANAGE_USERS: granted=true
... and 12 more install permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.screenrecorder
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.screenrecorder
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~UmxZjfDm5uAMySnqZq3G4Q==/com.miui.screenrecorder-9mKiM-4daHZrwUhEaVOB-g== .` and decompile using `jadx -d out com.miui.screenrecorder.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.screenrecorder` or shared UID `10282`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s screenrecorder:V`
