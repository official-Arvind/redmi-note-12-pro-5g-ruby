# Deep Reverse Engineering Analysis: `com.xiaomi.discover`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.discover` |
| **Label** | `System apps updater` |
| **APK Path** | `/data/app/~~V8PnMvNqL5CnbLnNwZ4oDA==/com.xiaomi.discover-Ttoa_dMYRZwqbsUWK2h3qA==/base.apk` |
| **APK Size** | `13.09 MB` (`13,730,390` bytes) |
| **SHA-256** | `75dce03e269bdb90588aecc479fea9420ba259f272afb6b1d937a93b43a43976` |
| **Version** | `26.10.21.892` (code `2000892`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `14,107` | **Methods**: `99,290` | **Fields**: `154,331` | **Strings**: `122,976`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlin.reflect.jvm.internal` | `1166` |
| `com.google.android.gms` | `525` |
| `com.google.common.collect` | `431` |
| `androidx.datastore.preferences.protobuf` | `355` |
| `com.google.android.material` | `322` |
| `kotlinx.coroutines.flow` | `240` |
| `com.google.android.appfunctions` | `237` |
| `com.xiaomi.market.ui` | `232` |
| `androidx.core.app` | `231` |
| `androidx.recyclerview.widget` | `213` |
| `androidx.core.view` | `212` |
| `androidx.appcompat.widget` | `206` |
| `androidx.room` | `172` |
| `androidx.fragment.app` | `153` |
| `androidx.transition` | `150` |
| `com.xiaomi.mipicks.common` | `145` |
| `androidx.lifecycle` | `138` |
| `androidx.collection` | `138` |
| `androidx.preference` | `115` |
| `androidx.appsearch.app` | `113` |
| `com.xiaomi.market.model` | `110` |
| `androidx.privacysandbox.ads.adservices` | `97` |
| `androidx.appcompat.app` | `91` |
| `kotlinx.coroutines` | `89` |
| `kotlinx.coroutines.channels` | `89` |
| `v2` | `82` |
| `com.xiaomi.mipicks.openstore` | `82` |
| `com.google.firebase.sessions` | `81` |
| `com.xiaomi.market.data` | `81` |
| `miuix.appcompat.app` | `80` |
| `miuix.preference` | `79` |
| `androidx.annotation` | `78` |
| `androidx.constraintlayout.core.motion` | `78` |
| `com.google.common.base` | `75` |
| `androidx.appfunctions` | `70` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver2$Stub`
- `android.content.pm.IPackageStatsObserver$Stub`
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

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `37` | **Services**: `36` | **Receivers**: `24` | **Providers**: `4`
- **Uses Permissions**: `58` | **Custom Permissions**: `1` | **Shared Libraries**: `18`

### Activities (`37`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.ui.minicard.optimize.MiniCardActivity` | `true` | — |
| `com.xiaomi.market.ui.minicard.DetailMiniCardActivity` | `implicit` | — |
| `com.xiaomi.market.ui.DownloadListActivity` | `implicit` | — |
| `com.xiaomi.market.ui.AppScreenshotsActivity` | `implicit` | — |
| `com.xiaomi.market.ui.JoinActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.xiaomi.market.ui.UpdateAppsActivity` | `true` | — |
| `com.xiaomi.market.ui.UpdateAppsActivityInner` | `true` | `android.intent.action.MAIN`, `android.intent.category.MONKEY` |
| `com.xiaomi.market.ui.SignatureCheckActivity` | `implicit` | — |
| `com.xiaomi.market.ui.SettingsActivity` | `true` | `miui.intent.action.APP_SETTINGS`, `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.market.ui.UpdateHistoryActivity` | `implicit` | — |
| `com.xiaomi.market.ui.UserAgreementActivity` | `true` | — |
| `com.xiaomi.market.ui.UserAgreementActivityInner` | `false` | — |
| `com.xiaomi.market.ui.DialogActivity` | `implicit` | — |
| `com.xiaomi.market.ui.MeteredUpdateConfirmActivity` | `true` | `com.xiaomi.market.action.METERED_UPDATE_CONFIRM`, `android.intent.category.DEFAULT` |
| `com.xiaomi.market.ui.DebugActivity` | `implicit` | — |
| `com.xiaomi.market.ui.CheckUpdateDebugActivity` | `implicit` | — |
| `com.xiaomi.market.ui.ExternalInstallListActivity` | `false` | — |
| `com.xiaomi.market.ui.UpdateAndActiveAbility` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.market.ui.TranslucentActivityOuter` | `implicit` | — |
| `com.xiaomi.market.ui.TranslucentActivityInner` | `implicit` | — |
| `com.xiaomi.global.payment.ui.PaymentActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.PayMethodManagerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.OrdersListActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.PaymentSettingActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.SubscriptionListActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.SubscriptionDetailActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.FeedBackActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.global.payment.ui.CouponRetainActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.BindCardActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.WebViewActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.CouponSelectActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.CertifiedActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.PayQRCodeActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.CollectTaxInfoActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.SubUserChooseInfoActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.PayEasyCollectActivity` | `false` | — |
| `com.xiaomi.global.payment.ui.PayEasyInfoActivity` | `false` | — |

### Services (`36`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.referrer.GetAppsReferrerInfoService` | `true` | — |
| `com.xiaomi.market.ui.floatminicard.FloatMiniService` | `false` | — |
| `com.xiaomi.market.data.CheckUpdateService` | `implicit` | — |
| `com.xiaomi.market.data.AppArrangeService` | `true` | — |
| `com.xiaomi.market.data.AppDownloadService` | `true` | — |
| `com.xiaomi.market.service.ExpansionSupportService` | `false` | — |
| `com.xiaomi.market.data.MarketService` | `true` | — |
| `com.xiaomi.market.service.SelfUpdateService` | `implicit` | — |
| `com.xiaomi.market.service.CloudConfigSyncService` | `implicit` | — |
| `com.xiaomi.market.service.AppActiveStatService` | `true` | `android.intent.action.PACKAGE_FIRST_LAUNCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.market.service.DownloadCompleteService` | `implicit` | — |
| `com.xiaomi.market.service.AutoUpdateScheduler` | `implicit` | — |
| `com.xiaomi.market.service.ManualUpdateScheduler` | `implicit` | — |
| `com.xiaomi.market.testsupport.DebugService` | `true` | `android.intent.action.VIEW` |
| `com.xiaomi.market.data.KeepAliveService` | `implicit` | — |
| `com.xiaomi.market.installsupport.MarketInstallerService` | `true` | `com.xiaomi.market.action.INSTALL` |
| `com.xiaomi.market.service.UpdateAndActiveSingleService` | `false` | — |
| `com.xiaomi.downloader.service.DownloadService` | `false` | — |
| `com.xiaomi.market.downloadinstall.retry.RetryService` | `implicit` | — |
| `com.xiaomi.market.data.MarketDownloadService` | `true` | — |
| `com.xiaomi.market.marketsdk.MarketSdkCheckUpdateService` | `true` | — |
| `com.xiaomi.global.payment.service.MiGlobalPayService` | `true` | — |
| `com.xiaomi.mipicks.openstore.core.process.OpenProcessService` | `true` | `com.xiaomi.mipicks.action.OPEN_STORE_SERVICE` |
| `com.xiaomi.mipicks.openstore.core.process.OpenProcessProxyService` | `true` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.appfunctions.service.PlatformAppFunctionService` | `true` | — |
| `androidx.appfunctions.service.ExtensionAppFunctionService` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`24`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.service.ExpansionSupportReceiver` | `true` | — |
| `com.xiaomi.market.data.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.xiaomi.market.data.StartupReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.category.HOME` |
| `com.xiaomi.market.data.ConnectivityChangedReceiver` | `true` | — |
| `com.xiaomi.market.data.MyPackageMonitor` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED`, `android.intent.action.PACKAGE_FIRST_LAUNCH` |
| `com.xiaomi.market.receiver.AppActiveReceiver` | `true` | `miui.intent.action.PACKAGE_FIRST_LAUNCH` |
| `com.xiaomi.market.data.DiscoverUpdateManager` | `true` | `com.xiaomi.market.action.SETTINGS_CHANGE`, `com.xiaomi.market.action.UPDATE_STARTED`, `com.xiaomi.market.action.UPDATE_COMPLETED_ALL` |
| `com.xiaomi.market.receiver.ProvisionCompleteReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.xiaomi.market.receiver.BugReportDumpReceiver` | `true` | `com.miui.core.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.market.receiver.DownloadInstallResultReceiver` | `true` | — |
| `com.xiaomi.market.receiver.PendingNotificationReceiver` | `true` | `com.xiaomi.market.action.CLICK_INSTALLED_NOTIFICATION` |
| `com.xiaomi.market.downloadinstall.install.SessionInstallReceiver` | `true` | `com.xiaomi.market.action.INSTALL_FINISHED`, `com.xiaomi.market.action.APK_INSTALL_DIRECTLY` |
| `com.market.sdk.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.provider.MarketProvider` | `true` | — |
| `com.xiaomi.market.provider.MarketFileProvider` | `true` | — |
| `com.xiaomi.market.provider.MarketExternalProvider` | `true` | — |
| `com.market.sdk.LazyFileProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.discover.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `com.android.extensions.appfunctions`
- `com.google.android.gms.version`
- `core`
- `graphics`
- `haptic`
- `nest`
- `recyclerview`
- `recyclerview_card`
- `smooth`
- `spring`
- `springback`
- `theme`
- `viewpager`
- `viewpager2`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.fp.fod.size.width_height`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `ro.miui.build.region`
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
- `ro.miui.xms.clientidbase`
- `ro.miui.xms.version`
- `ro.product.cpu.abilist`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/cpu`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.xiaomi.mipicks.dbcache`
- `content://downloads/my_downloads`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.QUERY_PACKAGE_RESTART`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libpatcherV3.so` | `500.0 KB` |
| `lib/arm64-v8a/libzstd-jni-1.5.7-3.so` | `589.8 KB` |
| `lib/armeabi-v7a/libpatcherV3.so` | `372.1 KB` |
| `lib/armeabi-v7a/libzstd-jni-1.5.7-3.so` | `467.3 KB` |

### Bundled Assets (`15` total, top 40 shown)

- `assets/app_functions.xml` (`0.8 KB`)
- `assets/app_functions_schema.xsd` (`5.6 KB`)
- `assets/app_functions_v2.xml` (`34.1 KB`)
- `assets/client_config` (`0.8 KB`)
- `assets/dexopt/baseline.prof` (`0.7 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/dialog_loading_dark.json` (`7.5 KB`)
- `assets/dialog_loading_light.json` (`7.5 KB`)
- `assets/fonts/misymbol_vf.ttf` (`112.9 KB`)
- `assets/pay_loading.json` (`3.7 KB`)
- `assets/pay_loading_failure.json` (`2.8 KB`)
- `assets/pay_loading_success.json` (`1.9 KB`)
- `assets/pay_loading_success_vip.json` (`11.0 KB`)
- `assets/publickey.crt` (`0.9 KB`)
- `assets/tserver.cer` (`0.8 KB`)

