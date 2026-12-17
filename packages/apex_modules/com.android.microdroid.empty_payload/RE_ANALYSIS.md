# Deep Reverse Engineering Analysis: `com.android.microdroid.empty_payload`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.microdroid.empty_payload` |
| **APK Path** | `/apex/com.android.virt/app/EmptyPayloadApp@UP1A.231005.007/EmptyPayloadApp.apk` |
| **APK Size** | `52.4 KB` (`53,610` bytes) |
| **SHA-256** | `1666144564aca7c18fa19280160cf035c2619fa63e2b6b1af9557022771db120` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/MicrodroidEmptyPayloadJniLib.so` | `10.5 KB` |

