# Deep Reverse Engineering Analysis: `com.mediatek.ims`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.ims` |
| **Label** | `ImsApp` |
| **APK Path** | `/system_ext/priv-app/ImsService/ImsService.apk` |
| **APK Size** | `7.15 MB` (`7,499,663` bytes) |
| **SHA-256** | `fcade5b8109c3b1dae5a5672f5ea9c85ddd09abb9cbeabac1fba3c40dd8cad15` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,776` | **Methods**: `49,443` | **Fields**: `14,538` | **Strings**: `44,501`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `vendor.mediatek.hardware.mtkradioex` | `323` |
| `androidx.core.app` | `224` |
| `androidx.core.view` | `184` |
| `android.hardware.radio.V1_0` | `169` |
| `android.hardware.radio.network` | `147` |
| `kotlin.collections` | `132` |
| `kotlin` | `112` |
| `com.mediatek.ims` | `100` |
| `kotlin.jvm.internal` | `92` |
| `kotlin.sequences` | `84` |
| `com.mediatek.ims.rcs` | `81` |
| `androidx.annotation` | `77` |
| `androidx.core.content` | `72` |
| `kotlin.text` | `69` |
| `android.hardware.radio.voice` | `66` |
| `com.mediatek.ims.internal` | `65` |
| `android.hardware.radio.V1_5` | `62` |
| `androidx.lifecycle` | `57` |
| `androidx.core.location` | `55` |
| `androidx.core.widget` | `54` |
| `kotlin.reflect` | `51` |
| `com.mediatek.ims.ril` | `49` |
| `androidx.core.os` | `48` |
| `com.mediatek.ims.rcsua` | `46` |
| `android.hardware.radio.V1_2` | `45` |
| `android.hardware.radio.V1_4` | `45` |
| `androidx.core.graphics` | `42` |
| `kotlin.ranges` | `42` |
| `androidx.core.view.accessibility` | `41` |
| `kotlin.io` | `38` |
| `android.hardware.radio.modem` | `37` |
| `androidx.core.provider` | `37` |
| `android.hardware.radio.messaging` | `36` |
| `com.mediatek.ims.config` | `34` |
| `androidx.collection` | `33` |

### AIDL / Binder IPC Stubs

- `android.hardware.radio.messaging.IRadioMessaging$Stub`
- `android.hardware.radio.messaging.IRadioMessaging$Stub$Proxy`
- `android.hardware.radio.messaging.IRadioMessagingIndication$Stub`
- `android.hardware.radio.messaging.IRadioMessagingIndication$Stub$Proxy`
- `android.hardware.radio.messaging.IRadioMessagingResponse$Stub`
- `android.hardware.radio.messaging.IRadioMessagingResponse$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModem$Stub`
- `android.hardware.radio.modem.IRadioModem$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModemIndication$Stub`
- `android.hardware.radio.modem.IRadioModemIndication$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModemResponse$Stub`
- `android.hardware.radio.modem.IRadioModemResponse$Stub$Proxy`
- `android.hardware.radio.network.IRadioNetwork$Stub`
- `android.hardware.radio.network.IRadioNetwork$Stub$Proxy`
- `android.hardware.radio.network.IRadioNetworkIndication$Stub`
- `android.hardware.radio.network.IRadioNetworkIndication$Stub$Proxy`
- `android.hardware.radio.network.IRadioNetworkResponse$Stub`
- `android.hardware.radio.network.IRadioNetworkResponse$Stub$Proxy`
- `android.hardware.radio.voice.IRadioVoice$Stub`
- `android.hardware.radio.voice.IRadioVoice$Stub$Proxy`
- `android.hardware.radio.voice.IRadioVoiceIndication$Stub`
- `android.hardware.radio.voice.IRadioVoiceIndication$Stub$Proxy`
- `android.hardware.radio.voice.IRadioVoiceResponse$Stub`
- `android.hardware.radio.voice.IRadioVoiceResponse$Stub$Proxy`
- `android.hidl.base.V1_0.IBase$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.mediatek.ims.rcs.aidl.IMtkCapabilityExchangeEventListener$Stub`
- `com.mediatek.ims.rcs.aidl.IMtkCapabilityExchangeEventListener$Stub$Proxy`
- `com.mediatek.ims.rcs.aidl.IMtkCoreServiceWrapper$Stub`
- `com.mediatek.ims.rcs.aidl.IMtkCoreServiceWrapper$Stub$Proxy`
- `com.mediatek.ims.rcs.aidl.IMtkPresenceService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `2` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `26` | **Custom Permissions**: `27` | **Shared Libraries**: `2`

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.ims.MtkDynamicImsService` | `true` | — |
| `com.mediatek.ims.ImsARCallService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.ims.ImsKeeperReceiver` | `false` | `android.telephony.action.CARRIER_CONFIG_CHANGED` |

### Custom Permissions Declared

- `android.intent.action.ACTION_WIFI_ONLY_MODE`
- `android.intent.action.ims.conference`
- `androidx.legacy.coreutils.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.ims.IMS_INCOMING_CALL_INDICATION`
- `com.android.ims.IMS_SERVICE_DEREGISTERED`
- `com.android.incallui.ACTION_VIDEO_RTP_DATA`
- `com.mediatek.common.carrierexpress.cxp_notify_feature`
- `com.mediatek.ims.ACTION_IMS_SIMULATE`
- `com.mediatek.ims.ACTION_VT_DATA_USAGE`
- `com.mediatek.ims.MTK_IMS_SERVICE_UP`
- `com.mediatek.ims.MTK_MMTEL_READY`
- `com.mediatek.ims.action.self_identify_update`
- `com.mediatek.ims.config.action.CONFIG_LOADED`
- `com.mediatek.ims.config.action.DYNAMIC_IMS_SWITCH_COMPLETE`
- `com.mediatek.ims.config.provider.PERMISSION.READ`
- `com.mediatek.ims.config.provider.PERMISSION.WRITE`
- `com.mediatek.intent.action.LOCATION_HANDLE`
- `com.mediatek.intent.action.WFC_REQUEST_PARTIAL_SCAN`
- `com.mediatek.intent.action.WFC_STATUS_CHANGED`
- `com.mediatek.intent.action.ims.dialogEventPackage`
- `com.mediatek.internal.telephony.imsphone.rtt_emc_guard_timer_180`
- `com.mediatek.permission.IMS_ERR_NOTIFICATION`
- `com.mediatek.permission.READ_LTE_MESSAGE_WAITING_INDICATION`
- `com.newcall.permission.BIND_ARCALL_SERVICE`
- `mediatek.intent.action.WFC_POWER_ON_MODEM`
- `mediatek.intent.action.lte.mwi`
- `miui.intent.action.BOOTUP_FONTDO_DCSERVICE`

### Shared & Native Library Dependencies

- `com.mediatek.ims.oemplugin`
- `com.mediatek.ims.plugin`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.mcc.mnc`
- `persist.vendor.ims.simulate`
- `persist.vendor.ims.ussi.ap`
- `persist.vendor.ims_support`
- `persist.vendor.log.tel_dbg`
- `persist.vendor.mims_support`
- `persist.vendor.mtk.dch.enable`
- `persist.vendor.mtk.dch.enable.2`
- `persist.vendor.mtk.ims.video.enable`
- `persist.vendor.mtk.vilte.enable`
- `persist.vendor.mtk.viwifi.enable`
- `persist.vendor.mtk.volte.enable`
- `persist.vendor.mtk.wfc.enable`
- `persist.vendor.mtk_ct_volte_support`
- `persist.vendor.mtk_dynamic_ims_switch`
- `persist.vendor.mtk_enable_keep_alive_offload`
- `persist.vendor.mtk_rcs_single_reg_support`
- `persist.vendor.mtk_rcs_ua_support`
- `persist.vendor.mtk_uce_support`
- `persist.vendor.mtk_wfc_support`
- `persist.vendor.operator.optr`
- `persist.vendor.radio.ims.pdn.notify`
- `persist.vendor.radio.simswitch`
- `persist.vendor.radio.smsformat`
- `persist.vendor.radio.terminal-based.cw`
- `persist.vendor.service.rcs`
- `persist.vendor.suppserv.query_volte_sub`
- `persist.vendor.vilte_support`
- `persist.vendor.viwifi_support`
- `persist.vendor.volte_support`
- `persist.vendor.vt.RTPInfo`
- `persist.vendor.vt.camera.rotate`
- `persist.vendor.vt.data_simulate`
- `persist.vendor.vt.lab_op_code`
- `persist.vendor.vt.no_camera_mode`
- `persist.vendor.vt.rotate_delay`
- `persist.vendor.vt.vfps`
- `ro.miui.cust_variant`
- `ro.vendor.md_auto_setup_ims`
- `ro.vendor.md_mims_support`

### ContentProvider URIs

- `content://PATH`
- `content://com.mediatek.ims.config.provider`
- `content://com.mediatek.ims.config.provider/tb_config_setting`
- `content://com.mediatek.ims.config.provider/tb_default`
- `content://com.mediatek.ims.config.provider/tb_feature`
- `content://com.mediatek.ims.config.provider/tb_master`
- `content://com.mediatek.ims.config.provider/tb_provision`
- `content://com.mediatek.ims.config.provider/tb_resource`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SET_RADIO_CAPABILITY_DONE`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ACTION_WIFI_ONLY_MODE`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.MAIN`
- `android.intent.action.NOTIFY_CONNECTION_ERROR`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.ROVE_OUT_ALERT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SERVICE_STATE`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.ims.conference`
- `com.mediatek.ims.action.self_identify_update`
- `com.mediatek.ims.config.action.CONFIG_LOADED`
- `com.mediatek.ims.config.action.DYNAMIC_IMS_SWITCH_COMPLETE`
- `com.mediatek.intent.action.LOCATION_HANDLE`
- `com.mediatek.intent.action.WFC_REQUEST_PARTIAL_SCAN`
- `com.mediatek.intent.action.WFC_STATUS_CHANGED`
- `com.mediatek.intent.action.ims.dialogEventPackage`
- `com.mediatek.intent.extra.DEP_CONTENT`
- `miui.intent.action.BOOTUP_FONTDO_DCSERVICE`

