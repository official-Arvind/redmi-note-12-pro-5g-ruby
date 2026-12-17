# Deep Reverse Engineering Analysis: `com.mediatek.ygps`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.ygps` |
| **Label** | `YGPS` |
| **APK Path** | `/system_ext/app/YGPS/YGPS.apk` |
| **APK Size** | `343.6 KB` (`351,850` bytes) |
| **SHA-256** | `e5e353c842ae8629baa114b0a8192832aa2bc480a5579af29fc15523ffe60583` |
| **Version** | `1.1` (code `2`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `193` | **Methods**: `1,667` | **Fields**: `627` | **Strings**: `2,578`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.ygps` | `75` |
| `android.support.v4.media` | `64` |
| `android.support.v4.app` | `12` |
| `android.arch.lifecycle` | `11` |
| `android.support.v4.util` | `11` |
| `android.support.v4.os` | `7` |
| `com.mediatek.socket.base` | `5` |
| `vendor.mediatek.hardware.lbs` | `5` |
| `android.support.annotation` | `1` |
| `android.support.v4.content` | `1` |
| `com.mediatek.ygps.mnldinterface` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbs$Stub`
- `vendor.mediatek.hardware.lbs.ILbs$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `10` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.ygps.YgpsActivity` | `true` | `android.intent.action.MAIN` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.ygps.YgpsService` | `false` | — |

### Custom Permissions Declared

- `com.mediatek.ygps.permission.USAGE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.radio.mnl.prop`
- `ro.vendor.mtk_log_hide_gps`

