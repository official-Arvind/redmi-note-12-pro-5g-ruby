# Deep Reverse Engineering Analysis: `com.google.mainline.adservices`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.mainline.adservices` |
| **Label** | `Main components` |
| **APK Path** | `/product/app/com.google.mainline.adservices/com.google.mainline.adservices.apk` |
| **APK Size** | `20.5 KB` (`21,026` bytes) |
| **SHA-256** | `2bd94f76f65045eb368fa8314b0a2c2e4788f1477459e450eccf2ae6a55168bf` |
| **Version** | `2025-03-01T+` (code `351511000`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/adservices.xml` (`620` B)
- `res/xml/splits0.xml` (`556` B)

