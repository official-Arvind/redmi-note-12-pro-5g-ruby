> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,283` classes, `52,915` methods, `4` native libs)

# `com.google.android.providers.media.module`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Module runtime components.

- **Package Identifier**: `com.google.android.providers.media.module`
- **Application UID / AppID**: `10244`
- **Installation Path**: `/apex/com.android.mediaprovider/priv-app/MediaProviderGoogle@351512220/MediaProviderGoogle.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15` (`35`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `35` (Android 14 / Upside Down Cake)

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
| **Activities** | `5` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `10` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.providers.media.CacheClearingActivity
- com.android.providers.media.photopicker.PhotoPickerActivity
- com.android.providers.media.photopicker.PhotoPickerGetContentActivity
- com.android.providers.media.photopicker.PhotoPickerSettingsActivity
- com.android.providers.media.photopicker.PhotoPickerUserSelectActivity
```

### Background & IPC Services
```
- com.android.providers.media.fuse.ExternalStorageServiceImpl
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.android.providers.media.MediaReceiver
- com.android.providers.media.MediaUpgradeReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.providers.media.MediaDocumentsProvider
- com.android.providers.media.MediaProvider
- com.android.providers.media.photopicker.PhotoPickerProvider
- com.android.providers.media.photopicker.RemoteVideoPreviewProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.providers.media.permission.ACCESS_MEDIA_OWNER_PACKAGE_NAME` | `normal` |
| `com.android.providers.media.permission.MANAGE_CLOUD_MEDIA_PROVIDERS` | `signature` |
| `com.android.providers.media.permission.BIND_MEDIA_COGNITION_SERVICE` | `signature` |
| `com.android.providers.media.permission.ACCESS_OEM_METADATA` | `signature|privileged` |
| `com.android.providers.media.permission.BIND_OEM_METADATA_SERVICE` | `signature` |
| `com.android.providers.media.module.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- enabledComponents:
- com.android.providers.media.photopicker.PhotoPickerSettingsActivity
- com.android.providers.media.photopicker.PhotoPickerGetContentActivity
- com.android.providers.media.photopicker.PhotoPickerUserSelectActivity
- com.android.providers.media.photopicker.PhotoPickerActivity
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.providers.media.module
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.providers.media.module
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.mediaprovider/priv-app/MediaProviderGoogle@351512220/MediaProviderGoogle.apk .` and decompile using `jadx -d out com.google.android.providers.media.module.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.providers.media.module` or shared UID `10244`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s module:V`
