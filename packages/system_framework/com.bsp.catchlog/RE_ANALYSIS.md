# Deep Reverse Engineering Analysis: `com.bsp.catchlog`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.bsp.catchlog` |
| **Label** | `Log generator` |
| **APK Path** | `/product/app/CatchLog/CatchLog.apk` |
| **APK Size** | `3.40 MB` (`3,568,748` bytes) |
| **SHA-256** | `7af7851df37ec5f5b03346c85bb844cd2223c602097d33d10da9e112e575b413` |
| **Version** | `1.4.8` (code `148`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,223` | **Methods**: `14,572` | **Fields**: `9,033` | **Strings**: `18,368`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `197` |
| `org.apache.http.impl` | `129` |
| `androidx.fragment.app` | `114` |
| `androidx.recyclerview.widget` | `106` |
| `androidx.core.view` | `78` |
| `androidx.lifecycle` | `70` |
| `com.bsp.catchlog.modem` | `70` |
| `androidx.appcompat.app` | `69` |
| `(default)` | `54` |
| `com.bsp.catchlog.camera` | `50` |
| `androidx.appcompat.view.menu` | `43` |
| `org.apache.http.client` | `42` |
| `androidx.emoji2.text` | `41` |
| `org.apache.http.conn` | `38` |
| `org.apache.http` | `37` |
| `androidx.core.app` | `31` |
| `androidx.core.widget` | `29` |
| `com.bsp.catchlog` | `29` |
| `com.bsp.catchlog.utils` | `28` |
| `kotlin.collections` | `28` |
| `org.apache.http.protocol` | `28` |
| `com.bsp.catchlog.stability` | `24` |
| `kotlinx.coroutines` | `24` |
| `org.apache.commons.codec` | `24` |
| `org.apache.http.message` | `24` |
| `androidx.viewpager.widget` | `23` |
| `kotlin.jvm.functions` | `23` |
| `com.bsp.catchlog.magicnumber` | `22` |
| `com.bsp.catchlog.handle` | `21` |
| `com.bsp.catchlog.miuiofflinelog` | `21` |
| `androidx.activity` | `20` |
| `androidx.core.provider` | `20` |
| `org.apache.commons.logging` | `19` |
| `androidx.appcompat.view` | `18` |
| `androidx.core.content.res` | `17` |

### AIDL / Binder IPC Stubs

- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `vendor.xiaomi.hardware.aidl.intentaware.IIntentAwareService$Stub`
- `vendor.xiaomi.hardware.aidl.intentaware.IIntentAwareService$Stub$Proxy`
- `vendor.xiaomi.hardware.blackbox.IBlackboxImpl$Stub`
- `vendor.xiaomi.hardware.blackbox.IBlackboxImpl$Stub$Proxy`
- `vendor.xiaomi.hardware.camera.mivimessage.IService$Stub`
- `vendor.xiaomi.hardware.camera.mivimessage.IService$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub$Proxy`
- `vendor.xring.hardware.engineermode.IEmds$Stub`
- `vendor.xring.hardware.engineermode.IEmds$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `26` | **Services**: `3` | **Receivers**: `2` | **Providers**: `2`
- **Uses Permissions**: `15` | **Custom Permissions**: `3` | **Shared Libraries**: `0`

### Activities (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.bsp.catchlog.stability.StabilitySettingsActivity` | `false` | — |
| `com.bsp.catchlog.stability.StabilityNativeSettingsActivity` | `false` | — |
| `com.bsp.catchlog.stability.StabilityDebuggingActivity` | `false` | — |
| `com.bsp.catchlog.stability.StabilityOfflineSettingsActivity` | `false` | — |
| `com.bsp.catchlog.stability.StabilityOfflineLogActivity` | `false` | — |
| `com.bsp.catchlog.stability.StabilityMainActivity` | `false` | — |
| `com.bsp.catchlog.activity.CitBluetoothLoggingConfirmActivity` | `implicit` | — |
| `com.bsp.catchlog.activity.CitTraceLoggingConfirmActivity` | `implicit` | — |
| `com.bsp.catchlog.activity.CitForToastActivity` | `implicit` | — |
| `com.bsp.catchlog.battery.BatteryInfoActivity` | `implicit` | — |
| `com.bsp.catchlog.magicnumber.KernelLogActivity` | `implicit` | — |
| `com.bsp.catchlog.camera.ui.CamLogDumpActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.bsp.catchlog.camera.ui.CameraCheckActivity` | `false` | — |
| `com.bsp.catchlog.miuiofflinelog.StabilityMainMenuActivity` | `implicit` | — |
| `com.bsp.catchlog.miuiofflinelog.OfflineLogActivity` | `implicit` | — |
| `com.bsp.catchlog.miuiofflinelog.StabilityFunctionSettingsActivity` | `implicit` | — |
| `com.bsp.catchlog.modem.ModemOfflineLogOperationActivity` | `implicit` | — |
| `com.bsp.catchlog.modem.ModemLogSetActivity` | `implicit` | — |
| `com.bsp.catchlog.modem.MobileLogSetActivity` | `false` | — |
| `com.bsp.catchlog.modem.ModemOfflineLogSettingsActivity` | `implicit` | — |
| `com.bsp.catchlog.modem.NetworkLogSetActivity` | `false` | — |
| `com.bsp.catchlog.modem.BaseLogSetActivity` | `false` | — |
| `com.bsp.catchlog.kernel.KernelDebugSettingsActivity` | `implicit` | — |
| `com.bsp.catchlog.kernel.MdHistoryShowActivity` | `implicit` | — |
| `com.bsp.catchlog.fbs.FbsLogDumpActivity` | `implicit` | — |
| `com.bsp.catchlog.modem.MetroScanActivity` | `implicit` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.bsp.catchlog.floatball.FloatService` | `false` | — |
| `com.bsp.catchlog.CatchLogService` | `implicit` | — |
| `com.bsp.catchlog.job.CheckLogStateJobService` | `true` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.bsp.catchlog.CommonReceiver` | `true` | — |
| `com.bsp.catchlog.CatchLogSecurityReceiver` | `true` | `xiaomi.intent.action.AUTHENTICATION_RSP_FROM_MTB` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.bsp.catchlog.provider.CatchLogProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.bsp.catchlog.ACCESS_DATA`
- `com.bsp.catchlog.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `xiaomi.permission.AUTHENTICATION_RSP_FROM_MTB`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.camlog.system.af`
- `persist.sys.crashOnWatchdog`
- `persist.sys.fbotool.ctrl`
- `persist.sys.fbotool.mode`
- `persist.sys.fbotool.path`
- `persist.sys.fp.vendor`
- `persist.sys.internal_trial_user`
- `persist.sys.labtest_flag`
- `persist.sys.miui_scout_enable`
- `persist.sys.miuiofflinedb`
- `persist.sys.offlinelog.logcat`
- `persist.sys.offlinelog.logcatkernel`
- `persist.sys.panicOnAnr_D_state`
- `persist.sys.panicOnWatchdog_D_state`
- `persist.sys.performance.version`
- `persist.sys.qseelogd`
- `persist.sys.stability.enable_dfd`
- `persist.sys.track.malloc.enable`
- `persist.sys.track.malloc.program`
- `persist.vendor.bt.a2dp.lowlatency.dbg`
- `persist.vendor.camera.cloud.algocontroller.disable`
- `persist.vendor.camera.logentry`
- `persist.vendor.camlog.algoofflinelog`
- `persist.vendor.camlog.camxinfologlevels`
- `persist.vendor.camlog.camxverboseloglevels`
- `persist.vendor.camlog.logDRQEnable`
- `persist.vendor.camlog.logSize`
- `persist.vendor.camlog.logmask`
- `persist.vendor.camlog.logswitch`
- `persist.vendor.camlog.offlinelogNum`
- `persist.vendor.camlog.overrideloglevels`
- `persist.vendor.camlog.readback`
- `persist.vendor.camlog.readback.type`
- `persist.vendor.camlog.tuning`
- `persist.vendor.cnss_diag.enable`
- `persist.vendor.enable.sat.screeninfo`
- `persist.vendor.modem_log.enabled`
- `persist.vendor.modem_log.mode`
- `persist.vendor.performance.disable.wlan_logs`
- `persist.vendor.radio.adb_log_on`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/qcom-battery/battery_param_reset`
- `/vendor/etc/modem/Diag_RF.cfg`
- `/vendor/etc/modem/Diag_data.cfg`
- `/vendor/etc/modem/Diag_default`
- `/vendor/etc/modem/Diag_default.cfg`
- `/vendor/etc/modem/Diag_global.cfg`
- `/vendor/etc/modem/Diag_ims.cfg`
- `/vendor/etc/modem/Diag_power.cfg`
- `/vendor/etc/modem/network_scan_config.cfg`

### ContentProvider URIs

- `content://downloads/public_downloads`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `com.miui.core.intent.ACTION_CATCH_FULL_LOG_RESULT`
- `com.xiaomi.intent.cdc.report`
- `miui.intent.action.ACTION_MLOG_STATUS_CHANGED`
- `miui.intent.action.CATCHLOG_COMPLETE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`1.1 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

