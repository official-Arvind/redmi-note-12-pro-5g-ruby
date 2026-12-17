# Deep Reverse Engineering Analysis: `com.android.calllogbackup`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.calllogbackup` |
| **Label** | `Call Log Backup/Restore` |
| **APK Path** | `/system/priv-app/CallLogBackup/CallLogBackup.apk` |
| **APK Size** | `24.4 KB` (`24,990` bytes) |
| **SHA-256** | `86379ed250d80ec7c5fbbe6df66944aa28335bc3fa50f9be23d66cc2b2c79101` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7` | **Methods**: `135` | **Fields**: `34` | **Strings**: `282`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.calllogbackup` | `7` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `CallLogChangeReceiver` | `true` | `com.android.internal.action.CALL_LOG_CHANGE` |

