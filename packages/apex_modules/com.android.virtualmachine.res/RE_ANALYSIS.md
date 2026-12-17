# Deep Reverse Engineering Analysis: `com.android.virtualmachine.res`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.virtualmachine.res` |
| **APK Path** | `/apex/com.android.virt/app/android.system.virtualmachine.res@UP1A.231005.007/android.system.virtualmachine.res.apk` |
| **APK Size** | `8.3 KB` (`8,542` bytes) |
| **SHA-256** | `6b72cb52754ea80f9750bf39f6cb0a18214207279680bf20ce997e3f6dfcab75` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `3` | **Shared Libraries**: `0`

### Custom Permissions Declared

- `android.permission.DEBUG_VIRTUAL_MACHINE`
- `android.permission.MANAGE_VIRTUAL_MACHINE`
- `android.permission.USE_CUSTOM_VIRTUAL_MACHINE`

