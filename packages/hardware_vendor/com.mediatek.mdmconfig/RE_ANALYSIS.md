# Deep Reverse Engineering Analysis: `com.mediatek.mdmconfig`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.mdmconfig` |
| **Label** | `MDMConfig` |
| **APK Path** | `/system_ext/app/MDMConfig/MDMConfig.apk` |
| **APK Size** | `36.8 KB` (`37,711` bytes) |
| **SHA-256** | `d1c41bfde432e97402c3d84dc303d04b265b260eb7b5e85c1f570bd99cceff08` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5` | **Methods**: `63` | **Fields**: `12` | **Strings**: `133`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.mdmconfig` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MdmConfig` | `true` | `android.intent.action.MAIN` |

### Custom Permissions Declared

- `com.mediatek.mdmconfig.START`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.mdmmonitor`

