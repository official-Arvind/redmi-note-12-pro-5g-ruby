# Deep Reverse Engineering Analysis: `com.xiaomi.android.overlay.ruby`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `vendor`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.android.overlay.ruby` |
| **APK Path** | `/vendor/overlay/RubyFrameworkResOverlay.apk` |
| **APK Size** | `12.4 KB` (`12,709` bytes) |
| **SHA-256** | `c4f1623966e4e872c5cf72447f38a97d387ec1ee3b6ce5591039eb28180994c3` |
| **Version** | `12` (code `31`) |
| **SDK** | min `N/A` / target `31` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/power_profile.xml` (`12180` B)

