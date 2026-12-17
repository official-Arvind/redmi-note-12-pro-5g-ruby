# Deep Reverse Engineering Analysis: `com.android.providers.downloads.ui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.downloads.ui` |
| **Label** | `Downloads` |
| **APK Path** | `/product/priv-app/DownloadProviderUi/DownloadProviderUi.apk` |
| **APK Size** | `12.25 MB` (`12,841,679` bytes) |
| **SHA-256** | `ff04a82aaf7d3ce448fbe27f2bea85f93a5d25d6302c64f1f81fad59ff87a2f2` |
| **Version** | `24.09.06.106` (code `240906106`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.media` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `19,966` | **Methods**: `127,851` | **Fields**: `84,010` | **Strings**: `103,298`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `7761` |
| `com.google.android.exoplayer2` | `1907` |
| `com.google.common.collect` | `833` |
| `com.zeus.gmc.sdk` | `820` |
| `com.my.target` | `486` |
| `com.google.firebase.crashlytics` | `315` |
| `com.google.common.util` | `310` |
| `com.google.android.datatransport` | `309` |
| `androidx.appcompat.widget` | `184` |
| `androidx.core.view` | `175` |
| `com.google.common.base` | `165` |
| `com.android.providers.downloads` | `155` |
| `androidx.fragment.app` | `128` |
| `com.google.common.graph` | `126` |
| `androidx.recyclerview.widget` | `122` |
| `com.google.common.cache` | `122` |
| `z2` | `114` |
| `miuix.appcompat.internal.app` | `113` |
| `com.xiaomi.miglobaladsdk.nativead` | `108` |
| `miuix.appcompat.app` | `105` |
| `com.facebook.ads` | `97` |
| `com.google.common.hash` | `90` |
| `miuix.appcompat.internal.view` | `90` |
| `androidx.preference` | `86` |
| `com.google.common.io` | `81` |
| `okhttp3` | `77` |
| `m0` | `76` |
| `a4` | `76` |
| `com.google.common.reflect` | `75` |
| `com.google.firebase.installations` | `75` |
| `com.iab.omid.library` | `73` |
| `androidx.core.app` | `72` |
| `com.google.firebase.remoteconfig` | `71` |
| `com.google.common.primitives` | `66` |
| `com.xiaomi.mobileads.admob` | `66` |

### AIDL / Binder IPC Stubs

- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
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
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub$Proxy`
- `com.android.providers.downloads.remote.service.IDebugLogService$Stub`
- `com.android.providers.downloads.remote.service.IDebugLogService$Stub$Proxy`
- `com.android.providers.downloads.remote.service.IDownloadSettingsProviderService$Stub`
- `com.android.providers.downloads.remote.service.IDownloadSettingsProviderService$Stub$Proxy`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `17` | **Services**: `12` | **Receivers**: `11` | **Providers**: `8`
- **Uses Permissions**: `40` | **Custom Permissions**: `0` | **Shared Libraries**: `15`

### Activities (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.downloads.ui.DownloadList` | `true` | `android.intent.category.DEFAULT` |
| `com.android.providers.downloads.ui.activity.DownloadListEntry` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.android.providers.downloads.ui.activity.ViewDownloadsActivity` | `true` | `android.intent.action.VIEW_DOWNLOADS`, `android.intent.category.DEFAULT` |
| `com.android.providers.downloads.ui.activity.InterSettingActivity` | `false` | — |
| `com.android.providers.downloads.ui.activity.InterCompletedDownloadActivity` | `false` | — |
| `com.android.providers.downloads.ui.activity.InterDownloadTaskDetailActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.android.providers.downloads.ui.activity.privacy.KoreanPrivacyActivity` | `false` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.my.target.common.MyTargetActivity` | `false` | — |
| `com.android.providers.downloads.ui.activity.AddLinkActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.appopenad.OpenNativeAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.videoads.player.GMCAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.ColumbusActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.msa.adjump.AdJumperLoadingActivity` | `implicit` | — |
| `com.facebook.ads.AudienceNetworkActivity` | `false` | — |
| `com.google.android.gms.ads.OutOfContextTestingActivity` | `false` | — |

### Services (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.downloads.ui.service.CoreJobService` | `implicit` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.settings.commonlib.ApplicationReceiverStub` | `true` | `miui.intent.action.RESTART_APP_STUB`, `android.intent.category.DEFAULT` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.providers.downloads.ui.app.SettingSearchContentProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.squareup.picasso.PicassoProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_description_content`
- `app_description_title`
- `app_hide_enable`
- `app_remove_icon_description_content`
- `app_remove_icon_description_title`
- `com.miui.core`
- `com.miui.system`
- `devicebaseinfo`
- `dynamicoverscroller`
- `fileicon`
- `folme`
- `global_app_hide_enable`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cta`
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

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.home.app.hide`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://downloads/all_downloads`
- `content://downloads/all_downloads_download_bt_detail`
- `content://downloads/my_downloads`
- `content://downloads/public_downloads`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_DELETED`
- `android.intent.action.EDIT`
- `android.intent.action.INSERT`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.xiaomi.ad.intent.DEBUG_OFF`
- `com.xiaomi.ad.intent.DEBUG_ON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`3` total, top 40 shown)

- `assets/audience_network.dex` (`3.14 MB`)
- `assets/config.xml` (`0.6 KB`)
- `assets/default-config.json` (`1.8 KB`)

