# Deep Reverse Engineering Analysis: `com.mediatek.batterywarning`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.batterywarning` |
| **APK Path** | `/system_ext/app/BatteryWarning/BatteryWarning.apk` |
| **APK Size** | `137.0 KB` (`140,285` bytes) |
| **SHA-256** | `463b8dc67a9b99fa3cebeb0d1e83ce7e4bee8ccc77c4bf8ca9d57d10f2a01dbe` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7` | **Methods**: `96` | **Fields**: `17` | **Strings**: `180`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.batterywarning` | `7` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.batterywarning.BatteryWarningActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.mediatek.batterywarning.ThermalWarningActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.batterywarning.BatteryWarningReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `mediatek.intent.action.BATTERY_WARNING`, `mediatek.intent.action.BATTERY_NORMAL` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BOOT_COMPLETED`

