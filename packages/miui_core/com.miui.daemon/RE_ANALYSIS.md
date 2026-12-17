# Deep Reverse Engineering Analysis: `com.miui.daemon`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.daemon` |
| **Label** | `System Daemon` |
| **APK Path** | `/system_ext/app/MiuiDaemon/MiuiDaemon.apk` |
| **APK Size** | `2.84 MB` (`2,982,509` bytes) |
| **SHA-256** | `daec6e2122a685d149b526e4c66dd28b0d5146c969612f63d8ffec5628aae4a0` |
| **Version** | `2.1` (code `31`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5,427` | **Methods**: `62,221` | **Fields**: `24,616` | **Strings**: `48,949`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.os` | `1187` |
| `com.miui.daemon.mqsas` | `680` |
| `com.fasterxml.jackson.databind` | `408` |
| `com.google.protobuf` | `398` |
| `com.xiaomi.push` | `349` |
| `shark` | `274` |
| `com.miui.daemon.performance` | `271` |
| `com.xiaomi.push.service` | `161` |
| `com.google.gson.internal` | `149` |
| `shark.internal` | `139` |
| `com.android.internal.os` | `113` |
| `com.xiaomi.mipush.sdk` | `81` |
| `com.fasterxml.jackson.core` | `80` |
| `com.xiaomi.onetrack.util` | `80` |
| `com.ot.pubsub.util` | `75` |
| `com.litesuits.orm.db` | `73` |
| `com.android.volley` | `69` |
| `com.fasterxml.jackson.annotation` | `60` |
| `com.android.volley.toolbox` | `59` |
| `com.google.gson` | `53` |
| `com.xiaomi.onetrack.api` | `48` |
| `com.xiaomi.NetworkBoost` | `32` |
| `kotlin.collections` | `32` |
| `kotlin.sequences` | `32` |
| `com.xiaomi.onetrack` | `28` |
| `kotlin.text` | `25` |
| `kotlin.jvm.internal` | `24` |
| `com.xiaomi.onetrack.c` | `23` |
| `kotlin` | `23` |
| `kotlin.jvm.functions` | `23` |
| `com.miui.daemon.fileobserver` | `19` |
| `okio` | `19` |
| `vendor.xiaomi.hardware.misys` | `19` |
| `com.ot.pubsub.b` | `18` |
| `com.android.server.connectivity` | `17` |

### AIDL / Binder IPC Stubs

- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.daemon.performance.server.IExecutor$Stub`
- `com.miui.daemon.performance.server.IMiuiPerfService$Stub`
- `com.miui.daemon.performance.server.ISysUser$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$$ExternalSyntheticLambda0`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$$ExternalSyntheticLambda1`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$$ExternalSyntheticLambda2`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$$ExternalSyntheticLambda3`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$$ExternalSyntheticLambda4`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a$$ExternalSyntheticLambda0`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a$$ExternalSyntheticLambda1`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a$$ExternalSyntheticLambda2`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a$$ExternalSyntheticLambda3`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a$$ExternalSyntheticLambda4`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$$ExternalSyntheticLambda0`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$$ExternalSyntheticLambda1`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$a$$ExternalSyntheticLambda0`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$a$$ExternalSyntheticLambda1`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `24` | **Receivers**: `4` | **Providers**: `2`
- **Uses Permissions**: `19` | **Custom Permissions**: `4` | **Shared Libraries**: `3`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mipush.sdk.NotificationClickedActivity` | `true` | — |

### Services (`24`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.daemon.performance.MiuiPerfService` | `false` | — |
| `com.miui.daemon.performance.statistics.services.GraphicDumpService` | `true` | — |
| `com.miui.daemon.performance.statistics.services.AtraceDumpService` | `implicit` | — |
| `com.miui.daemon.performance.SysoptService` | `true` | — |
| `com.miui.daemon.performance.cloudcontrol.CloudControlSyncService` | `true` | — |
| `com.miui.daemon.performance.server.ExecutorService` | `true` | — |
| `com.miui.daemon.mqsas.jobs.EventUploadService` | `implicit` | — |
| `com.miui.daemon.mqsas.jobs.FileUploadService` | `implicit` | — |
| `com.miui.daemon.mqsas.jobs.HeartBeatUploadService` | `implicit` | — |
| `com.miui.daemon.mqsas.jobs.BackgroundWorkService` | `implicit` | — |
| `com.miui.daemon.mqsas.jobs.MemoryLeakAnalyzeService` | `implicit` | — |
| `com.miui.daemon.performance.system.am.SysoptjobService` | `implicit` | — |
| `com.miui.daemon.performance.system.am.MemCompactService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.FreeFragDumpService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.DefragService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.MeminfoService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.IonService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.GcBoosterService` | `implicit` | — |
| `com.miui.daemon.performance.statistics.services.UftService` | `implicit` | — |
| `com.miui.daemon.rescue.BrokenScreenRescueService` | `true` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.daemon.performance.mispeed.CloudServerReceiver` | `true` | — |
| `com.miui.daemon.mqsas.utils.MessageReceiver` | `true` | — |
| `com.miui.daemon.mqsas.OmniTestReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.daemon.mqsas.providers.MQSProvider` | `implicit` | — |
| `com.miui.daemon.performance.provider.PerfTurboProvider` | `true` | — |

### Custom Permissions Declared

- `com.miui.daemon.mqsas.OMNI_RECEIVE`
- `com.miui.daemon.performance.COMMAND_EXECUTOR`
- `com.miui.daemon.performance.QUERY_PROVIDER`
- `com.miui.daemon.permission.MIPUSH_RECEIVE`

### Shared & Native Library Dependencies

- `com.miui.system`
- `org.apache.http.legacy`
- `vendor.xiaomi.hardware.misys.V3_0`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `debug.miui.perf.inspector`
- `persist.sys.`
- `persist.sys.activity_helper_cloud_control.enable`
- `persist.sys.adj_downgrade`
- `persist.sys.anr_aggregation_level`
- `persist.sys.app_dexfile_preload_cloud_control.enable`
- `persist.sys.aries.power_profile`
- `persist.sys.art_metrics_report_cloud_control.enable`
- `persist.sys.art_startup_class_preload_cloud_control.enable`
- `persist.sys.binder.max`
- `persist.sys.binder.vmsize`
- `persist.sys.blkio_bg_iops_limit`
- `persist.sys.cloud_periodicCacheClear_enable`
- `persist.sys.cloud_periodicCacheClear_interval`
- `persist.sys.cloud_periodicCacheClear_threshold`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.data_io_polling`
- `persist.sys.detectionid`
- `persist.sys.device_config_gki`
- `persist.sys.downgrade_after_inactive_days`
- `persist.sys.downgrade_low_storage`
- `persist.sys.enable_inputopts`
- `persist.sys.enable_ioprefetch`
- `persist.sys.enable_miui_booster`
- `persist.sys.enable_miui_coredump`
- `persist.sys.enable_pinfile`
- `persist.sys.expend_heap_size`
- `persist.sys.expend_min_ram_limit`
- `persist.sys.ext4.dataesb`
- `persist.sys.fp.info`
- `persist.sys.fp.vendor`
- `persist.sys.frame_opts`
- `persist.sys.framepredict.enable`
- `persist.sys.frametimeline.inspector.enable`
- `persist.sys.gc_booster.cloud`
- `persist.sys.gc_booster.debug`
- `persist.sys.gc_booster.enable`
- `persist.sys.gps.fence`
- `persist.sys.hang`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/block/mmcblk0/device/date`
- `/sys/class/block/mmcblk0/device/life_time_est_typ_a`
- `/sys/class/block/mmcblk0/device/life_time_est_typ_b`
- `/sys/class/block/mmcblk0/device/manfid`
- `/sys/class/block/mmcblk0/device/name`
- `/sys/class/block/mmcblk0/size`
- `/sys/class/block/sda`
- `/sys/class/block/sda/device/model`
- `/sys/class/block/sda/device/vendor`
- `/sys/class/block/sda/size`
- `/sys/class/kgsl/kgsl/page_alloc`
- `/sys/class/mi_memory/mi_memory_device/ufshcd0/dump_device_desc`
- `/sys/class/mi_memory/mi_memory_device/ufshcd0/dump_health_desc`
- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/devices/system/cpu/cpufreq/policy0/scaling_max_freq`
- `/sys/devices/system/cpu/cpufreq/policy0/scaling_min_freq`
- `/sys/devices/system/cpu/cpufreq/policy4/scaling_max_freq`
- `/sys/devices/system/cpu/cpufreq/policy4/scaling_min_freq`
- `/sys/devices/system/cpu/cpufreq/policy7/scaling_max_freq`
- `/sys/devices/system/cpu/cpufreq/policy7/scaling_min_freq`
- `/sys/kernel/debug/binder/proc_transaction/`
- `/sys/kernel/debug/dma_buf/dmaprocs`
- `/sys/kernel/debug/extfrag/extfrag_index`
- `/sys/kernel/debug/ion/heaps/ion_mm_heap`
- `/sys/kernel/debug/ion/heaps/system`
- `/sys/kernel/debug/ion/system/num_of_alloc_bytes`
- `/sys/kernel/ktrace/events/mm/slowpath/reset`
- `/sys/kernel/ktrace/events/mm/slowpath/stats`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.daemon.mqsas`
- `content://com.miui.daemon.mqsas/anr`
- `content://com.miui.daemon.mqsas/appsh`
- `content://com.miui.daemon.mqsas/boot`
- `content://com.miui.daemon.mqsas/broadcast`
- `content://com.miui.daemon.mqsas/clouddata`
- `content://com.miui.daemon.mqsas/featuredata`
- `content://com.miui.daemon.mqsas/fwscout`
- `content://com.miui.daemon.mqsas/generaldata`
- `content://com.miui.daemon.mqsas/halfjwdt`
- `content://com.miui.daemon.mqsas/heapleak`
- `content://com.miui.daemon.mqsas/je`
- `content://com.miui.daemon.mqsas/jwdt`
- `content://com.miui.daemon.mqsas/ke`
- `content://com.miui.daemon.mqsas/killprocess`
- `content://com.miui.daemon.mqsas/memleak`
- `content://com.miui.daemon.mqsas/ne`
- `content://com.miui.daemon.mqsas/pkg`
- `content://com.miui.daemon.mqsas/pkgfore`
- `content://com.miui.daemon.mqsas/rebootnull`
- `content://com.miui.daemon.mqsas/recovery`
- `content://com.miui.daemon.mqsas/rescueparty`
- `content://com.miui.daemon.mqsas/screenon`
- `content://com.miui.daemon.mqsas/simpledata`
- `content://com.miui.thirdappassistant.provider`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ANY_DATA_STATE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG`
- `com.miui.wifi.passpoint.action.PASSPOINT_CONNECTED`
- `miui.intent.action.CLOUD_MODEM_LOG`
- `miui.intent.action.MQS_PRIVACY_DIALOG`
- `miui.intent.action.NETWORK_BLOCKED`
- `miui.intent.action.NETWORK_CONNECTED`
- `miui.intent.action.REVERT_MIUILOG_SWITCHES`
- `miui.intent.action.SWITCH_OFF_MIUILOGS`
- `miui.intent.action.SWITCH_ON_MIUILOGS`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`4` total, top 40 shown)

- `assets/cloudcontrol/MiSpeed.json` (`0.1 KB`)
- `assets/cloudcontrol/OWNERS` (`0.1 KB`)
- `assets/cloudcontrol/PerfTurbo.default.json` (`5.7 KB`)
- `assets/cloudcontrol/PressureControlModule.default.json` (`0.3 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/network_security_config.xml` (`264` B)

