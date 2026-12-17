> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`82` classes, `1,035` methods, `0` native libs)

# `com.android.providers.calendar`

> **Category**: `hyperos_apps` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Calendar capabilities.

- **Package Identifier**: `com.android.providers.calendar`
- **Application UID / AppID**: `10087`
- **Shared User Setting**: `SharedUserSetting{724bfe1 android.uid.calendar/10087}`
- **Installation Path**: `/system/priv-app/CalendarProvider/CalendarProvider.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `13.0.1.2` (`13000102`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CalendarDebug
- .CalendarDebugActivity
```

### Broadcast Receivers
```
- .CalendarDebugReceiver
- .CalendarProviderBroadcastReceiver
- .CalendarReceiver
- .CalendarUpgradeReceiver
```

### Content Providers
```
- .CalendarProvider2
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`
- **Library File Dependencies**: `/system/framework/android.test.base.jar`, `/system/framework/android.test.mock.jar`, `/system/framework/android.test.runner.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.providers.calendar
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.providers.calendar
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/CalendarProvider/CalendarProvider.apk .` and decompile using `jadx -d out com.android.providers.calendar.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.providers.calendar` or shared UID `10087`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s calendar:V`
