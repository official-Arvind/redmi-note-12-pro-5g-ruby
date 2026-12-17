# Deep Reverse Engineering Analysis: `com.mediatek`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek` |
| **APK Path** | `/system_ext/app/mediatek-res/mediatek-res.apk` |
| **APK Size** | `2.15 MB` (`2,258,428` bytes) |
| **SHA-256** | `d5c71c9e21f092bdc804c7f43f6d44547d5f7af734c1f347b73d0941d9c09f59` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `13` | **Shared Libraries**: `0`

### Custom Permissions Declared

- `android.permission.ADVANCED_WIDGET_API`
- `android.permission.GLOBAL_SEARCH`
- `android.permission.GLOBAL_SEARCH_CONTROL`
- `android.permission.SET_WALLPAPER_COMPONENT`
- `com.mediatek.permission-group.EMAIL`
- `com.mediatek.permission.CTA_CALL_FORWARD`
- `com.mediatek.permission.CTA_CONFERENCE_CALL`
- `com.mediatek.permission.CTA_SEND_EMAIL`
- `com.mediatek.permission.CTA_SEND_MMS`
- `com.mediatek.permission.MOUNT_SERVICE_WIPE`
- `com.mediatek.permission.WAKE_DEVICE_SENSORHUB`
- `org.simalliance.openmobileapi.BIND_TERMINAL`
- `org.simalliance.openmobileapi.SYSTEM_TERMINAL`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/dm_operator_info.xml` (`544` B)

