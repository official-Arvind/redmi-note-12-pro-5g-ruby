# Deep Reverse Engineering Analysis: `com.android.sharedstoragebackup`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.sharedstoragebackup` |
| **APK Path** | `/system/priv-app/SharedStorageBackup/SharedStorageBackup.apk` |
| **APK Size** | `16.4 KB` (`16,798` bytes) |
| **SHA-256** | `aaee1f367628965f9d04a69cb4efbf1e24eb31928007491687daccab238e24b1` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3` | **Methods**: `61` | **Fields**: `3` | **Strings**: `139`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.sharedstoragebackup` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ObbBackupService` | `true` | — |

