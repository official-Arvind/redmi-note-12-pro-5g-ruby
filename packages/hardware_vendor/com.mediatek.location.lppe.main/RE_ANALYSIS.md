# Deep Reverse Engineering Analysis: `com.mediatek.location.lppe.main`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.location.lppe.main` |
| **Label** | `LPPe Service` |
| **APK Path** | `/system_ext/priv-app/LPPeService/LPPeService.apk` |
| **APK Size** | `180.6 KB` (`184,984` bytes) |
| **SHA-256** | `8d5249a1683454cb0e2ec847f76da82c507f53f471db0327f2b69a4eed3ba4f9` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `127` | **Methods**: `1,141` | **Fields**: `468` | **Strings**: `1,935`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.location.lppe` | `65` |
| `com.mediatek.location.agps` | `31` |
| `com.mediatek.socket.base` | `13` |
| `vendor.mediatek.hardware.lbs` | `9` |
| `com.mediatek.location.accMode` | `4` |
| `vendor.mediatek.hardware.gnss` | `3` |
| `android.hidl.base.V1_0` | `2` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.gnss.IMtkGnss$Stub`
- `vendor.mediatek.hardware.gnss.IMtkGnss$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbs$Stub`
- `vendor.mediatek.hardware.lbs.ILbs$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbsCallback$Stub`
- `vendor.mediatek.hardware.lbs.V1_0.ILbsCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `2` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `16` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.location.lppe.main.LPPeServiceWrapper` | `false` | — |
| `com.mediatek.location.accMode.AccModeService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.location.lppe.main.LPPeBootUpReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |

### Custom Permissions Declared

- `com.mediatek.location.lppe.main.LPPeServiceApplication`
- `com.mediatek.permission.REQUEST_GEOFENCE_PACKAGE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.gnss_dc.test`
- `ro.product.locale.region`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`

