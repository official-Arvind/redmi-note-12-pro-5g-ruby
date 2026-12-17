# Deep Reverse Engineering Analysis: `com.android.bookmarkprovider`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.bookmarkprovider` |
| **Label** | `Bookmark Provider` |
| **APK Path** | `/system/app/BookmarkProvider/BookmarkProvider.apk` |
| **APK Size** | `24.7 KB` (`25,328` bytes) |
| **SHA-256** | `58aff19f95f85aac0c69af68ee92512ff95cf23bb47e5883311d795b2179bb69` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1` | **Methods**: `9` | **Fields**: `1` | **Strings**: `29`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.bookmarkprovider` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.BookmarkProvider` | `true` | — |

