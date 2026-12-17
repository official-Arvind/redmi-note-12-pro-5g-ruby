# Deep Reverse Engineering Analysis: `com.android.hotspot2.osulogin`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.hotspot2.osulogin` |
| **Label** | `OsuLogin` |
| **APK Path** | `/apex/com.android.wifi/app/OsuLogin@UP1A.231005.007/OsuLogin.apk` |
| **APK Size** | `271.1 KB` (`277,565` bytes) |
| **SHA-256** | `7a3986fc10b6ed1f4c5d953f67ba89719e0a360c6585416bdd0151b41af7f4ba` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `218` | **Methods**: `1,610` | **Fields**: `452` | **Strings**: `2,230`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `47` |
| `androidx.profileinstaller` | `30` |
| `androidx.swiperefreshlayout.widget` | `19` |
| `androidx.concurrent.futures` | `13` |
| `androidx.core.view` | `12` |
| `androidx.lifecycle` | `10` |
| `androidx.collection` | `9` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.versionedparcelable` | `7` |
| `com.android.hotspot2.osulogin` | `6` |
| `androidx.activity` | `5` |
| `androidx.core.app` | `5` |
| `androidx.startup` | `5` |
| `kotlin.collections` | `5` |
| `androidx.core.graphics.drawable` | `4` |
| `androidx.tracing` | `3` |
| `androidx.core.os` | `2` |
| `androidx.core.widget` | `2` |
| `androidx.fragment.app` | `2` |
| `androidx.interpolator.view.animation` | `2` |
| `androidx.savedstate` | `2` |
| `kotlin.jvm.internal` | `2` |
| `androidx.activity.result` | `1` |
| `androidx.annotation` | `1` |
| `androidx.collection.internal` | `1` |
| `androidx.core` | `1` |
| `androidx.core.util` | `1` |
| `androidx.swiperefreshlayout` | `1` |
| `com.google.common.util` | `1` |
| `android.support.v4.app` | `1` |
| `android.support.v4.graphics` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `4` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.hotspot2.osulogin.OsuLoginActivity` | `false` | `android.net.wifi.action.PASSPOINT_LAUNCH_OSU_VIEW`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.hotspot2.osulogin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/network_security_config.xml` (`556` B)

