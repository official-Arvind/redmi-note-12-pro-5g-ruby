> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,503` classes, `69,137` methods, `0` native libs)

# `com.android.htmlviewer`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Htmlviewer support services.

- **Package Identifier**: `com.android.htmlviewer`
- **Application UID / AppID**: `10095`
- **Installation Path**: `/system/priv-app/HTMLViewer/HTMLViewer.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `7` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .HTMLViewerActivity
- .PreInstalledApplicationViewer
- com.android.settings.SettingsSafetyLegalActivity
- com.android.settings.wifi.openwifi.OpenWifiLogin
- com.android.settings.wifi.passpointwifi.PasspointWifiLogin
- com.miui.system.LicenseActivity
- com.miui.system.PolicyActivity
```

### Background & IPC Services
```
- com.android.settings.services.MemoryOptimizationService
- com.android.settings.services.MiuiDeviceInfoService
- com.android.settings.services.RemoteRequestService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.settings.cloud.CloudControlBootCompletedReceiver
- com.android.settings.cloud.released.UpdateReleaseDataReceive
- com.android.settings.wifi.openwifi.CaptivePortalReceiver
- com.android.settings.wifi.openwifi.OpenWifiReceiver
- com.android.settings.wifi.passpointwifi.PasspointRegisterReceiver
- miui.settings.commonlib.ApplicationReceiverStub
```

### Content Providers
```
- .HTMLViewerActivity
- androidx.startup.InitializationProvider
- com.android.settings.cloud.CloudSettingsProvider
- com.android.settings.search.provider.SettingsGlobalSearchProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.setting.permission.GLOBAL_SEARCH` | `signature|privileged` |
| `com.android.settings.MIUI_ACCESSIBILITY_RESTART` | `signature|privileged` |
| `com.android.settings.permission.CLOUD_SETTINGS_PROVIDER` | `signature|privileged` |
| `androidx.legacy.v4.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.core.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.emoji2.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.htmlviewer
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.htmlviewer
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/HTMLViewer/HTMLViewer.apk .` and decompile using `jadx -d out com.android.htmlviewer.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.htmlviewer` or shared UID `10095`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s htmlviewer:V`
