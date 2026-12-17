# Deep Reverse Engineering Analysis: `com.google.android.ondevicepersonalization.services`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.ondevicepersonalization.services` |
| **APK Path** | `/apex/com.android.ondevicepersonalization/priv-app/OnDevicePersonalizationGoogle@351525000/OnDevicePersonalizationGoogle.apk` |
| **APK Size** | `2.03 MB` (`2,129,041` bytes) |
| **SHA-256** | `5b6f97a070755a13a2f48a90378af33ac72bfc42b46cc27f6bb3059955124d05` |
| **Version** | `15` (code `360499999`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,441` | **Methods**: `14,986` | **Fields**: `5,282` | **Strings**: `15,045`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.libraries` | `516` |
| `com.android.ondevicepersonalization.services` | `316` |
| `com.google.protobuf` | `161` |
| `org.apache.velocity.runtime` | `155` |
| `org.apache.velocity.util` | `126` |
| `com.google.mobiledatadownload` | `118` |
| `com.google.common.util` | `117` |
| `com.android.libraries.pcc` | `106` |
| `com.google.common.collect` | `80` |
| `com.android.adservices.shared` | `74` |
| `com.android.ondevicepersonalization.libraries` | `63` |
| `com.google.android.downloader` | `61` |
| `com.google.mobiledatadownload.internal` | `55` |
| `com.google.common.base` | `46` |
| `kotlin.collections` | `40` |
| `com.android.odp.module` | `33` |
| `androidx.profileinstaller` | `29` |
| `kotlin.jvm.functions` | `23` |
| `com.google.internal.federatedcompute` | `23` |
| `com.google.ondevicepersonalization.federatedcompute` | `21` |
| `kotlin.text` | `21` |
| `org.apache.commons.lang3` | `21` |
| `org.tensorflow.lite` | `21` |
| `org.slf4j.helpers` | `20` |
| `androidx.concurrent.futures` | `17` |
| `com.google.common.hash` | `14` |
| `kotlin.jvm.internal` | `11` |
| `kotlin.sequences` | `11` |
| `org.apache.velocity.app` | `8` |
| `com.google.flatbuffers` | `8` |
| `kotlin.ranges` | `8` |
| `org.apache.velocity.exception` | `8` |
| `com.google.common.io` | `7` |
| `org.apache.velocity.context` | `7` |
| `org.slf4j` | `7` |

### AIDL / Binder IPC Stubs

- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginCallback$Stub`
- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginCallback$Stub$Proxy`
- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginExecutorService$Stub`
- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginExecutorService$Stub$Proxy`
- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginStateCallback$Stub`
- `com.android.ondevicepersonalization.libraries.plugin.internal.IPluginStateCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `13` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `10` | **Custom Permissions**: `4` | **Shared Libraries**: `0`

### Services (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.ondevicepersonalization.services.OnDevicePersonalizationManagingServiceImpl` | `true` | — |
| `com.android.ondevicepersonalization.services.OnDevicePersonalizationDebugServiceImpl` | `true` | — |
| `com.android.ondevicepersonalization.services.sharedlibrary.spe.OdpJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.download.OnDevicePersonalizationDownloadProcessingJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.maintenance.OnDevicePersonalizationMaintenanceJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.data.user.UserDataCollectionJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.download.mdd.MddJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.reset.ResetDataJobService` | `false` | — |
| `com.android.ondevicepersonalization.services.data.errors.AggregateErrorDataReportingService` | `false` | — |
| `com.android.ondevicepersonalization.libraries.plugin.internal.PluginExecutorService` | `false` | — |
| `com.android.ondevicepersonalization.services.federatedcompute.OdpExampleStoreService` | `true` | — |
| `com.android.ondevicepersonalization.services.federatedcompute.OdpResultHandlingService` | `true` | — |
| `com.android.ondevicepersonalization.services.inference.IsolatedModelService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.ondevicepersonalization.services.OnDevicePersonalizationBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.ondevicepersonalization.ACCESS_SYSTEM_SERVER_SERVICE`
- `android.permission.ondevicepersonalization.MODIFY_ONDEVICEPERSONALIZATION_STATE`
- `android.permission.ondevicepersonalization.NOTIFY_MEASUREMENT_EVENT`
- `com.android.ondevicepersonalization.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`85.3 KB`)

