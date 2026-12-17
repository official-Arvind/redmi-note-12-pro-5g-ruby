# Deep Reverse Engineering Analysis: `com.android.storagemanager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.storagemanager` |
| **Label** | `Storage Manager` |
| **APK Path** | `/system_ext/priv-app/StorageManager/StorageManager.apk` |
| **APK Size** | `9.28 MB` (`9,728,312` bytes) |
| **SHA-256** | `0656aceb7a91a1aa6b49bccf4d12bf815eea27d98e2c871add8b6556fbc600f6` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,786` | **Methods**: `22,001` | **Fields**: `12,902` | **Strings**: `25,054`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `404` |
| `androidx.appcompat.widget` | `137` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.core.view` | `85` |
| `androidx.preference` | `82` |
| `com.google.android.setupdesign` | `81` |
| `androidx.lifecycle` | `78` |
| `androidx.transition` | `75` |
| `com.google.android.setupcompat` | `75` |
| `com.airbnb.lottie.model` | `66` |
| `com.airbnb.lottie` | `60` |
| `androidx.emoji2.text` | `56` |
| `com.android.settingslib.widget` | `54` |
| `com.airbnb.lottie.animation` | `51` |
| `com.airbnb.lottie.parser` | `49` |
| `com.android.storagemanager.deletionhelper` | `45` |
| `androidx.window.embedding` | `44` |
| `kotlin.collections` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.android.settingslib.applications` | `39` |
| `androidx.activity` | `35` |
| `androidx.profileinstaller` | `30` |
| `com.android.settingslib` | `30` |
| `com.android.settingslib.wifi` | `29` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.core.widget` | `28` |
| `com.android.launcher3.icons` | `27` |
| `androidx.viewpager2.widget` | `26` |
| `okio` | `25` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `20` |

### AIDL / Binder IPC Stubs

- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `2` | **Receivers**: `3` | **Providers**: `1`
- **Uses Permissions**: `15` | **Custom Permissions**: `1` | **Shared Libraries**: `3`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.storagemanager.deletionhelper.DeletionHelperActivity` | `true` | `android.os.storage.action.MANAGE_STORAGE`, `android.intent.category.DEFAULT` |
| `com.android.storagemanager.automatic.WarningDialogActivity` | `implicit` | — |
| `com.android.settingslib.users.AvatarPickerActivity` | `implicit` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.storagemanager.automatic.AutomaticStorageManagementJobService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.storagemanager.automatic.AutomaticStorageBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.storagemanager.automatic.NotificationController` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.storagemanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/deletion_helper_list.xml` (`1080` B)
- `res/xml/timezones.xml` (`9264` B)

