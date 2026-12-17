# Deep Reverse Engineering Analysis: `com.facebook.system`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.facebook.system` |
| **Label** | `Meta App Installer` |
| **APK Path** | `/data/app/~~oAkMzbxh53r_t7ckp4SuSw==/com.facebook.system-6vFa_3i9yoPampRppZz3LA==/base.apk` |
| **APK Size** | `1.63 MB` (`1,712,943` bytes) |
| **SHA-256** | `c1ba5bb3257887ad16477ecb919a99e865d0d01c7bbc022bd2302b393147cd50` |
| **Version** | `141.0.76` (code `1115698525`) |
| **SDK** | min `N/A` / target `37` |
| **Signing Certs** | `META-INF/IMPORTED.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,119` | **Methods**: `12,416` | **Fields**: `4,270` | **Strings**: `9,727`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.common.collect` | `138` |
| `kotlinx.coroutines` | `137` |
| `com.facebook.oxygen.installer` | `125` |
| `androidx.room` | `106` |
| `androidx.work` | `100` |
| `androidx.work.impl.b` | `94` |
| `androidx.work.impl` | `93` |
| `com.facebook.oxygen.a` | `69` |
| `kotlinx.coroutines.internal` | `65` |
| `kotlinx.coroutines.a` | `60` |
| `androidx.work.impl.a` | `56` |
| `androidx.room.b` | `50` |
| `kotlin.a` | `48` |
| `kotlin` | `43` |
| `kotlinx.coroutines.channels` | `41` |
| `androidx.room.d` | `40` |
| `androidx.work.impl.utils` | `40` |
| `kotlinx.coroutines.a.a` | `40` |
| `androidx.room.e` | `33` |
| `androidx.profileinstaller` | `30` |
| `com.google.errorprone.annotations` | `29` |
| `com.google.common.f` | `28` |
| `androidx.d` | `28` |
| `kotlin.h.b` | `26` |
| `com.facebook.oxygen.b` | `26` |
| `kotlin.m` | `25` |
| `com.google.j2objc.annotations` | `24` |
| `androidx.c.a` | `23` |
| `kotlin.h.a` | `23` |
| `com.google.common.a` | `21` |
| `androidx.e.a.a` | `19` |
| `androidx.work.impl.background` | `19` |
| `com.google.common.c` | `19` |
| `kotlin.a.a` | `19` |
| `com.facebook.secure.f` | `17` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$a`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$a`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$a`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `5` | **Receivers**: `9` | **Providers**: `5`
- **Uses Permissions**: `19` | **Custom Permissions**: `3` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.installer.crashhandler.CrashRedirectActivity` | `false` | `android.intent.action.APP_ERROR`, `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.installer.ui.AppDetailsActivity` | `false` | `android.intent.action.SHOW_APP_INFO`, `android.intent.category.DEFAULT` |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.installer.service.InstallerService` | `true` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.facebook.secure.packagefinder.PackageFinderService` | `true` | `com.facebook.secure.packagefinder.intent.ACTION_QUERY_PACKAGES`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.installer.metamorph.service.MetamorphInstallReceiver` | `false` | — |
| `com.facebook.oxygen.installer.metamorph.service.MetamorphBootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.facebook.oxygen.installer.core.InstallationManagerCallbackReceiver` | `false` | — |
| `com.facebook.oxygen.installer.storage.StorageLowReceiver` | `true` | `android.intent.action.DEVICE_STORAGE_LOW` |
| `com.facebook.oxygen.installer.storage.PeriodicCleanupReceiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.installer.audit.provider.InstallerAuditDataApiProvider` | `true` | — |
| `com.facebook.oxygen.installer.api.AppManagerApiProvider` | `true` | — |
| `com.facebook.oxygen.installer.api.StubApiProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.facebook.oxygen.installer.metamorph.service.InstallerApiProvider` | `false` | — |

### Custom Permissions Declared

- `com.facebook.system.ACCESS`
- `com.facebook.system.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.facebook.system.stub.ENABLE_APPMANAGER`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MY_PACKAGE_REPLACED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/fbt/default/strings.bin` (`0.2 KB`)

### `res/xml/` Configuration Files (`2`)

- `res/xml/fb_network_security_config.xml` (`6220` B)
- `res/xml/legacyOwnershipDenylist.xml` (`4836` B)

