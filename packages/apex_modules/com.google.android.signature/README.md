# `com.google.android.signature`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `37` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Signature runtime components.

- **Package Identifier**: `com.google.android.signature`
- **Application UID / AppID**: `10289`
- **Installation Path**: `/apex/com.android.mediaprovider/priv-app/SignatureGoogle@372733600/SignatureGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `17` (`37`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.signature.ui.picker.SignaturePickerActivity
- com.android.signature.ui.settings.SettingsActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.signature.provider.SignatureProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.signature.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.signature.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.signature
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.signature
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /apex/com.android.mediaprovider/priv-app/SignatureGoogle@372733600/SignatureGoogle.apk .` and decompile using `jadx -d out com.google.android.signature.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.signature` or shared UID `10289`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s signature:V`
