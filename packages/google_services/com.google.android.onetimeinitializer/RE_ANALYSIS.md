# Deep Reverse Engineering Analysis: `com.google.android.onetimeinitializer`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.onetimeinitializer` |
| **Label** | `Google One Time Init` |
| **APK Path** | `/product/priv-app/GoogleOneTimeInitializer/GoogleOneTimeInitializer.apk` |
| **APK Size** | `311.2 KB` (`318,713` bytes) |
| **SHA-256** | `c9e75b53d3a799ba8eed276270c685b51036e3f872aca7f65b820bdff8d23eac` |
| **Version** | `14-10347885` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `178` | **Methods**: `1,170` | **Fields**: `281` | **Strings**: `1,660`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `47` |
| `androidx.profileinstaller` | `30` |
| `androidx.concurrent.futures` | `12` |
| `androidx.lifecycle` | `10` |
| `androidx.collection` | `9` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.versionedparcelable` | `7` |
| `androidx.activity` | `5` |
| `androidx.core.app` | `5` |
| `androidx.startup` | `5` |
| `com.google.android.onetimeinitializer` | `5` |
| `kotlin.collections` | `5` |
| `androidx.core.graphics.drawable` | `4` |
| `androidx.tracing` | `3` |
| `androidx.core.os` | `2` |
| `androidx.fragment.app` | `2` |
| `androidx.savedstate` | `2` |
| `kotlin.jvm.internal` | `2` |
| `androidx.activity.result` | `1` |
| `androidx.annotation` | `1` |
| `androidx.collection.internal` | `1` |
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

- **Activities**: `0` | **Services**: `0` | **Receivers**: `3` | **Providers**: `1`
- **Uses Permissions**: `7` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.onetimeinitializer.OneTimeInitializerReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.onetimeinitializer.NetworkReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.onetimeinitializer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.onetimeinitializer.permission.ONE_TIME_INITIALIZED`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gsf.gservices`

