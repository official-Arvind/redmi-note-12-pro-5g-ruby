# Deep Reverse Engineering Analysis: `com.mediatek.callrecorder`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.callrecorder` |
| **Label** | `Call Recorder` |
| **APK Path** | `/system_ext/priv-app/CallRecorderService/CallRecorderService.apk` |
| **APK Size** | `76.9 KB` (`78,699` bytes) |
| **SHA-256** | `3a66cbbfefae9f988ce1b6963fa570d18176578be5c1c1e7a0367157ab9acc2f` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `14` | **Methods**: `232` | **Fields**: `53` | **Strings**: `427`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.callrecorder` | `14` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `4` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.CallRecorderService` | `true` | `mediatek.telecom.action.CALL_RECORD` |

### Custom Permissions Declared

- `android.permission.PROCESS_CALL_RECORD`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_UNMOUNTED`

