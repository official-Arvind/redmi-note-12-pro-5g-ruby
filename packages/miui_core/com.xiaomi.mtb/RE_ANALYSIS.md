# Deep Reverse Engineering Analysis: `com.xiaomi.mtb`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.mtb` |
| **Label** | `Rueban(MTB)` |
| **APK Path** | `/system_ext/app/ModemTestBox/ModemTestBox.apk` |
| **APK Size** | `2.12 MB` (`2,220,818` bytes) |
| **SHA-256** | `a05377bfc014d1e133f923729b405b09322da31b0de74b238ff59c9b19989e1c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `930` | **Methods**: `8,211` | **Fields**: `5,993` | **Strings**: `16,361`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.infra.galaxy` | `206` |
| `com.xiaomi.mtb` | `174` |
| `com.google.gson.internal` | `99` |
| `com.xiaomi.mtb.activity` | `93` |
| `com.github.mikephil.charting` | `89` |
| `android.support.v4.media` | `64` |
| `com.google.common.collect` | `39` |
| `com.google.gson` | `39` |
| `org.tensorflow.lite` | `22` |
| `android.arch.lifecycle` | `11` |
| `android.support.v4.util` | `11` |
| `com.google.common.base` | `11` |
| `com.xiaomi.mtb.aiservices` | `9` |
| `com.xiaomi.mtb.modemdump` | `9` |
| `com.xiaomi.mtb.nvcloud` | `8` |
| `android.support.v4.app` | `7` |
| `android.support.v4.os` | `7` |
| `com.xiaomi.modem` | `7` |
| `com.google.gson.stream` | `5` |
| `com.xiaomi.mtb.cloud` | `5` |
| `com.google.gson.annotations` | `4` |
| `org.tensorflow.lite.nnapi` | `4` |
| `com.xiaomi.modem.modemipc` | `3` |
| `android.support.annotation` | `1` |
| `android.support.v4.content` | `1` |
| `com.google.gson.reflect` | `1` |
| `com.xiaomi.modem.sar` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.xiaomi.mtb.aiservices.IAiWeakSignal$Stub`
- `com.xiaomi.mtb.aiservices.IAiWeakSignal$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `5` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `14` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mtb.activity.ModemTestBoxMainActivity` | `true` | `xiaomi.intent.action.mtb.MAIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.mtb.activity.MtbSarTestActivity` | `implicit` | — |
| `com.xiaomi.mtb.activity.MtbDataDisplayActivity` | `implicit` | — |
| `com.xiaomi.mtb.activity.MtbModemAutoCheckToolActivity` | `implicit` | — |
| `com.xiaomi.mtb.activity.MtbOneKeyAuthenticationActivity` | `implicit` | — |
| `com.xiaomi.mtb.activity.MtbCallDropAnalysisActivity` | `implicit` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mtb.MtbService` | `implicit` | — |
| `com.xiaomi.mtb.modemdump.ModemDebugService` | `implicit` | — |
| `com.xiaomi.mtb.modemdump.ModemDumpCollectService` | `implicit` | — |
| `com.xiaomi.mtb.modemdump.mtk.MtkModemDebugService` | `implicit` | — |
| `com.xiaomi.mtb.aiservices.AiWeakSignalForecastService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mtb.MtbBroadcastReceiver` | `true` | `android.intent.action.ACTION_SHUTDOWN`, `xiaomi.intent.action.ACTION_MI_SERVER_CHECK`, `xiaomi.intent.action.ACTION_MI_SERVER_URL_CONFIG` |

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.labtest_flag`
- `persist.sys.usb.config`
- `persist.vendor.ai.signal.cloud.switch`
- `persist.vendor.mi_server_check.cloud_url`
- `persist.vendor.mi_server_check.inner_url`
- `persist.vendor.radio.adb_log_mi`
- `persist.vendor.radio.adb_log_on`
- `persist.vendor.radio.cdma_cap`
- `persist.vendor.radio.data.buffer.log`
- `persist.vendor.radio.display_mipi`
- `persist.vendor.radio.dsda_cap`
- `persist.vendor.radio.dynamic_sar`
- `persist.vendor.radio.dynamic_sar_log`
- `persist.vendor.radio.hd_debug`
- `persist.vendor.radio.hook_tmplog`
- `persist.vendor.radio.ims_state_def`
- `persist.vendor.radio.lpm_monitor`
- `persist.vendor.radio.mbn_feature`
- `persist.vendor.radio.mtb_debugscreen`
- `persist.vendor.radio.nr_only`
- `persist.vendor.radio.print_bc`
- `persist.vendor.radio.print_hook`
- `persist.vendor.radio.print_modem_ipc`
- `persist.vendor.radio.print_prop`
- `persist.vendor.radio.print_stats`
- `persist.vendor.radio.ss_monitor`
- `persist.vendor.radio.ssr_monitor`
- `persist.vendor.radio.stats_mask_keep`
- `persist.vendor.radio.stats_switch`
- `persist.vendor.radio.wenkong`
- `persist.vendor.radio.xring`
- `persist.vendor.ssr.restart_level`
- `persist.vendor.ssr.restart_level_bak`
- `persist.vendor.usb.config`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.product.name`

### Referenced Sysfs / Vendor / Proc Paths

- `/vendor/etc/UrlSign.xml`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_IMS_REGISTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.NEW_OUTGOING_CALL`
- `android.intent.action.REBOOT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SIM_STATE_CHANGED`
- `com.xiaomi.mtb.cloud.intent.action.MESUBWAY_DB_DONE`
- `com.xiaomi.mtb.cloud.intent.action.SATELLITE_IMAGE_DONE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`7` total, top 40 shown)

- `assets/0.3_new_0410_less.tflite` (`109.9 KB`)
- `assets/atcommand.xml` (`22.1 KB`)
- `assets/diag_command_data_format.xml` (`34.3 KB`)
- `assets/diag_command_set.xml` (`1.7 KB`)
- `assets/nv_efs_template/common/nv_efs_data_format.xml` (`239.4 KB`)
- `assets/nv_efs_template/de3.1/nv_efs_data_format.xml` (`2.0 KB`)
- `assets/nv_efs_template/legacy/nv_efs_data_format.xml` (`1.2 KB`)

