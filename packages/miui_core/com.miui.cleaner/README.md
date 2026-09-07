# `com.miui.cleaner`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Cleaner functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.cleaner`
- **Application UID / AppID**: `10143`
- **Installation Path**: `/data/app/~~OBYr_RgS_w66c3wn0tR29w==/com.miui.cleaner-xzPQG8Q19MFcPg1jGEp8pg==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `820.1.250814.release` (`100820`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.katana, com.android.chrome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `15` | `Exported/Internal UI` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `10` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.optimizecenter.LowMemoryIntentDispatchActivity
- com.miui.optimizecenter.MainActivity
- com.miui.optimizecenter.appcleaner.AppCleanSettingsActivity
- com.miui.optimizecenter.deepclean.DeepCleanActivity
- com.miui.optimizecenter.deepclean.apk.ApkListActivity
- com.miui.optimizecenter.deepclean.appclean.facebook.FacebookCleanerActivity
- com.miui.optimizecenter.deepclean.appclean.whatsapp.WhatsappCleanerActivity
- com.miui.optimizecenter.deepclean.appdata.AppDataActivity
- com.miui.optimizecenter.deepclean.installedapp.InstalledAppsActivity
- com.miui.optimizecenter.deepclean.largefile.LargeFilesActivity
- com.miui.optimizecenter.deepclean.video.VideoListActivity
- com.miui.optimizecenter.onekeyclean.MemoryCleanActivity
- com.miui.optimizecenter.power.PowerAccelerationActivity
- com.miui.optimizecenter.settings.SettingsActivity
- com.miui.optimizecenter.similarimage.ImageCategoryListActivity
```

### Background & IPC Services
```
- com.miui.optimizecenter.EmptyService
- com.miui.optimizecenter.LowMemoryCleanService
- com.miui.optimizecenter.cloudbackup.SettingsCloudBackUpService
- com.miui.optimizecenter.dirinfo.DirInfoQueryService
- com.miui.optimizecenter.garbagecheck.GarbageCheckService
- com.miui.optimizecenter.service.CleanerService
- com.xiaomi.CleanService
- io.appmetrica.analytics.internal.AppMetricaService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.miui.optimizecenter.information.DownloadInstallReceiver
- com.xiaomi.callactive.CallActiveReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.misdk.ApplicationProvider
- com.miui.optimizecenter.provider.HookedFileProvider
- com.my.target.common.MyTargetContentProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.cleaner.permission.CLEAN_SERVICE` | `signature|privileged` |
| `com.miui.cleaner.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.facebook.ads.AudienceNetworkContentProvider
- com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity
- com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity
- com.facebook.ads.AudienceNetworkActivity
- com.yandex.mobile.ads.common.AdActivity
- com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity
- com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity
- com.bytedance.sdk.openadsdk.activity.TTAdActivity
- com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity
- com.my.target.common.MyTargetContentProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
... and 19 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `micloud-sdk`, `org.apache.http.legacy`, `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system_ext/framework/global-cleaner-empty.jar`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.cleaner
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.cleaner
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~OBYr_RgS_w66c3wn0tR29w==/com.miui.cleaner-xzPQG8Q19MFcPg1jGEp8pg== .` and decompile using `jadx -d out com.miui.cleaner.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.cleaner` or shared UID `10143`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s cleaner:V`
