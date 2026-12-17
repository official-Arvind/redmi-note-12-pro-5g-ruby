# Deep Reverse Engineering Analysis: `com.xiaomi.touchservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.touchservice` |
| **APK Path** | `/system_ext/priv-app/TouchService/TouchService.apk` |
| **APK Size** | `64.4 KB` (`65,950` bytes) |
| **SHA-256** | `11972ae105c420aebd9f84bf7927701afb32cdcd8395c83c1ab6277eb221d5ab` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `26` | **Methods**: `332` | **Fields**: `105` | **Strings**: `755`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.touchservice` | `16` |
| `com.xiaomi.touchservice.cloud_status` | `10` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.touchservice.ITouchService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.touchservice.TouchService` | `true` | `touchservice.intent.bind` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.touchservice.TouchBootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |

### Custom Permissions Declared

- `com.miui.permission.ACCESS_TOUCH`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.hostprocess.glovestatus`
- `persist.vendor.hostprocess.scptpmistouch`
- `persist.vendor.hostprocess.waterproof`
- `persist.vendor.touchfeature.hot_area.enable`
- `ro.miui.region`
- `ro.product.device`
- `ro.vendor.touchfeature.type`

