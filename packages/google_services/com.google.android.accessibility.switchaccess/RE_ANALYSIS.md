# Deep Reverse Engineering Analysis: `com.google.android.accessibility.switchaccess`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.accessibility.switchaccess` |
| **Label** | `Switch Access` |
| **APK Path** | `/data/app/~~tdGK5j8OBDv9uxHNsGMT9A==/com.google.android.accessibility.switchaccess-kFdZBAEc5LIeXVJd4mflHg==/base.apk` |
| **APK Size** | `12.91 MB` (`13,537,710` bytes) |
| **SHA-256** | `cdbcfaff2dd6592456fb64a7f4e2cb8c306cc8cee36539891e47338e1dbac1cc` |
| **Version** | `1.17.0.892789133` (code `827`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `5,430` | **Methods**: `38,610` | **Fields**: `18,962` | **Strings**: `39,807`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.libraries` | `550` |
| `com.google.android.accessibility` | `499` |
| `com.google.android.gms` | `354` |
| `androidx.camera.camera2.pipe` | `274` |
| `com.google.android.material` | `240` |
| `android.support.v7.widget` | `168` |
| `androidx.camera.core.impl` | `153` |
| `androidx.camera.camera2.impl` | `118` |
| `com.google.common.flogger` | `113` |
| `com.google.protobuf` | `106` |
| `kotlinx.coroutines` | `101` |
| `com.google.gson.internal` | `100` |
| `androidx.camera.core` | `94` |
| `androidx.core.view` | `93` |
| `androidx.camera.camera2.compat` | `90` |
| `com.google.common.util` | `79` |
| `com.google.android.play` | `76` |
| `com.google.common.collect` | `76` |
| `android.support.v4.app` | `75` |
| `j$.util.stream` | `73` |
| `logs.proto.wireless.performance` | `65` |
| `androidx.preference` | `57` |
| `j$.util` | `52` |
| `androidx.lifecycle` | `51` |
| `androidx.transition` | `47` |
| `googledata.experiments.mobile.primes_android` | `47` |
| `android.support.v7.view` | `46` |
| `android.support.v7.app` | `45` |
| `kotlinx.coroutines.flow` | `45` |
| `androidx.camera.core.processing` | `42` |
| `androidx.camera.camera2.adapter` | `42` |
| `kotlinx.coroutines.internal` | `41` |
| `com.google.apps.tiktok` | `39` |
| `com.android.settingslib.widget` | `38` |
| `j$.time.chrono` | `36` |

### AIDL / Binder IPC Stubs

- `androidx.core.os.IResultReceiver$Stub`
- `androidx.core.os.IResultReceiver$Stub$Proxy`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks$Stub`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerService$Stub$Proxy`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub$Proxy`
- `com.google.android.gms.common.internal.ICertData$Stub`
- `com.google.android.gms.common.internal.ICertData$Stub$Proxy`
- `com.google.android.gms.common.internal.IGmsCallbacks$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub$Proxy`
- `com.google.android.gms.common.internal.IGoogleCertificatesApi$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientNotificationTelemetryService$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientTelemetryService$Stub$Proxy`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub$Proxy`
- `com.google.android.gms.dynamite.IDynamiteLoader$Stub$Proxy`
- `com.google.android.gms.dynamite.IDynamiteLoaderV2$Stub$Proxy`
- `com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks$Stub`
- `com.google.android.gms.googlehelp.internal.common.IGoogleHelpService$Stub$Proxy`
- `com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeService$Stub$Proxy`
- `com.google.android.gms.signin.internal.ISignInCallbacks$Stub`
- `com.google.android.gms.signin.internal.ISignInService$Stub$Proxy`
- `com.google.android.gms.usagereporting.internal.IUsageReportingCallbacks$Stub`
- `com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener$Stub`
- `com.google.android.gms.usagereporting.internal.IUsageReportingService$Stub$Proxy`
- `com.google.android.play.core.splitinstall.protocol.ISplitInstallService$Stub$Proxy`
- `com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback$Stub`
- `org.joda.time.DateTimeZone$Stub`
- `org.joda.time.chrono.ISOChronology$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `10` | **Services**: `4` | **Receivers**: `4` | **Providers**: `1`
- **Uses Permissions**: `21` | **Custom Permissions**: `2` | **Shared Libraries**: `2`

### Activities (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.accessibility.switchaccess.LaunchActivity` | `true` | `android.intent.category.INFO`, `android.intent.action.MAIN` |
| `com.google.android.accessibility.switchaccess.preferences.activity.SwitchAccessPreferenceActivity` | `true` | `com.android.settings.action.CAMERA_SWITCH_SETTINGS` |
| `com.google.android.accessibility.switchaccess.setupwizard.activity.SetupWizardActivity` | `implicit` | — |
| `com.google.android.accessibility.switchaccess.migration.MigrationDialogActivity` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.accessibility.utils.toswebactivity.TosWebActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.switchaccess.SwitchAccessService` | `true` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.accessibility.switchaccess.systemsettings.search.SwitchAccessSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |

### Custom Permissions Declared

- `com.android.switchaccess.SwitchAccessApplication`
- `com.google.android.accessibility.switchaccess.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.TTS_SERVICE`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`6` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.3 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8624` B)

