# Deep Reverse Engineering Analysis: `com.google.android.modulemetadata`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.modulemetadata` |
| **Label** | `Main components` |
| **APK Path** | `/product/app/com.google.android.modulemetadata/com.google.android.modulemetadata.apk` |
| **APK Size** | `44.5 KB` (`45,607` bytes) |
| **SHA-256** | `1dfe748b48c290987252a21e595d5faaf78d8422dcd4ba22d62afa54bc723faf` |
| **Version** | `2025-03-01S+` (code `351535004`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/module_metadata.xml` (`7484` B)
- `res/xml/splits0.xml` (`556` B)

