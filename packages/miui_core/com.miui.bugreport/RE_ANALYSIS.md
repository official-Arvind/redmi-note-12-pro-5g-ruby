# Deep Reverse Engineering Analysis: `com.miui.bugreport`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.bugreport` |
| **Label** | `Feedback` |
| **APK Path** | `/data/app/~~Iv2gYpMoCdSw58CPEab1yQ==/com.miui.bugreport-rJrRfQs3JBCKcRmqazoE4Q==/base.apk` |
| **APK Size** | `17.28 MB` (`18,122,577` bytes) |
| **SHA-256** | `4a6329667aa46f81c0880ce15623009714f4281f411e7ad66fffdf1a88a66a0b` |
| **Version** | `17.0.7.10` (code `17000710`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `18,419` | **Methods**: `94,265` | **Fields**: `47,572` | **Strings**: `66,659`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `1700` |
| `com.xiaomi.miui.feedback` | `552` |
| `com.xiaomi.passport.ui` | `394` |
| `com.bumptech.glide.load` | `391` |
| `com.google.android.datatransport` | `309` |
| `kotlinx.coroutines.flow` | `296` |
| `androidx.core.view` | `243` |
| `androidx.appcompat.widget` | `227` |
| `androidx.core.app` | `220` |
| `androidx.recyclerview.widget` | `215` |
| `androidx.room` | `205` |
| `com.miui.bugreport.ui` | `201` |
| `com.xiaomi.push` | `198` |
| `com.xiaomi.accountsdk.account` | `183` |
| `kotlinx.coroutines` | `180` |
| `com.xiaomi.push.service` | `173` |
| `android.support.v4.media` | `168` |
| `androidx.lifecycle` | `167` |
| `androidx.transition` | `162` |
| `com.market.sdk` | `159` |
| `androidx.fragment.app` | `153` |
| `androidx.collection` | `139` |
| `miuix.appcompat.app` | `139` |
| `miuix.appcompat.internal.app` | `131` |
| `com.miui.bugreport.util` | `129` |
| `miuix.preference` | `129` |
| `com.google.gson.internal` | `128` |
| `kotlinx.coroutines.channels` | `124` |
| `kotlin.collections` | `122` |
| `androidx.work` | `121` |
| `com.google.firebase.messaging` | `120` |
| `kotlin` | `119` |
| `androidx.preference` | `116` |
| `okhttp3` | `105` |
| `miuix.appcompat.internal.view` | `98` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi26`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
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
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.market.pm.IMarketInstallerService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `50` | **Services**: `32` | **Receivers**: `26` | **Providers**: `11`
- **Uses Permissions**: `47` | **Custom Permissions**: `5` | **Shared Libraries**: `7`

### Activities (`50`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.bugreport.ui.MainTabActivity` | `true` | `miui.intent.category.SYSAPP_TOOL`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.FeedbackActivity` | `true` | `miui.intent.action.BUGREPORT`, `android.intent.category.DEFAULT`, `android.intent.action.SEND` |
| `com.miui.bugreport.AiActionFeedbackActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.CTATipActivity` | `implicit` | — |
| `com.miui.bugreport.ui.FeedbackListActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_LIST`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.FeedbackAnswerDetailsActivity` | `false` | `miui.intent.action.VIEW_FEEDBACK_ANSWER_DETAIL`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.AppListActivity` | `implicit` | — |
| `com.miui.bugreport.ui.OtherProblemActivity` | `implicit` | — |
| `com.miui.bugreport.ui.MiuiFcPreviewActivity` | `true` | `miui.intent.action.FC_PREVIEW`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.FeedbackEmptySubmitActivity` | `true` | `miui.intent.action.FEEDBACK_SUBMIT`, `android.intent.category.DEFAULT` |
| `com.miui.dynamiclog.activity.MiuiDynamicLogListActivity` | `false` | — |
| `com.miui.bugreport.ui.FeedbackDetailActivity` | `true` | `android.intent.category.DEFAULT`, `miui.intent.action.VIEW_FEEDBACK_DETAIL` |
| `com.miui.bugreport.ui.FeedbackBigImageActivity` | `implicit` | — |
| `com.miui.bugreport.ui.FeedbackSubmitSuccActivity` | `implicit` | — |
| `com.miui.bugreport.ui.SubmitDialogActivity` | `implicit` | — |
| `com.xiaomi.miui.feedback.ui.activity.TimeOutConfirmActivity` | `implicit` | — |
| `com.xiaomi.miui.feedback.ui.activity.TimeOutConfirmActivityV2` | `implicit` | — |
| `com.miui.bugreport.ui.FeedbackPreferenceActivity` | `implicit` | — |
| `com.miui.bugreport.ui.CatchFullLogActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_FULL_LOG`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.ui.SystemAppActivity` | `implicit` | — |
| `com.miui.bugreport.ui.KrAuthorizationActivity` | `implicit` | — |
| `com.miui.bugreport.deeplink.DeeplinkActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.bugreport.ui.DFSTimeOutActivity` | `implicit` | — |
| `com.miui.bugreport.ui.UnLockDialogActivity` | `implicit` | — |
| `com.miui.bugreport.ui.LockingSubmitDialogActivity` | `implicit` | — |
| `com.miui.bugreport.ui.BackgroundSubmitDialogActivity` | `implicit` | — |
| `com.miui.feedback.HomeActivity` | `true` | `miui.intent.action.BUGREPORT_HOME`, `android.intent.action.MAIN`, `android.intent.action.VIEW` |
| `com.miui.feedback.activity.PermissionConfirmActivity` | `false` | — |
| `com.miui.feedback.activity.ModuleActivity` | `false` | `android.intent.action.VIEW` |
| `com.miui.feedback.activity.AskDetailActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.xiaomi.miui.feedback.ui.activity.FeedbackEditActivity` | `implicit` | — |
| `com.xiaomi.miui.feedback.ui.activity.FeedbackModuleActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_MODULE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.miui.feedback.ui.activity.FeedbackThirdAppActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_THIRD_APP_LIST`, `android.intent.category.DEFAULT` |
| `com.xiaomi.miui.feedback.ui.activity.FeedbackAppTagActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_APP_TAG`, `android.intent.category.DEFAULT` |
| `com.xiaomi.miui.feedback.ui.activity.FeedbackDeviceActivity` | `true` | `miui.intent.action.VIEW_FEEDBACK_DEVICE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.miui.feedback.ui.activity.SpecialLogCatchGuideActivity` | `false` | — |
| `com.xiaomi.miui.feedback.ui.activity.SpecialLogCatchGuideActivityV2` | `false` | — |
| `com.xiaomi.passport.ui.internal.PickCountryCodeActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserAvatarUpdateActivity` | `false` | — |
| `com.xiaomi.passport.ui.sns.WXEntryActivity` | `true` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.page.AccountLoginActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserInfoActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportJsbWebViewActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

*...and 5 additional activities omitted for brevity.*

### Services (`32`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.dynamiclog.service.MiuiDynamicLogService` | `false` | — |
| `com.miui.modemlog.ModemLogService` | `implicit` | — |
| `com.miui.modemlog.LogZipService` | `implicit` | — |
| `com.miui.bugreport.service.BugreportGenerateService` | `implicit` | — |
| `com.miui.bugreport.service.FeedbackComposeService` | `false` | — |
| `com.miui.bugreport.service.FeedbackSyncService` | `false` | — |
| `com.miui.bugreport.service.DumpHprofService` | `false` | — |
| `com.miui.bugreport.service.FeedbackRetryService` | `implicit` | — |
| `com.miui.bugreport.service.ForegroundService` | `false` | — |
| `com.miui.bugreport.service.FeedbackFCMPushService` | `false` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `com.miui.bugreport.service.DFSLogService` | `true` | `com.miui.bugreport.service.action.REPOST_FEEDBACK`, `android.intent.category.DEFAULT` |
| `com.miui.bugreport.service.FeedbackSubmitStatusService` | `false` | — |
| `com.xiaomi.miui.feedback.ui.service.FeedbackSubmitService` | `implicit` | — |
| `com.xiaomi.miui.feedback.ui.util.navlog.CheckTimeOutJobService` | `implicit` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE` |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.global.module_push.FirebaseMessagingService` | `false` | — |
| `com.miui.global.module_push.jobservice.NotificationJobService` | `implicit` | — |

### Broadcast Receivers (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.modemlog.ModemLogGenerator` | `true` | — |
| `com.miui.modemlog.ModemLogGeneratorExported` | `true` | `com.miui.bugreport.modem.log.action.CONFIRM_DIALOG` |
| `com.miui.bugreport.receiver.BugreportGenerateReceiver` | `true` | — |
| `com.miui.bugreport.receiver.BugreportGenerateReceiverExported` | `true` | `com.miui.bugreport.service.action.DUMPLOG`, `com.miui.bugreport.service.action.CONFIRM_DIALOG` |
| `com.miui.bugreport.receiver.FeedbackComposeReceiver` | `true` | `com.miui.bugreport.service.action.REPOST_FAILED_FEEDBACK` |
| `com.xiaomi.push.service.receivers.NetworkStatusReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.miui.bugreport.receiver.BugreportPushMessageReceiver` | `true` | — |
| `com.miui.bugreport.receiver.LocaleChangeReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.miui.bugreport.receiver.DFSReceiver` | `false` | — |
| `com.xiaomi.miui.feedback.ui.util.navlog.CheckNativeTimeOutReceiver` | `true` | — |
| `com.xiaomi.miui.feedback.ui.util.notifycations.NativeNotifyCationUtil$NvCatchReceiver` | `true` | — |
| `com.xiaomi.miui.feedback.ui.util.notifycations.NativeNotificationUtilV2$NvCatchReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.market.sdk.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.bugreport.provider.FeedbackDataProvider` | `implicit` | — |
| `com.miui.bugreport.provider.AIActionProvider` | `true` | — |
| `com.miui.bugreport.provider.FeedbackCTAProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportUIInitProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.market.sdk.LazyFileProvider` | `false` | — |
| `com.xiaomi.channel.commonutils.android.MIPushProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.bugreport.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.bugreport.permission.DUMP_CACHED_LOG`
- `com.miui.bugreport.permission.MIPUSH_RECEIVE`
- `hyper.permission.SEND_HYPER_SECRET_CODE`
- `miui.permission.BUGREPORT`

### Shared & Native Library Dependencies

- `PUSH_APP_ID`
- `PUSH_APP_KEY`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `miui.screenOrientation`
- `org.apache.http.legacy`
- `passport.not_use_app_webview`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.country`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.xms.version`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.remove_uri_80_flag`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.cert`
- `ro.product.country.region`
- `ro.product.cpu.abilist`
- `ro.product.first_api_level`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.oplus.regionmark`
- `sys.miui.bugreport_file`
- `sys.miui.dest_path`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/device_features`
- `/vendor/etc/device_features`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/device_classify/bluetoothaddress`
- `content://com.bsp.catchlog.catchlogprovider/get_config`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.home.app.hide`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.discover.preferences`
- `content://com.xiaomi.push.providers.TrafficProvider/traffic`
- `content://com.xiaomi.wearable.provider.main`
- `content://downloads/public_downloads`
- `content://media/external/file`
- `content://statusbar.notification`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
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
- `android.intent.action.USER_UNLOCKED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libsdk_patcher_jni.so` | `105.0 KB` |
| `lib/arm64-v8a/libsqlcipher.so` | `2.91 MB` |
| `lib/arm64/libsdk_patcher_jni.so (external)` | `105.0 KB` |
| `lib/arm64/libsqlcipher.so (external)` | `2.91 MB` |
| `lib/armeabi-v7a/libsdk_patcher_jni.so` | `76.7 KB` |
| `lib/armeabi-v7a/libsqlcipher.so` | `1.84 MB` |

### Bundled Assets (`34` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.4 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/fonts/misymbol_vf.ttf` (`114.6 KB`)
- `assets/smileys/emoji_bba.png` (`2.5 KB`)
- `assets/smileys/emoji_bridle.png` (`2.3 KB`)
- `assets/smileys/emoji_bye.png` (`2.4 KB`)
- `assets/smileys/emoji_crazy.png` (`2.4 KB`)
- `assets/smileys/emoji_cry.png` (`2.4 KB`)
- `assets/smileys/emoji_dear.png` (`2.3 KB`)
- `assets/smileys/emoji_despise.png` (`2.5 KB`)
- `assets/smileys/emoji_dizzy.png` (`2.4 KB`)
- `assets/smileys/emoji_doubt.png` (`2.3 KB`)
- `assets/smileys/emoji_giggle.png` (`2.5 KB`)
- `assets/smileys/emoji_good.png` (`1.4 KB`)
- `assets/smileys/emoji_grimace.png` (`2.3 KB`)
- `assets/smileys/emoji_jian.png` (`2.4 KB`)
- `assets/smileys/emoji_jiong.png` (`2.4 KB`)
- `assets/smileys/emoji_kink.png` (`2.4 KB`)
- `assets/smileys/emoji_laugh.png` (`2.3 KB`)
- `assets/smileys/emoji_love.png` (`2.4 KB`)
- `assets/smileys/emoji_ok.png` (`2.1 KB`)
- `assets/smileys/emoji_perspiration.png` (`2.2 KB`)
- `assets/smileys/emoji_shakehands.png` (`2.0 KB`)
- `assets/smileys/emoji_shamea.png` (`2.4 KB`)
- `assets/smileys/emoji_shocked.png` (`2.4 KB`)
- `assets/smileys/emoji_sleepa.png` (`2.1 KB`)
- `assets/smileys/emoji_smile.png` (`2.3 KB`)
- `assets/smileys/emoji_smoking.png` (`2.3 KB`)
- `assets/smileys/emoji_speechless.png` (`2.2 KB`)
- `assets/smileys/emoji_tootha.png` (`2.4 KB`)
- `assets/smileys/emoji_uncertainty.png` (`2.3 KB`)
- `assets/smileys/emoji_v5.png` (`2.1 KB`)
- `assets/smileys/emoji_yeah.png` (`2.0 KB`)
- `assets/smileys/emoji_zan.png` (`1.8 KB`)

