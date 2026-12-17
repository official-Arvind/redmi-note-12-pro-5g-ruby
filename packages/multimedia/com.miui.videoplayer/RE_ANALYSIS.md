# Deep Reverse Engineering Analysis: `com.miui.videoplayer`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.videoplayer` |
| **Label** | `Mi Video` |
| **APK Path** | `/product/priv-app/MIUIVideoPlayer/MIUIVideoPlayer.apk` |
| **APK Size** | `101.15 MB` (`106,060,528` bytes) |
| **SHA-256** | `02e0a56ad1cc5a7b361900bf9993af23f556f904ebd8da0313b95c373762cf3e` |
| **Version** | `2025022508(MiVideo-GROM)` (code `2025022598`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a x86_64` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `12`
- **Total Classes**: `69,050` | **Methods**: `457,229` | **Fields**: `675,051` | **Strings**: `537,313`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `8118` |
| `com.miui.video.biz` | `4862` |
| `com.yandex.mobile.ads` | `4246` |
| `com.yandex.div2` | `3999` |
| `com.miui.video.service` | `3097` |
| `com.google.ads.interactivemedia` | `1997` |
| `com.bytedance.sdk.openadsdk` | `1514` |
| `io.appmetrica.analytics.impl` | `1273` |
| `com.yandex.div.core` | `1060` |
| `com.zeus.gmc.sdk` | `1042` |
| `com.google.android.material` | `833` |
| `io.reactivex.internal.operators` | `823` |
| `com.miui.video.gallery` | `781` |
| `com.miui.video.base` | `775` |
| `com.google.android.exoplayer2` | `751` |
| `com.bytedance.sdk.component` | `677` |
| `com.google.common.collect` | `638` |
| `com.miui.video.common` | `579` |
| `com.miui.video.player` | `572` |
| `freemarker.core` | `533` |
| `com.bykv.vk.openvk` | `491` |
| `com.xiaomi.passport.ui` | `384` |
| `io.grpc.internal` | `364` |
| `androidx.datastore.preferences.protobuf` | `354` |
| `com.hunantv.media.player` | `345` |
| `com.yandex.div.internal` | `320` |
| `com.my.target` | `299` |
| `kotlinx.coroutines.flow` | `296` |
| `com.yandex.div.evaluable` | `277` |
| `com.miui.video.global` | `275` |
| `androidx.core.view` | `272` |
| `com.google.firebase.crashlytics` | `254` |
| `j$.util.stream` | `243` |
| `androidx.core.app` | `235` |
| `androidx.appcompat.widget` | `220` |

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
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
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
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub`
- `com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener$Stub$a`
- `com.bytedance.sdk.openadsdk.IBinderPool$Stub`
- `com.bytedance.sdk.openadsdk.IBinderPool$Stub$a`
- `com.bytedance.sdk.openadsdk.ICommonDialogListener$Stub`
- `com.bytedance.sdk.openadsdk.ICommonDialogListener$Stub$a`
- `com.bytedance.sdk.openadsdk.ICommonPermissionListener$Stub$a`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `133` | **Services**: `30` | **Receivers**: `33` | **Providers**: `17`
- **Uses Permissions**: `83` | **Custom Permissions**: `1` | **Shared Libraries**: `28`

### Activities (`133`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.squareup.leakcanary.internal.DisplayLeakActivity` | `false` | — |
| `com.miui.video.global.app.LauncherActivity` | `true` | — |
| `com.miui.video.global.app.LauncherAlias` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.miui.video.global.activity.HomeActivity` | `implicit` | — |
| `com.miui.video.global.activity.HomePadActivity` | `implicit` | — |
| `com.miui.video.global.activity.SchemeFilterActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.video.biz.shortvideo.playlist.activity.PlayListActivity` | `implicit` | — |
| `com.miui.video.biz.history.VideoHistoryActivity` | `implicit` | — |
| `com.miui.video.biz.favor.FavorActivity` | `implicit` | — |
| `com.miui.video.biz.favor.FavorPadActivity` | `implicit` | — |
| `com.miui.video.biz.playlist.PlaylistActivity` | `implicit` | — |
| `com.miui.video.biz.playlist.YtbPlayListDetailActivity` | `implicit` | — |
| `com.miui.video.biz.livetv.ui.LiveVideoDetailsActivity` | `implicit` | — |
| `com.miui.video.biz.livetv.ui.MNCLiveDetailActivity` | `false` | — |
| `com.miui.video.global.searchable.SearchActivity` | `true` | `android.intent.action.SEARCH` |
| `com.miui.video.biz.livetv.ui.FastChannelDetailActivity` | `false` | — |
| `com.miui.video.biz.livetv.ui.LiveVideoListActivity` | `implicit` | — |
| `com.miui.video.biz.search.activity.AdditionalSearchActivity` | `implicit` | — |
| `com.miui.video.biz.search.activity.AdditionalSearchPadActivity` | `implicit` | — |
| `com.miui.video.biz.search.activity.H5SearchResultActivity` | `implicit` | — |
| `com.miui.video.biz.search.activity.HistoryActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.ShortDetailActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.YtbDetailActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.YtbInlineDetailActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallDetailActivityNew` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallDetailPadActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallDetailLowerActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallTagActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallTagPadActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallTagOnlineActivity` | `implicit` | — |
| `com.miui.video.biz.shortvideo.detail.activity.SmallVideoDetailActivity` | `true` | — |
| `com.miui.video.player.service.localvideoplayer.GalleryPlayerActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.video.biz.player.local.router.core.LocalJumperActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.video.biz.player.local.router.core.LocalPlayerActivity` | `implicit` | — |
| `com.miui.video.biz.player.local.router.core.ABPreviewActivity` | `implicit` | — |
| `com.amazon.device.ads.DTBInterstitialActivity` | `implicit` | — |
| `com.amazon.device.ads.DTBAdActivity` | `implicit` | — |
| `com.miui.video.service.browser.activity.GlobalIntentActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.video.service.browser.activity.DeepLinkIntentActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.video.service.browser.activity.DebugActivity` | `true` | — |
| `com.miui.video.service.track.activity.DebugLogInfoActivity` | `implicit` | — |
| `com.miui.video.biz.longvideo.activity.LongVideoDetailActivity` | `implicit` | — |
| `com.miui.video.biz.longvideo.activity.LongVideoDetailNewActivity` | `implicit` | — |
| `com.miui.video.biz.longvideo.activity.LongVideoFilterListActivity` | `implicit` | — |
| `com.miui.video.biz.longvideo.activity.LongVideoDirectorFilterListActivity` | `implicit` | — |

*...and 88 additional activities omitted for brevity.*

### Services (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.video.service.autotest.memoryleak.AnalysisResultService` | `implicit` | — |
| `com.miui.video.service.push.fcm.MiPushFirebaseService` | `false` | — |
| `com.miui.video.localvideoplayer.VideoFrameService` | `true` | — |
| `com.miui.video.biz.videoplus.music.session.MediaPlaybackService` | `false` | — |
| `com.miui.video.player.service.localvideoplayer.mediasession.LocalVideoPlaybackService` | `false` | — |
| `com.mgtv.data.aphone.core.service.DataReporterService` | `implicit` | — |
| `com.miui.global.module_push.FirebaseMessagingService` | `false` | — |
| `com.miui.global.module_push.jobservice.NotificationJobService` | `implicit` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.google.android.gms.cast.framework.media.MediaNotificationService` | `false` | — |
| `com.google.android.gms.cast.framework.ReconnectionService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.blankj.utilcode.util.MessengerUtils$ServerService` | `false` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.android.play.core.assetpacks.AssetPackExtractionService` | `true` | — |
| `com.google.android.play.core.assetpacks.ExtractionForegroundService` | `false` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE` |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`33`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.video.service.local_notification.notification.NotificationCancelReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.permanent.PNClickNextReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.panel.VideoPanelCancelReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.panel.NotificationClickReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.panel.PlayNextVideoReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.panel.PlayPreviousVideoReceiver` | `false` | — |
| `com.miui.video.service.local_notification.biz.panel.StartOrPauseReceiver` | `false` | — |
| `com.miui.video.service.autotest.coverage.CoverageReceiver` | `true` | `com.mi.mivideo.intent.ACTION_DUMP_COVERAGE_LOG` |
| `com.miui.video.global.receiver.LinkVideoReceiver` | `true` | — |
| `com.miui.video.global.receiver.GalleryPushReceiver` | `true` | — |
| `com.miui.video.global.receiver.DownloadPushReceiver` | `true` | — |
| `com.miui.video.base.widget.DownloadSuccessNotification$SuccessNotificationClickReceiver` | `true` | — |
| `com.miui.video.biz.livetv.widget.DeskTopWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.video.biz.livetv.widget.TwoColumnsWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.video.biz.livetv.widget.FourColumnsWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.video.global.receiver.PEPHiddenIconReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.miui.video.biz.videoplus.music.notification.PlayNextMusicReceiver` | `false` | — |
| `com.miui.video.biz.videoplus.music.notification.PlayOrPauseMusicReceiver` | `false` | — |
| `com.miui.video.biz.videoplus.music.notification.PlayLastMusicReceiver` | `false` | — |
| `com.miui.video.biz.videoplus.music.medaibutton.MediaButtonReceiver` | `false` | `android.intent.action.MEDIA_BUTTON` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.gms.cast.framework.media.MediaIntentReceiver` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.video.base.ad.mediation.config.SystemAdContentProvider` | `true` | — |
| `com.miui.video.global.searchable.MyCustomSuggestionProvider` | `true` | — |
| `com.miui.video.biz.shortvideo.provider.YContentProvider` | `true` | — |
| `com.miui.video.biz.player.local.recommend.provider.GalleryRecommendProvider` | `true` | — |
| `com.miui.video.biz.livetv.widget.data.ColumnsWidgetContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.mivideo.sdk.core.InitContentProvider` | `false` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.blankj.utilcode.util.UtilsFileProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.videoplayer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `android.max_aspect`
- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_remove_icon_description_content`
- `app_remove_icon_description_title`
- `appcompat`
- `com.google.android.gms.ads.AD_MANAGER_APP`
- `com.google.android.gms.ads.INTEGRATION_MANAGER`
- `com.google.android.gms.version`
- `com.xiaomi.mobileads.amazon.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_SECRET`
- `disable_notifications_when_app_hide`
- `global_app_hide_enable`
- `libmialgo_utils.so`
- `libxmi_slow_motion_mein.so`
- `miui.supportDisabled`
- `miuixbasewidget`
- `miuixpreference`
- `miuixstretchablewidget`
- `notch.config`
- `org.apache.http.legacy`
- `pickerwidget`
- `popupwidget`
- `privacy_revoke_tips`
- `slidingwidget`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.modem`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.user_mode`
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
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.userdata_version`
- `ro.product.board`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.audio.dolby.dax.support`
- `ro.vendor.audio.dolby.vision.support`
- `ro.vendor.camera.interpolation.mialgo.support`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`
- `/vendor/etc/media_codecs.xml`

### ContentProvider URIs

- `content:///storage`
- `content://com.android.externalstorage.documents/root/primary`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://com.yandex.preinstallsatellite.appmetrica.provider/clids`
- `content://com.yandex.preinstallsatellite.appmetrica.provider/preload_info`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://downloads/public_downloads`
- `content://settings/system/POWER_SAVE_MODE_OPEN`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.PICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`43`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libEncryptorP.so` | `74.0 KB` |
| `lib/arm64-v8a/libImgoFfmpeg4.so` | `3.49 MB` |
| `lib/arm64-v8a/libImgoHelp.so` | `9.7 KB` |
| `lib/arm64-v8a/libImgoMediaPlayer_5.8.3.so` | `1.25 MB` |
| `lib/arm64-v8a/libImgoexs.so` | `25.6 KB` |
| `lib/arm64-v8a/libRSSupport.so` | `2.08 MB` |
| `lib/arm64-v8a/libapminsighta.so` | `98.3 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `106.8 KB` |
| `lib/arm64-v8a/libbuffer_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libcrypto.1.1.so` | `1.20 MB` |
| `lib/arm64-v8a/libfile_lock_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libimg_classify.so` | `11.00 MB` |
| `lib/arm64-v8a/libjniloader.so` | `5.7 KB` |
| `lib/arm64-v8a/libmiffmpeg.so` | `16.25 MB` |
| `lib/arm64-v8a/libmiscene.so` | `5.7 KB` |
| `lib/arm64-v8a/libmitranscoder.so` | `293.8 KB` |
| `lib/arm64-v8a/libmmkv.so` | `471.8 KB` |
| `lib/arm64-v8a/libnms.so` | `227.0 KB` |
| `lib/arm64-v8a/libretriever_phone.so` | `406.6 KB` |
| `lib/arm64-v8a/librsjni.so` | `70.3 KB` |
| `lib/arm64-v8a/librsjni_androidx.so` | `60.7 KB` |
| `lib/arm64-v8a/librvdecDll.so` | `616.8 KB` |
| `lib/arm64-v8a/libsqlcipher.so` | `2.91 MB` |
| `lib/arm64-v8a/libssl.1.1.so` | `390.9 KB` |
| `lib/arm64-v8a/libtobEmbedPagEncrypt.so` | `8.1 KB` |
| `lib/arm64-v8a/libvideo_converter.so` | `5.6 KB` |
| `lib/arm64-v8a/libvideo_extra_color_converter.so` | `13.7 KB` |
| `lib/arm64-v8a/libvideo_extra_interpolator.so` | `701.8 KB` |
| `lib/arm64-v8a/libvideo_extra_interpolator_mialgo.so` | `13.7 KB` |
| `lib/arm64-v8a/libvlcjni.so` | `4.98 MB` |
| `lib/x86_64/libEncryptorP.so` | `78.2 KB` |
| `lib/x86_64/libRSSupport.so` | `1.41 MB` |
| `lib/x86_64/libapminsighta.so` | `98.6 KB` |
| `lib/x86_64/libapminsightb.so` | `114.8 KB` |
| `lib/x86_64/libbuffer_pg.so` | `10.0 KB` |
| `lib/x86_64/libfile_lock_pg.so` | `10.0 KB` |
| `lib/x86_64/libmmkv.so` | `512.0 KB` |
| `lib/x86_64/libnms.so` | `403.3 KB` |
| `lib/x86_64/librsjni.so` | `66.3 KB` |
| `lib/x86_64/librsjni_androidx.so` | `64.7 KB` |
| `lib/x86_64/libsqlcipher.so` | `3.42 MB` |
| `lib/x86_64/libtobEmbedPagEncrypt.so` | `8.9 KB` |

### Bundled Assets (`103` total, top 40 shown)

- `assets/MNCTrack.js` (`0.7 KB`)
- `assets/ad-default-config-ru.txt` (`12.6 KB`)
- `assets/ad-default-config.txt` (`24.2 KB`)
- `assets/animate_like.json` (`124.0 KB`)
- `assets/animate_long_video_like.json` (`9.5 KB`)
- `assets/animate_scroll_pull.json` (`6.8 KB`)
- `assets/animation_subscribe_author.json` (`5.4 KB`)
- `assets/assemble_native_ad_bg_music.mp3` (`49.5 KB`)
- `assets/audience_network.dex` (`3.14 MB`)
- `assets/channel_preview_data_id.json` (`7.4 KB`)
- `assets/channel_preview_data_ru.json` (`7.3 KB`)
- `assets/cid` (`5.4 KB`)
- `assets/com.hunantv.imgo.activity.cert.pem` (`1.9 KB`)
- `assets/comment_detail_data.json` (`10.8 KB`)
- `assets/comment_download_click_data.json` (`8.6 KB`)
- `assets/comment_guide_animation_data.json` (`5.4 KB`)
- `assets/default-style-config.txt` (`33.1 KB`)
- `assets/dexopt/baseline.prof` (`17.0 KB`)
- `assets/dexopt/baseline.profm` (`1.7 KB`)
- `assets/download/downloadJs.json` (`97.4 KB`)
- `assets/download_btb.json` (`7.1 KB`)
- `assets/download_gtl.json` (`7.1 KB`)
- `assets/feed/youtube_iframe_player_js.html` (`3.7 KB`)
- `assets/feed/youtube_instructions.json` (`139.7 KB`)
- `assets/font/BEBAS.TTF` (`35.9 KB`)
- `assets/fonts/DIN_Bold.otf` (`28.0 KB`)
- `assets/fonts/Oswald_Bold.otf` (`28.7 KB`)
- `assets/images/icon_like_black.png` (`0.6 KB`)
- `assets/images/icon_like_red.png` (`0.4 KB`)
- `assets/images/img_0.png` (`4.8 KB`)
- `assets/images/img_1.png` (`9.3 KB`)
- `assets/images/img_2.png` (`1.4 KB`)
- `assets/images/img_3.png` (`1.9 KB`)
- `assets/images/img_incentive_enter.png` (`10.5 KB`)
- `assets/live_tv_detail_palyer_skeleton.json` (`9.3 KB`)
- `assets/live_tv_detail_player_skeleton_dark.json` (`9.4 KB`)
- `assets/loading.json` (`1.6 KB`)
- `assets/local_edit_guide.json` (`2.2 KB`)
- `assets/local_guide_prepare_data_brazil.json` (`3.1 KB`)
- `assets/local_guide_prepare_data_indonesia.json` (`2.4 KB`)

