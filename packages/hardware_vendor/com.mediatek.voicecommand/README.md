> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`109` classes, `1,673` methods, `2` native libs)

# `com.mediatek.voicecommand`

> **Category**: `hardware_vendor` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek MT6877 chipset hardware abstraction and vendor daemon for Voicecommand control.

- **Package Identifier**: `com.mediatek.voicecommand`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/priv-app/VoiceCommand/VoiceCommand.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.0` (`1`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `5` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .ui.settings.VoiceUiAvailableLanguageActivity
- .ui.settings.VoiceUiCommandPlayActivity
- .ui.settings.VoiceUiSettingsActivity
- .ui.settings.VoiceWakeupInteractionActivity
- .ui.unlock.PswPreviewActivity
```

### Background & IPC Services
```
- .service.VoiceCommandManagerService
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mediatek.permission.USE_VOICE_COMMAND_SERVICE` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek.voicecommand
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek.voicecommand
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/VoiceCommand/VoiceCommand.apk .` and decompile using `jadx -d out com.mediatek.voicecommand.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek.voicecommand` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s voicecommand:V`
