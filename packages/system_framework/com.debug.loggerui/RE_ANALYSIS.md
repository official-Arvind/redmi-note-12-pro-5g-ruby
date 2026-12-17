# Deep Reverse Engineering Analysis: `com.debug.loggerui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.debug.loggerui` |
| **Label** | `DebugLoggerUI` |
| **APK Path** | `/system_ext/app/DebugLoggerUI/DebugLoggerUI.apk` |
| **APK Size** | `729.1 KB` (`746,647` bytes) |
| **SHA-256** | `41f51ecd37a0ef0ce264ed8bb13bcfc0a36fd82448ab685be4223914ab79bf8b` |
| **Version** | `6.2.0` (code `60000`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `320` | **Methods**: `2,871` | **Fields**: `954` | **Strings**: `4,952`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.debug.loggerui.settings` | `104` |
| `com.debug.loggerui` | `46` |
| `com.debug.loggerui.taglog` | `40` |
| `com.debug.loggerui.framework` | `35` |
| `com.debug.loggerui.controller` | `22` |
| `com.log.handler` | `17` |
| `com.log.handler.connection` | `17` |
| `com.log.handler.instance` | `9` |
| `vendor.mediatek.hardware.lbs` | `9` |
| `vendor.mediatek.hardware.log` | `9` |
| `com.debug.loggerui.utils` | `7` |
| `com.debug.loggerui.file` | `3` |
| `android.hidl.base.V1_0` | `2` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.lbs.ILbs$Stub`
- `vendor.mediatek.hardware.lbs.ILbs$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbsCallback$Stub`
- `vendor.mediatek.hardware.lbs.V1_0.ILbsCallback$Stub`
- `vendor.mediatek.hardware.log.ILog$Stub`
- `vendor.mediatek.hardware.log.ILog$Stub$Proxy`
- `vendor.mediatek.hardware.log.ILogCallback$Stub`
- `vendor.mediatek.hardware.log.V1_0.ILogCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `17` | **Services**: `1` | **Receivers**: `3` | **Providers**: `0`
- **Uses Permissions**: `16` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `.LogFolderListActivity` | `false` | — |
| `.LogFileListActivity` | `false` | — |
| `.settings.SettingsActivity` | `false` | — |
| `.settings.dynamic.DynamicActivity` | `false` | — |
| `.settings.dynamic.DynamicMenuActivity` | `false` | — |
| `.settings.MobileLogSettings` | `false` | — |
| `.settings.ModemLogSettings` | `false` | — |
| `.settings.NetworkLogSettings` | `false` | — |
| `.settings.GPSLogSettings` | `false` | — |
| `.settings.ConnsysLogSettings` | `false` | — |
| `.settings.LogLevelSettings` | `false` | — |
| `.settings.MDLogFilterActivity` | `false` | — |
| `com.debug.loggerui.settings.iqdump.IQDumpSettings` | `false` | — |
| `com.debug.loggerui.settings.iqdump.RXSettings` | `false` | — |
| `com.debug.loggerui.settings.iqdump.TXSettings` | `false` | — |
| `com.debug.loggerui.settings.iqdump.ConditionSettings` | `false` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.framework.DebugLoggerUIService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.framework.LogReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.category.DEFAULT` |
| `.framework.SecretCodeReceiver` | `true` | — |
| `.settings.dynamic.notification.DynamicNotificationReceiver` | `true` | `com.debug.loggerui.dynamic.notification.action.0`, `com.debug.loggerui.dynamic.notification.action.1`, `com.debug.loggerui.dynamic.notification.action.2` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.connsysfw.enable`
- `persist.vendor.em.dy.debug`
- `ro.miui.customized.region`
- `ro.product.name`
- `ro.vendor.connsys.dedicated.log`
- `ro.vendor.connsys.dedicated.log.port`
- `ro.vendor.mtk_emmc_support`
- `ro.vendor.mtk_protocol1_rat_config`
- `ro.vendor.mtk_single_bin_modem_support`
- `ro.vendor.mtklog_internal`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/BOOT/BOOT/boot/boot_type`
- `/vendor/etc/`
- `/vendor/etc/firmware/customfilter/`

### ContentProvider URIs

- `content://com.android.externalstorage.documents/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`3`)

- `res/xml/log_files_item.xml` (`1348` B)
- `res/xml/log_folder_item.xml` (`1164` B)
- `res/xml/settings.xml` (`2524` B)

