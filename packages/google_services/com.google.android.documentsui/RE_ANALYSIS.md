# Deep Reverse Engineering Analysis: `com.google.android.documentsui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.documentsui` |
| **Label** | `Files` |
| **APK Path** | `/system/priv-app/DocumentsUIGoogle/DocumentsUIGoogle.apk` |
| **APK Size** | `6.96 MB` (`7,298,791` bytes) |
| **SHA-256** | `7209a6aa90ef7baf1d7443b7e944dfc1d55e021457de14ee44c90aefbd9f3ed4` |
| **Version** | `15` (code `351513080`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,622` | **Methods**: `29,872` | **Fields**: `13,193` | **Strings**: `30,763`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `446` |
| `org.apache.commons.compress` | `334` |
| `com.android.documentsui` | `205` |
| `androidx.appcompat.widget` | `180` |
| `androidx.core.view` | `137` |
| `androidx.fragment.app` | `127` |
| `androidx.recyclerview.widget` | `110` |
| `com.android.documentsui.dirlist` | `110` |
| `androidx.lifecycle` | `85` |
| `androidx.recyclerview.selection` | `77` |
| `androidx.appcompat.app` | `71` |
| `androidx.transition` | `71` |
| `androidx.emoji2.text` | `57` |
| `com.google.common.collect` | `50` |
| `org.tukaani.xz` | `50` |
| `androidx.activity` | `49` |
| `com.android.documentsui.base` | `47` |
| `com.android.documentsui.inspector` | `47` |
| `kotlin.collections` | `45` |
| `com.android.documentsui.services` | `43` |
| `androidx.constraintlayout.core.widgets` | `42` |
| `androidx.appcompat.view.menu` | `41` |
| `com.android.documentsui.picker` | `40` |
| `androidx.dynamicanimation.animation` | `35` |
| `android.support.v4.media` | `34` |
| `com.android.documentsui.sidebar` | `32` |
| `androidx.core.widget` | `31` |
| `com.android.documentsui.queries` | `31` |
| `com.android.documentsui.archives` | `31` |
| `androidx.core.provider` | `30` |
| `androidx.profileinstaller` | `29` |
| `androidx.core.content.res` | `25` |
| `kotlin.jvm.functions` | `23` |
| `androidx.constraintlayout.widget` | `23` |
| `com.android.documentsui.files` | `23` |

### AIDL / Binder IPC Stubs

- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.android.documentsui.DrawerController$StubDrawerController`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `1` | **Receivers**: `4` | **Providers**: `4`
- **Uses Permissions**: `21` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.documentsui.picker.PickActivity` | `true` | `android.intent.action.OPEN_DOCUMENT`, `android.intent.category.DEFAULT`, `android.intent.category.OPENABLE` |
| `com.android.documentsui.files.LauncherActivity` | `implicit` | — |
| `com.android.documentsui.LauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.APP_FILES` |
| `com.android.documentsui.inspector.InspectorActivity` | `implicit` | — |
| `com.android.documentsui.files.FilesActivity` | `true` | `android.intent.action.MAIN`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.documentsui.ViewDownloadsActivity` | `true` | `android.intent.action.VIEW_DOWNLOADS`, `android.intent.category.DEFAULT` |
| `com.android.documentsui.ScopedAccessActivity` | `true` | `android.os.storage.action.OPEN_EXTERNAL_DIRECTORY`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.documentsui.services.FileOperationService` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.documentsui.PackageReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.android.documentsui.roots.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.documentsui.PreBootReceiver` | `true` | `android.intent.action.PRE_BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.documentsui.picker.LastAccessedProvider` | `false` | — |
| `com.android.documentsui.picker.PickCountRecordProvider` | `false` | — |
| `com.android.documentsui.archives.ArchivesProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.documentsui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PROFILE_ADDED`
- `android.intent.action.PROFILE_AVAILABLE`
- `android.intent.action.PROFILE_REMOVED`
- `android.intent.action.PROFILE_UNAVAILABLE`
- `android.intent.action.QUICK_VIEW`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_DOWNLOADS`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`180.3 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/shortcuts.xml` (`680` B)
- `res/xml/splits0.xml` (`8404` B)

