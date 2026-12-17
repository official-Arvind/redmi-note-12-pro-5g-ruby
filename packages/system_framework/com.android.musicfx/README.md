> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`22` classes, `353` methods, `0` native libs)

# `com.android.musicfx`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Musicfx support services.

- **Package Identifier**: `com.android.musicfx`
- **Application UID / AppID**: `10099`
- **Installation Path**: `/system/priv-app/MusicFX/MusicFX.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.4` (`10400`)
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
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .ActivityMusic
- .Compatibility$Redirector
```

### Broadcast Receivers
```
- .Compatibility$Receiver
- .ControlPanelReceiver
```

## 4. Permissions Architecture

### Install Permissions
```
- android.permission.MODIFY_AUDIO_SETTINGS: granted=true
- android.permission.CHANGE_COMPONENT_ENABLED_STATE: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.musicfx
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.musicfx
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/MusicFX/MusicFX.apk .` and decompile using `jadx -d out com.android.musicfx.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.musicfx` or shared UID `10099`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s musicfx:V`
