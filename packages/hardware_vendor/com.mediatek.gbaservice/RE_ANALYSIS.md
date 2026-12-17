# Deep Reverse Engineering Analysis: `com.mediatek.gbaservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.gbaservice` |
| **APK Path** | `/system_ext/priv-app/MtkGbaService/MtkGbaService.apk` |
| **APK Size** | `48.4 KB` (`49,566` bytes) |
| **SHA-256** | `8a3e1e3cc9f38e766e7de5349973087b14d0cff62cc1612b65561cadd9f1615d` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `22` | **Methods**: `308` | **Fields**: `72` | **Strings**: `632`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.gbaservice.ril` | `11` |
| `vendor.mediatek.hardware.mtkradioex` | `5` |
| `android.hardware.radio` | `4` |
| `com.mediatek.gbaservice` | `2` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.mtkradioex.modem.IMtkRadioExModem$Stub`
- `vendor.mediatek.hardware.mtkradioex.modem.IMtkRadioExModem$Stub$Proxy`
- `vendor.mediatek.hardware.mtkradioex.modem.IMtkRadioExModemResponse$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `1` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MtkGbaService` | `true` | — |

