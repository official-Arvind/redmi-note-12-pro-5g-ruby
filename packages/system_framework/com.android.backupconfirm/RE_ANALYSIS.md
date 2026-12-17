# Deep Reverse Engineering Analysis: `com.android.backupconfirm`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.backupconfirm` |
| **APK Path** | `/system/priv-app/BackupRestoreConfirmation/BackupRestoreConfirmation.apk` |
| **APK Size** | `220.6 KB` (`225,845` bytes) |
| **SHA-256** | `5a1488d5ed8048bb9ec26da88d1d4ecf12053c16929c852bed6855e62888a012` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5` | **Methods**: `65` | **Fields**: `19` | **Strings**: `140`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.backupconfirm` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.BackupRestoreConfirmation` | `true` | — |

