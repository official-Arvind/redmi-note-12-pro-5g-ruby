# Deep Reverse Engineering Analysis: `com.android.shell`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.shell` |
| **Label** | `Shell` |
| **APK Path** | `/system/priv-app/Shell/Shell.apk` |
| **APK Size** | `539.5 KB` (`552,443` bytes) |
| **SHA-256** | `8ce7091b6d34ee425a43c1f882d2aafb49c98f08a6004709cc06ecf613a1b22e` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.shell` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `209` | **Methods**: `1,730` | **Fields**: `389` | **Strings**: `2,503`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `47` |
| `androidx.profileinstaller` | `30` |
| `com.android.shell` | `30` |
| `androidx.concurrent.futures` | `12` |
| `androidx.lifecycle` | `10` |
| `androidx.collection` | `9` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.versionedparcelable` | `7` |
| `androidx.core.content` | `6` |
| `androidx.activity` | `5` |
| `androidx.core.app` | `5` |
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

- **Activities**: `2` | **Services**: `1` | **Receivers**: `4` | **Providers**: `4`
- **Uses Permissions**: `490` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.shell.BugreportWarningActivity` | `false` | — |
| `com.android.shell.HeapDumpActivity` | `false` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.shell.BugreportProgressService` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.shell.BugreportRequestedReceiver` | `true` | `com.android.internal.intent.action.BUGREPORT_REQUESTED` |
| `com.android.shell.HeapDumpReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.internal.intent.action.HEAP_DUMP_FINISHED`, `com.android.shell.action.DELETE_HEAP_DUMP` |
| `com.android.shell.ProfcollectUploadReceiver` | `true` | `com.android.shell.action.PROFCOLLECT_UPLOAD` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.shell.BugreportStorageProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `com.android.shell.HeapDumpProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.shell.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.name`

### ContentProvider URIs

- `content://com.android.shell.heapdump/`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.BUGREPORT_CANCEL`
- `android.intent.action.BUGREPORT_DONE`
- `android.intent.action.BUGREPORT_INFO_LAUNCH`
- `android.intent.action.BUGREPORT_SCREENSHOT`
- `android.intent.action.BUGREPORT_SHARE`
- `android.intent.action.REMOTE_BUGREPORT_DISPATCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/file_provider_paths.xml` (`576` B)

