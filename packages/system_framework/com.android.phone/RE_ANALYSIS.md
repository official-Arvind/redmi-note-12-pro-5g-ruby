# Deep Reverse Engineering Analysis: `com.android.phone`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.phone` |
| **Label** | `Phone Services` |
| **APK Path** | `/system/priv-app/MtkTeleService/MtkTeleService.apk` |
| **APK Size** | `27.76 MB` (`29,111,530` bytes) |
| **SHA-256** | `96c2da778882ad4e6b58d18bdb59e4c9eaf6db09312ed82927a24a6fcfd76567` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,265` | **Methods**: `58,687` | **Fields**: `54,008` | **Strings**: `81,506`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.phone` | `928` |
| `com.android.phone.settings` | `578` |
| `com.android.services.telephony` | `528` |
| `com.xiaomi.continuity.netbus` | `270` |
| `com.google.common.collect` | `251` |
| `gov.nist.javax.sip` | `232` |
| `androidx.appcompat.widget` | `149` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `113` |
| `com.android.phone.utils` | `97` |
| `miuix.appcompat.internal.app` | `97` |
| `com.android.phone.statistics` | `93` |
| `miuix.preference` | `87` |
| `androidx.preference` | `84` |
| `miuix.appcompat.internal.view` | `84` |
| `androidx.core.view` | `81` |
| `miuix.appcompat.app` | `77` |
| `com.ot.pubsub.util` | `75` |
| `com.xiaomi.onetrack.util` | `71` |
| `androidx.lifecycle` | `68` |
| `androidx.transition` | `68` |
| `miuix.animation` | `65` |
| `androidx.appcompat.app` | `59` |
| `com.xiaomi.continuity.channel` | `58` |
| `com.xiaomi.continuity.networking` | `56` |
| `miuix.appcompat.app.floatingactivity` | `56` |
| `miuix.animation.controller` | `54` |
| `com.xiaomi.continuity.messagecenter` | `51` |
| `miui.cloud.provider` | `51` |
| `com.android.phone.performance` | `49` |
| `miuix.animation.internal` | `48` |
| `com.android.phone.callcomposer` | `47` |
| `androidx.emoji2.text` | `46` |
| `com.google.common.base` | `44` |
| `androidx.appcompat.view.menu` | `43` |

### AIDL / Binder IPC Stubs

- `com.android.phone.IMiuiNetworkQueryService$Stub`
- `com.android.phone.IMiuiNetworkQueryServiceCallback$Stub`
- `com.android.phone.IMiuiNetworkQueryServiceCallback$Stub$Proxy`
- `com.android.phone.NvRAMAgent$Stub`
- `com.android.phone.NvRAMAgent$Stub$Proxy`
- `com.android.services.telephony.relay.IDeviceChangeCallback$Stub`
- `com.android.services.telephony.relay.IDeviceChangeCallback$Stub$Proxy`
- `com.android.services.telephony.relay.IRelayService$Stub`
- `com.android.services.telephony.relay.IRelayService$Stub$Proxy`
- `com.android.services.telephony.relay.ISynergy$Stub`
- `com.android.services.telephony.relay.ISynergy$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.audiomonitor.distaudio.IDistAudioCallback$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub$Proxy`
- `com.xiaomi.continuity.IStaticConfigService$Stub`
- `com.xiaomi.continuity.IStaticConfigService$Stub$Proxy`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub$Proxy`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub$Proxy`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.ISubscriberListenerV2$Stub`
- `com.xiaomi.continuity.messagecenter.ISubscriberListenerV2$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.PublishResultV2$Stub`
- `com.xiaomi.continuity.messagecenter.PublishResultV2$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `111` | **Services**: `22` | **Receivers**: `8` | **Providers**: `7`
- **Uses Permissions**: `162` | **Custom Permissions**: `6` | **Shared Libraries**: `18`

### Activities (`111`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.phone.EmergencyDialer` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.DIAL_EMERGENCY` |
| `com.android.phone.ADNList` | `implicit` | — |
| `com.android.phone.SimContacts` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.phone.settings.fdn.FdnList` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.internal.telephony.uicc.InstallCarrierAppTrampolineActivity` | `false` | — |
| `com.android.phone.GsmUmtsCallOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.CdmaCallOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.GsmUmtsCallForwardOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.CdmaCallForwardOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.GsmUmtsCallBarringOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.GsmUmtsAdditionalCallOptions` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.settings.fdn.FdnSetting` | `true` | `android.intent.action.MAIN` |
| `com.android.phone.EnableIccPinScreen` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE` |
| `com.android.phone.ChangeIccPinScreen` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE` |
| `com.android.phone.settings.fdn.GetPin2Screen` | `implicit` | — |
| `com.android.phone.settings.fdn.EditFdnContactScreen` | `implicit` | — |
| `com.android.phone.settings.fdn.DeleteFdnContactScreen` | `implicit` | — |
| `com.android.phone.CallFeaturesSetting` | `true` | `android.intent.action.MAIN`, `android.telecom.action.SHOW_CALL_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.phone.settings.AccessibilitySettingsActivity` | `true` | `android.intent.action.MAIN`, `android.telecom.action.SHOW_CALL_ACCESSIBILITY_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.phone.euicc.EuiccUiDispatcherActivity` | `true` | `android.telephony.euicc.action.MANAGE_EMBEDDED_SUBSCRIPTIONS`, `android.telephony.euicc.action.PROVISION_EMBEDDED_SUBSCRIPTION`, `android.telephony.euicc.action.TRANSFER_EMBEDDED_SUBSCRIPTIONS` |
| `com.android.phone.euicc.EuiccResolutionUiDispatcherActivity` | `true` | `android.telephony.euicc.action.RESOLVE_ERROR`, `android.intent.category.DEFAULT` |
| `com.android.phone.euicc.EuiccPrivilegedActionUiDispatcherActivity` | `true` | `android.telephony.euicc.action.TOGGLE_SUBSCRIPTION_PRIVILEGED`, `android.telephony.euicc.action.DELETE_SUBSCRIPTION_PRIVILEGED`, `android.telephony.euicc.action.RENAME_SUBSCRIPTION_PRIVILEGED` |
| `com.android.phone.euicc.EuiccPublicActionUiDispatcherActivity` | `true` | `android.telephony.euicc.action.START_EUICC_ACTIVATION`, `android.intent.category.DEFAULT` |
| `com.android.phone.EmergencyCallbackModeExitDialog` | `true` | `com.android.phone.action.ACTION_SHOW_ECM_EXIT_DIALOG`, `android.telephony.action.SHOW_NOTICE_ECM_BLOCK_OTHERS`, `android.intent.category.DEFAULT` |
| `com.android.phone.MMIDialogActivity` | `implicit` | — |
| `com.android.phone.settings.PhoneAccountSettingsActivity` | `true` | `android.telecom.action.CHANGE_PHONE_ACCOUNTS`, `android.intent.category.DEFAULT` |
| `com.android.phone.settings.VoicemailSettingsActivity` | `true` | `android.intent.category.DEFAULT`, `android.telephony.action.CONFIGURE_VOICEMAIL` |
| `com.android.phone.settings.PickSmsSubscriptionActivity` | `false` | — |
| `com.android.phone.ErrorDialogActivity` | `false` | — |
| `com.android.phone.settings.RadioInfo` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE` |
| `com.android.phone.settings.BandMode` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE_LAUNCH` |
| `com.mediatek.settings.vtss.GsmUmtsVTCFOptions` | `implicit` | — |
| `com.mediatek.settings.vtss.GsmUmtsVTCBOptions` | `implicit` | — |
| `com.android.phone.settings.MiuiBandMode` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE_LAUNCH` |
| `com.android.phone.settings.MiuiFiveGNetworkSetting` | `true` | — |
| `com.android.phone.SatelliteDialogActivity` | `implicit` | — |
| `com.android.phone.SatelliteIntroductionActivity` | `implicit` | — |
| `com.android.phone.MiSimActivateDialogActivity` | `implicit` | — |
| `com.android.phone.settings.FakeCellSettingsActivity` | `true` | `miui.intent.action.FAKECELL` |
| `com.android.phone.settings.CallFoldSetting` | `false` | — |
| `com.android.phone.settings.MiuiVoiceMailCallForwardActivity` | `implicit` | — |
| `com.android.phone.settings.MiuiFullForwardingActivity` | `implicit` | — |
| `com.android.phone.SwitchDebugActivity` | `false` | `miui.intent.action.SWITCHDEBUGMENU`, `android.intent.category.DEFAULT` |
| `com.android.phone.FiveGNrcaSettingActivity` | `false` | — |
| `com.android.phone.settings.PrivacySettingActivity` | `true` | `android.intent.category.DEFAULT` |

*...and 66 additional activities omitted for brevity.*

### Services (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.phone.otasp.OtaspActivationService` | `true` | — |
| `com.android.phone.EmergencyCallbackModeService` | `implicit` | — |
| `com.android.phone.TelephonyDebugService` | `true` | — |
| `com.android.services.telephony.TelephonyConnectionService` | `true` | — |
| `com.android.phone.vvm.RemoteVvmTaskManager` | `false` | — |
| `com.android.internal.telephony.CellularNetworkService` | `true` | — |
| `com.mediatek.internal.telephony.IWlanNetworkService` | `true` | — |
| `com.android.internal.telephony.data.CellularDataService` | `true` | — |
| `com.mediatek.internal.telephony.data.IwlanDataService` | `true` | — |
| `com.mediatek.internal.telephony.data.MtkQualifiedNetworksService` | `true` | — |
| `com.android.phone.FiveGCloudSyncJobService` | `false` | — |
| `com.android.services.telephony.relay.phonecall.RelayConnectionService` | `true` | — |
| `com.android.phone.TelephonyJobService` | `false` | — |
| `com.android.phone.DataLowLatencyServiceEnhanced` | `true` | — |
| `com.android.phone.LowLatencyAidlService` | `true` | — |
| `com.android.phone.ModemSmartEngineService` | `true` | — |
| `com.android.phone.settings.cloudbackup.PhoneSettingsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.android.phone.NetworkQueryService` | `implicit` | — |
| `com.android.phone.MiuiNetworkQueryService` | `implicit` | — |
| `com.android.services.telephony.relay.RelayStateService` | `true` | — |
| `com.android.services.telephony.relay.RelayService` | `true` | — |
| `com.android.phone.dcservice.MiDcService` | `true` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.phone.otasp.OtaspSimStateReceiver` | `false` | `android.telephony.action.CARRIER_CONFIG_CHANGED` |
| `com.android.phone.vvm.VvmSmsReceiver` | `false` | `com.android.internal.provider.action.VOICEMAIL_SMS_RECEIVED` |
| `com.android.phone.vvm.VvmSimStateTracker` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.telephony.action.CARRIER_CONFIG_CHANGED`, `android.intent.action.SIM_STATE_CHANGED` |
| `com.android.internal.telephony.uicc.ShowInstallAppNotificationReceiver` | `false` | — |
| `com.android.phone.SimUnLockReceiver` | `true` | — |
| `com.android.phone.ResetRadioReceiver` | `true` | `miui.intent.action.RESET_RADIO` |
| `com.android.phone.networkmode.EpNetworkModeUpdateReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.phone.IccProvider` | `true` | — |
| `com.android.phone.SimPhonebookProvider` | `true` | — |
| `com.android.ims.rcs.uce.eab.EabProvider` | `false` | — |
| `com.android.phone.ServiceStateProvider` | `true` | — |
| `com.android.phone.settings.search.provider.PhoneStatusSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.phone.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.phone.permission.ACCESS_LAST_KNOWN_CELL_ID`
- `com.android.phone.permission.ACCESS_RELAY_SERVICE`
- `com.newcall.permission.BIND_DC_SERVICE`
- `miui.modemsmart.permission.ACCESS_MSE`
- `miui.permission.RESET_RADIO`

### Shared & Native Library Dependencies

- `MiuiSettingsSearchLib.jar`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `com.miui.core`
- `com.miui.system`
- `com.xiaomi.continuity.sdk.VERSION_CODE`
- `com.xiaomi.continuity.sdk.VERSION_NAME`
- `datachannellib`
- `flexible`
- `gson.jar`
- `micloud-sdk`
- `org.apache.http.legacy`
- `phone.supportRelay`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `spring`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.cota.carrier`
- `persist.sys.debug_feature`
- `persist.sys.labtest_flag`
- `persist.sys.locale`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.log.tel_dbg`
- `persist.vendor.low.cutoff`
- `persist.vendor.mims_support`
- `persist.vendor.mtk.dch.enable`
- `persist.vendor.mtk.dch.enable.2`
- `persist.vendor.mtk.vodata.allow_rat`
- `persist.vendor.mtk_ct_volte_support`
- `persist.vendor.mtk_dc_call_capability`
- `persist.vendor.mtk_rtt_support`
- `persist.vendor.mtk_uce_support`
- `persist.vendor.operator.optr`
- `persist.vendor.radio.c_capability_slot`
- `persist.vendor.radio.cdma_cap`
- `persist.vendor.radio.disable_c2k_cap`
- `persist.vendor.radio.dsda_cap`
- `persist.vendor.radio.simswitch`
- `persist.vendor.radio.stack_id_0`
- `persist.vendor.radio.stack_id_1`
- `persist.vendor.video.ss_dbg`
- `persist.vendor.vonr_setting_support`
- `persist.vendor.vt.video_conference_support`
- `ro.miui.build.region`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/class/power_supply/battery/current_now`
- `/sys/class/thermal/power_save/power_level`
- `/sys/class/thermal/power_save/powersave_mode`
- `/sys/class/thermal/thermal_message/balance_mode`
- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/class/thermal/thermal_message/modem_level`
- `/sys/class/thermal/thermal_message/modem_limit`
- `/sys/class/thermal/thermal_message/poor_modem_limit`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.server.telecom.provider`
- `content://com.android.thememanager.theme_provider_glim`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main/firstaid/queryEmergencyEnter`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.euicc.provider`
- `content://com.miui.networkassistant.provider/bill_traffic_inquire`
- `content://com.miui.networkassistant.provider/datausage_status_detailed`
- `content://com.miui.virtualsim.provider.virtualsimInfo`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.aiasst.service.aicall.provider`
- `content://com.xiaomi.lyra/conn_status`
- `content://icc/adn`
- `content://icc/adn/subId/`
- `content://icc/error/`
- `content://icc/fdn`
- `content://icc/fdn/subId/`
- `content://icc/lasterror`
- `content://icc/sdn`
- `content://service-state`
- `content://telephony/carriers/preferapn`
- `content://telephony/carriers/preferapn/subId/`
- `content://telephony/carriers/restore`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_IMS_REGISTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.ANY_DATA_STATE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CELLUAR_TETHER_STATE_CHANGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.PICK`
- `android.intent.action.RADIO_TECHNOLOGY`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SENDTO`
- `android.intent.action.SERVICE_STATE`
- `android.intent.action.SIM_HOT_SWAP`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libmicontinuity_sdk.so (external)` | `1002.9 KB` |

### Bundled Assets (`15` total, top 40 shown)

- `assets/CarrierRestrictionOperatorDetails.json` (`0.4 KB`)
- `assets/OWNERS` (`0.1 KB`)
- `assets/eccdata` (`2.1 KB`)
- `assets/eri.xml` (`37.9 KB`)
- `assets/eri_310120.xml` (`36.1 KB`)
- `assets/eri_311220.xml` (`1.8 KB`)
- `assets/eri_311480.xml` (`2.8 KB`)
- `assets/eri_311480_BA01450000000000.xml` (`2.2 KB`)
- `assets/eri_311490.xml` (`36.1 KB`)
- `assets/eri_311870.xml` (`36.1 KB`)
- `assets/pref_freq_list` (`0.2 KB`)
- `assets/sm_default.xml` (`198.7 KB`)
- `assets/sm_hst_bitmap_default.xml` (`3.0 KB`)
- `assets/sm_hst_default.xml` (`502.2 KB`)
- `assets/sm_noml_default.xml` (`858.4 KB`)

### `res/xml/` Configuration Files (`136`)

- `res/xml/accessibility_settings.xml` (`1328` B)
- `res/xml/answer_state_setting.xml` (`1624` B)
- `res/xml/auto_answer_setting.xml` (`1332` B)
- `res/xml/auto_ip_setting.xml` (`1856` B)
- `res/xml/call_advanced_setting.xml` (`6008` B)
- `res/xml/call_barring_options.xml` (`1864` B)
- `res/xml/call_feature_setting.xml` (`2260` B)
- `res/xml/call_fold_setting.xml` (`1248` B)
- `res/xml/call_forward_type.xml` (`540` B)
- `res/xml/call_record_setting.xml` (`2164` B)
- `res/xml/call_waiting.xml` (`572` B)
- `res/xml/callbarring_options.xml` (`2804` B)
- `res/xml/callforward_options.xml` (`2300` B)
- `res/xml/carrier_ss_string.xml` (`7292` B)
- `res/xml/carrier_ss_string_850.xml` (`7292` B)
- `res/xml/cdma_call_privacy.xml` (`896` B)
- `res/xml/cdma_callforward_options.xml` (`2064` B)
- `res/xml/choose_network.xml` (`552` B)
- `res/xml/data_usage_settings.xml` (`956` B)
- `res/xml/default_sim_preference.xml` (`1000` B)
- `res/xml/fdn_setting.xml` (`936` B)
- `res/xml/five_switch_per_slot.xml` (`624` B)
- `res/xml/fiveg_network_setting.xml` (`1196` B)
- `res/xml/fiveg_nrca_setting.xml` (`732` B)
- `res/xml/four_point_five_switch_per_slot.xml` (`672` B)
- `res/xml/functionindex.xml` (`30032` B)
- `res/xml/gsm_umts_additional_options.xml` (`1044` B)
- `res/xml/gsm_umts_call_options.xml` (`760` B)
- `res/xml/gsm_umts_call_waiting_setting.xml` (`548` B)
- `res/xml/gsm_umts_caller_id_setting.xml` (`680` B)

