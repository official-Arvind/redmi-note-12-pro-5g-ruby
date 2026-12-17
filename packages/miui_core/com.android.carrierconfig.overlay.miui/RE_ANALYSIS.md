# Deep Reverse Engineering Analysis: `com.android.carrierconfig.overlay.miui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.carrierconfig.overlay.miui` |
| **APK Path** | `/product/overlay/MiuiCarrierConfigOverlay.apk` |
| **APK Size** | `16.4 KB` (`16,805` bytes) |
| **SHA-256** | `fe58bc4cfa6f2eda9308366fb1463f2dadb96bb7582130f5092ee6472c0562de` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/vendor_device.xml` (`51684` B)

