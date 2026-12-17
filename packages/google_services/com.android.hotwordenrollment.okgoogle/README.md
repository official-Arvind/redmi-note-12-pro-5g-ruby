> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`64` classes, `515` methods, `0` native libs)

# `com.android.hotwordenrollment.okgoogle`

> **Category**: `google_services` | **Partition**: `product` | **Target SDK**: `33` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Okgoogle integration on Android 14.

- **Package Identifier**: `com.android.hotwordenrollment.okgoogle`
- **Application UID / AppID**: `10135`
- **Installation Path**: `/product/priv-app/HotwordEnrollmentOKGoogleRISCV/HotwordEnrollmentOKGoogleRISCV.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- .EnrollmentForegroundIntentService
```

### Broadcast Receivers
```
- .EnrollmentDelegateReceiver
- .StartupReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.hotwordenrollment.okgoogle.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.hotwordenrollment.okgoogle.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.FOREGROUND_SERVICE: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.KEYPHRASE_ENROLLMENT_APPLICATION: granted=true
- android.permission.INTERACT_ACROSS_USERS: granted=true
- android.permission.WAKE_LOCK: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system_ext/framework/com.android.hotwordenrollment.common.util.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.hotwordenrollment.okgoogle
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.hotwordenrollment.okgoogle
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/HotwordEnrollmentOKGoogleRISCV/HotwordEnrollmentOKGoogleRISCV.apk .` and decompile using `jadx -d out com.android.hotwordenrollment.okgoogle.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.hotwordenrollment.okgoogle` or shared UID `10135`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s okgoogle:V`
