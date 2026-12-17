# Deep Reverse Engineering Analysis: `com.miui.powerkeeper`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.powerkeeper` |
| **Label** | `Battery and performance` |
| **APK Path** | `/system/app/PowerKeeper/PowerKeeper.apk` |
| **APK Size** | `12.60 MB` (`13,209,437` bytes) |
| **SHA-256** | `d206df3db609449052bc33723d5b7780dfd275910f7c9612dd7e8d3a69c081f1` |
| **Version** | `4.2.00` (code `40200`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,071` | **Methods**: `56,271` | **Fields**: `47,732` | **Strings**: `73,890`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.push.service` | `206` |
| `com.miui.powerkeeper.thermal` | `172` |
| `androidx.appcompat.widget` | `167` |
| `com.google.gson.internal` | `149` |
| `com.miui.powerkeeper.statemachine` | `142` |
| `com.xiaomi.mipush.sdk` | `142` |
| `com.miui.powerkeeper` | `132` |
| `androidx.fragment.app` | `129` |
| `com.miui.powerkeeper.ui` | `128` |
| `com.miui.powerkeeper.thermalcollector` | `127` |
| `com.miui.powerkeeper.powerchecker` | `119` |
| `miui.provider` | `119` |
| `com.miui.powerkeeper.utils` | `116` |
| `androidx.recyclerview.widget` | `112` |
| `com.xiaomi.channel.commonutils` | `112` |
| `com.miui.powerkeeper.feedbackcontrol` | `109` |
| `androidx.transition` | `107` |
| `miuix.appcompat.internal.app` | `92` |
| `androidx.preference` | `87` |
| `miui.yellowpage` | `87` |
| `miuix.preference` | `86` |
| `f0` | `81` |
| `com.xiaomi.onetrack.util` | `80` |
| `com.miui.powerkeeper.provider` | `78` |
| `miuix.appcompat.internal.view` | `77` |
| `com.miui.powerkeeper.controller` | `71` |
| `com.miui.powerkeeper.logsystem` | `70` |
| `androidx.appcompat.app` | `69` |
| `androidx.lifecycle` | `69` |
| `miuix.appcompat.app` | `68` |
| `miuix.animation` | `64` |
| `com.miui.powerkeeper.millet` | `60` |
| `miui.bluetooth.ble` | `55` |
| `androidx.window.layout` | `54` |
| `com.google.gson` | `53` |

### AIDL / Binder IPC Stubs

- `android.os.IMiuiServiceManager$Stub`
- `android.os.IMiuiServiceManager$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcs$Stub`
- `com.milink.api.v1.aidl.IMcs$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.powerkeeper.IPowerKeeper$Stub`
- `com.miui.powerkeeper.IPowerKeeper$Stub$Proxy`
- `com.miui.powerkeeper.IWakelockManager$Stub`
- `com.miui.powerkeeper.IWakelockManager$Stub$Proxy`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControl$Stub`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControl$Stub$Proxy`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControlListener$Stub`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControlListener$Stub$Proxy`
- `com.miui.powerkeeper.millet.IPowerMillet$Stub`
- `com.miui.powerkeeper.millet.IPowerMillet$Stub$Proxy`
- `com.miui.powerkeeper.powerchecker.IPowerChecker$Stub`
- `com.miui.powerkeeper.powerchecker.IPowerChecker$Stub$Proxy`
- `com.miui.powerkeeper.resource.bigdata.resourcelight.IGreenifyService$Stub`
- `com.miui.powerkeeper.resource.bigdata.resourcelight.IGreenifyService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `20` | **Receivers**: `7` | **Providers**: `2`
- **Uses Permissions**: `45` | **Custom Permissions**: `13` | **Shared Libraries**: `8`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.powerkeeper.ui.HiddenAppsContainerManagementActivity` | `true` | `android.intent.action.MAIN`, `miui.intent.action.POWER_HIDE_MODE_APP_LIST`, `android.intent.category.DEFAULT` |
| `com.miui.powerkeeper.ui.HiddenAppsConfigActivity` | `true` | `android.intent.action.MAIN`, `miui.intent.action.HIDDEN_APPS_CONFIG_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.powerkeeper.ui.ScenarioPowerSavingActivity` | `true` | `android.intent.action.MAIN`, `miui.intent.action.POWER_SCENARIO_POLICY_ACTION`, `android.intent.category.DEFAULT` |
| `com.miui.powerkeeper.ui.CloudInfoActivity` | `implicit` | — |
| `com.miui.powerkeeper.ui.ThermalConfigActivity` | `implicit` | — |
| `com.miui.powerkeeper.ui.framerate.PowerToolsConfigActivity` | `true` | `android.intent.action.MAIN`, `miui.intent.action.POWER_TOOLS_CONFIG`, `android.intent.category.DEFAULT` |

### Services (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.powerkeeper.unionpower.UnionPowerService` | `implicit` | — |
| `com.miui.powerkeeper.unionpower.traceextension.TraceExtensionService` | `implicit` | — |
| `com.miui.powerkeeper.PowerKeeperBackgroundService` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.miui.powerkeeper.feedbackcontrol.FeedbackControlService` | `true` | — |
| `com.miui.powerkeeper.powerchecker.PowerCheckerService` | `true` | — |
| `com.miui.powerkeeper.resource.bigdata.resourcelight.GreenifyService` | `true` | — |
| `com.miui.powerkeeper.statemachine.PowerStateMachineService` | `true` | — |
| `com.miui.powerkeeper.cloudcontrol.CloudUpdateJobService` | `implicit` | — |
| `com.miui.powerkeeper.bucket.InferAppBucketJob` | `implicit` | — |
| `com.miui.powerkeeper.WakelockManagerService` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `com.miui.powerkeeper.ui.framerate.FrameRateService` | `false` | — |
| `com.miui.powerkeeper.ui.framerate.CurrentFloatingService` | `false` | — |
| `com.miui.powerkeeper.ui.framerate.TopCmdService` | `false` | — |
| `com.miui.powerkeeper.logsystem.LogSystemService` | `true` | — |
| `com.miui.powerkeeper.thermal.ThermalService` | `true` | — |
| `com.miui.powerkeeper.ui.BgService` | `false` | — |

### Broadcast Receivers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.powerkeeper.PowerKeeperReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.ACTION_SHUTDOWN` |
| `com.miui.powerkeeper.cloudcontrol.CloudUpdateReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.miui.powerkeeper.thermalconfig.ThermalConfigReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.NetworkStatusReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.miui.powerkeeper.mipush.MiPushMessageReceiver` | `true` | — |
| `com.miui.powerkeeper.ui.framerate.FrameRateSecretCodeReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.powerkeeper.provider.PowerKeeperConfigureProvider` | `true` | — |

### Custom Permissions Declared

- `android.max_aspect`
- `android.supports_size_changes`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `com.miui.powerkeeper.PowerKeeperApplication`
- `com.miui.powerkeeper.permission.AI_EVENT`
- `com.miui.powerkeeper.permission.BIND_SERVICE`
- `com.miui.powerkeeper.permission.CUSTOMER_POWER`
- `com.miui.powerkeeper.permission.KILL_CAMERA`
- `com.miui.powerkeeper.permission.MIPUSH_RECEIVE`
- `com.miui.powerkeeper.permission.POWER_NOTIFY`
- `com.miui.powerkeeper.permission.REQUEST_WAKE`
- `miui.permission.powerkeeper.HIDDEN_MODE_PROVIDER`
- `miui.screenOrientation`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `fileicon`
- `flexible`
- `log`
- `pinyin`
- `recyclerview_card`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.battery.shipmode`
- `persist.sys.brightmillet.enable`
- `persist.sys.brightmillet.mode`
- `persist.sys.country`
- `persist.sys.deep_sleep.enable`
- `persist.sys.enable_templimit`
- `persist.sys.identifierid.supported`
- `persist.sys.iecmonitor.test`
- `persist.sys.kmodeaware.brightness.tolerance`
- `persist.sys.kmodeaware.brightness.xb`
- `persist.sys.kmodeaware.brightness.xp`
- `persist.sys.kmodeaware.debug`
- `persist.sys.kmodeaware.fgtime`
- `persist.sys.kmodeaware.fgtime.debug`
- `persist.sys.kmodeaware.tltime`
- `persist.sys.kmodeaware.tltime.debug`
- `persist.sys.kmodeaware.tltime.inc`
- `persist.sys.mi_shadow_supported`
- `persist.sys.millet.brightsystem`
- `persist.sys.millet.newfun`
- `persist.sys.millet.newversion`
- `persist.sys.millet.traffic`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.miuiofflinedb`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.oem.region`
- `persist.sys.offlinelog.logcat`
- `persist.sys.offlinelog.logcatkernel`
- `persist.sys.oppo.region`
- `persist.sys.performance.appCacheOptimization`
- `persist.sys.power.comp.bat.life`
- `persist.sys.power.default.powermode`
- `persist.sys.power.fuel.gauge`
- `persist.sys.power.log`
- `persist.sys.power.normal.save.bat.life`
- `persist.sys.power.performance.bat.life`
- `persist.sys.power.satellite.bat.life`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/kgsl/kgsl-3d0/devfreq/available_frequencies`
- `/sys/class/kgsl/kgsl-3d0/devfreq/trans_stat`
- `/sys/class/mi_memory/mi_memory_device/ufshcd0/dump_string_desc_serial`
- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/class/power_debug/debug_suspend`
- `/sys/class/power_debug/mi_power_device/qcom_sleep_stats`
- `/sys/class/power_debug/mi_power_device/qcom_sleep_stats/`
- `/sys/class/power_debug/temp_aware`
- `/sys/class/power_supply/battery/capacity`
- `/sys/class/power_supply/battery/charge_counter`
- `/sys/class/power_supply/battery/charge_full`
- `/sys/class/power_supply/battery/current_now`
- `/sys/class/power_supply/battery/voltage_now`
- `/sys/class/power_supply/bms/charge_full`
- `/sys/class/power_supply/wireless/tx_adapter`
- `/sys/class/qcom-battery/tx_adapter`
- `/sys/class/thermal`
- `/sys/class/thermal/power_save/power_level`
- `/sys/class/thermal/power_save/powersave_mode`
- `/sys/class/thermal/thermal_message/ambient_sensor_temp`
- `/sys/class/thermal/thermal_message/balance_mode`
- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/class/thermal/thermal_message/flash_state`
- `/sys/class/thermal/thermal_message/sconfig`
- `/sys/class/thermal/thermal_message/temp_aware`
- `/sys/class/thermal/thermal_message/temp_state`
- `/sys/class/thermal/thermal_message/torch_real_level`
- `/sys/class/thermal/thermal_message/voice_receiver_state`
- `/sys/devices/system/cpu/cpu`

### ContentProvider URIs

- `content://call_log/calls_conversation`
- `content://call_log/calls_query`
- `content://call_log_shadow/calls`
- `content://cn.nubia.identity/identity`
- `content://com.android.contacts`
- `content://com.android.thememanager.provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.calendar`
- `content://com.miui.networkassistant.provider/bill_detail`
- `content://com.miui.networkassistant.provider/calltime_detail`
- `content://com.miui.networkassistant.provider/datausage_status`
- `content://com.miui.networkassistant.provider/na_traffic_purchase`
- `content://com.miui.networkassistant.provider/sms_correction`
- `content://com.miui.networkassistant.provider/traffic_distribution`
- `content://com.miui.powerkeeper.configure`
- `content://com.miui.powerkeeper.configure/SimpleSettings/misc`
- `content://com.miui.powerkeeper.ui.search`
- `content://com.miui.voiceassist.xiaoai.manager.provider/ui/appearance_status`
- `content://com.miui.voip`
- `content://com.vivo.vms.IdProvider/IdentifierId/`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.push.providers.TrafficProvider/traffic`
- `content://com.xiaomi.xmsf/log/`
- `content://conference_calls`
- `content://icc/adn`
- `content://icc/adnstroage`
- `content://icc/freeadn`
- `content://icc/isphonebookready`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DROPBOX_ENTRY_ADDED`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MIUI_MUSIC_PLAYER`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.REBOOT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_STARTING`
- `android.intent.action.USER_STOPPED`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.VIEW`
- `android.intent.action.WALLPAPER_CHANGED`
- `com.miui.notes.action.REFRESH_ALARM`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`260` total, top 40 shown)

- `assets/OWNERS` (`0.1 KB`)
- `assets/abnormal_consume.config` (`5.2 KB`)
- `assets/local.config` (`317.3 KB`)
- `assets/local.config.md5` (`0.0 KB`)
- `assets/log_system_config.json` (`1.0 KB`)
- `assets/overlay/XIG03/local.config` (`8.6 KB`)
- `assets/overlay/XIG04/local.config` (`9.4 KB`)
- `assets/overlay/XIG05/local.config` (`9.5 KB`)
- `assets/overlay/air/local.config` (`9.7 KB`)
- `assets/overlay/alioth/local.config` (`0.3 KB`)
- `assets/overlay/amber/local.config` (`0.3 KB`)
- `assets/overlay/amethyst/local.config` (`9.9 KB`)
- `assets/overlay/amethyst_intl/local.config` (`19.1 KB`)
- `assets/overlay/apollo/local.config` (`0.7 KB`)
- `assets/overlay/aristotle/local.config` (`9.4 KB`)
- `assets/overlay/atmos/local.config` (`9.6 KB`)
- `assets/overlay/aurora/local.config` (`18.0 KB`)
- `assets/overlay/aurora_intl/local.config` (`12.6 KB`)
- `assets/overlay/babylon/local.config` (`12.5 KB`)
- `assets/overlay/beryl/local.config` (`8.6 KB`)
- `assets/overlay/beryl_intl/local.config` (`16.3 KB`)
- `assets/overlay/blaze/local.config` (`8.6 KB`)
- `assets/overlay/blaze_intl/local.config` (`8.6 KB`)
- `assets/overlay/breeze/local.config` (`18.1 KB`)
- `assets/overlay/breeze_intl/local.config` (`14.3 KB`)
- `assets/overlay/camellia/local.config` (`0.2 KB`)
- `assets/overlay/cannon/local.config` (`0.3 KB`)
- `assets/overlay/cas/local.config` (`0.7 KB`)
- `assets/overlay/cetus/local.config` (`17.1 KB`)
- `assets/overlay/chenfeng/local.config` (`24.4 KB`)
- `assets/overlay/chenfeng_intl/local.config` (`13.2 KB`)
- `assets/overlay/chopin/local.config` (`0.3 KB`)
- `assets/overlay/citrine/local.config` (`16.4 KB`)
- `assets/overlay/cmi/local.config` (`0.7 KB`)
- `assets/overlay/corot/local.config` (`9.4 KB`)
- `assets/overlay/corot_intl/local.config` (`8.2 KB`)
- `assets/overlay/courbet/local.config` (`0.7 KB`)
- `assets/overlay/cupid/local.config` (`12.8 KB`)
- `assets/overlay/dagu/local.config` (`1.0 KB`)
- `assets/overlay/daumier/local.config` (`16.8 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/scenario_power_saving_settings.xml` (`848` B)

