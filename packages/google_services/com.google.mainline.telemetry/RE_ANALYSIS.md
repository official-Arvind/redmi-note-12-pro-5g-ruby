# Deep Reverse Engineering Analysis: `com.google.mainline.telemetry`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.mainline.telemetry` |
| **Label** | `Support components` |
| **APK Path** | `/product/app/com.google.mainline.telemetry/com.google.mainline.telemetry.apk` |
| **APK Size** | `20.5 KB` (`20,958` bytes) |
| **SHA-256** | `b2d2349fd74e97e9d0d742c6c1d7a5e00305e33d0f52a523de2502a7c6522f11` |
| **Version** | `2025-03-01S+` (code `351501004`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`556` B)

