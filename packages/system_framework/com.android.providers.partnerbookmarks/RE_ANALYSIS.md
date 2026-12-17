# Deep Reverse Engineering Analysis: `com.android.providers.partnerbookmarks`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.partnerbookmarks` |
| **APK Path** | `/system/app/PartnerBookmarksProvider/PartnerBookmarksProvider.apk` |
| **APK Size** | `20.4 KB` (`20,894` bytes) |
| **SHA-256** | `63a094c6776fd88ee06d63c869cd7d0bcae4947a320c475dc0252bb749c64095` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4` | **Methods**: `108` | **Fields**: `23` | **Strings**: `227`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.partnerbookmarks` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `PartnerBookmarksProvider` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.android.partnerbookmarks`

