# Deep Reverse Engineering Analysis: `com.facebook.services`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.facebook.services` |
| **Label** | `Meta Services` |
| **APK Path** | `/system/priv-app/facebook-services/facebook-services.apk` |
| **APK Size** | `3.32 MB` (`3,480,686` bytes) |
| **SHA-256** | `3d0efc4d24c09decba992077c3d15187c4bcb4aa5b0309ea1a9528fa57e67763` |
| **Version** | `98.0.18` (code `508834014`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/IMPORTED.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,184` | **Methods**: `26,633` | **Fields**: `10,866` | **Strings**: `21,312`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.crypto.tink` | `439` |
| `com.facebook.rti.mqtt` | `326` |
| `com.facebook.analytics2.logger` | `212` |
| `com.google.common.collect` | `205` |
| `com.facebook.oxygen.common` | `203` |
| `com.facebook.preloads.platform` | `142` |
| `com.facebook.rti.common` | `139` |
| `androidx.fragment.app` | `125` |
| `com.facebook.mobileidservices.feo2` | `107` |
| `androidx.lifecycle` | `89` |
| `kotlinx.coroutines` | `87` |
| `com.facebook.oxygen.services` | `83` |
| `com.whatsapp.net.tls13` | `74` |
| `okhttp3` | `61` |
| `com.facebook.acra` | `57` |
| `com.facebook.rti.push` | `57` |
| `com.google.common.util` | `51` |
| `com.facebook.analytics.structuredlogger` | `50` |
| `com.facebook.inject` | `50` |
| `com.facebook.soloader` | `50` |
| `kotlinx.coroutines.internal` | `49` |
| `com.hierynomus.asn1.types` | `47` |
| `com.facebook.acra.anr` | `45` |
| `com.facebook.secure.trustedapp` | `45` |
| `androidx.core.f` | `44` |
| `kotlin.collections` | `43` |
| `okhttp3.internal.http2` | `39` |
| `com.facebook.oxygen.c` | `38` |
| `androidx.activity` | `37` |
| `okio` | `35` |
| `com.facebook.acra.util` | `33` |
| `com.google.common.base` | `33` |
| `net.i2p.crypto.eddsa` | `33` |
| `androidx.profileinstaller` | `31` |
| `com.google.errorprone.annotations` | `25` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `8` | **Receivers**: `10` | **Providers**: `4`
- **Uses Permissions**: `18` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.secure.packagefinder.PackageFinderService` | `true` | `com.facebook.secure.packagefinder.intent.ACTION_QUERY_PACKAGES`, `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.services.fbns.PreloadedFbnsService` | `true` | — |
| `com.facebook.oxygen.services.helium.trampoline.HeliumSandboxedService` | `true` | — |
| `com.facebook.analytics2.logger.service.LollipopUploadSafeService` | `false` | — |
| `com.facebook.analytics2.logger.LollipopUploadService` | `false` | — |
| `com.facebook.analytics2.logger.AlarmBasedUploadService` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkJobService` | `false` | — |
| `com.facebook.oxygen.common.jobqueue.JobQueueService` | `false` | — |

### Broadcast Receivers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.services.fbns.RegisteredMqttSystemBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.USER_PRESENT` |
| `com.facebook.analytics2.logger.HighPriUploadRetryReceiver` | `false` | — |
| `com.facebook.oxygen.services.configuration.tosflag.FBServicesTosAcceptedFlag` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkAlarmReceiver` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkGuardReceiver` | `false` | — |
| `com.facebook.oxygen.common.boot.OnBootCompleteReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.facebook.oxygen.appmanager.configuration.restrictedmode.soft.flag.SoftRestrictedMode` | `false` | — |
| `com.facebook.oxygen.common.packages.selfupdate.MyPackageUpdatedReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.facebook.oxygen.common.jobqueue.JobQueueReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.services.audit.provider.ServicesAuditDataApiProvider` | `true` | — |
| `com.facebook.oxygen.services.configuration.ServicesConfigProvider` | `true` | — |
| `com.facebook.oxygen.services.identity.feo2.provider.FeO2ClientProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.facebook.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.facebook.services.identity.FEO2`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/kernel/debug/tracing/trace`
- `/sys/kernel/debug/tracing/trace_marker`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.USER_PRESENT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`9` total, top 40 shown)

- `assets/com/facebook/logginginfra/falco/c3a03223e75be6a87c011c90218110c3.meta` (`2.9 KB`)
- `assets/fbt/default/strings.bin` (`0.2 KB`)
- `assets/one_query_hash.txt` (`0.1 KB`)
- `assets/params_map.txt` (`0.0 KB`)
- `assets/params_map_v4_u0.txt` (`0.1 KB`)
- `assets/params_names_v4_u0.txt` (`0.0 KB`)
- `assets/qe_lookup.bin` (`0.2 KB`)
- `assets/sessioned_index.bin` (`0.0 KB`)
- `assets/sessionless_index.bin` (`1.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/fb_network_security_config.xml` (`6220` B)

