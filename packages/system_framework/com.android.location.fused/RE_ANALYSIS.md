# Deep Reverse Engineering Analysis: `com.android.location.fused`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.location.fused` |
| **Label** | `Fused Location` |
| **APK Path** | `/system/priv-app/FusedLocation/FusedLocation.apk` |
| **APK Size** | `32.4 KB` (`33,182` bytes) |
| **SHA-256** | `08ddb6b163901e27d37ccdc2b79a60f3228c807d5cf7a25c00eff5891e36075c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5` | **Methods**: `92` | **Fields**: `22` | **Strings**: `172`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.location.fused` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `7` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.location.fused.FusedLocationService` | `false` | — |

### Shared & Native Library Dependencies

- `com.android.location.provider`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.USER_SWITCHED`

