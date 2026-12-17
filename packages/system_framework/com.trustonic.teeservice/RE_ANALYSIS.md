# Deep Reverse Engineering Analysis: `com.trustonic.teeservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.trustonic.teeservice` |
| **Label** | `TeeService` |
| **APK Path** | `/system_ext/app/TeeService/TeeService.apk` |
| **APK Size** | `80.9 KB` (`82,872` bytes) |
| **SHA-256** | `d20b49ee52aa8092c1c13d0fde9075687bc5a318785821d85332b1bb1de4e9f2` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `32` | **Methods**: `381` | **Fields**: `101` | **Strings**: `577`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.trustonic.teeservice` | `17` |
| `vendor.trustonic.tee.tui` | `8` |
| `android.hidl.base.V1_0` | `5` |
| `com.trustonic.tuiapi` | `2` |

### AIDL / Binder IPC Stubs

- `android.hidl.base.V1_0.IBase$Stub`
- `vendor.trustonic.tee.tui.V1_0.ITui$Stub`
- `vendor.trustonic.tee.tui.V1_0.ITuiCallback$Stub`
- `vendor.trustonic.tee.tui.V1_0.ITuiCallback$Stub$1`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.trustonic.teeservice.TuiActivity` | `implicit` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.TeeService` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_LOW`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.SCREEN_OFF`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libTeeServiceJni.so (external)` | `186.6 KB` |

