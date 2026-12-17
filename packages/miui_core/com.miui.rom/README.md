> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.miui.rom`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Rom functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.rom`
- **Application UID / AppID**: `10084`
- **Installation Path**: `/system_ext/framework/framework-ext-res/framework-ext-res.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.11.0.0` (`1110000`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM PERSISTENT ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.mishare.app.activity.MiPrintControlActivity
```

### Content Providers
```
- miui.stepcounter.StepProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.SystemUI.permission.TIGGER_TOGGLE` | `signature|privileged` |
| `com.android.systemui.permission.NOTIFICATION` | `signature|privileged` |
| `android.permission.MANAGE_LOCATION_POLICY` | `signature|privileged` |
| `android.permission.LOCATION_POLICY_INTERNAL` | `signature|privileged` |
| `com.xiaomi.permission.ACCESS_WIFI` | `signature` |
| `com.miui.permission.MANAGE_SMS_INTERCEPT` | `signature|privileged` |
| `miui.os.permisson.INIT_MIUI_ENVIRONMENT` | `signature` |
| `com.miui.permission.MANAGE_BOOT_TIME` | `signature|privileged` |
| `com.miui.permission.FIREWALL` | `signature|privileged` |
| `com.miui.enterprise.permission.ACCESS_ENTERPRISE_API` | `normal` |
| `com.miui.enterprise.permission.ACTIVE_ENTERPRISE_MODE` | `signature|privileged` |
| `miui.car.permission.MI_CARLINK_STATUS` | `signature|privileged` |
| `miui.car.permission.MI_CARLINK_ROTATION_STATUS` | `signature|privileged` |
| `miui.car.permission.MI_CARLINK_THIRD_APP_PROCESS_STATUS` | `signature|privileged` |
| `com.miui.aiinput.permission.AI_INPUT_INFORMATION` | `signature|privileged` |
| `com.miui.permission.VIDEO_INFORMATION` | `normal` |
| `com.miui.permission.REFRESH_RATE` | `signature|privileged` |
| `com.miui.permission.UPDATE_RESTRICT_DATA` | `signature|privileged` |
| `com.xiaomi.permission.SEND_PUSH` | `signature` |
| `com.miui.permission.HANG_UP_CHANGED` | `signature|privileged` |
| *... and 11 more* | *...* |

### Install Permissions
```
- miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO: granted=true
- com.miui.zman.permission.SECURITY_SHARE: granted=true
- miui.permission.WRITE_STEPS: granted=true
- com.xiaomi.aicr.permission.OPEN_CAPABILITY_INTERFACE: granted=true
- com.miui.analytics.onetrack.TRACK_EVENT: granted=true
- miui.permission.READ_STEPS: granted=true
- android.permission.SCHEDULE_EXACT_ALARM: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.rom
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.rom
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/framework/framework-ext-res/framework-ext-res.apk .` and decompile using `jadx -d out com.miui.rom.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.rom` or shared UID `10084`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s rom:V`
