> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`19,966` classes, `127,851` methods, `0` native libs)

# `com.android.providers.downloads.ui`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Ui support services.

- **Package Identifier**: `com.android.providers.downloads.ui`
- **Application UID / AppID**: `10092`
- **Shared User Setting**: `SharedUserSetting{d82aed5 android.media/10092}`
- **Installation Path**: `/product/priv-app/DownloadProviderUi/DownloadProviderUi.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `24.09.06.106` (`240906106`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.htmlviewer, com.facebook.katana, com.android.chrome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `8` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .DownloadList
- .activity.DownloadListEntry
- .activity.InterDownloadTaskDetailActivity
- .activity.ViewDownloadsActivity
```

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- miui.settings.commonlib.ApplicationReceiverStub
```

### Content Providers
```
- .activity.ViewDownloadsActivity
- .app.SettingSearchContentProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.my.target.common.MyTargetContentProvider
- com.squareup.picasso.PicassoProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.miui.core`, `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.providers.downloads.ui
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.providers.downloads.ui
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/DownloadProviderUi/DownloadProviderUi.apk .` and decompile using `jadx -d out com.android.providers.downloads.ui.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.providers.downloads.ui` or shared UID `10092`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s ui:V`
