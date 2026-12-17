# Deep Reverse Engineering Analysis: `com.android.bluetoothmidiservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.bluetoothmidiservice` |
| **Label** | `Bluetooth MIDI Service` |
| **APK Path** | `/system/app/BluetoothMidiService/BluetoothMidiService.apk` |
| **APK Size** | `28.4 KB` (`29,086` bytes) |
| **SHA-256** | `119650940cb99b59d650369bcf7007d011679153f2dc4e8ca8680ad255f85d43` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `30` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `14` | **Methods**: `136` | **Fields**: `53` | **Strings**: `302`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.bluetoothmidiservice` | `14` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `5` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.BluetoothMidiService` | `true` | — |

