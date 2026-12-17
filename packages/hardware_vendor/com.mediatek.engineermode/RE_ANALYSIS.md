# Deep Reverse Engineering Analysis: `com.mediatek.engineermode`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.engineermode` |
| **Label** | `EngineerMode` |
| **APK Path** | `/system_ext/app/EngineerMode/EngineerMode.apk` |
| **APK Size** | `14.45 MB` (`15,156,542` bytes) |
| **SHA-256** | `92d077b430ccf9ac55361a080af9a5e6693364b786f444c7887fd9231be204c0` |
| **Version** | `1.0` (code `2`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `7,064` | **Methods**: `72,793` | **Fields**: `171,298` | **Strings**: `98,511`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `vendor.mediatek.hardware.mtkradioex` | `292` |
| `kotlinx.coroutines.flow` | `290` |
| `com.mediatek.engineermode.mdmcomponent` | `283` |
| `androidx.appcompat.widget` | `267` |
| `androidx.core.app` | `224` |
| `androidx.core.view` | `202` |
| `kotlinx.coroutines` | `179` |
| `android.hardware.radio.V1_0` | `169` |
| `androidx.fragment.app` | `144` |
| `kotlinx.coroutines.channels` | `136` |
| `com.mediatek.engineermode.wifi` | `133` |
| `kotlin.collections` | `132` |
| `com.mediatek.engineermode.hqanfc` | `119` |
| `kotlin` | `112` |
| `androidx.appcompat.app` | `106` |
| `kotlin.jvm.internal` | `92` |
| `androidx.lifecycle` | `87` |
| `com.mediatek.engineermode.audio` | `85` |
| `kotlin.sequences` | `84` |
| `com.mediatek.engineermode` | `83` |
| `kotlinx.coroutines.internal` | `79` |
| `androidx.annotation` | `77` |
| `android.hardware.radio.data` | `76` |
| `androidx.core.content` | `75` |
| `kotlin.text` | `69` |
| `androidx.emoji2.text` | `68` |
| `com.mediatek.engineermode.iotconfig` | `64` |
| `androidx.activity` | `63` |
| `android.hardware.radio.V1_5` | `62` |
| `androidx.core.widget` | `62` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `com.mediatek.engineermode.bluetooth` | `61` |
| `androidx.core.os` | `60` |
| `androidx.core.graphics` | `58` |
| `androidx.core.util` | `57` |

### AIDL / Binder IPC Stubs

- `android.hardware.radio.V1_0.IRadio$Stub`
- `android.hardware.radio.V1_0.IRadioIndication$Stub`
- `android.hardware.radio.V1_0.IRadioResponse$Stub`
- `android.hardware.radio.V1_0.ISap$Stub`
- `android.hardware.radio.V1_0.ISapCallback$Stub`
- `android.hardware.radio.V1_1.IRadio$Stub`
- `android.hardware.radio.V1_1.IRadioIndication$Stub`
- `android.hardware.radio.V1_1.IRadioResponse$Stub`
- `android.hardware.radio.V1_1.ISap$Stub`
- `android.hardware.radio.V1_2.IRadio$Stub`
- `android.hardware.radio.V1_2.IRadioIndication$Stub`
- `android.hardware.radio.V1_2.IRadioResponse$Stub`
- `android.hardware.radio.V1_2.ISap$Stub`
- `android.hardware.radio.V1_3.IRadio$Stub`
- `android.hardware.radio.V1_3.IRadioIndication$Stub`
- `android.hardware.radio.V1_3.IRadioResponse$Stub`
- `android.hardware.radio.V1_4.IRadio$Stub`
- `android.hardware.radio.V1_4.IRadioIndication$Stub`
- `android.hardware.radio.V1_4.IRadioResponse$Stub`
- `android.hardware.radio.V1_5.IRadio$Stub`
- `android.hardware.radio.V1_5.IRadioIndication$Stub`
- `android.hardware.radio.V1_5.IRadioResponse$Stub`
- `android.hardware.radio.data.IRadioData$Stub`
- `android.hardware.radio.data.IRadioData$Stub$Proxy`
- `android.hardware.radio.data.IRadioDataIndication$Stub`
- `android.hardware.radio.data.IRadioDataIndication$Stub$Proxy`
- `android.hardware.radio.data.IRadioDataResponse$Stub`
- `android.hardware.radio.data.IRadioDataResponse$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModem$Stub`
- `android.hardware.radio.modem.IRadioModem$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModemIndication$Stub`
- `android.hardware.radio.modem.IRadioModemIndication$Stub$Proxy`
- `android.hardware.radio.modem.IRadioModemResponse$Stub`
- `android.hardware.radio.modem.IRadioModemResponse$Stub$Proxy`
- `android.hidl.base.V1_0.IBase$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `212` | **Services**: `18` | **Receivers**: `9` | **Providers**: `1`
- **Uses Permissions**: `62` | **Custom Permissions**: `8` | **Shared Libraries**: `0`

### Activities (`212`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.engineermode.EngineerMode` | `false` | — |
| `com.mediatek.engineermode.FeatureHelpPage` | `implicit` | — |
| `com.mediatek.engineermode.GPRS` | `implicit` | — |
| `com.mediatek.engineermode.nonsleep.NonSleepMode` | `implicit` | — |
| `com.mediatek.engineermode.memory.Memory` | `implicit` | — |
| `com.mediatek.engineermode.memory.Flash` | `implicit` | — |
| `com.mediatek.engineermode.memory.EmiRegister` | `implicit` | — |
| `com.mediatek.engineermode.power.Power` | `implicit` | — |
| `com.mediatek.engineermode.power.PMU6575` | `implicit` | — |
| `com.mediatek.engineermode.power.ChargeBattery` | `implicit` | — |
| `com.mediatek.engineermode.power.LowPowerDebug` | `implicit` | — |
| `com.mediatek.engineermode.power.BatteryControl` | `implicit` | — |
| `com.mediatek.engineermode.audio.Audio` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioModeSetting` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioSpeechEnhancementV1` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioSpeechEnhancementV2` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioDebugInfo` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioDebugSession` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioSpeechLoggerXV1` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioSpeechLoggerXV2` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioAudioLogger` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioVolume` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioVolumeVoice` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioVolumeVoIP` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioVolumeRecord` | `implicit` | — |
| `com.mediatek.engineermode.audio.AudioVolumePlayback` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WiFi` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WiFiMultiBandActivity` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WiFiSingleBandActivity` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiEmCfgActivity` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiFrontEndCfg` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiFeMIPICfg` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiFeBPICfg` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiTestSetting` | `implicit` | — |
| `com.mediatek.engineermode.AutoAnswer` | `implicit` | — |
| `com.mediatek.engineermode.channellock.channelSimSelectActivity` | `implicit` | — |
| `com.mediatek.engineermode.channellock.ChannelLock` | `implicit` | — |
| `com.mediatek.engineermode.bluetooth.BtList` | `implicit` | — |
| `com.mediatek.engineermode.bluetooth.BtSinglePathActivity` | `implicit` | — |
| `com.mediatek.engineermode.bluetooth.BtMultiPathActivity` | `implicit` | — |
| `com.mediatek.engineermode.bluetooth.BtTestTool` | `implicit` | — |
| `com.mediatek.engineermode.modemtest.ModemTestActivity` | `implicit` | — |
| `com.mediatek.engineermode.modemwarning.ModemWarning` | `implicit` | — |
| `com.mediatek.engineermode.usb.UsbList` | `implicit` | — |
| `com.mediatek.engineermode.usb.UsbTest` | `implicit` | — |

*...and 167 additional activities omitted for brevity.*

### Services (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.engineermode.nonsleep.EMWakeLockService` | `false` | — |
| `com.mediatek.engineermode.audio.CopyHalDumpService` | `false` | — |
| `com.mediatek.engineermode.audio.AudioUserLogService` | `implicit` | — |
| `com.mediatek.engineermode.wifi.WifiWatchService` | `false` | — |
| `com.mediatek.engineermode.bluetooth.BtWatchService` | `false` | — |
| `com.mediatek.engineermode.rfdesense.RfDesenseService` | `false` | — |
| `com.mediatek.engineermode.lte.CommandToolService` | `false` | — |
| `com.mediatek.engineermode.boot.EmBootStartService` | `false` | — |
| `com.mediatek.engineermode.bypass.BypassService` | `implicit` | — |
| `com.mediatek.engineermode.desenseat.BgService` | `false` | — |
| `com.mediatek.engineermode.clkqualityat.BgService` | `false` | — |
| `com.mediatek.engineermode.tethering.TetheringTestService` | `false` | — |
| `com.mediatek.engineermode.dsdamonitor.DsdaStatusViewService` | `false` | — |
| `com.mediatek.engineermode.debugtool.AEEControlService` | `false` | — |
| `com.mediatek.engineermode.aoltest.AolTestService` | `false` | — |
| `com.mediatek.engineermode.bleoffload.BleOffloadTestService` | `false` | — |
| `com.mediatek.engineermode.flptest.FlpTestService` | `false` | — |
| `com.mediatek.engineermode.geofencetest.GeofenceTestService` | `false` | — |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.engineermode.channellock.ChannelLockReceiver` | `true` | — |
| `com.mediatek.engineermode.rfdesense.RfDesenseBroadcastReceiver` | `true` | — |
| `com.mediatek.engineermode.EngineerModeReceiver` | `true` | — |
| `com.mediatek.engineermode.AudioLogReceiver` | `true` | — |
| `com.mediatek.engineermode.lte.CommandToolReceiver` | `true` | — |
| `com.mediatek.engineermode.boot.EmBootupReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.mediatek.engineermode.dm.DmEnableLogReceiver` | `true` | — |
| `com.mediatek.engineermode.tethering.TetheringTestReceiver` | `true` | `com.mediatek.intent.action.ACTION_ENABLE_NSIOT_TESTING` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `androidx.appcompat.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.core.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.fragment.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.viewpager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.mediatek.engineermode.audiolog`
- `com.mediatek.engineermode.permission.USAGE`
- `com.mediatek.engineermode.rfdesenseService.permission`
- `com.mediatek.uce.permission.RECEIVE_UCE_EVENT`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.usb.config`
- `persist.vendor.connsys.bt_fw_ver`
- `persist.vendor.connsys.chipid`
- `persist.vendor.connsys.patch.version`
- `persist.vendor.em.dy.debug`
- `persist.vendor.em.hidl.auto_answer`
- `persist.vendor.em.hidl.testecc`
- `persist.vendor.entitlement.sesurl`
- `persist.vendor.entitlement_enabled`
- `persist.vendor.ims_support`
- `persist.vendor.log.tel_log_ctrl`
- `persist.vendor.logmuch`
- `persist.vendor.mdmmonitor`
- `persist.vendor.mims_support`
- `persist.vendor.mtk.aee.dal`
- `persist.vendor.mtk.aee.mode`
- `persist.vendor.mtk_uce_support`
- `persist.vendor.mtk_wfc_support`
- `persist.vendor.net.tethering`
- `persist.vendor.net.wo.epdg_fqdn`
- `persist.vendor.operator.optr`
- `persist.vendor.operator.seg`
- `persist.vendor.radio.bgdata.disabled`
- `persist.vendor.radio.cdma_slot`
- `persist.vendor.radio.disable_c2k_cap`
- `persist.vendor.radio.fd.counter`
- `persist.vendor.radio.fd.off.counter`
- `persist.vendor.radio.fd.off.r8.counter`
- `persist.vendor.radio.fd.r8.counter`
- `persist.vendor.radio.gprs.attach.type`
- `persist.vendor.radio.gprs.prefer`
- `persist.vendor.radio.ia`
- `persist.vendor.radio.imstestmode`
- `persist.vendor.radio.mnl.prop`
- `persist.vendor.radio.mobile.mtu`
- `persist.vendor.radio.mobile.mtu.sysenv`
- `persist.vendor.radio.mtk_dsbp_support`
- `persist.vendor.radio.multisim.config`
- `persist.vendor.radio.nrslot`
- `persist.vendor.radio.port_index`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/usb_rawbulk/`
- `/sys/devices/platform/soc/1c804000.spmi/spmi-0/0-04/mt6377-gauge/`
- `/sys/devices/platform/soc/1c804000.spmi/spmi-0/0-04/mt6377-gauge/Power_On_Voltage`
- `/vendor/etc/AllICD.json`
- `/vendor/etc/audio_em.xml`
- `/vendor/etc/mddb/`
- `/vendor/etc/mdota`
- `/vendor/etc/mdota/`
- `/vendor/etc/mdota/custom`
- `/vendor/etc/mdota/mtk_default`
- `/vendor/etc/system_update/address.xml`

### ContentProvider URIs

- `content://com.mediatek.presence.settings/slot0settings`
- `content://com.mediatek.presence.settings/slot1settings`
- `content://telephony/carriers/preferapn`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SET_RADIO_CAPABILITY_DONE`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.NOTIFY_CONNECTION_ERROR`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.RADIO_AVAILABLE`
- `android.intent.action.ROVE_OUT_ALERT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SERVICE_STATE`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `com.mediatek.intent.action.ACTION_ENABLE_NSIOT_TESTING`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/audio.ogg` (`26.4 KB`)
- `assets/vilte_media_profiles_opxx.xml` (`5.4 KB`)

### `res/xml/` Configuration Files (`14`)

- `res/xml/connectivity.xml` (`4588` B)
- `res/xml/gsm_umts_options.xml` (`496` B)
- `res/xml/hardware_testing.xml` (`4496` B)
- `res/xml/hqa_nfc_main.xml` (`3908` B)
- `res/xml/ims_config.xml` (`136164` B)
- `res/xml/location.xml` (`2720` B)
- `res/xml/log_and_debugging.xml` (`3040` B)
- `res/xml/misc.xml` (`240` B)
- `res/xml/others.xml` (`3032` B)
- `res/xml/preference_debugtoolbox.xml` (`1176` B)
- `res/xml/self_certified_network_capabilities_both.xml` (`544` B)
- `res/xml/telephony.xml` (`19748` B)
- `res/xml/ui_customize.xml` (`8036` B)
- `res/xml/wifi_ru_config.xml` (`102268` B)

