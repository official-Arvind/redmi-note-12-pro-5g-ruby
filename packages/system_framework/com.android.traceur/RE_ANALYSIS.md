# Deep Reverse Engineering Analysis: `com.android.traceur`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.traceur` |
| **Label** | `System Tracing` |
| **APK Path** | `/system/app/Traceur/Traceur.apk` |
| **APK Size** | `5.67 MB` (`5,943,275` bytes) |
| **SHA-256** | `7ba4c8f1a4e801586ad7c9845f4ce6638fc6cd34afa30d3545c3555ec4539621` |
| **Version** | `1.0` (code `2`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,190` | **Methods**: `24,984` | **Fields**: `14,796` | **Strings**: `28,194`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `407` |
| `com.google.protobuf` | `143` |
| `androidx.appcompat.widget` | `137` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.leanback.widget` | `93` |
| `androidx.core.view` | `85` |
| `androidx.preference` | `82` |
| `com.google.android.setupdesign` | `81` |
| `androidx.lifecycle` | `78` |
| `androidx.transition` | `75` |
| `com.google.android.setupcompat` | `75` |
| `com.airbnb.lottie.model` | `66` |
| `com.airbnb.lottie` | `60` |
| `com.android.traceur` | `58` |
| `androidx.emoji2.text` | `56` |
| `com.android.settingslib.widget` | `54` |
| `com.airbnb.lottie.animation` | `51` |
| `perfetto.protos` | `50` |
| `com.airbnb.lottie.parser` | `49` |
| `android.support.v4.media` | `47` |
| `androidx.window.embedding` | `44` |
| `kotlin.collections` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.android.settingslib.applications` | `36` |
| `androidx.activity` | `35` |
| `androidx.profileinstaller` | `30` |
| `com.android.settingslib` | `30` |
| `com.android.settingslib.wifi` | `29` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.core.widget` | `28` |
| `com.android.launcher3.icons` | `27` |
| `androidx.viewpager2.widget` | `26` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `4` | **Receivers**: `5` | **Providers**: `4`
- **Uses Permissions**: `14` | **Custom Permissions**: `2` | **Shared Libraries**: `2`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.traceur.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.INFO`, `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.android.traceur.MainTvActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LEANBACK_LAUNCHER`, `android.intent.category.INFO` |
| `com.android.traceur.UserConsentActivityDialog` | `false` | — |
| `com.android.settingslib.users.AvatarPickerActivity` | `implicit` | — |

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.traceur.StopTraceService` | `true` | — |
| `com.android.traceur.TraceService` | `false` | — |
| `com.android.traceur.QsService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.traceur.Receiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.USER_FOREGROUND`, `com.android.internal.intent.action.BUGREPORT_STARTED` |
| `com.android.traceur.InternalReceiver` | `false` | — |
| `com.android.traceur.AppReceiver` | `true` | — |
| `com.android.traceur.CamReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.traceur.StorageProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `com.android.traceur.SearchProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.traceur.DUMP_TRACE`
- `com.android.traceur.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.android.traceur.documents/root`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_FOREGROUND`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/file_paths.xml` (`404` B)
- `res/xml/main.xml` (`2884` B)

