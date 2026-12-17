# Deep Reverse Engineering Analysis: `com.miui.cleaner`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.cleaner` |
| **Label** | `Cleaner` |
| **APK Path** | `/data/app/~~9nqNZ-sttfYbLJR-J97o3A==/com.miui.cleaner-2DBikeYibx2g__mYYVTigg==/base.apk` |
| **APK Size** | `35.31 MB` (`37,029,261` bytes) |
| **SHA-256** | `f2c0262b6730a636b30e14ab64b17dc22afdc976f7a14728627650f7406253de` |
| **Version** | `820.1.250814.release` (code `100820`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `43,255` | **Methods**: `251,258` | **Fields**: `154,871` | **Strings**: `174,856`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `8249` |
| `com.yandex.mobile.ads` | `5507` |
| `com.zeus.gmc.sdk` | `3654` |
| `g6` | `3287` |
| `com.bytedance.sdk.openadsdk` | `1876` |
| `io.appmetrica.analytics.impl` | `1354` |
| `com.bytedance.sdk.component` | `723` |
| `com.google.android.exoplayer2` | `674` |
| `com.bykv.vk.openvk` | `490` |
| `com.my.target` | `486` |
| `v5` | `277` |
| `c5` | `255` |
| `com.bytedance.adsdk.lottie` | `239` |
| `com.miui.optimizecenter.deepclean` | `221` |
| `androidx.appcompat.widget` | `186` |
| `androidx.recyclerview.widget` | `168` |
| `androidx.core.view` | `160` |
| `com.iab.omid.library` | `155` |
| `com.xiaomi.miglobaladsdk.internal` | `145` |
| `com.bytedance.adsdk.ugeno` | `141` |
| `com.google.gson.internal` | `138` |
| `com.miui.optimizecenter.similarimage` | `137` |
| `com.google.common.collect` | `136` |
| `R6` | `133` |
| `com.google.firebase.crashlytics` | `129` |
| `u0` | `123` |
| `f4` | `121` |
| `androidx.fragment.app` | `120` |
| `P0` | `119` |
| `com.yandex.div.internal` | `118` |
| `com.xiaomi.mecloud.core` | `113` |
| `f7` | `113` |
| `com.miui.zeus.utils` | `108` |
| `com.xiaomi.miglobaladsdk.nativead` | `108` |
| `Z4` | `105` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDataObserver$Stub$Proxy`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$Proxy`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$Proxy`
- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IEngagementSignalsCallback$Stub`
- `android.support.customtabs.IEngagementSignalsCallback$Stub$Proxy`
- `android.support.customtabs.IPostMessageService$Stub`
- `android.support.customtabs.IPostMessageService$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$a`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$a`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$a`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub$a`
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub`
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub$LLY`
- `com.bytedance.sdk.openadsdk.IBinderPool$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `56` | **Services**: `24` | **Receivers**: `13` | **Providers**: `11`
- **Uses Permissions**: `63` | **Custom Permissions**: `2` | **Shared Libraries**: `11`

### Activities (`56`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.optimizecenter.power.PowerAccelerationActivity` | `true` | `com.miui.cleaner.intent.action.GARBAGE_POWER_ACCELERATION`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.whitelist.WhiteListActivity` | `false` | — |
| `com.miui.optimizecenter.deepclean.DeepCleanActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.LowMemoryIntentDispatchActivity` | `true` | `miui.intent.action.LOW_MEMORY_GARBAGE_DEEPCLEAN`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.apk.ApkListActivity` | `true` | `miui.intent.action.GARBAGE_APK_MANAGE`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.appclean.detail.GroupDetailActivity` | `false` | — |
| `com.miui.optimizecenter.deepclean.appclean.whatsapp.WhatsappCleanerActivity` | `true` | `miui.intent.action.GARBAGE_DEEPCLEAN_WHATSAPP`, `miui.intent.action.WHATSAPP_CACHE_CLEANUP`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.appclean.facebook.FacebookCleanerActivity` | `true` | `miui.intent.action.GARBAGE_DEEPCLEAN_FACEBOOK`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.appclean.detail.ViewImageAndGifActivity` | `false` | — |
| `com.miui.optimizecenter.onekeyclean.MemoryCleanActivity` | `true` | `miui.intent.action.GARBAGE_MEMORY_CLEAN`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.appcleaner.deepclean.ImageViewerActivity` | `false` | — |
| `com.miui.optimizecenter.appcleaner.deepclean.GroupCleanActivity` | `false` | — |
| `com.miui.optimizecenter.deepclean.appdata.AppDataActivity` | `true` | `miui.intent.action.GARBAGE_APP_DATA_MANAGE`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.installedapp.InstalledAppsActivity` | `true` | `miui.intent.action.GARBAGE_UNINSTALL_APPS`, `android.intent.category.DEFAULT`, `miui.intent.action.GARBAGE_UNINSTALL_APPS_NEW` |
| `com.miui.optimizecenter.deepclean.largefile.LargeFilesActivity` | `true` | `miui.intent.action.GARBAGE_LARGE_FILE_MANAGE`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.common.PrivacyPolicyDialog` | `false` | — |
| `com.miui.optimizecenter.deepclean.PrivacyCacheActivity` | `false` | — |
| `com.miui.optimizecenter.webview.NewsActivity` | `false` | — |
| `com.miui.optimizecenter.similarimage.SimilarImageGroupActivity` | `false` | — |
| `com.miui.optimizecenter.similarimage.ImageGalleryActivity` | `false` | — |
| `com.miui.optimizecenter.similarimage.ImageGridActivity` | `false` | — |
| `com.miui.optimizecenter.similarimage.ImageCategoryListActivity` | `true` | `miui.intent.action.GARBAGE_IMAGE_MANAGE`, `android.intent.category.DEFAULT` |
| `com.facebook.ads.InterstitialAdActivity` | `false` | — |
| `com.miui.optimizecenter.deepclean.appclean.whatsapp.WhatsappSettingsActivity` | `false` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.miui.optimizecenter.MainActivity` | `true` | `miui.intent.action.GARBAGE_CLEANUP`, `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.miui.optimizecenter.settings.SettingsActivity` | `true` | `com.miui.securitycenter.action.GARBAGE_CLEANUP_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.appcleaner.AppCleanSettingsActivity` | `true` | `com.miui.securitycenter.action.APP_GARBAGE_CLEANUP_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.deepclean.video.VideoListActivity` | `true` | `miui.intent.action.GARBAGE_VIDEO_MANAGE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.miglobaladsdk.interstitialad.InterstitialNativeAdActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.appopenad.OpenNativeAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.videoads.player.GMCAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.ColumbusActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.local.ColumbusLocalAdActivity` | `false` | — |
| `com.yandex.mobile.ads.common.AdActivity` | `implicit` | — |
| `com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.msa.adjump.AdJumperLoadingActivity` | `implicit` | — |
| `com.xiaomi.xout.XTranspantActivity` | `implicit` | — |
| `com.facebook.ads.AudienceNetworkActivity` | `false` | — |
| `com.google.android.gms.ads.OutOfContextTestingActivity` | `false` | — |
| `com.google.android.gms.ads.NotificationHandlerActivity` | `false` | — |
| `com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTDelegateActivity` | `implicit` | — |

*...and 11 additional activities omitted for brevity.*

### Services (`24`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.optimizecenter.timed.TimedScanJobService` | `false` | — |
| `com.miui.optimizecenter.cloudcontrol.CloudControlSyncJobService` | `false` | — |
| `com.miui.optimizecenter.timed.TimedUpdateCleanUpDbJobService` | `false` | — |
| `com.miui.optimizecenter.timed.WaTimedScanJobService` | `false` | — |
| `com.miui.optimizecenter.cloudbackup.SettingsCloudBackUpService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.xiaomi.CleanService` | `false` | `com.cleaner.action.sdk.CleanService`, `com.xiaomi.action.sdk.CleanService` |
| `com.miui.optimizecenter.LowMemoryCleanService` | `true` | `com.miui.cleaner.action.CHECK_GARBAGE_CLEANUP`, `android.intent.category.DEFAULT`, `com.miui.cleaner.action.START_LOW_MEMORY_CLEAN` |
| `com.miui.optimizecenter.garbagecheck.GarbageCheckService` | `true` | `com.miui.cleaner.action.CHECK_GARBAGE_CHECK`, `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.EmptyService` | `true` | `com.miui.cleaner.action.AUTO_UPDATE_CLEANER_DB`, `android.intent.category.DEFAULT`, `com.miui.cleaner.action.CHECK_GARBAGE_CLEANUP` |
| `com.miui.optimizecenter.dirinfo.DirInfoQueryService` | `true` | — |
| `com.miui.optimizecenter.service.CleanerService` | `true` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.optimizecenter.information.DownloadInstallReceiver` | `false` | — |
| `com.xiaomi.callactive.CallActiveReceiver` | `false` | `cm.intent.action.callactive`, `cm.intent.action.xiaomi.callactive` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.optimizecenter.provider.HookedFileProvider` | `false` | — |
| `com.misdk.ApplicationProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |

### Custom Permissions Declared

- `com.miui.cleaner.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.cleaner.permission.CLEAN_SERVICE`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_description_content`
- `app_description_title`
- `com.miui.system`
- `com.xiaomi.mobileads.pangle.APP_KEY`
- `global-cleaner-empty.jar`
- `micloud-sdk`
- `miui.supportAppContinuity`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.sc_allow_conn`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.cust_device`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.remove_uri_80_flag`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.cpu.abi`
- `ro.product.cpu.abi2`
- `ro.product.cpu.abilist`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu`
- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/cpu1`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://browser/bookmarks`
- `content://browser/searches`
- `content://call_log/calls`
- `content://com.android.chrome.browser/history`
- `content://com.android.contacts/`
- `content://com.asus.browser/history`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.htc.sense.browser/history`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.msa.global.retryBufferProvider/retry_entries`
- `content://com.miui.networkassistant.provider/datausage_status`
- `content://com.miui.networkassistant.provider/na_settings_info`
- `content://com.miui.networkassistant.provider/top_usage_app/5`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://com.sec.android.app.sbrowser.browser/history`
- `content://com.xiaomi.discover.preferences`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://settings/system/POWER_SAVE_MODE_OPEN`
- `content://sms/`
- `content://sms/conversations/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGE_NETWORK_USAGE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.cleaner.action.START_LOW_MEMORY_CLEAN`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`45`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libImageSearchAPI.so` | `6.81 MB` |
| `lib/arm64-v8a/libapminsighta.so` | `106.4 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `106.8 KB` |
| `lib/arm64-v8a/libbuffer_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `890.3 KB` |
| `lib/arm64-v8a/libfile_lock_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libixiaomifileu.so` | `177.9 KB` |
| `lib/arm64-v8a/libixiaomifileuext.so` | `278.1 KB` |
| `lib/arm64-v8a/libmiengine-lib.so` | `194.2 KB` |
| `lib/arm64-v8a/libnative-lib.so` | `9.8 KB` |
| `lib/arm64-v8a/libnms.so` | `259.8 KB` |
| `lib/arm64-v8a/libpglarmor.so` | `54.2 KB` |
| `lib/arm64-v8a/libsec-common-utils.so` | `206.1 KB` |
| `lib/arm64-v8a/libsic_helper.so` | `13.8 KB` |
| `lib/arm64-v8a/libtobEmbedPagEncrypt.so` | `8.0 KB` |
| `lib/arm64/libImageSearchAPI.so (external)` | `6.81 MB` |
| `lib/arm64/libapminsighta.so (external)` | `106.4 KB` |
| `lib/arm64/libapminsightb.so (external)` | `106.8 KB` |
| `lib/arm64/libbuffer_pg.so (external)` | `9.8 KB` |
| `lib/arm64/libc++_shared.so (external)` | `890.3 KB` |
| `lib/arm64/libfile_lock_pg.so (external)` | `9.8 KB` |
| `lib/arm64/libixiaomifileu.so (external)` | `177.9 KB` |
| `lib/arm64/libixiaomifileuext.so (external)` | `278.1 KB` |
| `lib/arm64/libmiengine-lib.so (external)` | `194.2 KB` |
| `lib/arm64/libnative-lib.so (external)` | `9.8 KB` |
| `lib/arm64/libnms.so (external)` | `259.8 KB` |
| `lib/arm64/libpglarmor.so (external)` | `54.2 KB` |
| `lib/arm64/libsec-common-utils.so (external)` | `206.1 KB` |
| `lib/arm64/libsic_helper.so (external)` | `13.8 KB` |
| `lib/arm64/libtobEmbedPagEncrypt.so (external)` | `8.0 KB` |
| `lib/armeabi-v7a/libImageSearchAPI.so` | `4.32 MB` |
| `lib/armeabi-v7a/libapminsighta.so` | `86.0 KB` |
| `lib/armeabi-v7a/libapminsightb.so` | `85.9 KB` |
| `lib/armeabi-v7a/libbuffer_pg.so` | `17.6 KB` |
| `lib/armeabi-v7a/libc++_shared.so` | `541.8 KB` |
| `lib/armeabi-v7a/libfile_lock_pg.so` | `13.6 KB` |
| `lib/armeabi-v7a/libixiaomifileu.so` | `85.4 KB` |
| `lib/armeabi-v7a/libixiaomifileuext.so` | `117.5 KB` |
| `lib/armeabi-v7a/libmiengine-lib.so` | `173.6 KB` |
| `lib/armeabi-v7a/libnative-lib.so` | `13.6 KB` |
| `lib/armeabi-v7a/libnms.so` | `178.8 KB` |
| `lib/armeabi-v7a/libpglarmor.so` | `49.9 KB` |
| `lib/armeabi-v7a/libsec-common-utils.so` | `105.6 KB` |
| `lib/armeabi-v7a/libsic_helper.so` | `9.5 KB` |
| `lib/armeabi-v7a/libtobEmbedPagEncrypt.so` | `5.5 KB` |

### Bundled Assets (`35` total, top 40 shown)

- `assets/1003.zh` (`9.8 KB`)
- `assets/1004.zh` (`0.4 KB`)
- `assets/ad_default_style_config.json` (`9.2 KB`)
- `assets/audience_network.dex` (`3.62 MB`)
- `assets/bspatch` (`32.6 KB`)
- `assets/dexopt/baseline.prof` (`3.5 KB`)
- `assets/dexopt/baseline.profm` (`0.4 KB`)
- `assets/dic` (`5.4 KB`)
- `assets/fonts/Mitype-DemiBold.otf` (`4.8 KB`)
- `assets/fonts/Mitype2018-50.otf` (`4.3 KB`)
- `assets/fonts/MitypeMono-DemiBold.otf` (`4.0 KB`)
- `assets/g_ad_config_default_cleaner.json` (`5.8 KB`)
- `assets/img/anquantongzhilan.png` (`4.2 KB`)
- `assets/img/bingdusaomiao.png` (`4.5 KB`)
- `assets/img/chonfuwenjianyasuo.png` (`1.7 KB`)
- `assets/img/goumailiuliang.png` (`4.8 KB`)
- `assets/img/lianwang.png` (`5.7 KB`)
- `assets/img/shenduqingli1130.png` (`3.0 KB`)
- `assets/img/shezhi.png` (`4.3 KB`)
- `assets/img/taocanshezhi.png` (`4.5 KB`)
- `assets/img/xiezai.png` (`3.7 KB`)
- `assets/img/yunfuwu.png` (`3.2 KB`)
- `assets/img/yunyingshangshezhi.png` (`5.1 KB`)
- `assets/img/ziqidongguanli.png` (`3.4 KB`)
- `assets/packagecacheb_high.db.zip` (`543.0 KB`)
- `assets/packagecacheb_shigh.db.zip` (`393.1 KB`)
- `assets/pathcleane.db.zip` (`57.3 KB`)
- `assets/pathcleanefc.db.zip` (`47.3 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/placement_id` (`0.1 KB`)
- `assets/querypkgb_high.db.zip` (`754.7 KB`)
- `assets/strb_cache_q.db.zip` (`9.4 KB`)
- `assets/strb_theres_q.db.zip` (`31.1 KB`)
- `assets/tt_mime_type.pro` (`51.8 KB`)
- `assets/version.ini` (`2.2 KB`)

