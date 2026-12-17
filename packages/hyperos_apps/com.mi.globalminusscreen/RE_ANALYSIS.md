# Deep Reverse Engineering Analysis: `com.mi.globalminusscreen`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mi.globalminusscreen` |
| **Label** | `App vault` |
| **APK Path** | `/data/app/~~QzIb-sS2ebkoqa0wYk2MtA==/com.mi.globalminusscreen-3m3A0ZQQ1GDldDpyR7LXjQ==/base.apk` |
| **APK Size** | `48.12 MB` (`50,460,063` bytes) |
| **SHA-256** | `7728e59d056c9fd644ba1cd597300bf423d60f19fe66051229313530b3806421` |
| **Version** | `13.75.0` (code `20260908`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `6`
- **Total Classes**: `45,633` | **Methods**: `313,206` | **Fields**: `330,145` | **Strings**: `318,149`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `ads_mobile_sdk` | `3499` |
| `com.zeus.gmc.sdk` | `3325` |
| `com.google.android.gms` | `2555` |
| `com.bytedance.sdk.openadsdk` | `2199` |
| `com.google.crypto.tink` | `1810` |
| `p.haeg.w` | `1673` |
| `io.branch.search.internal` | `1398` |
| `com.google.android.material` | `1048` |
| `com.google.common.collect` | `858` |
| `com.bytedance.sdk.component` | `721` |
| `com.mi.appfinder.ui` | `647` |
| `com.mi.globalminusscreen.service` | `629` |
| `io.reactivex.rxjava3.internal` | `593` |
| `b` | `541` |
| `com.fasterxml.jackson.databind` | `528` |
| `io.reactivex.internal.operators` | `473` |
| `com.google.android.play` | `390` |
| `com.mi.globalminusscreen.picker` | `367` |
| `com.google.protobuf` | `360` |
| `com.google.firebase.crashlytics` | `332` |
| `com.google.common.util` | `298` |
| `com.mi.ai.search` | `272` |
| `com.google.android.datatransport` | `268` |
| `com.bytedance.adsdk.ud` | `255` |
| `kotlinx.coroutines.flow` | `243` |
| `com.bytedance.adsdk.ugeno` | `240` |
| `io.branch.sdk.workflows` | `224` |
| `com.miui.maml.elements` | `211` |
| `com.google.android.libraries` | `204` |
| `androidx.camera.core.impl` | `193` |
| `androidx.camera.camera2.internal` | `193` |
| `com.miui.maml` | `187` |
| `com.xiaomi.miglobaladsdk.internal` | `184` |
| `androidx.appcompat.widget` | `178` |
| `com.bykv.vk.openvk` | `178` |

### AIDL / Binder IPC Stubs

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
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.xiaomi.aicr.IAiCrCoreService$Stub`
- `com.xiaomi.aicr.IAiCrCoreService$Stub$Proxy`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadCallback$Stub`
- `com.xiaomi.aicr.IDownloadCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadListener$Stub`
- `com.xiaomi.aicr.IDownloadListener$Stub$Proxy`
- `com.xiaomi.aicr.cognition.IAppSuggestInterface$Stub`
- `com.xiaomi.aicr.cognition.IAppSuggestInterface$Stub$Proxy`
- `com.xiaomi.aicr.cognition.ICognitionAudioInterface$Stub`
- `com.xiaomi.aicr.cognition.ICognitionAudioInterface$Stub$Proxy`
- `com.xiaomi.aicr.cognition.ICognitionEngineInterface$Stub`
- `com.xiaomi.aicr.cognition.ICognitionEngineInterface$Stub$Proxy`
- `com.xiaomi.aicr.cognition.ISceneRecognitionInterface$Stub`
- `com.xiaomi.aicr.cognition.ISceneRecognitionInterface$Stub$Proxy`
- `com.xiaomi.trustservice.mipcc.IDeviceAiSecurityAgent$Stub`
- `com.xiaomi.trustservice.mipcc.IDeviceAiSecurityAgent$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `104` | **Services**: `35` | **Receivers**: `46` | **Providers**: `34`
- **Uses Permissions**: `101` | **Custom Permissions**: `5` | **Shared Libraries**: `23`

### Activities (`104`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mi.globalminusscreen.MainActivity` | `true` | — |
| `com.mi.globalminusscreen.LauncherAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.mi.globalminusscreen.service.screentime.ui.ScreenTimeDetailPage` | `false` | `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.service.globalsearch.GlobalSearchActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.ads.AdActivity` | `implicit` | — |
| `com.mi.globalminusscreen.picker.business.detail.PickerDetailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.picker.business.detail.PickerGadgetDetailActivity` | `false` | — |
| `com.mi.globalminusscreen.service.sticker.view.StickerActivity` | `false` | — |
| `com.mi.globalminusscreen.service.sticker.view.FullScreenStickerActivity` | `false` | — |
| `com.mi.globalminusscreen.MainWidgetCenterActivity` | `true` | — |
| `com.mi.globalminusscreen.picker.business.detail.MainWidgetCenterDetailActivity` | `true` | — |
| `com.mi.globalminusscreen.picker.business.detail.MainWidgetCenterGadgetDetailActivity` | `false` | — |
| `com.mi.globalminusscreen.maml.EditMamlWidgetActivity` | `true` | `android.intent.action.EDIT`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.widget.WidgetConfigBridgeActivity` | `implicit` | — |
| `com.mi.globalminusscreen.utils.BridgeActivity` | `implicit` | — |
| `com.mi.globalminusscreen.gdpr.PrivacyActivity` | `implicit` | — |
| `com.mi.globalminusscreen.utils.DispatchActivity` | `true` | `android.intent.action.VIEW`, `android.intent.action.EDIT`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.utils.HealthDispatchActivity` | `true` | `android.intent.action.VIEW`, `android.intent.action.EDIT`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.picker.business.home.pages.PickerHomeActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.picker.business.home.pages.ReplaceMamlWidgetActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.picker.business.home.pages.PickerSearchActivity` | `implicit` | — |
| `com.mi.globalminusscreen.picker.business.home.pages.MainWidgetCenterSearchActivity` | `true` | — |
| `com.mi.globalminusscreen.picker.business.home.pages.PickerStackActivity` | `implicit` | — |
| `com.mi.globalminusscreen.picker.business.home.pages.MainWidgetCenterCategoryActivity` | `false` | — |
| `com.mi.globalminusscreen.picker.business.home.pages.PickerHomeThirdPartyActivity` | `false` | — |
| `com.mi.globalminusscreen.settings.PASettingActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.MONKEY`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.settings.AppVaultSettingActivity` | `true` | — |
| `com.mi.globalminusscreen.gdpr.GDPRSettingActivity` | `true` | — |
| `com.mi.globalminusscreen.settings.GDSettingActivity` | `true` | — |
| `com.mi.globalminusscreen.settings.PASettingEntranceActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.MONKEY`, `com.mi.globalminusscreen.action.LAUNCHER_PERSONAL_ASSISTANT_SETTING` |
| `com.mi.globalminusscreen.settings.PASwitchSettingActivity` | `true` | — |
| `com.mi.globalminusscreen.picker.business.list.activity.PickerAppListActivity` | `implicit` | — |
| `com.mi.globalminusscreen.picker.business.list.activity.MainWidgetCenterAppListActivity` | `implicit` | — |
| `com.mi.globalminusscreen.picker.business.list.activity.PickerMaMlListActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.mi.globalminusscreen.web.WebViewActivity` | `false` | — |
| `com.mi.globalminusscreen.service.cleaner.BoostActivity` | `false` | — |
| `com.mi.globalminusscreen.service.health.ExerciseDetailActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.service.cricket.settings.CricketSettingActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.service.cricket.allscores.CricketCardAllScoresActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.service.newsfeed.newsflow.NewsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.mi.globalminusscreen.service.newsfeed.newsflow.ContentCenterActivity` | `true` | — |
| `com.mi.globalminusscreen.gdpr.AboutAppVaultActivity` | `implicit` | — |
| `com.mi.globalminusscreen.gdpr.PartnerPolicyActivity` | `implicit` | — |
| `com.mi.globalminusscreen.service.top.shortcuts.ShortCutsSettingActivity` | `implicit` | — |
| `com.mi.globalminusscreen.service.top.shortcuts.AppPickerActivity` | `implicit` | — |

*...and 59 additional activities omitted for brevity.*

### Services (`35`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mi.globalminusscreen.core.overlay.AssistantOverlayService` | `true` | — |
| `com.mi.globalminusscreen.service.cricket.CricketRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.superdownload.service.DownloadService` | `false` | — |
| `com.mi.globalminusscreen.service.newsfeed.NewsFeedRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.videos.VideosRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.booking.BookingRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.mintgames.MintGamesRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.novel.NovelRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.utilities.UtilitiesRemoteViewsService` | `implicit` | — |
| `com.mi.globalminusscreen.service.ecommerce.EcommerceWidgetService` | `implicit` | — |
| `com.mi.globalminusscreen.push.fcmpush.MiFirebaseMessagingService` | `false` | — |
| `com.mict.instantweb.service.CustomTabsConnectionService` | `false` | `com.mi.browser.customtabs.action.CustomTabsService` |
| `com.mi.appfinder.ui.drawer.service.AppFinderService` | `true` | `com.mi.appfinder.action.APPFINDER_SERVICE` |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `io.branch.search.internal.multiprocess.BranchSearchService` | `false` | — |
| `io.branch.search.internal.rawsqlite.BundleUpdateService` | `false` | — |
| `io.branch.search.internal.rawsqlite.SQLUpdaterService` | `false` | — |
| `io.branch.search.internal.services.ScheduledQueryService` | `false` | — |
| `io.branch.search.internal.services.PingService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.global.module_push.FirebaseMessagingService` | `false` | — |
| `com.miui.global.module_push.jobservice.NotificationJobService` | `implicit` | — |
| `com.google.android.play.core.assetpacks.AssetPackExtractionService` | `true` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`46`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mi.globalminusscreen.service.operation.fill.OperationFillWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.advancedtools.AdvancedToolsWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.mediapromotion.MediaPromotionWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.mediapromotion.MediaPromotionExperienceWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.health.HealthWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `health.action.APPWIDGET_HEALTH_RESUME` |
| `com.mi.globalminusscreen.service.health.HealthWidgetProvider_2x1` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `health.action.APPWIDGET_HEALTH_RESUME` |
| `com.mi.globalminusscreen.service.constellation.ConstellationWidgetProvider2x1` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.constellation.ConstellationWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.cricket.CricketWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.newsfeed.NewsFeedWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.newsfeed.NewsFeedWidgetProvider2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.newsfeed.NewsFeedWidgetProvider4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.videos.VideosWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.videos.VideosWidgetProvider4x4` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.booking.BookingWidgetProvider4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.booking.BookingWidgetProvider2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.mintgames.MintGamesWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.novel.NovelWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.utilities.UtilitiesWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.service.ecommerce.EcommerceWidgetProvider4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.ecommercedpa.EcommerceWidgetDpaProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.ecommercedpa.DiffSizeIconEcommerceWidgetDpaProvider4x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.ecommercedpa.SameIconEcommerceWidgetDpaProvider4x4` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.mi.globalminusscreen.service.sports.SummerGamesWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `com.mi.globalminusscreen.widget.action.NETWORK_CHANGED` |
| `com.mi.globalminusscreen.devmode.DevModeReceiver` | `true` | — |
| `com.mi.globalminusscreen.utils.aer.ProvisionCompleteReceiver` | `false` | `android.provision.action.PROVISION_COMPLETE` |
| `com.mi.globalminusscreen.push.weatherpush.WeatherPushMorningAlarmReceiver` | `false` | — |
| `com.mi.globalminusscreen.push.weatherpush.WeatherPushEveningAlarmReceiver` | `false` | — |
| `com.mi.globalminusscreen.service.free.FreeWidget2x2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `health.action.APPWIDGET_HEALTH_SET_LISTENER` |
| `com.mi.globalminusscreen.service.free.FreeWidget2x2_2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `health.action.APPWIDGET_HEALTH_SET_LISTENER` |
| `com.mi.appfinder.ui.globalsearch.migration.MigrationBroadcastReceiver` | `true` | — |
| `com.mi.appfinder.ui.globalsearch.aisearch.answers.widget.AiAnswers4x2WidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.CONFIGURATION_CHANGED` |
| `com.mi.appfinder.ui.globalsearch.aisearch.answers.widget.AiAnswers2x1WidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.CONFIGURATION_CHANGED` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

*...and 1 additional broadcast receivers omitted for brevity.*

### Content Providers (`34`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mi.globalminusscreen.service.globalsearch.GlobalSearchProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.mi.globalminusscreen.widget.provider.WidgetExternalProvider` | `true` | — |
| `com.mi.globalminusscreen.provider.AppvaultProvider` | `true` | — |
| `com.mi.globalminusscreen.service.health.MaMLHealthDataProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.cloud.MaMlCloudProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.track.MaMlTrackProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.storage.MaMlStorageProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.screentime.MaMlScreenTimeProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.sticker.MaMlStickerProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.preloadweb.MaMlPreloadWebProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.external.MamlExternalProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.external.MamlExternalTrackProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.external.MamlSystemInfoProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.preadd.MaMlPreAddUpdateProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.preadd.MaMlPreAddProgressProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.preadd.MaMlPreAddImageLoadProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.appversion.AppVersionQueryProvider` | `true` | — |
| `com.mi.globalminusscreen.maml.expand.util.MamlUtilProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.mict.utils.MictFileProvider` | `false` | — |
| `com.mi.appfinder.ui.drawer.FinderProvider` | `true` | — |
| `com.mi.appfinder.ui.globalsearch.migration.PreferenceDataProvider` | `true` | — |
| `com.mi.appfinder.ui.globalsearch.migration.HistoryDataProvider` | `true` | — |
| `com.mi.ai.search.business.answers.provider.AiSearchFileProvider` | `false` | — |
| `io.branch.search.internal.multiprocess.BncContentProvider` | `false` | — |
| `io.branch.search.internal.multiprocess.ImageLoadingContentProvider` | `false` | — |
| `io.branch.search.internal.multiprocess.UserAgentProvider` | `false` | — |
| `io.branch.search.internal.control.BranchAdbProvider` | `true` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `io.sentry.android.core.SentryInitProvider` | `false` | — |
| `io.sentry.android.core.SentryPerformanceProvider` | `false` | — |
| `me.jessyan.autosize.InitProvider` | `false` | — |

### Custom Permissions Declared

- `com.mi.appfinder.normal.permission.FINDER_ACCESS`
- `com.mi.globalminusscreen.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.mi.globalminusscreen.permission.ACCESS_ACTIVITY`
- `com.mi.globalminusscreen.permission.WIDGET_READ_SETTINGS`
- `com.mi.globalminusscreen.permission.WIDGET_WRITE_SETTINGS`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.camera.extensions.impl`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.gms.ads.APPLICATION_ID`
- `com.miui.system`
- `design_height_in_dp`
- `design_width_in_dp`
- `dynamicoverscroller`
- `folme`
- `global_app_hide_enable`
- `google_analytics_adid_collection_enabled`
- `google_analytics_ssaid_collection_enabled`
- `is_support_carousel_jump`
- `maml_external_local_add_provider_enable`
- `maml_external_provider_enable`
- `maml_external_provider_version`
- `miuiwidget.global.compat.version`
- `spring`
- `supportHomeBlur`
- `supportOverlay`
- `supportPOCOHome`
- `support_global_search`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.gps.polaris`
- `persist.sys.language`
- `persist.sys.locale`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.miui_scout_enable`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.stability.lightweightscout.enable`
- `persist.sys.stability.scout.enable`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.xms.version`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.cust_device`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.internal.storage`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.locale.region`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu`
- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.contacts/contacts`
- `content://com.android.thememanager.icon`
- `content://com.android.thememanager.theme_provider`
- `content://com.google.android.gallery3d`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mfashiongallery.emag.file/dkmgs/wallpaper`
- `content://com.mi.android.globalminusscreen.provider`
- `content://com.mi.globalminusscreen.maml.expand.maml.external`
- `content://com.mi.globalminusscreen.search.history`
- `content://com.mi.globalminusscreen.search.sharedpreferences`
- `content://com.miui.analytics.OneTrackProvider/crashLogConfig`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.maml.provider`
- `content://com.miui.msa.global.retryBufferProvider/retry_entries`
- `content://com.miui.powercenter.provider`
- `content://com.miui.securitycenter.app.hide`
- `content://com.miui.securitycenter.widgetProvider/getCleanMasterData`
- `content://com.miui.securitycenter.widgetProvider/getMemoryData`
- `content://com.miui.securitycenter.widgetProvider/getPowerData`
- `content://com.miui.securitycenter.widgetProvider/getSecurityScanData`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APP_ERROR`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.BUG_REPORT`
- `android.intent.action.CAMERA_BUTTON`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CONTENT_CHANGED`
- `android.intent.action.CREATE_SHORTCUT`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DELETE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOCK_EVENT`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EDIT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INPUT_METHOD_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`16`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libanr-catch.so` | `251.6 KB` |
| `lib/arm64-v8a/libapminsighta.so` | `99.9 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `121.4 KB` |
| `lib/arm64-v8a/libbuffer_pgl.so` | `8.8 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `1.23 MB` |
| `lib/arm64-v8a/libfile_lock_pgl.so` | `6.2 KB` |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | `31.8 KB` |
| `lib/arm64-v8a/libmmkv.so` | `701.4 KB` |
| `lib/arm64-v8a/libnativekey-lib.so` | `4.3 KB` |
| `lib/arm64-v8a/libnms.so` | `289.8 KB` |
| `lib/arm64-v8a/libobjectbox-jni.so` | `2.42 MB` |
| `lib/arm64-v8a/libpglarmor.so` | `67.0 KB` |
| `lib/arm64-v8a/libsqlite3ext.so` | `24.6 KB` |
| `lib/arm64-v8a/libsqlite3x.so` | `1.33 MB` |
| `lib/arm64-v8a/libsurface_util_jni.so` | `4.8 KB` |
| `lib/arm64-v8a/libtt_ugen_layout.so` | `430.3 KB` |

### Bundled Assets (`110` total, top 40 shown)

- `assets/ai_chat_loading.json` (`4.6 KB`)
- `assets/ai_chat_loading_dark.json` (`4.5 KB`)
- `assets/ai_chat_loading_rtl.json` (`4.5 KB`)
- `assets/ai_chat_typing_anim.json` (`5.1 KB`)
- `assets/ai_chat_typing_anim_dark.json` (`5.2 KB`)
- `assets/ai_search_answers_searchbar_light_anim.json` (`11.5 KB`)
- `assets/ai_search_answers_searchbar_night_anim.json` (`10.9 KB`)
- `assets/appfinder_ad_default_config.txt` (`1.3 KB`)
- `assets/default-style-config.txt` (`1.6 KB`)
- `assets/default/picker_default.json` (`159.8 KB`)
- `assets/defaultWorkflows/AUTO_SUGGEST.json` (`4.3 KB`)
- `assets/defaultWorkflows/AUTO_SUGGEST_BRANCH.json` (`2.0 KB`)
- `assets/defaultWorkflows/AUTO_SUGGEST_GOOGLE.json` (`2.5 KB`)
- `assets/defaultWorkflows/SEARCH.json` (`44.8 KB`)
- `assets/defaultWorkflows/SEARCH_PARTNER_CONFIG.json` (`6.6 KB`)
- `assets/defaultWorkflows/ZERO_STATE.json` (`11.1 KB`)
- `assets/defaultWorkflows/ZERO_STATE_DEBUG_OPTIONS.json` (`3.0 KB`)
- `assets/defaultWorkflows/ZERO_STATE_MERGE.json` (`6.0 KB`)
- `assets/dexopt/baseline.prof` (`4.8 KB`)
- `assets/dexopt/baseline.profm` (`0.5 KB`)
- `assets/dic` (`3.9 KB`)
- `assets/fonts/misymbol_vf.ttf` (`127.1 KB`)
- `assets/images_rtl/img_0.png` (`35.6 KB`)
- `assets/images_rtl/img_1.png` (`4.4 KB`)
- `assets/images_rtl/img_2.png` (`16.1 KB`)
- `assets/images_rtl/img_3.png` (`1.6 KB`)
- `assets/layout/ai/default_config.json` (`0.3 KB`)
- `assets/layout/ai/id/2x2/default_config.json` (`0.6 KB`)
- `assets/layout/ai/id/4x2/default_config.json` (`0.3 KB`)
- `assets/layout/ai/id/default_config.json` (`0.3 KB`)
- `assets/layout/ai/tr/2x2/default_config.json` (`0.6 KB`)
- `assets/layout/ai/tr/4x2/default_config.json` (`0.3 KB`)
- `assets/layout/ai/tr/default_config.json` (`0.3 KB`)
- `assets/layout/br/default_config.json` (`1.4 KB`)
- `assets/layout/default_config.json` (`1.4 KB`)
- `assets/layout/es/default_config.json` (`1.4 KB`)
- `assets/layout/id/default_config.json` (`1.4 KB`)
- `assets/layout/in/default_config.json` (`1.7 KB`)
- `assets/layout/origin/default_config.json` (`0.6 KB`)
- `assets/layout/origin/in/default_config.json` (`0.6 KB`)

