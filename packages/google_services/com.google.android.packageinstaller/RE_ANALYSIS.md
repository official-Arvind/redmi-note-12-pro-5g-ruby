# Deep Reverse Engineering Analysis: `com.google.android.packageinstaller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.packageinstaller` |
| **Label** | `Package installer` |
| **APK Path** | `/system/priv-app/GooglePackageInstaller/GooglePackageInstaller.apk` |
| **APK Size** | `3.01 MB` (`3,154,616` bytes) |
| **SHA-256** | `bfdf8f0e84422a294ffafa3294f288f98b8831a4900e6c850f4824e029c24a14` |
| **Version** | `14-12909335` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,243` | **Methods**: `10,680` | **Fields**: `4,107` | **Strings**: `11,625`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.leanback.widget` | `131` |
| `androidx.appcompat.widget` | `126` |
| `androidx.recyclerview.widget` | `118` |
| `com.android.packageinstaller` | `71` |
| `androidx.core.view` | `63` |
| `androidx.emoji2.text` | `56` |
| `androidx.lifecycle` | `48` |
| `android.support.v4.media` | `47` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.leanback.transition` | `30` |
| `org.tukaani.xz` | `26` |
| `androidx.profileinstaller` | `25` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `androidx.collection` | `20` |
| `androidx.core.view.accessibility` | `20` |
| `androidx.core.content.res` | `19` |
| `androidx.emoji2.viewsintegration` | `17` |
| `kotlin.collections` | `17` |
| `kotlin.text` | `15` |
| `com.android.packageinstaller.wear` | `13` |
| `androidx.concurrent.futures` | `12` |
| `androidx.leanback` | `12` |
| `androidx.core.graphics` | `11` |
| `org.tukaani.xz.lzma` | `11` |
| `androidx.leanback.widget.picker` | `10` |
| `kotlin.coroutines.jvm.internal` | `10` |
| `kotlin.sequences` | `10` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.appcompat` | `8` |
| `androidx.arch.core.internal` | `8` |
| `androidx.leanback.app` | `8` |
| `com.android.packageinstaller.television` | `8` |
| `kotlin.ranges` | `8` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `10` | **Services**: `1` | **Receivers**: `5` | **Providers**: `2`
- **Uses Permissions**: `20` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.packageinstaller.InstallStart` | `true` | `android.intent.action.VIEW`, `android.intent.action.INSTALL_PACKAGE`, `android.intent.category.DEFAULT` |
| `com.android.packageinstaller.InstallStaging` | `false` | — |
| `com.android.packageinstaller.DeleteStagedFileOnResult` | `false` | — |
| `com.android.packageinstaller.PackageInstallerActivity` | `false` | — |
| `com.android.packageinstaller.InstallInstalling` | `false` | — |
| `com.android.packageinstaller.InstallSuccess` | `false` | — |
| `com.android.packageinstaller.InstallFailed` | `false` | — |
| `com.android.packageinstaller.UninstallerActivity` | `true` | `android.intent.action.DELETE`, `android.intent.action.UNINSTALL_PACKAGE`, `android.intent.category.DEFAULT` |
| `com.android.packageinstaller.UninstallUninstalling` | `false` | — |
| `com.android.packageinstaller.television.UninstallAppProgress` | `false` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.packageinstaller.wear.WearPackageInstallerService` | `true` | — |

### Broadcast Receivers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.packageinstaller.TemporaryFileManager` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.packageinstaller.InstallEventReceiver` | `false` | — |
| `com.android.packageinstaller.UninstallEventReceiver` | `false` | — |
| `com.android.packageinstaller.PackageInstalledReceiver` | `false` | `android.intent.action.PACKAGE_ADDED` |
| `com.android.packageinstaller.UninstallFinish` | `false` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.packageinstaller.wear.WearPackageIconProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.packageinstaller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.INSTALL_PACKAGE`
- `android.intent.action.MANAGE_PACKAGE_STORAGE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SHOW_APP_INFO`
- `android.intent.action.UNINSTALL_PACKAGE`
- `android.intent.action.VIEW`

