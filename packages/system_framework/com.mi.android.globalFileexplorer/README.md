# `com.mi.android.globalFileexplorer`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Globalfileexplorer support services.

- **Package Identifier**: `com.mi.android.globalFileexplorer`
- **Application UID / AppID**: `10183`
- **Installation Path**: `/product/app/MIUIFileExplorerGlobal/MIUIFileExplorerGlobal.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `V1-240037` (`20240037`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.katana, cn.wps.moffice_eng.xiaomi.lite`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `15` | `Exported/Internal UI` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `12` | `System Event Listeners` |
| **Content Providers** | `14` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.fileexplorer.FileExplorerTabActivity
- com.android.fileexplorer.MyAiActionActivity
- com.android.fileexplorer.activity.ExtractFileActivity
- com.android.fileexplorer.activity.FileActivity
- com.android.fileexplorer.activity.FileCategoryActivity
- com.android.fileexplorer.activity.PadWidgetChooseActivity
- com.android.fileexplorer.activity.PickAudioActivity
- com.android.fileexplorer.activity.PickFileActivity
- com.android.fileexplorer.activity.PickImageActivity
- com.android.fileexplorer.activity.PickPdfActivity
- com.android.fileexplorer.activity.PickVideoActivity
- com.android.fileexplorer.activity.WidgetChooseActivity
- com.android.fileexplorer.mirror.MirrorFileExplorerTabActivity
- com.android.globalpad.ui.GlobalPadSettingActivity
- com.android.globalpad.ui.PrivacyActivity
```

### Background & IPC Services
```
- com.android.fileexplorer.service.DirParseService
- com.android.fileexplorer.service.FileUploadService
- com.android.fileexplorer.service.RecentManagerService
- com.yandex.metrica.ConfigurationService
- com.yandex.metrica.MetricaService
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
- com.android.cloud.receiver.AccountChangedReceiver
- com.android.fileexplorer.LanguageReceiver
- com.android.fileexplorer.PackageReplaceReceiver
- com.android.fileexplorer.widget.SimplePinFileWidget
- com.micloud.midrive.push.PushReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.fileexplorer.provider.FileContentProvider
- com.android.fileexplorer.provider.FileExplorerFileProvider
- com.android.fileexplorer.provider.LazyFileProvider
- com.android.fileexplorer.provider.ScanProvider
- com.android.fileexplorer.provider.SearchExportProvider
- com.android.fileexplorer.provider.SystemAdContentProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.metrica.PreloadInfoContentProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- miui.cloud.common.DumpFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.fileexplorer.permission.DIRPARSE` | `signature|privileged` |
| `com.android.fileexplorer.permission.ACCESS_FILE_CONTENT` | `signature|privileged` |
| `com.miui.securitycenter.permission.SYSTEM_PERMISSION_DECLARE` | `signature|privileged` |
| `com.mi.android.globalFileexplorer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.facebook.ads.AudienceNetworkContentProvider
- com.facebook.ads.AudienceNetworkActivity
- com.yandex.mobile.ads.common.AdActivity
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.ads.AdActivity
- com.yandex.metrica.ConfigurationJobService
... and 7 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.mi.android.globalFileexplorer
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.mi.android.globalFileexplorer
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/app/MIUIFileExplorerGlobal/MIUIFileExplorerGlobal.apk .` and decompile using `jadx -d out com.mi.android.globalFileexplorer.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mi.android.globalFileexplorer` or shared UID `10183`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s globalFileexplorer:V`
