# Deep Reverse Engineering Analysis: `com.xiaomi.aicr`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.aicr` |
| **Label** | `Xiaomi HyperAI Engine` |
| **APK Path** | `/product/priv-app/MIUIAICR/MIUIAICR.apk` |
| **APK Size** | `166.88 MB` (`174,989,191` bytes) |
| **SHA-256** | `7fa0eea1d45211fb977e2b9fd42b609b0fd6066f3da92e070f0ab4d4c03d0d4c` |
| **Version** | `2.3.2-2025041415` (code `2025041415`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `9`
- **Total Classes**: `49,157` | **Methods**: `386,273` | **Fields**: `480,956` | **Strings**: `474,739`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.ai.api` | `4232` |
| `com.google.android.gms` | `2793` |
| `kotlin.reflect.jvm.internal` | `1888` |
| `io.reactivex.rxjava3.internal` | `1558` |
| `io.reactivex.internal.operators` | `1260` |
| `com.google.android.material` | `1088` |
| `com.google.common.collect` | `833` |
| `com.fasterxml.jackson.databind` | `624` |
| `org.apache.lucene.search` | `608` |
| `org.apache.lucene.index` | `581` |
| `org.apache.lucene.util` | `544` |
| `com.xiaomi.aicr.aisearch` | `452` |
| `com.bumptech.glide.load` | `394` |
| `com.xiaomi.aicr.cognition` | `393` |
| `net.fortuna.ical4j.model` | `389` |
| `com.xiaomi.passport.ui` | `365` |
| `com.google.protobuf` | `356` |
| `org.apache.commons.lang3` | `352` |
| `org.apache.lucene.codecs` | `349` |
| `com.sharedream.geek.sdk` | `342` |
| `com.xiaomi.aireco.storage` | `334` |
| `com.xiaomi.aireco.entity` | `316` |
| `com.google.common.util` | `309` |
| `kotlinx.coroutines.flow` | `296` |
| `net.time4j.calendar` | `279` |
| `com.google.android.datatransport` | `269` |
| `org.apache.lucene.queryparser` | `250` |
| `androidx.appcompat.widget` | `245` |
| `edu.emory.mathcs.backport` | `239` |
| `org.apache.lucene.document` | `233` |
| `com.xiaomi.continuity.netbus` | `228` |
| `androidx.core.app` | `214` |
| `androidx.recyclerview.widget` | `214` |
| `com.xiaomi.push.service` | `212` |
| `com.mchange.v2.c3p0` | `208` |

### AIDL / Binder IPC Stubs

- `android.app.IMiuiActivityObserver$Stub`
- `android.app.IMiuiActivityObserver$Stub$Proxy`
- `android.content.pm.IRamdiskListener$Stub`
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
- `android.view.IWindowManager$Stub`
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
- `cn.wps.moffice.service.work.pdfconverter.CancelConverCallback$Stub`
- `cn.wps.moffice.service.work.pdfconverter.CancelConverCallback$Stub$Proxy`
- `cn.wps.moffice.service.work.pdfconverter.PDFConverterCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `31` | **Services**: `26` | **Receivers**: `22` | **Providers**: `27`
- **Uses Permissions**: `175` | **Custom Permissions**: `11` | **Shared Libraries**: `41`

### Activities (`31`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.aicr.cognition.MIotProject.PermissionsCheckActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.AiActivity` | `true` | — |
| `com.xiaomi.aicr.AboutActivity` | `true` | — |
| `com.xiaomi.passport.ui.sns.WXEntryActivity` | `false` | — |
| `com.xiaomi.aicr.privacy.PrivacyDialogActivity` | `false` | — |
| `com.xiaomi.aicr.PrivacyManagerActivity` | `true` | — |
| `com.xiaomi.aicr.privacy.ui.UserExperienceActivity` | `true` | — |
| `com.xiaomi.aicr.privacy.ui.DataAccessManageActivity` | `true` | — |
| `com.xiaomi.aicr.privacy.ui.DataAccessManageDialogActivity` | `true` | — |
| `com.xiaomi.aireco.intention.access.assistant.IntentionRouterActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.dist.client.activity.DistComputeClientActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.dist.server.activity.DistComputeServerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.dist.AiDistActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.aisearch.AiSearchSettingActivity` | `true` | `com.android.settings.action.AI_ENHANCED_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.common.download.dialog.DownloadDialogActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.common.permission.CommonPermissionActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.common.download.ModelActivity` | `true` | — |
| `com.xiaomi.aicr.common.download.dialog.DiskFullWarningDialogActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.common.download.dialog.MeteredNetworkDialogActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.common.download.dialog.ReminderDialogActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.aicr.aisearch.progress.AISearchProgressActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.internal.PickCountryCodeActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserAvatarUpdateActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.page.AccountLoginActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserInfoActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportJsbWebViewActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.xiaomi.mipush.sdk.NotificationClickedActivity` | `true` | — |
| `com.xiaojinzi.component.support.ProxyIntentAct` | `implicit` | — |
| `cn.wps.sdk.activity.SdkProxyActivity` | `false` | — |

### Services (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.aicr.access.AiCrCoreService` | `true` | — |
| `com.xiaomi.aicr.access.AiCrCognitionService` | `true` | — |
| `com.xiaomi.aicr.llm.LLMService` | `true` | — |
| `androidx.work.multiprocess.RemoteWorkerService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.xiaomi.aicr.instruction.service.InstructionShortcutService` | `false` | — |
| `com.xiaomi.aicr.voicecontrol.service.VoiceControlAccessibilityService` | `false` | — |
| `com.xiaomi.aireco.sdk.messenger.AirecoMessageService` | `implicit` | — |
| `com.xiaomi.aireco.focus.notify.action.AirecoOperationService` | `true` | — |
| `com.xiaomi.aicr.dist.client.DistComputeService` | `false` | — |
| `com.xiaomi.aicr.dist.server.StaticConfigService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.aicr.common.download.DownloadService` | `false` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.xiaomi.aicr.searchpro.service.AiCrSearchDataBaseService` | `true` | — |
| `com.xiaomi.aicr.aisearch.regularTask.SearchRemoteWorkerService` | `false` | — |
| `androidx.work.multiprocess.RemoteWorkManagerService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |

### Broadcast Receivers (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.aicr.receiver.AICRReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.xiaomi.aicr.receiver.PolarisReceiver` | `true` | — |
| `com.xiaomi.aicr.cognition.MIotProject.push.PushReceiver` | `true` | — |
| `com.xiaomi.aicr.actionprovider.packageChangeReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED` |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.xiaomi.aicr.cognition.capability.LockScreenCapability$LockAlarmReceiver` | `false` | — |
| `com.xiaomi.aireco.focus.notify.AirecoOperationActionResultReceiver` | `false` | — |
| `com.xiaomi.aireco.NotificationActionReceiver` | `false` | — |
| `com.xiaomi.aicr.dist.server.ModelDownloadReceiver` | `true` | — |
| `com.xiaomi.hmind2.broadcast.AccountChangeReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.ketch.internal.notification.NotificationReceiver` | `false` | — |
| `com.xiaomi.aicr.aisearch.receiver.AISearchStaticReceiver` | `true` | `android.intent.action.PACKAGE_DATA_CLEARED` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |

### Content Providers (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.aicr.provider.MlKitProvider` | `true` | — |
| `com.xiaomi.aicr.iotprovider.MiAiProvider` | `true` | — |
| `com.xiaomi.aicr.actionprovider.ActionProvider` | `true` | — |
| `com.xiaomi.aicr.actionprovider.carActionsProvider.carActionsProvide` | `true` | — |
| `com.xiaomi.aicr.actionprovider.thirdparty.ActionProvider` | `true` | — |
| `com.xiaomi.aicr.actionprovider.thirdparty.AccessibilityServiceProvider` | `true` | — |
| `com.xiaomi.aicr.actionprovider.ActionFileProvider` | `false` | — |
| `com.xiaomi.aicr.actionprovider.MicrosoftProvider` | `true` | — |
| `com.xiaomi.aicr.provider.OpenCapabilityProvider` | `true` | — |
| `com.xiaomi.aicr.instruction.action.provider.InstructionActionProvider` | `true` | — |
| `com.xiaomi.aicr.common.download.ModelUpdateProvider` | `false` | — |
| `com.xiaomi.aicr.aireco.intergrator.AirecoMainContentProvider` | `false` | — |
| `com.xiaomi.aicr.aireco.intergrator.AssistantContentProvider` | `true` | — |
| `com.xiaomi.aicr.aireco.intergrator.IntentionContentProvider` | `true` | — |
| `com.xiaomi.aicr.aireco.intergrator.AirecoCoreContentProvider` | `false` | — |
| `com.xiaomi.aicr.dist.provider.DistComputeProvider` | `true` | `miui.intent.action.SETTINGS_AI_PAGE_CONTENT` |
| `com.xiaomi.aicr.sed.provider.SedCapabilityProvider` | `true` | — |
| `com.xiaomi.aicr.calendarMiner.provider.CalendarCapabilityProvider` | `true` | — |
| `com.xiaomi.aicr.aisearch.provider.NLSCapabilityProvider` | `true` | — |
| `com.xiaomi.aicr.aisearch.provider.SearchDataBaseProvider` | `false` | — |
| `com.xiaomi.aicr.aisearch.provider.SemanticSearchProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |
| `com.liulishuo.okdownload.OkDownloadProvider` | `false` | — |

### Custom Permissions Declared

- `com.microsoft.AIExtensibility.provider.MANAGE_RESOURCES`
- `com.xiaomi.aicr.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.aicr.permission.MIPUSH_RECEIVE`
- `com.xiaomi.aicr.permission.NLS_CAPABILITY_PROVIDER`
- `com.xiaomi.aicr.permission.OPEN_CAPABILITY_INTERFACE`
- `com.xiaomi.aicr.permission.aireco`
- `com.xiaomi.aireco.permission.ACCESS_ASSIST_CONTENT_PROVIDER`
- `hyperos.permission.CALL_INSTRUCTION_ACTION`
- `hyperos.permission.READ_AIACTION`
- `miui.mlkit.permission.MLKIT`
- `xiaomi.permission.device.OVERLOAD_SCENE`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.bugreport.DEFAULT_LOG_DIR`
- `com.miui.bugreport.LOG_DIR`
- `firebase_analytics_collection_deactivated`
- `google_analytics_adid_collection_enabled`
- `google_analytics_default_allow_ad_personalization_signals`
- `ld-android.so`
- `libNPURuntime_wrapper.so`
- `libOpenCL.so`
- `libSNPE.so`
- `libapuwareutils_v2.mtk.so`
- `libbase.so`
- `libbinder.so`
- `libc++.so`
- `libcdsprpc.so`
- `libcgrouprc.so`
- `libcutils.so`
- `libdl_android.so`
- `libdmabufheap.so`
- `libhardware.so`
- `libhidlbase.so`
- `libneuron_runtime.6.so`
- `libneuron_runtime.so`
- `libneuronusdk_adapter.mtk.so`
- `libprocessgroup.so`
- `libqape.qti.so`
- `libtflite_mtk.mtk.so`
- `libutils.so`
- `libvmmem.so`
- `libvndksupport.so`
- `libxnn.so`
- `micloud-sdk`
- `miui.supportRequiredModifiable`
- `org.apache.http.legacy`
- `required_permissions`
- `vendor.qti.hardware.dsp@1.0..so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.aireco.debug`
- `persist.sys.background_blur_supported`
- `persist.sys.country`
- `persist.sys.gps.fence`
- `persist.sys.gps.polaris`
- `persist.sys.grant_version`
- `persist.sys.identifierid.supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.country.region`
- `ro.product.cpu.abi`
- `ro.product.cpu.abi2`
- `ro.product.cpu.abilist`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`
- `ro.vendor.oplus.regionmark`
- `sys.miui.tmp_disk_mode`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/class/thermal/thermal_message/voice_limit`
- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.calendar/events`
- `content://com.android.fileexplorer.provider.searchexport/search_suggest_category`
- `content://com.android.fileexplorer.provider.searchexport/search_suggest_tag`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.browser.global`
- `content://com.miui.calendar/autoInsert`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.hybrid.HybridTokenProvider`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.gallery.open_helper.authority`
- `content://com.miui.gallery.search`
- `content://com.miui.gallery.search/`
- `content://com.miui.gallery.search/location`
- `content://com.miui.micloud/status_info`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.permcenter.privacycenter`
- `content://com.miui.powercenter.powersaver`
- `content://com.miui.privacycomputing.provider.mlkitprovider`
- `content://com.miui.providers.steps/item`
- `content://com.miui.securitycenter.provider/update_privacyapps_icon`
- `content://com.miui.voiceassist.contentprovider.GlobalContentProvider`
- `content://com.miui.voiceassist.xiaoai.manager.provider/ui/appearance_status`
- `content://com.vivo.vms.IdProvider/IdentifierId/`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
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
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`27`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libaivs_jni.so` | `710.4 KB` |
| `lib/arm64-v8a/libbarhopper_v3.so` | `4.16 MB` |
| `lib/arm64-v8a/libbindcore.so` | `4.6 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `890.3 KB` |
| `lib/arm64-v8a/libhoklib.so` | `86.9 KB` |
| `lib/arm64-v8a/libhoklibtest.so` | `38.3 KB` |
| `lib/arm64-v8a/libmaskrefiner.so` | `10.35 MB` |
| `lib/arm64-v8a/libmiaimatting.so` | `5.61 MB` |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.89 MB` |
| `lib/arm64-v8a/libmiocr.so` | `10.16 MB` |
| `lib/arm64-v8a/libmiocr_tokenizer.so` | `5.87 MB` |
| `lib/arm64-v8a/libmiocr_wrapper.so` | `62.0 KB` |
| `lib/arm64-v8a/libmmkv.so` | `507.0 KB` |
| `lib/arm64-v8a/libpersoncatdogcar_segmenter.so` | `9.29 MB` |
| `lib/arm64-v8a/libquickjs-android.so` | `234.1 KB` |
| `lib/arm64-v8a/libquickjs.so` | `974.0 KB` |
| `lib/arm64-v8a/libsegment.so` | `15.1 KB` |
| `lib/arm64-v8a/libsqlcipher.so` | `5.45 MB` |
| `lib/arm64-v8a/libteddycom-jni.so` | `25.1 KB` |
| `lib/arm64-v8a/libtensorflowlite.so` | `3.89 MB` |
| `lib/arm64-v8a/libtoolChecker.so` | `5.2 KB` |
| `lib/arm64-v8a/libvad2.so` | `1.52 MB` |
| `lib/arm64-v8a/libvis.so` | `1.96 MB` |
| `lib/arm64-v8a/libwechat_privacy_1_1.so` | `8.80 MB` |
| `lib/arm64-v8a/libxcrash.so` | `74.3 KB` |
| `lib/arm64-v8a/libxcrash_dumper.so` | `110.8 KB` |
| `lib/arm64-v8a/libxmd.so` | `2.20 MB` |

### Bundled Assets (`1284` total, top 40 shown)

- `assets/FormatList.json` (`79.2 KB`)
- `assets/ai_search_config_all.zip` (`131.7 KB`)
- `assets/capability.json` (`3.0 KB`)
- `assets/city.json` (`15.0 KB`)
- `assets/default_aireco_crypt_config.json` (`0.5 KB`)
- `assets/dexopt/baseline.prof` (`3.3 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/equipments.onnx` (`145.8 KB`)
- `assets/get_screen_context_activity_list.json` (`16.8 KB`)
- `assets/get_screen_context_parse_rule.json` (`15.6 KB`)
- `assets/metro_app.json` (`4.7 KB`)
- `assets/mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite` (`381.3 KB`)
- `assets/mlkit_barcode_models/oned_auto_regressor_mobile.tflite` (`208.9 KB`)
- `assets/mlkit_barcode_models/oned_feature_extractor_mobile.tflite` (`270.1 KB`)
- `assets/net/time4j/calendar/data/islamic_diyanet.data` (`5.8 KB`)
- `assets/net/time4j/calendar/data/islamic_icu4j.data` (`64.8 KB`)
- `assets/net/time4j/calendar/data/islamic_umalqura.data` (`8.8 KB`)
- `assets/net/time4j/calendar/data/nengo.data` (`13.9 KB`)
- `assets/net/time4j/calendar/data/tsuchihashi.data` (`3.4 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai.properties` (`1.7 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_ar.properties` (`0.9 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_de.properties` (`2.1 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_en.properties` (`1.6 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_es.properties` (`1.7 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_fa.properties` (`0.9 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_fr.properties` (`2.1 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_nl.properties` (`1.7 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_pt.properties` (`1.6 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_ru.properties` (`2.7 KB`)
- `assets/net/time4j/calendar/names/bahai/bahai_zh.properties` (`2.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist.properties` (`0.5 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_am.properties` (`0.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_ar.properties` (`0.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_ast.properties` (`0.2 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_be.properties` (`0.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_bn.properties` (`0.0 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_br.properties` (`0.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_bs.properties` (`0.0 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_ca.properties` (`0.1 KB`)
- `assets/net/time4j/calendar/names/buddhist/buddhist_cs.properties` (`0.1 KB`)

