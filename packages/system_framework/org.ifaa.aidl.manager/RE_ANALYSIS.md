# Deep Reverse Engineering Analysis: `org.ifaa.aidl.manager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `vendor`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `org.ifaa.aidl.manager` |
| **Label** | `IFAAService` |
| **APK Path** | `/vendor/app/IFAAService/IFAAService.apk` |
| **APK Size** | `16.4 KB` (`16,791` bytes) |
| **SHA-256** | `a9b0e173fcb8fd4c15b12dc4ecd59a3d24ddd5418de78c5e3e8f4bb032dc16bc` |
| **Version** | `12` (code `31`) |
| **SDK** | min `N/A` / target `32` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `8` | **Methods**: `128` | **Fields**: `9` | **Strings**: `240`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `org.ifaa.aidl.manager` | `5` |
| `vendor.xiaomi.hardware.mlipay` | `3` |

### AIDL / Binder IPC Stubs

- `org.ifaa.aidl.manager.IfaaManagerService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.ifaa.aidl.manager.IfaaService` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `persist.vendor.sys.fp.vendor`
- `persist.vendor.sys.pay.ifaa`

