# Deep Reverse Engineering Analysis: `com.google.android.partnersetup`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.partnersetup` |
| **Label** | `Google Partner Setup` |
| **APK Path** | `/data/app/~~3zUuJE5GrjeG1VgfHxKDjw==/com.google.android.partnersetup-1Kxvh-cgyIPx-1wX1vUOag==/base.apk` |
| **APK Size** | `1.43 MB` (`1,501,451` bytes) |
| **SHA-256** | `fd2f4df5f59a762224e0d996c14d059b6662cbd98e55fd4fc735d53476397070` |
| **Version** | `100.966231907` (code `17309`) |
| **SDK** | min `N/A` / target `36` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `2,092` | **Methods**: `12,077` | **Fields**: `5,951` | **Strings**: `9,167`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `1772` |
| `j$.util` | `37` |
| `j$.time.chrono` | `36` |
| `j$.util.stream` | `35` |
| `j$.time` | `33` |
| `j$.util.concurrent` | `30` |
| `j$.time.format` | `23` |
| `j$.time.temporal` | `21` |
| `com.google.android.partnersetup` | `14` |
| `com.google.android.gms` | `13` |
| `java.util.function` | `10` |
| `androidx.media` | `9` |
| `com.google.android.libraries` | `8` |
| `j$.time.zone` | `8` |
| `j$.util.function` | `7` |
| `com.google.android.apps` | `6` |
| `android.support.v7.widget` | `3` |
| `j$.desugar.sun.nio` | `3` |
| `j$.lang` | `3` |
| `androidx.core.graphics.drawable` | `2` |
| `android.view` | `2` |
| `androidx.core.app` | `2` |
| `androidx.versionedparcelable` | `2` |
| `j$.io` | `2` |
| `android.os` | `1` |
| `android.support.annotation` | `1` |
| `android.support.v4.graphics` | `1` |
| `android.support.v4.os` | `1` |
| `androidx.annotation` | `1` |
| `com.google.android.build` | `1` |
| `j$.adapter` | `1` |
| `j$.com.android.tools` | `1` |
| `java.nio.channels` | `1` |
| `j$.nio.channels` | `1` |
| `j$.sun.misc` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `8` | **Receivers**: `10` | **Providers**: `2`
- **Uses Permissions**: `16` | **Custom Permissions**: `5` | **Shared Libraries**: `1`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.partnersetup.AppHidingJobService` | `implicit` | — |
| `com.google.android.partnersetup.ClientIdJobService` | `implicit` | — |
| `com.google.android.partnersetup.InstalledAppJobService` | `implicit` | — |
| `com.google.android.partnersetup.PhenotypeJobService` | `implicit` | — |
| `com.google.android.partnersetup.RlzPingJobService` | `implicit` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.partnersetup.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.partnersetup.PhoneStateReceiver` | `true` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.google.android.partnersetup.UpdateIntentReceiver` | `true` | `com.google.android.partnersetup.intent.UPDATE_CLIENT_ID` |
| `com.google.android.partnersetup.GservicesChangedReceiver` | `true` | `com.google.gservices.intent.action.GSERVICES_CHANGED` |
| `com.google.android.partnersetup.PhenotypeBroadcastReceiver` | `true` | — |
| `com.google.android.partnersetup.RlzPingBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.google.gservices.intent.action.GSERVICES_CHANGED` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.partnersetup.RlzProvider` | `true` | — |
| `com.google.android.partnersetup.RlzAppProvider` | `true` | — |

### Custom Permissions Declared

- `com.google.android.partnersetup.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.partnersetup.GooglePartnerSetupApplication`
- `com.google.android.partnersetup.permission.ACCESS_PROVIDER`
- `com.google.android.partnersetup.permission.UPDATE_CLIENT_ID`
- `com.google.android.partnersetup.permission.WRITE_APP_PROVIDER`

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced Sysfs / Vendor / Proc Paths

- `/vendor/etc/rlz_brandcode_map.xml`

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.partnersetup.rlzappprovider`
- `content://com.google.android.partnersetup.rlzappprovider/app_installs`
- `content://com.google.android.partnersetup.rlzprovider/apps`
- `content://com.google.android.partnersetup.rlzprovider/events`
- `content://com.google.android.partnersetup.rlzprovider/pings`
- `content://com.google.settings/partner`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`7` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.1 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_partnersetup_package_metadata.binarypb` (`0.0 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

