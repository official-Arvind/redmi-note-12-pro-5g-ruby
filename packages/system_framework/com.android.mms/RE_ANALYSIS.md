# Deep Reverse Engineering Analysis: `com.android.mms`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.mms` |
| **Label** | `Messaging` |
| **APK Path** | `/data/app/~~xd_zal_YkONGLCWLbuuQuw==/com.android.mms-Ted6K1Id4cEnBhmM_cEXjw==/base.apk` |
| **APK Size** | `35.67 MB` (`37,401,250` bytes) |
| **SHA-256** | `f92ad9d83f6daed02da79a197222f8fc9ce75b260cade24d882609ec91d9c86d` |
| **Version** | `15.0.1.0` (code `15000100`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/RELEASEK.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `13,265` | **Methods**: `79,567` | **Fields**: `55,268` | **Strings**: `74,350`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.zeus.gmc.sdk` | `972` |
| `com.android.mms.ui` | `587` |
| `t9` | `369` |
| `io.gupshup.soip.android` | `257` |
| `y9` | `243` |
| `s4` | `213` |
| `com.android.mms.util` | `210` |
| `androidx.recyclerview.widget` | `157` |
| `com.android.mms.transaction` | `122` |
| `pa` | `119` |
| `t4` | `119` |
| `y5` | `119` |
| `androidx.fragment.app` | `116` |
| `com.xiaomi.miglobaladsdk.nativead` | `108` |
| `t` | `102` |
| `com.xiaomi.push.service` | `88` |
| `androidx.lifecycle` | `87` |
| `miuix.appcompat.internal.app` | `87` |
| `mo` | `86` |
| `com.android.mms.storage` | `84` |
| `androidx.appcompat.widget` | `83` |
| `kp` | `80` |
| `miuix.appcompat.app` | `80` |
| `th` | `77` |
| `m6` | `74` |
| `v0` | `74` |
| `h5` | `71` |
| `tj` | `69` |
| `com.miui.smsextra.internal` | `66` |
| `androidx.preference` | `64` |
| `wb` | `64` |
| `com.xiaomi.rcs.ui` | `63` |
| `m7` | `61` |
| `v6` | `61` |
| `vh` | `61` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.ad.feedback.IAdFeedbackListener$Stub`
- `com.xiaomi.ad.feedback.IAdFeedbackListener$Stub$Proxy`
- `com.xiaomi.ad.feedback.IAdFeedbackService$Stub`
- `com.xiaomi.ad.feedback.IAdFeedbackService$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `82` | **Services**: `48` | **Receivers**: `36` | **Providers**: `9`
- **Uses Permissions**: `88` | **Custom Permissions**: `6` | **Shared Libraries**: `11`

### Activities (`82`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.rcs.ui.RcsMapsActivity` | `false` | — |
| `com.xiaomi.rcs.ui.areacode.AreaCodePickerActivity` | `false` | — |
| `com.xiaomi.rcs.ui.RcsSettingPreferenceActivity` | `false` | — |
| `com.xiaomi.rcs.ui.RcsLoginActivity` | `false` | — |
| `com.xiaomi.rcs.ui.RcsCFSDialogActivity` | `implicit` | — |
| `com.miui.smsextra.media.VideoDetailActivity` | `false` | — |
| `com.android.mms.settingdefault.SmsDefaultSettingActivity` | `false` | — |
| `com.android.mms.settingdefault.SmsDockSettingActivity` | `false` | — |
| `com.android.mms.ui.MmsTabActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.DEFAULT` |
| `com.android.mms.ui.ConversationList` | `true` | — |
| `com.android.mms.ui.ComposeMessageRouterActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.action.SENDTO` |
| `com.android.mms.ui.ForwardMessageActivity` | `implicit` | — |
| `com.android.mms.ui.OnResultRouterActivity` | `implicit` | — |
| `com.android.mms.ui.NewMessageActivity` | `true` | — |
| `com.android.mms.ui.SingleRecipientConversationActivity` | `implicit` | — |
| `com.android.mms.tiny.ui.TinySingleRecipientConversationActivity` | `implicit` | — |
| `com.android.mms.ui.ClassZeroActivity` | `implicit` | — |
| `com.android.mms.ui.PrivateSingleRecipientConversationActivity` | `implicit` | — |
| `com.android.mms.ui.PushSmsConversationActivity` | `implicit` | — |
| `com.android.mms.ui.BlockedConversationActivity` | `true` | — |
| `com.android.mms.ui.MultipleRecipientsConversationActivity` | `implicit` | — |
| `com.android.mms.ui.MultipleRecipientsConversationDetailsActivity` | `implicit` | — |
| `com.android.mms.ui.MultipleRecipientsConversationActivity` | `implicit` | — |
| `com.android.mms.ui.MultipleRecipientsConversationDetailsActivity` | `implicit` | — |
| `com.android.mms.ui.NewMessagePopupActivity` | `implicit` | — |
| `com.android.mms.ui.TimedMessageExpiredActivity` | `implicit` | — |
| `com.android.mms.ui.EditSlideDurationActivity` | `implicit` | — |
| `com.android.mms.ui.SlideshowEditActivity` | `implicit` | — |
| `com.android.mms.ui.SlideEditorActivity` | `implicit` | — |
| `com.android.mms.ui.SlideshowActivity` | `implicit` | — |
| `com.android.mms.ui.MessagingPreferenceActivity` | `true` | `miui.intent.action.APP_SETTINGS`, `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.android.mms.ui.MessagingAdvancedPreferenceActivity` | `implicit` | — |
| `com.android.mms.util.debug.DebugSettingActivity` | `true` | — |
| `com.android.mms.ui.SmartMessagePreferencesActivity` | `implicit` | — |
| `com.android.mms.ui.MxPreferenceActivity` | `implicit` | — |
| `com.android.mms.ui.AdSettingsPreferenceActivity` | `implicit` | — |
| `com.android.mms.ui.PrivacyPolicyPreferenceActivity` | `implicit` | — |
| `com.android.mms.tiny.ui.TinyFlatMessageListActivity` | `implicit` | — |
| `com.android.mms.ui.FlatMessageListActivity` | `implicit` | — |
| `com.android.mms.ui.PickerActivity` | `implicit` | — |
| `com.android.mms.ui.PhraseActivity` | `implicit` | — |
| `com.android.mms.hybrid.SmsHybridActivity` | `true` | `com.android.mms.action.VIEW_WEB`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.android.mms.ui.DeleteMessageDialogActivity` | `implicit` | — |
| `com.android.mms.ui.ManageSimMessages` | `true` | `android.intent.action.VIEW` |
| `com.android.mms.ui.ConfirmRateLimitActivity` | `true` | `android.intent.category.DEFAULT` |

*...and 37 additional activities omitted for brevity.*

### Services (`48`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.rcs.ui.FetchAddressIntentService` | `false` | — |
| `com.android.mms.fcm.FcmReceiverServer` | `false` | — |
| `com.android.mms.getnumber.GetNumberService` | `false` | — |
| `com.android.mms.transaction.TransactionService` | `false` | — |
| `com.android.mms.transaction.SmsReceiverService` | `false` | — |
| `com.android.mms.transaction.SmsReportService` | `false` | — |
| `com.android.mms.transaction.SendWebMessageService` | `true` | — |
| `com.android.mms.transaction.MessageStatusService` | `implicit` | — |
| `com.android.mms.ui.NoConfirmationSendService` | `true` | `com.android.mms.intent.action.SENDTO_NO_CONFIRMATION`, `android.intent.category.DEFAULT`, `com.android.mms.intent.action.SEND_MMS_NO_CONFIRMATION` |
| `com.android.mms.ui.SendRspViaMsgService` | `true` | `android.intent.action.RESPOND_VIA_MESSAGE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.mms.transaction.MxMessageService` | `false` | — |
| `com.xiaomi.mms.transaction.MxActivateService` | `true` | `com.xiaomi.mms.action.ENABLE_MX`, `com.xiaomi.mms.action.DISABLE_MX`, `com.xiaomi.mms.action.action.QUERY_PHONE` |
| `com.xiaomi.mms.transaction.MxTaskService` | `true` | — |
| `com.xiaomi.mms.transaction.MxMessageTrackService` | `true` | — |
| `com.xiaomi.mms.transaction.MxResendService` | `implicit` | — |
| `com.xiaomi.mms.transaction.MxMmsTransactionService` | `implicit` | — |
| `com.xiaomi.mms.transaction.Mx2MmsTransactionService` | `implicit` | — |
| `com.android.mms.transaction.SendMessageService` | `implicit` | — |
| `com.android.mms.transaction.HandleTaskService` | `implicit` | — |
| `com.android.mms.transaction.DownloadFileService` | `true` | — |
| `com.android.mms.transaction.CleanFileService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.android.mms.transaction.MxStatusService` | `true` | — |
| `com.android.mms.transaction.DownloadMxV2FileService` | `false` | `com.xiaomi.mms.action.download.audio` |
| `com.android.mms.transaction.NotificationAssistService` | `true` | — |
| `com.xiaomi.rcs.im.RcsImSenderService` | `true` | — |
| `com.xiaomi.rcs.im.RcsMessagingNotificationService` | `false` | — |
| `com.xiaomi.rcs.ctrl.RcsManagerService` | `true` | — |
| `com.android.mms.cloudbackup.SettingsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.miui.smsextra.service.TemplateUpdateService` | `true` | — |
| `com.android.mms.service.JobStatService` | `true` | — |
| `com.miui.smsextra.service.SmsExtraService` | `true` | — |
| `io.gupshup.soip.android.sdk.jobs.AIModelCheckForUpdateJobService` | `true` | — |
| `io.gupshup.soip.android.sdk.jobs.BrandDetailsUpdateJobService` | `true` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

*...and 3 additional services omitted for brevity.*

### Broadcast Receivers (`36`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.mms.getnumber.UpSmsHandler$SmsSentReceiver` | `false` | — |
| `com.android.mms.settingdefault.SmsDefaultSettingActivity$RegionChangedReceiver` | `true` | `miui.intent.action.MIUI_REGION_CHANGED` |
| `com.android.mms.settingdefault.SmsDockSettingActivity$RegionChangedReceiver` | `true` | `miui.intent.action.MIUI_REGION_CHANGED` |
| `com.android.mms.transaction.HighPushReceiver` | `true` | — |
| `com.android.mms.util.MmsActivateStatusManager$MxActivateResultReceiver` | `true` | — |
| `com.xiaomi.mms.transaction.MxPushMessageReceiver` | `true` | — |
| `com.android.mms.transaction.HighPrivilegedSmsReceiver` | `true` | — |
| `com.android.mms.transaction.SmsReceiver` | `true` | — |
| `com.android.mms.transaction.TimedMessageReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.mms.transaction.MessageStatusReceiver` | `true` | — |
| `com.android.mms.transaction.SimFullReceiver` | `true` | — |
| `com.android.mms.transaction.SmsRejectedReceiver` | `true` | — |
| `com.android.mms.AccountsChangedBroadcastReceiver` | `true` | — |
| `com.android.mms.extra.TemplateUpdateReceiverWrapper` | `true` | `android.intent.category.DEFAULT` |
| `com.android.mms.update.MmsPushMessageReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.android.mms.ServiceProviderCollapseReceiver` | `true` | — |
| `com.xiaomi.rcs.im.RcsMessagingNotificationReceiver` | `true` | — |
| `com.xiaomi.rcs.ctrl.RcsStateReceiver` | `true` | — |
| `com.android.mms.transaction.FakeCellReceiver` | `true` | — |
| `com.android.mms.PrivacyStateReceiver` | `true` | `com.xiaomi.action.MICLOUD_PRIVACY_DENIED` |
| `com.android.mms.transaction.SmsStatReceiver` | `true` | — |
| `com.android.mms.transaction.NotificationReceiver` | `false` | — |
| `com.android.mms.transaction.ThemeUpgradeReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.xiaomi.push.service.receivers.NetworkStatusReceiver` | `true` | `android.intent.category.DEFAULT` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.smsextra.data.SmsExtraContentProvider` | `true` | — |
| `com.android.mms.SuggestionsProvider` | `true` | — |
| `com.android.mms.provider.TemplateProvider` | `true` | — |
| `com.android.mms.provider.MmsSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.smsextra.provider.TempFileProvider` | `false` | — |
| `com.miui.smsextra.provider.PreferencesProvider` | `true` | — |
| `com.xiaomi.channel.commonutils.android.MIPushProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.ACCESS_TEMPLATE_DATA`
- `com.android.mms.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.mms.permission.MIPUSH_RECEIVE`
- `com.xiaomi.permission.ACCESS_MMS_NETWORK_STATE`
- `com.xiaomi.permission.QUERY_MX_STAUTS`
- `com.xiaomi.rcs.permission.SERVICE`

### Shared & Native Library Dependencies

- `MIPUSH_SDK_VERSION_CODE`
- `MIPUSH_SDK_VERSION_NAME`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.maps`
- `com.miui.system`
- `com.xiaomi.mobileads.columbus.APP_KEY`
- `com.xiaomi.mobileads.columbus.APP_SECRET`
- `gson.jar`
- `micloud-sdk`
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
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `persist.sys.support_super_clipboard`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cta`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.country.region`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.oplus.regionmark`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`

### ContentProvider URIs

- `content://antispam`
- `content://b2c-address`
- `content://chatbotinfo/chatbot_info`
- `content://com.android.calendar/events`
- `content://com.android.mms.prefprovider`
- `content://com.android.providers.telephony.heduohaoprovider/heduohao`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.browser/bookmarks`
- `content://com.miui.setsmsdefault/is_support`
- `content://com.miui.setsmsdefault/set_sms_default`
- `content://com.miui.smsextra.SmsExtraContentProvider/table_extra`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`
- `content://com.miui.systemAdSolution.localad/`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getResourceUri`
- `content://com.miui.virtualsim.provider.virtualsimInfo`
- `content://com.xiaomi.aicr.provider.NLSCapabilityProvider`
- `content://com.zeus.gmc.sdk.mobileads.msa.odi.provider/score`
- `content://metok/fakecell`
- `content://miui.mms.yellowpage`
- `content://miui.mms.yellowpage/yellowpage_menu`
- `content://miui.mms/push_sms_address`
- `content://miui.yellowpage/antispam_number`
- `content://miui.yellowpage/phone_lookup`
- `content://miui.yellowpage/user_area`
- `content://mms-sms`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_ONALARM`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHOW_NOTICE_ECM_BLOCK_OTHERS`
- `android.intent.action.ACTION_WAKEUP`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CONTENT_CHANGED`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libc++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libmiapm_xlog.so` | `329.8 KB` |
| `lib/arm64-v8a/libmiuidiffpatcher.so` | `76.8 KB` |
| `lib/armeabi-v7a/libc++_shared.so` | `641.6 KB` |
| `lib/armeabi-v7a/libmiapm_xlog.so` | `89.6 KB` |
| `lib/armeabi-v7a/libmiuidiffpatcher.so` | `68.6 KB` |

### Bundled Assets (`58` total, top 40 shown)

- `assets/block_message_anim_light_new.json` (`30.2 KB`)
- `assets/block_message_anim_night_new.json` (`29.7 KB`)
- `assets/block_sms_anim_light.json` (`30.2 KB`)
- `assets/block_sms_anim_night.json` (`29.7 KB`)
- `assets/carrier_config/carrier_config_20201.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_20820.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_21630.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_21901.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_22288.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_22299.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_22603.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_22606.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_23001.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_23102.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_23203.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_23205.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_23207.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_23210.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_23420.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_25001.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_26002.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_26201.xml` (`0.1 KB`)
- `assets/carrier_config/carrier_config_27202.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_27205.xml` (`0.2 KB`)
- `assets/carrier_config/carrier_config_46689.xml` (`0.1 KB`)
- `assets/default-config.txt` (`0.3 KB`)
- `assets/dexopt/baseline.prof` (`2.5 KB`)
- `assets/dexopt/baseline.profm` (`0.3 KB`)
- `assets/dock_setting_anim.json` (`458.4 KB`)
- `assets/easygo.json` (`0.5 KB`)
- `assets/free_message_anim_light.json` (`25.5 KB`)
- `assets/free_message_anim_light_new.json` (`25.8 KB`)
- `assets/free_message_anim_night.json` (`25.2 KB`)
- `assets/free_message_anim_night_new.json` (`25.2 KB`)
- `assets/initial_v6.0.7.bin` (`6.59 MB`)
- `assets/jwap_port/SI10_TokenRepository.xml` (`1.6 KB`)
- `assets/jwap_port/SL10_TokenRepository.xml` (`1.1 KB`)
- `assets/jwap_port/charsets` (`10.6 KB`)
- `assets/jwap_port/tokenRepositoryMappings.properties` (`2.1 KB`)
- `assets/jwap_port/urnCodepageMappings.properties` (`0.2 KB`)

### `res/xml/` Configuration Files (`19`)

- `res/xml/ad_settings_preferences.xml` (`784` B)
- `res/xml/advanced_preferences.xml` (`3608` B)
- `res/xml/debug_preferences.xml` (`3116` B)
- `res/xml/filepaths.xml` (`564` B)
- `res/xml/functionindex.xml` (`1576` B)
- `res/xml/image_share_filepaths.xml` (`308` B)
- `res/xml/mms_config.xml` (`2380` B)
- `res/xml/multi_card_selection.xml` (`568` B)
- `res/xml/multi_cards_editor_preference.xml` (`568` B)
- `res/xml/multi_cards_value_list_preference.xml` (`568` B)
- `res/xml/mx_preferences.xml` (`1288` B)
- `res/xml/preferences.xml` (`9020` B)
- `res/xml/privacy_policy_preferences.xml` (`1072` B)
- `res/xml/private_preferences.xml` (`812` B)
- `res/xml/rcs_up_setting.xml` (`2640` B)
- `res/xml/remote_config_defaults.xml` (`7148` B)
- `res/xml/searchable.xml` (`760` B)
- `res/xml/shortcuts.xml` (`1412` B)
- `res/xml/smart_message_preferences.xml` (`1812` B)

