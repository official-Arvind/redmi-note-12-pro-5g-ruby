# Deep Reverse Engineering Analysis: `com.miui.global.packageinstaller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.global.packageinstaller` |
| **Label** | `Package installer` |
| **APK Path** | `/data/app/~~VWTwQuzllSkV3_cz5ytVpQ==/com.miui.global.packageinstaller-uHVoOuFcCBzxlR3nFDoUKw==/base.apk` |
| **APK Size** | `24.12 MB` (`25,292,043` bytes) |
| **SHA-256** | `20d6b825ec3fecf6a45db4d87ba9011fa5cf1001b9a2fe9d224fd5c6804589d1` |
| **Version** | `3.9.4` (code `394`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `5`
- **Total Classes**: `45,649` | **Methods**: `271,856` | **Fields**: `162,044` | **Strings**: `193,192`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `9119` |
| `yads` | `4925` |
| `com.zeus.gmc.sdk` | `3752` |
| `k4` | `3323` |
| `com.bytedance.sdk.openadsdk` | `2211` |
| `io.appmetrica.analytics.impl` | `1390` |
| `com.yandex.div.core` | `1123` |
| `com.google.common.collect` | `950` |
| `com.bytedance.sdk.component` | `728` |
| `com.my.target` | `564` |
| `com.yandex.div.evaluable` | `403` |
| `com.google.firebase.crashlytics` | `367` |
| `com.google.common.util` | `315` |
| `com.google.android.datatransport` | `310` |
| `com.yandex.div.internal` | `290` |
| `com.bytedance.adsdk.ud` | `255` |
| `com.bytedance.adsdk.ugeno` | `247` |
| `androidx.appcompat.widget` | `208` |
| `com.bykv.vk.openvk` | `203` |
| `com.yandex.mobile.ads` | `188` |
| `com.google.common.base` | `170` |
| `androidx.core.view` | `164` |
| `com.iab.omid.library` | `162` |
| `com.xiaomi.miglobaladsdk.internal` | `155` |
| `androidx.recyclerview.widget` | `148` |
| `S4` | `142` |
| `g3` | `141` |
| `e6` | `141` |
| `androidx.datastore.preferences.protobuf` | `140` |
| `com.google.common.graph` | `138` |
| `c0` | `131` |
| `t6` | `125` |
| `androidx.fragment.app` | `124` |
| `com.google.common.cache` | `124` |
| `h2` | `123` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$Proxy`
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
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub`
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub$qdl`
- `com.bytedance.sdk.openadsdk.IBinderPool$Stub`
- `com.bytedance.sdk.openadsdk.IBinderPool$Stub$qdl`
- `com.bytedance.sdk.openadsdk.ICommonDialogListener$Stub`
- `com.bytedance.sdk.openadsdk.ICommonDialogListener$Stub$qdl`
- `com.bytedance.sdk.openadsdk.ICommonPermissionListener$Stub`
- `com.bytedance.sdk.openadsdk.ICommonPermissionListener$Stub$qdl`
- `com.bytedance.sdk.openadsdk.IDislikeClosedListener$Stub`
- `com.bytedance.sdk.openadsdk.IDislikeClosedListener$Stub$qdl`
- `com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener$Stub`
- `com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener$Stub$qdl`
- `com.bytedance.sdk.openadsdk.IListenerManager$Stub`
- `com.bytedance.sdk.openadsdk.IListenerManager$Stub$qdl`
- `com.bytedance.sdk.openadsdk.IRewardAdInteractionListener$Stub`
- `com.bytedance.sdk.openadsdk.IRewardAdInteractionListener$Stub$qdl`
- `com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub`
- `com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `36` | **Services**: `16` | **Receivers**: `13` | **Providers**: `9`
- **Uses Permissions**: `40` | **Custom Permissions**: `2` | **Shared Libraries**: `1`

### Activities (`36`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.global.packageinstaller.JoinActivity` | `true` | `com.miui.intent.action.global.PACKAGE_ADDED`, `android.intent.category.DEFAULT` |
| `com.miui.global.packageinstaller.activity.ScanActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.MONKEY` |
| `com.miui.global.packageinstaller.activity.RiskDialogActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.MONKEY` |
| `com.miui.global.packageinstaller.SettingsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.MONKEY` |
| `com.miui.global.packageinstaller.activity.ScanInterruptDebugActivity` | `false` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.my.target.common.MyTargetActivity` | `implicit` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.videoads.player.GMCAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.ColumbusActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.splashad.ColumbusAppOpenActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.local.ColumbusLocalAdActivity` | `false` | — |
| `com.facebook.ads.AudienceNetworkActivity` | `false` | — |
| `com.google.android.gms.ads.OutOfContextTestingActivity` | `false` | — |
| `com.google.android.gms.ads.NotificationHandlerActivity` | `false` | — |
| `com.yandex.mobile.ads.common.AdActivity` | `implicit` | — |
| `com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.interstitialad.InterstitialNativeAdActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.appopenad.OpenNativeAdActivity` | `false` | — |
| `com.xiaomi.debug.AdInspectorActivity` | `false` | — |
| `com.xiaomi.xout.XTranspantActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTDelegateActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.activity.TTAdActivity` | `implicit` | — |
| `com.zeus.gmc.sdk.mobileads.msa.adjump.AdJumperLoadingActivity` | `implicit` | — |

### Services (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.global.packageinstaller.service.ScanDispatchService` | `true` | `com.miui.global.packageinstaller.action.DISPATCH_PACKAGE_SCAN` |
| `com.miui.global.packageinstaller.service.DebugService` | `true` | `com.miui.global.packageinstaller.action.DEBUG_SCAN_CALLER` |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.global.packageinstaller.PackageVerificationReceiver` | `true` | `com.miui.global.packageinstaller.action.verifypackage` |
| `com.miui.global.packageinstaller.PackageAddReceiver` | `true` | `com.miui.global.packageinstaller.action.PACKAGE_ADDED` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.global.packageinstaller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.securitycenter.permission.GLOBAL_PACKAGEINSTALLER`

### Shared & Native Library Dependencies

- `android.ext.adservices`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://com.android.contacts/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.msa.global.retryBufferProvider/retry_entries`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://guard/engine_info_list`
- `content://settings/system/POWER_SAVE_MODE_OPEN`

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
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.global.packageinstaller.action.PACKAGE_ADDED`
- `com.miui.securitycenter.action.ANTIVIRUS_SETTINGS`
- `com.xiaomi.ad.intent.AD_INSPECTOR`
- `com.xiaomi.ad.intent.DEBUG_OFF`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`14`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libapminsighta.so` | `99.9 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `121.4 KB` |
| `lib/arm64-v8a/libbuffer_pgl.so` | `8.8 KB` |
| `lib/arm64-v8a/libfile_lock_pgl.so` | `6.2 KB` |
| `lib/arm64-v8a/libnms.so` | `289.8 KB` |
| `lib/arm64-v8a/libpglarmor.so` | `67.0 KB` |
| `lib/arm64-v8a/libtt_ugen_layout.so` | `430.3 KB` |
| `lib/armeabi-v7a/libapminsighta.so` | `83.5 KB` |
| `lib/armeabi-v7a/libapminsightb.so` | `98.0 KB` |
| `lib/armeabi-v7a/libbuffer_pgl.so` | `6.4 KB` |
| `lib/armeabi-v7a/libfile_lock_pgl.so` | `4.6 KB` |
| `lib/armeabi-v7a/libnms.so` | `193.6 KB` |
| `lib/armeabi-v7a/libpglarmor.so` | `45.9 KB` |
| `lib/armeabi-v7a/libtt_ugen_layout.so` | `334.1 KB` |

### Bundled Assets (`14` total, top 40 shown)

- `assets/audience_network/classes.dex` (`55.7 KB`)
- `assets/audience_network/classes2.dex` (`4.99 MB`)
- `assets/check_virus.json` (`17.5 KB`)
- `assets/debug_global_ad_default_config` (`0.2 KB`)
- `assets/def_ad_template_IN` (`2.9 KB`)
- `assets/def_ad_template_empty` (`0.3 KB`)
- `assets/def_ad_template_exclude_IN` (`4.0 KB`)
- `assets/default_style_config` (`2.4 KB`)
- `assets/dexopt/baseline.prof` (`3.1 KB`)
- `assets/dexopt/baseline.profm` (`0.3 KB`)
- `assets/dic` (`3.9 KB`)
- `assets/fonts/misymbol_vf.ttf` (`112.9 KB`)
- `assets/global_ad_default_config` (`0.7 KB`)
- `assets/m` (`9.1 KB`)

