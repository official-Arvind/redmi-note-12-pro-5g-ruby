# Deep Reverse Engineering Analysis: `com.google.android.federatedcompute`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.federatedcompute` |
| **APK Path** | `/apex/com.android.ondevicepersonalization/app/FederatedComputeGoogle@351525000/FederatedComputeGoogle.apk` |
| **APK Size** | `420.3 KB` (`430,355` bytes) |
| **SHA-256** | `8b6071621ca91f5ea978575ba18a916c06b5cba77865b3b261e30f3154ff7aac` |
| **Version** | `15` (code `360499999`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `835` | **Methods**: `5,259` | **Fields**: `2,052` | **Strings**: `5,687`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.federatedcompute.services` | `166` |
| `com.google.protobuf` | `164` |
| `com.google.common.util` | `88` |
| `com.android.adservices.shared` | `74` |
| `com.google.internal.federated` | `62` |
| `com.google.intelligence.fcp` | `57` |
| `com.google.ondevicepersonalization.federatedcompute` | `48` |
| `com.android.odp.module` | `41` |
| `com.google.internal.federatedcompute` | `40` |
| `com.google.common.collect` | `26` |
| `org.tensorflow.framework` | `20` |
| `androidx.concurrent.futures` | `17` |
| `com.google.common.base` | `17` |
| `com.google.flatbuffers` | `6` |
| `tensorflow` | `4` |
| `androidx.annotation` | `1` |
| `com.android.adservices.service` | `1` |
| `com.android.modules.utils` | `1` |
| `com.android.ondevicepersonalization.internal` | `1` |
| `com.google.common.math` | `1` |

### AIDL / Binder IPC Stubs

- `com.android.federatedcompute.services.training.aidl.IIsolatedTrainingService$Stub`
- `com.android.federatedcompute.services.training.aidl.IIsolatedTrainingService$Stub$Proxy`
- `com.android.federatedcompute.services.training.aidl.ITrainingResultCallback$Stub`
- `com.android.federatedcompute.services.training.aidl.ITrainingResultCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `6` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `6` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.federatedcompute.services.FederatedComputeManagingServiceImpl` | `true` | — |
| `com.android.federatedcompute.services.sharedlibrary.spe.FederatedComputeJobService` | `false` | — |
| `com.android.federatedcompute.services.training.FederatedJobService` | `false` | — |
| `com.android.federatedcompute.services.encryption.BackgroundKeyFetchJobService` | `false` | — |
| `com.android.federatedcompute.services.scheduling.DeleteExpiredJobService` | `false` | — |
| `com.android.federatedcompute.services.training.IsolatedTrainingService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.federatedcompute.services.FederatedComputeBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |

### Custom Permissions Declared

- `android.permission.BIND_EXAMPLE_STORE_SERVICE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`83.2 KB`)

