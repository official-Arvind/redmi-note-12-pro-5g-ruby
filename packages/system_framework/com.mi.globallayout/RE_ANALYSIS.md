# Deep Reverse Engineering Analysis: `com.mi.globallayout`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mi.globallayout` |
| **Label** | `HomeLayout` |
| **APK Path** | `/product/app/MIUIGlobalLayout/MIUIGlobalLayout.apk` |
| **APK Size** | `3.13 MB` (`3,286,864` bytes) |
| **SHA-256** | `9bbbbf7cf03a91a350db23b9d024ce201a1d1a9f63b920164ee482db4a958ad4` |
| **Version** | `3.1.0.60` (code `3010060`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `463` | **Methods**: `2,916` | **Fields**: `1,109` | **Strings**: `2,697`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `u` | `45` |
| `androidx.room` | `42` |
| `m` | `35` |
| `v` | `31` |
| `androidx.lifecycle` | `25` |
| `androidx.work.impl.background` | `19` |
| `androidx.work` | `18` |
| `androidx.work.impl.utils` | `16` |
| `n` | `16` |
| `androidx.work.impl` | `15` |
| `y` | `13` |
| `C` | `12` |
| `s` | `12` |
| `E` | `10` |
| `e` | `10` |
| `i` | `10` |
| `j` | `10` |
| `k` | `9` |
| `r` | `9` |
| `androidx.core.content` | `7` |
| `androidx.work.impl.foreground` | `7` |
| `b` | `7` |
| `c` | `7` |
| `z` | `7` |
| `androidx.core.graphics.drawable` | `6` |
| `androidx.versionedparcelable` | `5` |
| `androidx.work.impl.workers` | `5` |
| `p` | `5` |
| `g` | `4` |
| `q` | `4` |
| `A` | `3` |
| `D` | `3` |
| `androidx.core.app` | `3` |
| `androidx.core.util` | `3` |
| `f` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `4` | **Receivers**: `8` | **Providers**: `2`
- **Uses Permissions**: `7` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mi.globallayout.KLayoutProvider` | `true` | — |
| `com.mi.globallayout.remote.provider.DownloadFileProvider` | `false` | — |

### Shared & Native Library Dependencies

- `com.miui.system`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.carrier.subnetwork`
- `persist.sys.cota.carrier`
- `ro.miui.build.region`
- `ro.miui.customized.region`
- `ro.miui.google.csp`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.product.first_api_level`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.USER_UNLOCKED`

