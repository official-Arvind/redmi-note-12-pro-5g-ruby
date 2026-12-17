# Deep Reverse Engineering Analysis: `com.xiaomi.mipicks`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.mipicks` |
| **Label** | `GetApps` |
| **APK Path** | `/product/app/MIUIMiPicks/MIUIMiPicks.apk` |
| **APK Size** | `36.42 MB` (`38,192,970` bytes) |
| **SHA-256** | `a57f3143be3911abe6b2d018ef749dec1648181234980d83b968738ab2ae2b93` |
| **Version** | `39.6.6.1` (code `4003966`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `6`
- **Total Classes**: `39,781` | **Methods**: `269,234` | **Fields**: `370,567` | **Strings**: `314,036`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `7679` |
| `kotlin.reflect.jvm.internal` | `1834` |
| `com.xiaomi.market.h52native` | `1710` |
| `com.google.android.exoplayer2` | `1450` |
| `com.xiaomi.market.ui` | `1378` |
| `io.reactivex.internal.operators` | `745` |
| `com.xiaomi.mipicks.downloadinstall` | `743` |
| `com.google.android.material` | `680` |
| `com.xiaomi.mipicks.common` | `660` |
| `com.google.common.collect` | `580` |
| `com.xiaomi.global.payment` | `571` |
| `com.google.protobuf` | `421` |
| `com.bumptech.glide.load` | `403` |
| `com.xiaomi.passport.ui` | `372` |
| `androidx.datastore.preferences.protobuf` | `354` |
| `com.google.firebase.crashlytics` | `352` |
| `com.xiaomi.market.widget` | `339` |
| `com.xiaomi.mipicks.platform` | `318` |
| `androidx.core.view` | `291` |
| `com.xiaomi.mipicks.minicard` | `281` |
| `kotlinx.coroutines.flow` | `270` |
| `com.android.org.bouncycastle` | `254` |
| `com.google.android.datatransport` | `254` |
| `gamesdk` | `245` |
| `androidx.core.app` | `241` |
| `com.trustdecision.android.uuuuuvuuvvuvuu` | `232` |
| `com.xiaomi.market.databinding` | `229` |
| `androidx.appcompat.widget` | `221` |
| `androidx.recyclerview.widget` | `217` |
| `androidx.room` | `210` |
| `androidx.privacysandbox.ads.adservices` | `206` |
| `com.xiaomi.market.data` | `204` |
| `com.xiaomi.accountsdk.account` | `200` |
| `com.braintreepayments.api` | `199` |
| `com.xiaomi.mipicks.baseui` | `189` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDataObserver$Stub$a`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$a`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$a`
- `android.content.pm.IPackageInstallObserver2$Stub`
- `android.content.pm.IPackageInstallObserver2$Stub$a`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$a`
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
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub$Proxy`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub$Proxy`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub$Proxy`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub$Proxy`
- `com.xiaomi.accounts.IAccountManagerService$Stub`
- `com.xiaomi.accounts.IAccountManagerService$Stub$Proxy`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `119` | **Services**: `59` | **Receivers**: `27` | **Providers**: `11`
- **Uses Permissions**: `102` | **Custom Permissions**: `3` | **Shared Libraries**: `19`

### Activities (`119`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.ui.MarketTabActivity` | `true` | — |
| `com.xiaomi.mipicks.AppMallAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.Festival3Alias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.Festival2Alias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.Festival1Alias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.NewUserAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.HoliAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.MiPicksAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.mipicks.DefaultAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.market.ui.RecommendPageActivity` | `implicit` | — |
| `com.xiaomi.market.ui.CommonWebActivity` | `implicit` | — |
| `com.xiaomi.market.ui.memberCentre.MemberCentreActivity` | `implicit` | — |
| `com.xiaomi.market.ui.memberCentre.MemberCentreDetailsActivity` | `implicit` | — |
| `com.xiaomi.market.ui.game.GameCouponActivity` | `implicit` | — |
| `com.xiaomi.market.ui.game.GameCouponDetailActivity` | `implicit` | — |
| `com.xiaomi.market.ui.game.GameActivitiesActivity` | `implicit` | — |
| `com.xiaomi.market.ui.game.GameGiftActivity` | `implicit` | — |
| `com.xiaomi.market.ui.game.DiscountPlanDetailActivity` | `implicit` | — |
| `com.xiaomi.market.ui.MiAppsActivity` | `implicit` | — |
| `com.xiaomi.mipicks.minicard.activity.MiniCardActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.mipicks.minicard.openweb.OpenWebActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.market.ui.JoinActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.market.ui.AppDetailActivity` | `true` | — |
| `com.xiaomi.market.h52native.pagers.detailpage.AppDetailActivityInner` | `implicit` | — |
| `com.xiaomi.market.h52native.pagers.search.NativeSearchActivityPhone` | `implicit` | — |
| `com.xiaomi.market.ui.MarketPreferenceActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.market.ui.AboutPreferenceFragmentActivity` | `implicit` | — |
| `com.xiaomi.market.ui.PrivacyPreferenceFragmentActivity` | `implicit` | — |
| `com.xiaomi.market.ui.webview.ConcatMethodActivity` | `implicit` | — |
| `com.xiaomi.market.ui.HotAppActivity` | `implicit` | — |
| `com.xiaomi.market.ui.SameDeveloperActivity` | `implicit` | — |
| `com.xiaomi.market.ui.HotCollectionActivity` | `implicit` | — |
| `com.xiaomi.market.ui.RecommendationGridListActivity` | `implicit` | — |
| `com.xiaomi.market.ui.XSpaceRecommendActivity` | `implicit` | — |
| `com.xiaomi.market.ui.UpdateHistoryActivity` | `implicit` | — |
| `com.xiaomi.market.ui.PermissionFragmentActivity` | `false` | — |
| `com.xiaomi.market.ui.AppScreenshotsActivity` | `implicit` | — |
| `com.xiaomi.market.ui.UpdateAppsActivity` | `implicit` | — |
| `com.xiaomi.market.ui.FavoriteActivity` | `implicit` | — |
| `com.xiaomi.market.ui.DownloadHistoryActivity` | `implicit` | — |
| `com.xiaomi.market.ui.LocalAppsActivity` | `implicit` | — |
| `com.xiaomi.market.ui.MainUserAgreementActivity` | `false` | — |
| `com.xiaomi.market.ui.TranslucentUserAgreementActivity` | `true` | — |
| `com.xiaomi.mipicks.minicard.activity.DetailMiniCardActivity` | `implicit` | — |
| `com.xiaomi.market.ui.DetailCardActivity` | `implicit` | — |

*...and 74 additional activities omitted for brevity.*

### Services (`59`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.commentpush.CommentPushService` | `implicit` | — |
| `com.xiaomi.mipicks.common.foregroundservice.ForegroundRunnableService` | `implicit` | — |
| `com.xiaomi.mipicks.minicard.floatcard.OverlayService` | `false` | — |
| `com.xiaomi.mipicks.downloadinstall.services.InstallKeepAliveService` | `implicit` | — |
| `com.xiaomi.mipicks.downloadinstall.retry.RetryService` | `implicit` | — |
| `com.xiaomi.market.service.CommonMarketService` | `implicit` | — |
| `com.xiaomi.market.receiver.AutoDownloadScheduler` | `implicit` | — |
| `com.xiaomi.market.data.CheckDownloadService` | `true` | — |
| `com.xiaomi.market.ui.OngoingNotificationService` | `implicit` | — |
| `com.xiaomi.mipicks.downloadinstall.downloader.service.DownloadService` | `false` | — |
| `com.xiaomi.market.data.CheckUpdateService` | `true` | — |
| `com.xiaomi.market.service.WebResourceService` | `false` | — |
| `com.xiaomi.market.data.AppArrangeService` | `true` | `com.xiaomi.market.intent.action.QUERY_STATUS` |
| `com.xiaomi.market.data.AppDownloadService` | `true` | — |
| `com.xiaomi.market.data.MarketDownloadService` | `true` | — |
| `com.xiaomi.market.data.DesktopRecommendService` | `true` | — |
| `com.xiaomi.mipicks.downloadinstall.connsupport.HijackUploadService` | `implicit` | — |
| `com.xiaomi.market.data.MarketService` | `true` | — |
| `com.xiaomi.market.service.SelfUpdateService` | `implicit` | — |
| `com.xiaomi.mipicks.downloadinstall.services.DownloadCompleteService` | `implicit` | — |
| `com.xiaomi.market.service.CloudConfigSyncService` | `implicit` | — |
| `com.xiaomi.market.service.AppActiveStatService` | `true` | `android.intent.action.PACKAGE_FIRST_LAUNCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.market.service.HandleTaskService` | `implicit` | — |
| `com.xiaomi.market.service.ExternalQueryService` | `true` | — |
| `com.xiaomi.market.receiver.AutoUpdateScheduler` | `implicit` | — |
| `com.xiaomi.assemble.control.FCMFirebaseMessagingService` | `false` | — |
| `com.xiaomi.market.receiver.ManualUpdateScheduler` | `implicit` | — |
| `com.xiaomi.market.activenotification.MiPicksActiveScheduler` | `implicit` | — |
| `com.xiaomi.market.activenotification.ActiveNotificationScheduler` | `implicit` | — |
| `com.xiaomi.market.installsupport.MarketInstallerService` | `true` | `com.xiaomi.market.action.INSTALL` |
| `com.xiaomi.market.data.KeepAliveService` | `implicit` | — |
| `com.xiaomi.market.testsupport.DebugService` | `true` | `android.intent.action.VIEW` |
| `com.xiaomi.market.desktop.ResumeIconForNewUserScheduler` | `implicit` | — |
| `com.xiaomi.market.service.HomeUserGuideService` | `true` | — |
| `com.xiaomi.market.marketsdk.MarketSdkCheckUpdateService` | `true` | — |
| `com.xiaomi.mipicks.downloadinstall.downloader.service.MiniCardDownloadService` | `false` | — |
| `com.miui.referrer.GetAppsReferrerInfoService` | `true` | — |
| `com.xiaomi.market.MarketExternalService` | `true` | — |
| `com.xiaomi.market.util.JumpOutsideService` | `false` | — |
| `com.xiaomi.global.payment.service.MiGlobalPayService` | `true` | — |
| `com.xiaomi.update.redirecttraffic.DiscoverService` | `true` | `com.xiaomi.mipicks.action.REDIRECT_FROM_DISCOVER` |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.mict.instantweb.service.CustomTabsConnectionService` | `false` | `com.mi.browser.customtabs.action.CustomTabsService` |
| `androidx.work.multiprocess.RemoteWorkManagerService` | `false` | — |

*...and 14 additional services omitted for brevity.*

### Broadcast Receivers (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mipicks.common.receiver.SystemInfoMonitor` | `true` | `miui.intent.action.MIUI_REGION_CHANGED` |
| `com.xiaomi.market.receiver.AppChooserAnalyticsReceiver` | `true` | — |
| `com.xiaomi.market.receiver.PendingNotificationReceiver` | `true` | `com.xiaomi.market.action.CLICK_INSTALLED_NOTIFICATION`, `com.xiaomi.market.action.CANCEL_INSTALLED_NOTIFICATION` |
| `com.xiaomi.market.data.StartupReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.category.HOME` |
| `com.xiaomi.market.data.ProvisionCompleteReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.xiaomi.market.data.MyPackageMonitor` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED` |
| `com.xiaomi.mipicks.downloadinstall.install.SessionInstallReceiver` | `true` | `com.xiaomi.market.action.INSTALL_BEGIN`, `com.xiaomi.market.action.INSTALL_FINISHED`, `com.xiaomi.market.action.APK_INSTALL_DIRECTLY` |
| `com.xiaomi.market.receiver.AppActiveReceiver` | `true` | `miui.intent.action.PACKAGE_FIRST_LAUNCH` |
| `com.xiaomi.market.receiver.UnifySelfUpdateReceiver` | `false` | `com.xiaomi.market.action.UNIFY_SELF_UPDATE` |
| `com.xiaomi.mipicks.minicard.receiver.MiniCardDownloadReceiver` | `true` | `com.xiaomi.market.action.MINICARD_PAUSE_DOWNLOAD`, `com.xiaomi.market.action.MINICARD_RESUME_DOWNLOAD`, `com.xiaomi.market.action.MINICARD_ACTIVITY_DESTROY` |
| `com.xiaomi.market.receiver.AppActiveReceiver4Go` | `true` | `android.intent.action.PACKAGE_FIRST_LAUNCH` |
| `com.xiaomi.market.receiver.BugReportDumpReceiver` | `true` | `com.miui.core.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.market.util.CalendarReminderReceiver` | `true` | `android.intent.action.EVENT_REMINDER` |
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
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.mig.play.game.shortcut.ShortcutReceiver` | `false` | — |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.market.provider.MipicksSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.market.provider.MarketProvider` | `true` | — |
| `com.xiaomi.mipicks.common.provider.MarketFileProvider` | `true` | — |
| `com.xiaomi.market.provider.LazyFileProvider` | `false` | — |
| `com.xiaomi.market.provider.DumpLogProviderEx` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `androidx.startup.InitializationProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.market.provider.SecurityCenterFeatureProvider` | `true` | — |
| `com.market.sdk.LazyFileProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.market.permission.EXTERNAL_QUERY`
- `com.xiaomi.mipicks.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `miui.permission.USE_INTERNAL_GENERAL_API`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.gms.version`
- `com.miui.bugreport.LOG_DIR`
- `com.xiaomi.mobileads.columbus.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_SECRET`
- `firebase_analytics_collection_enabled`
- `firebase_crashlytics_collection_enabled`
- `firebase_messaging_auto_init_enabled`
- `firebase_performance_collection_deactivated`
- `google_analytics_adid_collection_enabled`
- `google_analytics_ssaid_collection_enabled`
- `market_sdk_check_update_supported`
- `mi_browser_minicard_packages`
- `mict_debuggable`
- `miui.supportCheckAppsUpdate`
- `notch.config`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.baseline.enable`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.fp.fod.size.width_height`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.region`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.miui_scout_enable`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.stability.lightweightscout.enable`
- `persist.sys.stability.scout.enable`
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
- `ro.miui.enable_cloud_verify`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.xms.clientidbase`
- `ro.miui.xms.version`
- `ro.product.brand`
- `ro.product.cpu.abilist`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.powercenter.provider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.mihomemanager.whitelistProvider/packageName`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://downloads/my_downloads`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EDIT`
- `android.intent.action.EVENT_REMINDER`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`10`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libc++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libglide-webp.so` | `438.3 KB` |
| `lib/arm64-v8a/libmmkv.so` | `700.0 KB` |
| `lib/arm64-v8a/libpatcherV1.so` | `88.9 KB` |
| `lib/arm64-v8a/libpatcherV3.so` | `214.2 KB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `42.0 KB` |
| `lib/arm64-v8a/libsdk_patcher_jni.so` | `72.8 KB` |
| `lib/arm64-v8a/libtdcoreplugin.so` | `106.3 KB` |
| `lib/arm64-v8a/libtrustdevice.so` | `671.7 KB` |
| `lib/arm64-v8a/libzstd-jni-1.5.2-3.so` | `557.9 KB` |

### Bundled Assets (`22` total, top 40 shown)

- `assets/ES/page_configuration` (`10.0 KB`)
- `assets/SearchShortCut.json` (`85.7 KB`)
- `assets/chat_robot/img_0.png` (`0.7 KB`)
- `assets/chat_robot/img_1.png` (`0.7 KB`)
- `assets/chat_robot/img_2.png` (`28.6 KB`)
- `assets/chat_robot_header/img_0.png` (`0.8 KB`)
- `assets/chat_robot_header/img_1.png` (`8.5 KB`)
- `assets/check_virus.json` (`17.5 KB`)
- `assets/dexopt/baseline.prof` (`1.9 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/dialog_loading_dark.json` (`7.5 KB`)
- `assets/dialog_loading_light.json` (`7.5 KB`)
- `assets/lottie_game_banner_btn.zip` (`26.7 KB`)
- `assets/pageLoadError` (`1.1 KB`)
- `assets/page_configuration` (`114.9 KB`)
- `assets/pay_loading.json` (`3.7 KB`)
- `assets/pay_loading_failure.json` (`2.8 KB`)
- `assets/pay_loading_success.json` (`1.9 KB`)
- `assets/pay_loading_success_vip.json` (`11.0 KB`)
- `assets/publickey.crt` (`0.9 KB`)
- `assets/tserver.cer` (`0.8 KB`)
- `assets/web-res-2578/web-res.zip` (`1.12 MB`)

