> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,776` classes, `49,443` methods, `0` native libs)

# `com.mediatek.ims`

> **Category**: `hardware_vendor` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek IP Multimedia Subsystem daemon providing VoLTE, VoNR (5G Voice), and ViLTE call management.

- **Package Identifier**: `com.mediatek.ims`
- **Application UID / AppID**: `1001`
- **Shared User Setting**: `SharedUserSetting{7a094f6 android.uid.phone/1001}`
- **Installation Path**: `/system_ext/priv-app/ImsService/ImsService.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- .ImsARCallService
- .MtkDynamicImsService
```

### Broadcast Receivers
```
- .ImsKeeperReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mediatek.ims.config.provider.PERMISSION.READ` | `signature|privileged` |
| `com.mediatek.ims.config.provider.PERMISSION.WRITE` | `signature|privileged` |
| `com.mediatek.permission.READ_LTE_MESSAGE_WAITING_INDICATION` | `signature|privileged` |
| `com.mediatek.permission.IMS_ERR_NOTIFICATION` | `signature|privileged` |
| `com.newcall.permission.BIND_ARCALL_SERVICE` | `normal` |
| `androidx.legacy.coreutils.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.mediatek.ims.oemplugin`, `com.mediatek.ims.plugin`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek.ims
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek.ims
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/ImsService/ImsService.apk .` and decompile using `jadx -d out com.mediatek.ims.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek.ims` or shared UID `1001`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s ims:V`
