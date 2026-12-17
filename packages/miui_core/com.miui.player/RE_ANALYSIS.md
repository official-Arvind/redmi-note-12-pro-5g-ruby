# Deep Reverse Engineering Analysis: `com.miui.player`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.player` |
| **Label** | `Music` |
| **APK Path** | `/data/app/~~pn--bhDxVbx3Gvk4H9Md7w==/com.miui.player-RAnZVAxwoCkZZa2V64AmXw==/base.apk` |
| **APK Size** | `138.01 MB` (`144,710,060` bytes) |
| **SHA-256** | `3275cd01ef4b32d09196cc493781ea2ef235d226277d39f553f9fc00b6ed7401` |
| **Version** | `9.38.01.060119i` (code `5520`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `21`
- **Total Classes**: `90,911` | **Methods**: `613,271` | **Fields**: `1,168,540` | **Strings**: `894,912`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `11112` |
| `yads` | `4567` |
| `com.zeus.gmc.sdk` | `3296` |
| `com.yandex.div2` | `3232` |
| `com.miui.player.asm` | `2268` |
| `com.bytedance.sdk.openadsdk` | `2199` |
| `com.miui.player.ws` | `2055` |
| `com.google.android.exoplayer2` | `1986` |
| `p.haeg.w` | `1673` |
| `io.appmetrica.analytics.impl` | `1348` |
| `com.yandex.div.core` | `1293` |
| `io.reactivex.internal.operators` | `1242` |
| `com.miui.player.display` | `920` |
| `com.google.android.material` | `872` |
| `com.google.common.collect` | `859` |
| `com.bytedance.sdk.component` | `721` |
| `com.sensorsdata.analytics.android` | `669` |
| `com.google.protobuf` | `649` |
| `com.moengage.core.internal` | `593` |
| `com.my.target` | `564` |
| `com.miui.player.local` | `558` |
| `com.applovin.impl` | `528` |
| `com.miui.player.nct` | `502` |
| `com.google.firebase.inappmessaging` | `489` |
| `io.grpc.internal` | `478` |
| `com.miui.player.util` | `464` |
| `androidx.paging` | `460` |
| `com.miui.player.youtube` | `435` |
| `com.yandex.div.evaluable` | `419` |
| `com.bumptech.glide.load` | `398` |
| `com.moengage.inapp.internal` | `394` |
| `com.miui.player.sony` | `386` |
| `com.google.api.gax` | `382` |
| `com.xiaomi.passport.ui` | `372` |
| `com.miui.player.view` | `367` |

### AIDL / Binder IPC Stubs

- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IEngagementSignalsCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.miui.systemAdSolution.changeSkin.IChangeSkinService$Stub`
- `com.miui.systemAdSolution.changeSkin.IChangeSkinService$Stub$Proxy`
- `com.miui.systemAdSolution.splashAd.IAdListener$Stub`
- `com.miui.systemAdSolution.splashAd.IAdListener$Stub$Proxy`
- `com.miui.systemAdSolution.splashAd.ISystemSplashAdService$Stub`
- `com.miui.systemAdSolution.splashAd.ISystemSplashAdService$Stub$Proxy`
- `com.monetization.ads.core.identifiers.ad.huawei.OpenDeviceIdentifierService$Stub`
- `com.monetization.ads.core.identifiers.ad.huawei.OpenDeviceIdentifierService$Stub$Proxy`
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
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub$Proxy`
- `com.xiaomi.music.account.bindthird.IMultiProcessDataSyncService$Stub`
- `com.xiaomi.music.account.bindthird.IMultiProcessDataSyncService$Stub$Proxy`
- `com.xiaomi.music.ad.IMediationAudioAdManager$Stub`
- `com.xiaomi.music.ad.IMediationAudioAdManager$Stub$Proxy`
- `com.xiaomi.passport.IPassportCommonService$Stub`
- `com.xiaomi.passport.IPassportCommonService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `182` | **Services**: `35` | **Receivers**: `29` | **Providers**: `21`
- **Uses Permissions**: `91` | **Custom Permissions**: `3` | **Shared Libraries**: `39`

### Activities (`182`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.player.WebViewActivity` | `false` | — |
| `com.miui.player.disaster.SafeModeActivity` | `false` | — |
| `com.amazon.device.ads.DTBInterstitialActivity` | `implicit` | — |
| `com.amazon.device.ads.DTBAdActivity` | `implicit` | — |
| `com.miui.player.ui.MusicBrowserActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.action.VIEW` |
| `com.miui.player.ui.PrivacyPolicyActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.player.ui.MusicActivity` | `true` | `android.intent.category.MONKEY`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.player.phone.ui.FolderPickerActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.player.app.AlarmClockRecActivity` | `false` | — |
| `com.miui.player.app.LockScreenActivity` | `false` | — |
| `com.miui.player.app.FeedbackActivity` | `false` | — |
| `com.miui.player.asm.download.DownloadDataActivity` | `false` | — |
| `com.miui.player.app.FeedbackDetailActivity` | `false` | — |
| `com.miui.player.phone.ui.MusicSettings` | `false` | `miui.intent.action.APP_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.player.phone.ui.AudioPicker` | `true` | `android.intent.action.GET_CONTENT`, `android.intent.category.DEFAULT`, `android.intent.category.OPENABLE` |
| `com.miui.player.phone.ui.AudioPreview` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW`, `android.intent.category.BROWSABLE` |
| `com.miui.player.LyricsSearchActivity` | `implicit` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.yalantis.ucrop.UCropActivity` | `false` | — |
| `com.miui.player.widget.WidgetGuideActivity` | `false` | — |
| `com.my.target.common.MyTargetActivity` | `false` | — |
| `com.android.providers.downloads.ui.DownloadList` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.player.component.dialog3.PlaylistSelectActivity` | `false` | — |
| `com.miui.player.phone.ui.testmode.TestModeActivity` | `false` | — |
| `com.miui.player.phone.ui.testmode.TestRemoteConfigActivity` | `false` | — |
| `com.miui.player.phone.ui.testmode.TestModifyRemoteConfigActivity` | `false` | — |
| `com.miui.player.phone.ui.testmode.DevelopModeActivity` | `false` | — |
| `com.miui.player.phone.ui.testmode.AdTestActivity` | `false` | — |
| `com.miui.player.sony.ui.test.SonyRewardTestActivity` | `false` | — |
| `com.moengage.integrationverifier.internal.IntegrationVerificationActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.player.effect2.equalizer.EqualizerActivity` | `false` | — |
| `com.miui.player.sony.ui.page.activity.SonySongListActivity` | `implicit` | — |
| `com.miui.player.sony.ui.page.activity.SonySongListDetailActivity` | `implicit` | — |
| `com.miui.player.sony.ui.page.activity.SonyAlbumsActivity` | `implicit` | — |
| `com.miui.player.sony.ui.page.activity.SonyAlbumListDetailActivity` | `implicit` | — |
| `com.miui.player.sony.ui.page.activity.SonyPageDetailInfoActivity` | `implicit` | — |
| `com.miui.player.details.view.ArtistDetailActivity` | `implicit` | — |
| `com.miui.player.details.view.PlaylistDetialActivity` | `implicit` | — |
| `com.miui.player.details.view.LocalPlaylistDetialActivity` | `implicit` | — |
| `com.miui.player.details.view.PodcastPlaylistDetailActivity` | `implicit` | — |
| `com.miui.player.playerui3.nowplaying.NowPlayingActivity3` | `implicit` | — |
| `com.miui.player.playerui4.view.NowPlayingActivity4` | `implicit` | — |
| `com.miui.player.playerui4.view.skin.PlayerStyleActivity` | `implicit` | — |
| `com.miui.player.playerui4.view.skin.PlayerSkinActivity` | `implicit` | — |
| `com.miui.player.playerui3.nowplaying.TTSPlayingActivity` | `implicit` | — |

*...and 137 additional activities omitted for brevity.*

### Services (`35`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.player.service.RemotePlayService` | `false` | — |
| `com.miui.player.service.AudioPreviewService` | `false` | — |
| `com.miui.player.scanner.FileScannerService` | `false` | — |
| `com.xiaomi.music.account.bindthird.MultiProcessDataSyncService` | `false` | — |
| `com.miui.player.phone.ui.testmode.CommandService` | `true` | — |
| `com.xiaomi.music.stat.CMReportService` | `false` | — |
| `com.miui.player.service.DesktopLyricService` | `false` | — |
| `com.xiaomi.assemble.control.MiFirebaseMessagingService` | `false` | — |
| `com.miui.player.floating.nativeimpl.ImitateActivityService` | `false` | — |
| `com.miui.player.performance.MemoryMonitorService` | `false` | — |
| `com.miui.player.newplayer.service.PlayerService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.player.ws.download.service.DownloadService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `androidx.credentials.playservices.CredentialProviderMetadataHolder` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.moengage.richnotification.internal.MoERichPushIntentService` | `false` | — |
| `com.moengage.pushbase.internal.MoEPushWorker` | `false` | — |
| `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | — |
| `com.applovin.impl.adview.activity.FullscreenAdService` | `false` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.moengage.core.internal.data.reports.DataSyncJob` | `implicit` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`29`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.miui.player.download.MusicDownloadReceiver` | `true` | `android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED` |
| `com.miui.player.receiver.OnlineStateChangedReceiver` | `false` | — |
| `com.miui.player.widget.MusicSmallWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicMiddleWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicBigWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicPlayIconWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicPlayAndRecommendWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicRecommend2x2WidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicPlaybackSearchWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.widget.MusicPlaybackListWidgetProvider` | `true` | `miui.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.player.sony.vip.DailyAlarmManager$AlarmReceiver` | `false` | — |
| `com.miui.player.receiver.ShareBroadcastReceiver` | `implicit` | — |
| `com.miui.player.ws.download.receiver.UiBroadcastReceiver` | `false` | — |
| `com.miui.player.ws.download.receiver.OfflineTaskReceiver` | `false` | — |
| `com.miui.player.NetworkStateReceiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.moengage.richnotification.internal.MoERichPushReceiver` | `false` | — |
| `com.moengage.pushbase.internal.MoEPushReceiver` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.player.player.ShareProvider` | `true` | — |
| `com.miui.player.content.MusicPrivateProvider` | `false` | — |
| `com.miui.player.content.MusicHybridProvider` | `false` | — |
| `com.miui.player.content.FreeDownloadProvider` | `false` | — |
| `com.miui.player.content.SystemAdContentProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.player.selfupgrade.MiUpdateSDKFileProvider` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider` | `false` | — |
| `com.nct.report.base.GtcProvider` | `false` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `com.miui.player.easyfloat.EasyFloatInitializer` | `false` | — |
| `com.liulishuo.okdownload.OkDownloadProvider` | `false` | — |
| `com.sensorsdata.analytics.android.sdk.data.SensorsDataContentProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.music.ACCESS_DOWNLOAD_MANAGER`
- `com.miui.player.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.player.permission.MIPUSH_RECEIVE`

### Shared & Native Library Dependencies

- `android.app.default_searchable`
- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_remove_icon_description_content`
- `app_remove_icon_description_title`
- `cardview`
- `com.google.android.gms.ads.AD_MANAGER_APP`
- `com.google.android.gms.ads.APPLICATION_ID`
- `com.google.android.gms.ads.APP_ID`
- `com.google.android.gms.ads.INTEGRATION_MANAGER`
- `com.google.android.gms.version`
- `com.google.firebase.messaging.default_notification_color`
- `com.google.firebase.messaging.default_notification_icon`
- `com.xiaomi.mobileads.applovin.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_SECRET`
- `com.xiaomi.mobileads.ima.AUDIO_ID`
- `com.xiaomi.mobileads.ima.VIDEO_ID`
- `com.xiaomi.mobileads.pangle.APP_KEY`
- `core`
- `dynamicoverscroller`
- `firebase_analytics_collection_enabled`
- `firebase_crashlytics_collection_enabled`
- `firebase_messaging_auto_init_enabled`
- `folme`
- `global_app_hide_enable`
- `google_analytics_adid_collection_enabled`
- `graphics`
- `haptic`
- `mint_enabled`
- `nest`
- `org.apache.http.legacy`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `smooth`
- `springback`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.identifierid.supported`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.region`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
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
- `ro.miui.version.code_time`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.audio.spk.stereo`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`
- `/sys/devices/system/soc/soc0/id`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.globalminusscreen.widget.external`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.msa.global.retryBufferProvider/retry_entries`
- `content://com.miui.player.freedownload/free_downloads`
- `content://com.miui.player.hybrid`
- `content://com.miui.player.hybrid/`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://downloads/all_downloads_download_bt_detail`
- `content://downloads/my_downloads`
- `content://downloads/public_downloads`
- `content://local_album_online_data/`
- `content://settings/system/POWER_SAVE_MODE_OPEN`
- `content://weather/actualWeatherData`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DOWNLOAD_DELETED`
- `android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED`
- `android.intent.action.EDIT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.FLUTTER_VISUALIZED`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`38`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libapminsighta.so` | `99.9 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `121.4 KB` |
| `lib/arm64-v8a/libapplovin-native-crash-reporter.so` | `840.0 KB` |
| `lib/arm64-v8a/libbuffer_pgl.so` | `8.8 KB` |
| `lib/arm64-v8a/libffmpeg.so` | `16.04 MB` |
| `lib/arm64-v8a/libffmpeg_xm.so` | `773.8 KB` |
| `lib/arm64-v8a/libfile_lock_pgl.so` | `6.2 KB` |
| `lib/arm64-v8a/libflacJNI.so` | `462.9 KB` |
| `lib/arm64-v8a/libijkffmpeg.so` | `10.44 MB` |
| `lib/arm64-v8a/libijkplayer.so` | `532.9 KB` |
| `lib/arm64-v8a/libijksdl.so` | `354.3 KB` |
| `lib/arm64-v8a/libmedia-handle.so` | `752.4 KB` |
| `lib/arm64-v8a/libmmkv.so` | `583.0 KB` |
| `lib/arm64-v8a/libmp3lame.so` | `298.0 KB` |
| `lib/arm64-v8a/libnativekey-lib.so` | `23.3 KB` |
| `lib/arm64-v8a/libnms.so` | `289.8 KB` |
| `lib/arm64-v8a/libpglarmor.so` | `67.0 KB` |
| `lib/arm64-v8a/libplayer_jni.so` | `33.9 KB` |
| `lib/arm64-v8a/libtt_ugen_layout.so` | `430.3 KB` |
| `lib/armeabi-v7a/libapminsighta.so` | `83.5 KB` |
| `lib/armeabi-v7a/libapminsightb.so` | `98.0 KB` |
| `lib/armeabi-v7a/libapplovin-native-crash-reporter.so` | `488.9 KB` |
| `lib/armeabi-v7a/libbuffer_pgl.so` | `6.4 KB` |
| `lib/armeabi-v7a/libffmpeg.so` | `16.07 MB` |
| `lib/armeabi-v7a/libffmpeg_xm.so` | `747.6 KB` |
| `lib/armeabi-v7a/libfile_lock_pgl.so` | `4.6 KB` |
| `lib/armeabi-v7a/libflacJNI.so` | `340.8 KB` |
| `lib/armeabi-v7a/libijkffmpeg.so` | `9.60 MB` |
| `lib/armeabi-v7a/libijkplayer.so` | `254.9 KB` |
| `lib/armeabi-v7a/libijksdl.so` | `213.7 KB` |
| `lib/armeabi-v7a/libmedia-handle.so` | `559.2 KB` |
| `lib/armeabi-v7a/libmmkv.so` | `362.6 KB` |
| `lib/armeabi-v7a/libmp3lame.so` | `209.5 KB` |
| `lib/armeabi-v7a/libnativekey-lib.so` | `17.9 KB` |
| `lib/armeabi-v7a/libnms.so` | `193.6 KB` |
| `lib/armeabi-v7a/libpglarmor.so` | `45.9 KB` |
| `lib/armeabi-v7a/libplayer_jni.so` | `29.5 KB` |
| `lib/armeabi-v7a/libtt_ugen_layout.so` | `334.1 KB` |

### Bundled Assets (`56` total, top 40 shown)

- `assets/14_1748228842604.zip` (`1.31 MB`)
- `assets/WebViewJavascriptBridge.js` (`6.9 KB`)
- `assets/anim/entertainment_guide/entertainment_guide.json` (`5.6 KB`)
- `assets/anim/entertainment_tab/data.json` (`14.3 KB`)
- `assets/anim/entertainment_tab/images/img_0.png` (`2.1 KB`)
- `assets/anim/entertainment_tab/images/img_1.png` (`7.7 KB`)
- `assets/anim/entertainment_tab/images/img_2.png` (`1.2 KB`)
- `assets/anim/entertainment_tab/images/img_3.png` (`1.7 KB`)
- `assets/anim/entertainment_tab/images/img_4.png` (`3.3 KB`)
- `assets/anim/entertainment_tab/images/img_5.png` (`1.2 KB`)
- `assets/anim/entertainment_tab/images/img_6.png` (`0.4 KB`)
- `assets/anim/entertainment_tab/images/img_7.png` (`0.8 KB`)
- `assets/anim/entertainment_tab/images/img_8.png` (`0.2 KB`)
- `assets/anim/nowplaying_playlist_guide/playlist_playing.json` (`7.0 KB`)
- `assets/anim/widget_guide/guide_finger_click.json` (`57.6 KB`)
- `assets/audience_network/classes.dex` (`55.7 KB`)
- `assets/audience_network/classes2.dex` (`4.99 MB`)
- `assets/cHJlc2V0IHNvdXJjZQ` (`28.7 KB`)
- `assets/dash/template.mpd` (`1.1 KB`)
- `assets/default-style-config.txt` (`38.7 KB`)
- `assets/dexopt/baseline.prof` (`31.4 KB`)
- `assets/dexopt/baseline.profm` (`0.8 KB`)
- `assets/dic` (`3.9 KB`)
- `assets/error.html` (`95.1 KB`)
- `assets/feed/youtube_instructions.json` (`80.0 KB`)
- `assets/fonts/misymbol_vf.ttf` (`113.5 KB`)
- `assets/images/img_0.png` (`44.4 KB`)
- `assets/images/img_one.png` (`47.6 KB`)
- `assets/insight_js_0.js` (`0.3 KB`)
- `assets/lottie/images/img_0.png` (`3.8 KB`)
- `assets/lottie/images/img_1.png` (`1.5 KB`)
- `assets/lottie/images/img_2.png` (`22.2 KB`)
- `assets/lottie/images/img_3.png` (`17.5 KB`)
- `assets/lottie/images/img_4.png` (`5.6 KB`)
- `assets/lottie/images/img_5.png` (`12.5 KB`)
- `assets/lottie/images/img_6.png` (`5.0 KB`)
- `assets/lottie/mute/images/img_0.png` (`13.8 KB`)
- `assets/lottie/mute/images/img_1.png` (`2.4 KB`)
- `assets/lottie/mute/images/img_2.png` (`4.4 KB`)
- `assets/lottie/mute/images/img_3.png` (`1.5 KB`)

