# Deep Reverse Engineering Analysis: `com.android.providers.blockednumber`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.blockednumber` |
| **Label** | `Blocked Numbers Storage` |
| **APK Path** | `/system/priv-app/BlockedNumberProvider/BlockedNumberProvider.apk` |
| **APK Size** | `48.4 KB` (`49,566` bytes) |
| **SHA-256** | `60b9a8d3a3e70813531d40a26f02f86ca9ce6359bdaa73a3255e0cdf65b61b62` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `9` | **Methods**: `260` | **Fields**: `25` | **Strings**: `471`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.blockednumber` | `7` |
| `com.android.common.content` | `2` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `BlockedNumberProvider` | `true` | — |

