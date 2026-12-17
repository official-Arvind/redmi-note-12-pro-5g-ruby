> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`6,144` classes, `49,969` methods, `2` native libs)

# `com.miui.misound`

> **Category**: `multimedia` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS media subsystem component for audio/video processing and Misound services.

- **Package Identifier**: `com.miui.misound`
- **Application UID / AppID**: `10191`
- **Installation Path**: `/product/app/MiSound/MiSound.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.0` (`250228`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `20` | `Exported/Internal UI` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CustomizedSoundActivity
- .DiracEqualizer
- .HeadsetCalibrateActivity
- .HeadsetModeSettingsActivity
- .HeadsetSettingsActivity
- .HeadsetTypeSelectionActivity
- .dolby.DolbyEqActivity
- .mihearingassist.MiHearingAssistActivity
- .mihearingassist.TransmissionExitConfirmActivity
- .playervolume.SoundAssistActivity
- .soundid.EarCanalCompleteActivity
- .soundid.EarCanalScanActivity
- .soundid.HeadsetSoundIdActivity
- .soundid.PersonalSoundIdListActivity
- .soundid.SelectMusicForSoundIdActivity
... and 5 more activities.
```

### Background & IPC Services
```
- .hearingprotection.ChildHearingProtectionService
- .hearingprotection.HearingProtectionService
- .mihearingassist.HearingAssistService
- .playervolume.VolumeUIService
- .soundid.UpdateSoundIdService
```

### Broadcast Receivers
```
- .soundid.receiver.BTChangeStaticBroadCastReceiver
```

### Content Providers
```
- .MisoundSettingsSearchProvider
- .database.AppVolumeProvider
- .provider.ActionProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.permission.HEAR_PROTECT_SERVICE` | `signature|privileged` |
| `com.miui.permission.CHILD_PROTECT_SERVICE` | `signature|privileged` |
| `com.xiaomi.permission.AUDOO_ROUTE_CHOOSER` | `normal` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_CONNECT: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.core`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.misound
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.misound
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MiSound/MiSound.apk .` and decompile using `jadx -d out com.miui.misound.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.misound` or shared UID `10191`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s misound:V`
