> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`6,584` classes, `58,661` methods, `22` native libs)

# `com.android.nfc`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Nfc support services.

- **Package Identifier**: `com.android.nfc`
- **Application UID / AppID**: `1027`
- **Shared User Setting**: `SharedUserSetting{c742c8f android.uid.nfc/1027}`
- **Installation Path**: `/system/app/Nfc_st/Nfc_st.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .BeamShareActivity
```

### Background & IPC Services
```
- .cardemulation.ESEWalletDummyService
- .cardemulation.SIMWalletDummyService
```

### Broadcast Receivers
```
- .NfcBootCompletedReceiver
- .st.NfcSimStateObserver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.nfc.permission.HCI_EVENT` | `signature|privileged` |
| `com.miui.nfc.permission.SEND_HCI_EVENT` | `signature|privileged` |
| `com.android.nfc.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system/framework/com.st.android.nfc_extensions.jar`, `/system/framework/com.xiaomi.nfc.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.nfc
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.nfc
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/Nfc_st/Nfc_st.apk .` and decompile using `jadx -d out com.android.nfc.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.nfc` or shared UID `1027`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s nfc:V`
