> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`18,492` classes, `150,992` methods, `2` native libs)

# `com.xiaomi.mirror`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Mirror functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.mirror`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/priv-app/MirrorOS2Global/MirrorOS2Global.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `global-16.00.30.3` (`160030`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.mi_connect_service`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .search.MirrorSearchActivity
```

### Background & IPC Services
```
- .distdata.NotifyService
- .idm.IDMNotifyService
```

### Broadcast Receivers
```
- .GeneralReceiver
- .PkgReplaceReceiver
- .device.AccountChangedReceiver
```

### Content Providers
```
- .provider.CallProvider
- .provider.RemoteProvider
- .search.MirrorSearchProvider
- .settings.SettingsPageSearchProvider
- androidx.core.content.FileProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.continuity.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.mirror.permission.MIRROR_DEVICE_CHANGED` | `signature|privileged` |
| `com.xiaomi.mirror.permission.CONTROL_DOWNLOAD_DIALOG` | `signature|privileged` |
| `com.xiaomi.mirror.permission.MIRROR_PIN_APP_CHANGED` | `signature|privileged` |
| `com.xiaomi.mirror.permission.RECEIVE_REMOTE_BROADCAST` | `signature|privileged` |
| `com.xiaomi.mirror.permission.SEND_REMOTE_BROADCAST` | `signature|privileged` |
| `com.xiaomi.mirror.permission.MIRROR_CUSTOM_STATE` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.mirror
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.mirror
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MirrorOS2Global/MirrorOS2Global.apk .` and decompile using `jadx -d out com.xiaomi.mirror.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.mirror` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mirror:V`
