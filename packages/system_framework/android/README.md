> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `android`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Android 14 / HyperOS core framework package providing Android support services.

- **Package Identifier**: `android`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system/framework/framework-res.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM PERSISTENT ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `15` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.internal.accessibility.dialog.AccessibilityButtonChooserActivity
- com.android.internal.accessibility.dialog.AccessibilityShortcutChooserActivity
- com.android.internal.app.ConfirmUserCreationActivity
- com.android.internal.app.MiuiChooserActivity
- com.android.internal.app.MiuiResolverActivity
- com.android.internal.app.ShutdownActivity
- com.android.internal.app.SystemUserHomeActivity
```

### Background & IPC Services
```
- .service.selectiontoolbar.DefaultSelectionToolbarRenderService
- com.android.server.companion.datatransfer.contextsync.CallMetadataSyncConnectionService
- com.android.server.companion.datatransfer.contextsync.CallMetadataSyncInCallService
- com.android.server.pm.PackageManagerShellCommandDataLoader
```

### Broadcast Receivers
```
- com.android.server.BootReceiver
- com.android.server.MasterClearReceiver
- com.android.server.WallpaperUpdateReceiver
- com.android.server.updates.ApnDbInstallReceiver
- com.android.server.updates.CarrierIdInstallReceiver
- com.android.server.updates.CarrierProvisioningUrlsInstallReceiver
- com.android.server.updates.CertPinInstallReceiver
- com.android.server.updates.CertificateTransparencyLogInstallReceiver
- com.android.server.updates.ConversationActionsInstallReceiver
- com.android.server.updates.EmergencyNumberDbInstallReceiver
- com.android.server.updates.IntentFirewallInstallReceiver
- com.android.server.updates.LangIdInstallReceiver
- com.android.server.updates.NetworkWatchlistInstallReceiver
- com.android.server.updates.SmartSelectionInstallReceiver
- com.android.server.updates.SmsShortCodesInstallReceiver
```

### Content Providers
```
- com.android.internal.app.MiuiResolverActivity
- com.android.server.textclassifier.IconsContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.READ_CONTACTS` | `dangerous` |
| `android.permission.WRITE_CONTACTS` | `dangerous` |
| `android.permission.SET_DEFAULT_ACCOUNT_FOR_CONTACTS` | `internal|role` |
| `android.permission.READ_CALENDAR` | `dangerous` |
| `android.permission.WRITE_CALENDAR` | `dangerous` |
| `android.permission.ACCESS_MESSAGES_ON_ICC` | `signature` |
| `android.permission.SEND_SMS` | `dangerous, COSTS_MONEY` |
| `android.permission.RECEIVE_SMS` | `dangerous` |
| `android.permission.READ_SMS` | `dangerous` |
| `android.permission.RECEIVE_WAP_PUSH` | `dangerous` |
| `android.permission.RECEIVE_MMS` | `dangerous` |
| `android.permission.BIND_CELL_BROADCAST_SERVICE` | `signature` |
| `android.permission.READ_CELL_BROADCASTS` | `dangerous` |
| `android.permission.SATELLITE_COMMUNICATION` | `signature|privileged|role` |
| `android.permission.READ_EXTERNAL_STORAGE` | `dangerous` |
| `android.permission.READ_MEDIA_AUDIO` | `dangerous` |
| `android.permission.READ_MEDIA_VIDEO` | `dangerous` |
| `android.permission.READ_MEDIA_IMAGES` | `dangerous` |
| `android.permission.READ_MEDIA_VISUAL_USER_SELECTED` | `dangerous` |
| `android.permission.WRITE_EXTERNAL_STORAGE` | `dangerous` |
| *... and 891 more* | *...* |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core Android OS component. Device will fail to boot or SystemUI will continually crash.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 android
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable android
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/framework/framework-res.apk .` and decompile using `jadx -d out android.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `android` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s android:V`
