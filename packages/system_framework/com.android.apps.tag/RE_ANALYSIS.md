# Deep Reverse Engineering Analysis: `com.android.apps.tag`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.apps.tag` |
| **Label** | `Tags` |
| **APK Path** | `/system/priv-app/Tag/Tag.apk` |
| **APK Size** | `602.5 KB` (`616,950` bytes) |
| **SHA-256** | `782544ea851cc7fba6a564334d771bf112e746267fb01ececa2b3a8ab0de9550` |
| **Version** | `1.1` (code `101`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `301` | **Methods**: `2,040` | **Fields**: `548` | **Strings**: `2,851`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.common.collect` | `49` |
| `android.support.v4.media` | `47` |
| `com.android.vcard` | `37` |
| `androidx.profileinstaller` | `30` |
| `com.android.apps.tag` | `15` |
| `androidx.concurrent.futures` | `12` |
| `com.google.common.base` | `12` |
| `androidx.lifecycle` | `10` |
| `androidx.collection` | `9` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.core.app` | `7` |
| `androidx.versionedparcelable` | `7` |
| `androidx.core.content` | `6` |
| `com.android.vcard.exception` | `6` |
| `androidx.activity` | `5` |
| `androidx.startup` | `5` |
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
| `com.google.common.primitives` | `1` |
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

- **Activities**: `1` | **Services**: `0` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `11` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.apps.tag.TagViewer` | `true` | `android.nfc.action.TECH_DISCOVERED`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.apps.tag.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.CALL`
- `android.intent.action.SENDTO`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/filter_nfc.xml` (`428` B)
- `res/xml/provider_paths.xml` (`400` B)

