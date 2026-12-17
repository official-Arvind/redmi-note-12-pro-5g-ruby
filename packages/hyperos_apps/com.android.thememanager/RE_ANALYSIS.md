# Deep Reverse Engineering Analysis: `com.android.thememanager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.thememanager` |
| **Label** | `Themes` |
| **APK Path** | `/data/app/~~hRlDmZPbo853zDeOlFBJKQ==/com.android.thememanager-V06WrTKGv9Ab436AlfxHdQ==/base.apk` |
| **APK Size** | `122.72 MB` (`128,678,796` bytes) |
| **SHA-256** | `cd94d6dba4b668881560ca5f88a03a43979f877a2c1caee210f9eaf8ad398b7c` |
| **Version** | `2.15.10.21-global` (code `2151021`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Shared User ID** | `android.uid.theme` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `12`
- **Total Classes**: `75,385` | **Methods**: `527,138` | **Fields**: `689,931` | **Strings**: `401,440`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.yandex.mobile.ads` | `5476` |
| `ads_mobile_sdk` | `4613` |
| `com.yandex.div2` | `3388` |
| `com.zeus.gmc.sdk` | `2709` |
| `com.google.android.gms` | `2561` |
| `com.google.crypto.tink` | `2280` |
| `com.bytedance.sdk.openadsdk` | `2268` |
| `p.haeg.w` | `1848` |
| `io.appmetrica.analytics.impl` | `1347` |
| `com.yandex.div.core` | `1289` |
| `com.google.android.material` | `1279` |
| `com.miui.keyguard.editor` | `1265` |
| `io.reactivex.internal.operators` | `1252` |
| `com.android.thememanager.basemodule` | `1080` |
| `com.google.common.collect` | `950` |
| `com.bytedance.sdk.component` | `721` |
| `com.android.thememanager.mine` | `709` |
| `com.applovin.impl` | `688` |
| `com.android.thememanager.theme` | `453` |
| `w3` | `418` |
| `com.bumptech.glide.load` | `415` |
| `com.android.thememanager.v9` | `401` |
| `com.yandex.div.evaluable` | `399` |
| `androidx.compose.ui.text` | `367` |
| `com.google.firebase.crashlytics` | `362` |
| `com.yandex.div.internal` | `362` |
| `com.google.protobuf` | `360` |
| `androidx.datastore.preferences.protobuf` | `354` |
| `androidx.compose.ui.graphics` | `346` |
| `androidx.privacysandbox.ads.adservices` | `329` |
| `com.android.thememanager.ad` | `327` |
| `com.applovin.shadow.okhttp3` | `321` |
| `androidx.compose.ui.platform` | `316` |
| `com.google.common.util` | `316` |
| `com.iab.omid.library` | `304` |

### AIDL / Binder IPC Stubs

- `android.service.wallpaper.IWallpaperConnection$Stub`
- `android.service.wallpaper.IWallpaperConnection$Stub$Proxy`
- `android.service.wallpaper.IWallpaperEngine$Stub`
- `android.service.wallpaper.IWallpaperEngine$Stub$Proxy`
- `android.service.wallpaper.IWallpaperService$Stub`
- `android.service.wallpaper.IWallpaperService$Stub$Proxy`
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
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.market.pm.IMarketInstallerService$Stub`
- `com.market.pm.IMarketInstallerService$Stub$Proxy`
- `com.market.sdk.IDesktopRecommendResponse$Stub`
- `com.market.sdk.IDesktopRecommendResponse$Stub$Proxy`
- `com.market.sdk.IImageCallback$Stub`
- `com.market.sdk.IImageCallback$Stub$Proxy`
- `com.market.sdk.IMarketService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `126` | **Services**: `28` | **Receivers**: `27` | **Providers**: `27`
- **Uses Permissions**: `91` | **Custom Permissions**: `2` | **Shared Libraries**: `42`

### Activities (`126`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.thememanager.pet.PrivacyGateActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.videoads.player.GMCAdActivity` | `false` | — |
| `com.android.thememanager.tabs.ThemeTabListActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.ThemeResourceTabActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.thememanager.theme.landing.OnlineLandingPageActivity` | `implicit` | — |
| `com.android.thememanager.v9.PurchasedOrFavoritedTabActivity` | `implicit` | — |
| `com.android.thememanager.activity.ThemeGlobalSearchActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.android.thememanager.search.ThemeSearchActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.activity.detail.theme.OnlineThemeDetailActivity` | `implicit` | — |
| `com.android.thememanager.activity.ThemeDetailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.wallpaper.VideoDetailActivity` | `true` | `miui.intent.action.START_VIDEO_DETAIL`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.android.thememanager.wallpaper.WallpaperRecommendActivity` | `true` | `miui.intent.action.WALLPAPER_RECOMMEND`, `android.intent.category.DEFAULT` |
| `com.android.thememanager.activity.WallpaperDetailActivity` | `true` | `miui.intent.action.START_WALLPAPER_DETAIL`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.android.thememanager.v9.WallpaperSubjectActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.ringtone.presetActivity.PresetRingtoneSettingsActivity` | `implicit` | — |
| `com.android.thememanager.activity.ThemeTabActivity` | `true` | `miui.intent.action.PICK_GADGET`, `android.intent.category.DEFAULT`, `miui.intent.action.RINGTONE_PICKER` |
| `com.android.thememanager.activity.ThemeGateActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.mine.others.ThirdPartyPickersActivity` | `implicit` | — |
| `com.miui.maml.MamlConfigSettings` | `implicit` | — |
| `com.miui.maml.ThirdAppPicker` | `implicit` | — |
| `com.android.thememanager.activity.DebugModeActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.android.thememanager.activity.RemoteConfigDebugActivity` | `false` | — |
| `com.android.thememanager.activity.WanXiangDebugActivity` | `false` | — |
| `com.android.thememanager.activity.StorageMigrationTipActivity` | `implicit` | — |
| `com.android.thememanager.theme.card.ImmersiveCardActivity` | `implicit` | — |
| `com.android.thememanager.util.ai.AIFromSettingsActivity` | `true` | `com.android.settings.action.AI_ENHANCED_SETTINGS` |
| `com.android.thememanager.wallpaper.ai.AiWallpaperListActivity` | `true` | `miui.intent.action.AI_WALLPAPER_LIST`, `android.intent.category.DEFAULT` |
| `com.android.thememanager.wallpaper.ai.AIWallpaperResumeActivity` | `true` | — |
| `com.android.thememanager.theme.landing.ResourcePageActivity` | `implicit` | — |
| `com.android.thememanager.widget.detail.WidgetDetailActivity` | `false` | — |
| `com.android.thememanager.appwidget.WidgetRouterActivity` | `false` | — |
| `com.personalizedEditor.activity.WallpaperEffectDialogActivity` | `true` | `miui.intent.action.THEME_WALLPAPER_EDITOR_PREVIEW`, `android.intent.category.DEFAULT` |
| `com.android.thememanager.mine.settings.wallpaper.linkedpaper.LinkedWallPaperActivity` | `true` | — |
| `com.android.thememanager.disaster.SafeModeActivity` | `false` | — |
| `com.android.thememanager.trial.ResourceTrialDialogActivity` | `false` | — |
| `com.android.thememanager.activity.ThemeSettingsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.mine.local.settings.ThemePreferenceActivity` | `implicit` | — |
| `com.android.thememanager.mine.designer.home.DesignerActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.mine.designer.followed.MyFollowActivity` | `false` | — |
| `com.android.thememanager.mine.others.ResourceExchangeActivity` | `implicit` | — |
| `com.android.thememanager.mine.local.customize.ComponentActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.mine.superwallpaper.ui.SuperWallpaperListActivity` | `false` | — |
| `com.android.thememanager.mine.superwallpaper.ui.UnitySuperWallpaperDetailActivity` | `false` | — |
| `com.android.thememanager.mine.settings.FontSettingsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.thememanager.settings.WallpaperSettingsActivity` | `true` | `miui.intent.action.THEME_WALLPAPER_PICKER_PAGE`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |

*...and 81 additional activities omitted for brevity.*

### Services (`28`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.thememanager.wallpaper.ai.core.AIWallpaperService` | `implicit` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |
| `com.android.thememanager.service.ThemeService` | `true` | — |
| `com.android.thememanager.service.ThemeSchedulerService` | `implicit` | — |
| `com.android.thememanager.cloudbackup.ThemeCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.miui.global.module_push.FirebaseMessagingService` | `false` | — |
| `com.android.thememanager.push.firebase.ThemeFirebaseMessagingService` | `false` | — |
| `com.android.thememanager.basemodule.externalresourcedownload.service.ExternalResourceDownloadService` | `true` | `miui.intent.action.EXTERNAL_RESOURCE_DOWNLOAD` |
| `com.android.thememanager.basemodule.service.VideoWallpaperService` | `true` | — |
| `com.android.thememanager.basemodule.depthvideo.service.DepthVideoDownloadService` | `true` | `miui.intent.action.DEPTH_VIDEO_DOWNLOAD` |
| `com.android.thememanager.basemodule.utils.floatingwindow.FloatingWindowService` | `implicit` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.applovin.impl.adview.activity.FullscreenAdService` | `false` | — |
| `com.applovin.impl.adview.activity.AppRestartDuringAdDetectionService` | `false` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.miui.global.module_push.jobservice.NotificationJobService` | `implicit` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.xiaomi.downloader.service.DownloadService` | `false` | — |

### Broadcast Receivers (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.thememanager.service.ThemeTaskReceiver` | `true` | `android.provision.action.PROVISION_START`, `miui.intent.action.CLEAR_THEME_RUNTIME_DATA` |
| `com.android.thememanager.ThemeBugreportDumpReceiver` | `true` | `com.miui.core.intent.ACTION_DUMP_CACHED_LOG` |
| `com.android.thememanager.ResourceDownloadReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.android.thememanager.miuixcompat.AppReplacedReceiver` | `true` | `com.miui.action.APP_REPLACED_ACTION_FOR_THEME` |
| `com.android.thememanager.miuixcompat.ThemeReplacedReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.android.thememanager.appwidget.provider.ThemeRecommendProvider_4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.android.thememanager.action.APPWIDGET_CHANGE_DATA` |
| `com.android.thememanager.appwidget.provider.ThemePopularProvider_2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.android.thememanager.action.APPWIDGET_CHANGE_DATA` |
| `com.android.thememanager.appwidget.provider.ThemeMoreProvider_4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.android.thememanager.action.APPWIDGET_CHANGE_DATA` |
| `com.android.thememanager.appwidget.provider.RingtoneNewProvider_2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.android.thememanager.action.APPWIDGET_CHANGE_DATA` |
| `com.android.thememanager.appwidget.provider.RingtoneAddProvider_2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.android.thememanager.action.APPWIDGET_CHANGE_DATA` |
| `com.android.thememanager.CotaSolutionOperatorReceiver` | `true` | `com.android.updater.action.COTA_CARRIER` |
| `com.android.thememanager.trial.ThemeTrialReceiver` | `true` | `com.android.thememanager.action.ACTION_THEME_TRIAL_EXPIRED` |
| `com.android.thememanager.basemodule.resource.PriorityStorageBroadcastReceiver` | `true` | `miui.intent.action.PRIORITY_STORAGE`, `miui.intent.extra.PRIORITY_STORAGE_KILL_APP` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.miui.global.module_push.notification.NotificationCancelReceiver` | `false` | `com.miui.global.module_push.notification.action.NOTIFICATION_CANCELLED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.market.sdk.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |

### Content Providers (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.thememanager.service.ThemeRuntimeDataProvider` | `true` | — |
| `com.android.thememanager.maml.MamlDataProvider` | `true` | — |
| `com.android.thememanager.service.ThemeProvider` | `true` | — |
| `com.android.thememanager.controller.RemoteIconProvider` | `true` | — |
| `com.android.thememanager.service.ThemeGlimProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.thememanager.service.ThemeOtaUpdateProvider` | `true` | — |
| `com.android.thememanager.service.provider.SystemAdContentProvider` | `true` | — |
| `com.android.thememanager.wallpaper.subscription.provider.AutoChangeWallpaperProvider` | `true` | — |
| `com.android.thememanager.wallpaper.WallpaperServiceProvider` | `true` | — |
| `com.android.thememanager.service.ThemeGlobalSearchProvider` | `true` | — |
| `com.android.thememanager.appwidget.WidgetContentProvider` | `false` | — |
| `com.android.thememanager.service.OnlineProvider` | `true` | — |
| `com.android.thememanager.mine.settings.wallpaper.settingsearch.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.android.thememanager.mine.settings.wallpaper.external.AodPreviewProvider` | `true` | — |
| `com.theme.pet.maml.AiPetProvider` | `true` | — |
| `com.theme.pet.maml.MamlTrackProvider` | `true` | — |
| `com.android.thememanager.basemodule.miuixcompat.MiuixCheckProvider` | `true` | — |
| `com.android.thememanager.basemodule.ai.AiSupportProvider` | `true` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.market.sdk.LazyFileProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.thememanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `miui.keyguard.editor.WRITE_EDITOR_FILE`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `android.supports_size_changes`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_description_content`
- `app_description_title`
- `app_hide_enable`
- `app_remove_icon_description_content`
- `app_remove_icon_description_title`
- `applovin.sdk.key`
- `com.android.thememanager.SET_SYSTEM_WALLPAPER_WITH_FLAG`
- `com.google.android.gms.ads.AD_MANAGER_APP`
- `com.google.android.gms.ads.APPLICATION_ID`
- `com.google.android.gms.ads.flag.OPTIMIZE_AD_LOADING`
- `com.google.android.gms.ads.flag.OPTIMIZE_INITIALIZATION`
- `com.google.android.gms.version`
- `com.google.firebase.messaging.default_notification_color`
- `com.google.firebase.messaging.default_notification_icon`
- `com.miui.system`
- `com.sensorsdata.analytics.android.DisableTrackDeviceId`
- `com.xiaomi.mobileads.applovin.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_SECRET`
- `com.xiaomi.mobileads.pangle.APP_KEY`
- `com.xiaomi.mobileads.unity.APP_ID`
- `com_android_thememanager_support_screen_on`
- `firebase_analytics_collection_enabled`
- `firebase_crashlytics_collection_enabled`
- `firebase_messaging_auto_init_enabled`
- `firebase_performance_collection_enabled`
- `global_app_hide_enable`
- `google_analytics_adid_collection_enabled`
- `ignore_rro_relaunch`
- `miui.supportFlipFullScreen`
- `notch.config`
- `org.apache.http.legacy`
- `required_permissions`
- `spring`
- `supportHomeEffect`
- `theme`
- `theme_carousel_version`
- `theme_disable_custom_region`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_keyguard_disabled`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.miui_scout_enable`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.stability.lightweightscout.enable`
- `persist.sys.stability.scout.enable`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.xms.version`
- `ro.miui.build.region`
- `ro.miui.business.version`
- `ro.miui.cta`
- `ro.miui.cust_device`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.google.csp`
- `ro.miui.has_cust_partition`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.global_theme_apply`
- `ro.miui.ui.font.mi_font_path`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/precust_theme/`
- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.deskclock`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info`
- `content://com.android.thememanager.appwidget.data_provider`
- `content://com.android.thememanager.fileprovider/linked_wallpaper_videos/`
- `content://com.android.thememanager.provider/`
- `content://com.android.thememanager.theme_provider`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.android.globalminusscreen.provider`
- `content://com.mi.globalminusscreen.maml.expand.maml.external`
- `content://com.mi.globalminusscreen.maml.expand.maml.track`
- `content://com.mi.globalminusscreen.provider`
- `content://com.mi.globalminusscreen.widget.external`
- `content://com.mi.health.provider.main/`
- `content://com.miui.analytics.OneTrackProvider/cloudConfig`
- `content://com.miui.analytics.OneTrackProvider/crashLogConfig`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.android.fashiongallery.lockscreen_magazine_provider`
- `content://com.miui.android.fashiongallery.thirdPartyWallpaperProvider`
- `content://com.miui.aod.settings`
- `content://com.miui.fliphome`
- `content://com.miui.home.launcher.bigicon.iconsize`
- `content://com.miui.home.maml_provider`
- `content://com.miui.maml.provider`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DELETE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`31`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libMiMainColor.so` | `354.2 KB` |
| `lib/arm64-v8a/libMiVideoSDK.so` | `3.76 MB` |
| `lib/arm64-v8a/libanr-catch.so` | `251.6 KB` |
| `lib/arm64-v8a/libapminsighta.so` | `99.9 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `121.4 KB` |
| `lib/arm64-v8a/libapplovin-native-crash-reporter.so` | `823.4 KB` |
| `lib/arm64-v8a/libbuffer_pgl.so` | `8.8 KB` |
| `lib/arm64-v8a/libfile_lock_pgl.so` | `6.2 KB` |
| `lib/arm64-v8a/libjnidispatch.so` | `162.1 KB` |
| `lib/arm64-v8a/libmglnative.so` | `1011.9 KB` |
| `lib/arm64-v8a/libmiffmpeg.so` | `2.93 MB` |
| `lib/arm64-v8a/libmiuidiffpatcher.so` | `72.8 KB` |
| `lib/arm64-v8a/libnms.so` | `289.8 KB` |
| `lib/arm64-v8a/libpglarmor.so` | `67.0 KB` |
| `lib/arm64-v8a/libsdk_patcher_jni.so` | `105.0 KB` |
| `lib/arm64-v8a/libsuperdownload_ffi.so` | `3.85 MB` |
| `lib/arm64-v8a/libtt_ugen_layout.so` | `430.3 KB` |
| `lib/armeabi-v7a/libMiMainColor.so` | `225.8 KB` |
| `lib/armeabi-v7a/libanr-catch.so` | `184.2 KB` |
| `lib/armeabi-v7a/libapminsighta.so` | `83.5 KB` |
| `lib/armeabi-v7a/libapminsightb.so` | `98.0 KB` |
| `lib/armeabi-v7a/libapplovin-native-crash-reporter.so` | `469.1 KB` |
| `lib/armeabi-v7a/libbuffer_pgl.so` | `6.4 KB` |
| `lib/armeabi-v7a/libfile_lock_pgl.so` | `4.6 KB` |
| `lib/armeabi-v7a/libjnidispatch.so` | `113.6 KB` |
| `lib/armeabi-v7a/libmiuidiffpatcher.so` | `52.6 KB` |
| `lib/armeabi-v7a/libnms.so` | `193.6 KB` |
| `lib/armeabi-v7a/libpglarmor.so` | `45.9 KB` |
| `lib/armeabi-v7a/libsdk_patcher_jni.so` | `76.7 KB` |
| `lib/armeabi-v7a/libsuperdownload_ffi.so` | `2.52 MB` |
| `lib/armeabi-v7a/libtt_ugen_layout.so` | `334.1 KB` |

### Bundled Assets (`403` total, top 40 shown)

- `assets/Beihaibei-Regular_colon.otf` (`17.0 KB`)
- `assets/C800.ttf` (`9.8 KB`)
- `assets/ChronicleDisplayCompressed-Semibold.otf` (`4.7 KB`)
- `assets/Cursive-Regular.otf` (`7.5 KB`)
- `assets/DelaGothicOne-HZ.otf` (`3.0 KB`)
- `assets/InterMono-SemiBold.otf` (`3.9 KB`)
- `assets/MiSansRounded-Medium_colon.otf` (`22.3 KB`)
- `assets/MiSerifDisplaySC_colon-Medium.otf` (`40.1 KB`)
- `assets/MiSerifSCVF.ttf` (`218.3 KB`)
- `assets/MiSerifTCVF.ttf` (`242.1 KB`)
- `assets/MochiyPopOne-Regularmono.otf` (`3.6 KB`)
- `assets/ShadowsIntoLightchinese-CHN.otf` (`11.5 KB`)
- `assets/Torokamono-medium.otf` (`3.4 KB`)
- `assets/animation/images/img_0.png` (`21.7 KB`)
- `assets/animation/swipe_guide.json` (`148.6 KB`)
- `assets/animation/tap_to_preview.json` (`8.4 KB`)
- `assets/animation/wallpaper_detail_tap_preview.json` (`6.9 KB`)
- `assets/audience_network/classes.dex` (`55.7 KB`)
- `assets/audience_network/classes2.dex` (`4.99 MB`)
- `assets/config/kg_classic_plus_style2.json` (`0.5 KB`)
- `assets/config/kg_classic_plus_style3.json` (`0.5 KB`)
- `assets/config/kg_classic_style1.json` (`0.5 KB`)
- `assets/config/kg_classic_style4.json` (`0.5 KB`)
- `assets/config/kg_classic_style5.json` (`0.5 KB`)
- `assets/config/kg_classic_style5_global.json` (`0.5 KB`)
- `assets/config/kg_classic_style6.json` (`0.5 KB`)
- `assets/config/kg_classic_style7.json` (`0.5 KB`)
- `assets/config/kg_doodle_style1.json` (`0.6 KB`)
- `assets/config/kg_eastern_a_style1.json` (`0.4 KB`)
- `assets/config/kg_eastern_a_style2.json` (`0.4 KB`)
- `assets/config/kg_eastern_a_style3.json` (`0.5 KB`)
- `assets/config/kg_eastern_a_style4.json` (`0.5 KB`)
- `assets/config/kg_eastern_b_style1.json` (`0.5 KB`)
- `assets/config/kg_eastern_b_style2.json` (`0.5 KB`)
- `assets/config/kg_eastern_c_style1.json` (`1.0 KB`)
- `assets/config/kg_eastern_c_style2.json` (`1.0 KB`)
- `assets/config/kg_eastern_c_style3.json` (`1.0 KB`)
- `assets/config/kg_eastern_c_style4.json` (`0.5 KB`)
- `assets/config/kg_magazine_a_style3.json` (`0.6 KB`)
- `assets/config/kg_magazine_b_style1.json` (`0.7 KB`)

