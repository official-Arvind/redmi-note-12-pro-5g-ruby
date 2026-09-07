# `com.google.android.photopicker`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `37` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Photopicker runtime components.

- **Package Identifier**: `com.google.android.photopicker`
- **Application UID / AppID**: `10260`
- **Installation Path**: `/apex/com.android.mediaprovider/priv-app/PhotopickerGoogle@372733600/PhotopickerGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `17` (`37`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.photopicker.MainActivity
- com.android.photopicker.PhotopickerGetContentActivity
- com.android.photopicker.PhotopickerUserSelectActivity
```

### Background & IPC Services
```
- com.android.photopicker.core.embedded.EmbeddedService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.photopicker.PhotopickerDeviceConfigReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.photopicker.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.providers.media.permission.MANAGE_CLOUD_MEDIA_PROVIDERS: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.INTERACT_ACROSS_USERS: granted=true
- com.android.photopicker.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.QUERY_ALL_PACKAGES: granted=true
- android.permission.READ_DEVICE_CONFIG: granted=true
- android.permission.WAKE_LOCK: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.photopicker
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.photopicker
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /apex/com.android.mediaprovider/priv-app/PhotopickerGoogle@372733600/PhotopickerGoogle.apk .` and decompile using `jadx -d out com.google.android.photopicker.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.photopicker` or shared UID `10260`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s photopicker:V`
