> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,924` classes, `20,386` methods, `0` native libs)

# `com.miui.accessibility`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Accessibility functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.accessibility`
- **Application UID / AppID**: `10140`
- **Installation Path**: `/data/app/~~AuI5LCwFmBO7O9Dy4s_Ynw==/com.miui.accessibility-2N2uzMQRHQyVAGeirowQDw==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `V0.5.1.GL` (`225031420`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .simultaneous.interpretation.TransparentActivity
- .simultaneous.interpretation.translate.VoiceTranslateSettings
- .simultaneous.interpretation.ui.fullscreen.FullScreenActivity
- .simultaneous.interpretation.ui.fullscreen.SiSettingsActivity
```

### Background & IPC Services
```
- .simultaneous.interpretation.TransparentService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .simultaneous.interpretation.TranslateStateProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.accessibility.permission.ACCESS_SI` | `signature|privileged` |
| `com.miui.accessibility.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.accessibility
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.accessibility
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~AuI5LCwFmBO7O9Dy4s_Ynw==/com.miui.accessibility-2N2uzMQRHQyVAGeirowQDw==/base.apk .` and decompile using `jadx -d out com.miui.accessibility.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.accessibility` or shared UID `10140`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s accessibility:V`
