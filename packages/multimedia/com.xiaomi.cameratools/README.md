> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,708` classes, `17,065` methods, `18` native libs)

# `com.xiaomi.cameratools`

> **Category**: `multimedia` | **Partition**: `product` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS media subsystem component for audio/video processing and Cameratools services.

- **Package Identifier**: `com.xiaomi.cameratools`
- **Application UID / AppID**: `10170`
- **Installation Path**: `/product/app/CameraTools_beta/CameraTools_beta.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `24.01.08.0` (`2401080`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .calibration.CalibrationCheckActivity
- .otp.OtpWriter
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `libOpenCL.so`, `libmialgo_ai_vision.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.cameratools
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.cameratools
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/CameraTools_beta/CameraTools_beta.apk .` and decompile using `jadx -d out com.xiaomi.cameratools.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.cameratools` or shared UID `10170`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s cameratools:V`
