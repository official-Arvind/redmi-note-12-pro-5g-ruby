# Deep Reverse Engineering Analysis: `com.android.ons`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.ons` |
| **APK Path** | `/system/priv-app/ONS/ONS.apk` |
| **APK Size** | `84.5 KB` (`86,537` bytes) |
| **SHA-256** | `6f678c4cff5f60b768852d3b784d2919dac7931517db087bf0acde9c3b46fde7` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `50` | **Methods**: `550` | **Fields**: `229` | **Strings**: `982`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.ons` | `50` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `2` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.OpportunisticNetworkService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `ONSAutoBoot` | `true` | `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `.ONSProfileResultReceiver` | `true` | `android.telephony.action.MULTI_SIM_CONFIG_CHANGED`, `com.android.ons.action.ESIM_DOWNLOAD`, `com.android.ons.action.ESIM_CONFIG` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.SUBSCRIPTION_SWITCH_REPLY`

