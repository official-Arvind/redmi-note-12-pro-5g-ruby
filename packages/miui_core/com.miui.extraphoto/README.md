# `com.miui.extraphoto`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Extraphoto functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.extraphoto`
- **Application UID / AppID**: `10132`
- **Installation Path**: `/product/priv-app/ExtraPhotoGlobal/ExtraPhotoGlobal.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.8.7.1.0-global` (`108070100`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.gallery`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `6` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .autocrop.AutoCropActivity
- .docphoto.document.DocPhotoActivity
- .docphoto.document.DocPhotoPostProcessingActivity
- .docphoto.idcard.IDCardPhotoPostProcessingActivity
- .motionphoto.MotionPhotoActivity
- .refocus.RefocusActivity
```

### Content Providers
```
- .AccessProvider
- com.google.firebase.provider.FirebaseInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.extraphoto.permission.EXTRA_PHOTO` | `normal` |

### Granted Runtime Permissions
```
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_MEDIA_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.google.android.gms.measurement.AppMeasurementReceiver
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system_ext/framework/gson.jar`, `libOpenCL.so`, `libmialgo_utils.so`, `libmialgo_ai_vision.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.extraphoto
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.extraphoto
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/ExtraPhotoGlobal/ExtraPhotoGlobal.apk .` and decompile using `jadx -d out com.miui.extraphoto.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.extraphoto` or shared UID `10132`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s extraphoto:V`
