# Deep Reverse Engineering Analysis: `com.mediatek.mdmlsample`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.mdmlsample` |
| **Label** | `MDMLSample` |
| **APK Path** | `/system_ext/app/MDMLSample/MDMLSample.apk` |
| **APK Size** | `129.0 KB` (`132,125` bytes) |
| **SHA-256** | `71a3b2982464fc6de9056ce93390c7e4864e52f74f1a042caa3bd60275dc2414` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `87` | **Methods**: `658` | **Fields**: `265` | **Strings**: `1,274`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.mdml` | `41` |
| `com.mediatek.mdmlsample` | `35` |
| `vendor.mediatek.hardware.mdmonitor` | `9` |
| `android.hidl.base.V1_0` | `2` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.mdmonitor.IMDMonitorClientCallback$Stub`
- `vendor.mediatek.hardware.mdmonitor.IMDMonitorService$Stub`
- `vendor.mediatek.hardware.mdmonitor.IMDMonitorService$Stub$Proxy`
- `vendor.mediatek.hardware.mdmonitor.V1_0.IMDMonitorClientCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MainActivity` | `true` | `android.intent.action.MAIN` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.TrapReceiverService` | `false` | — |

### Custom Permissions Declared

- `.AppApplication`
- `com.mediatek.mdmlsample.START`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.mdmmonitor`
- `ro.vendor.mtk_md_world_mode_support`
- `ro.vendor.mtk_single_bin_modem_support`

### Referenced Sysfs / Vendor / Proc Paths

- `/vendor/etc/mddb/`

