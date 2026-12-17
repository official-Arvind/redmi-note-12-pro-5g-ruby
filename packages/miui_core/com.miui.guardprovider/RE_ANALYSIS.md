# Deep Reverse Engineering Analysis: `com.miui.guardprovider`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.guardprovider` |
| **Label** | `System security components` |
| **APK Path** | `/data/app/~~3oStey7u0Aj2WB6eTG4IaQ==/com.miui.guardprovider-YnPvDnW7qa2GMSV2ze0mXQ==/base.apk` |
| **APK Size** | `4.35 MB` (`4,557,144` bytes) |
| **SHA-256** | `ac32f0595d441ca921201cf634ba27df7ea6197b806400580151de83a9c112ec` |
| **Version** | `3.0.1-20260708.1` (code `301`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,122` | **Methods**: `43,269` | **Fields**: `15,893` | **Strings**: `23,256`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `889` |
| `com.miui.guardprovider.sdk` | `329` |
| `v2` | `171` |
| `A0` | `162` |
| `androidx.datastore.preferences.protobuf` | `140` |
| `x3` | `128` |
| `N3` | `128` |
| `B2` | `108` |
| `a3` | `104` |
| `v4` | `88` |
| `com.google.gson.internal` | `86` |
| `c4` | `84` |
| `X2` | `79` |
| `B1` | `77` |
| `s` | `77` |
| `E2` | `76` |
| `K2` | `74` |
| `Y0` | `73` |
| `Y2` | `70` |
| `l0` | `70` |
| `t3` | `68` |
| `T2` | `68` |
| `com.miui.guardprovider.server` | `68` |
| `h3` | `67` |
| `y0` | `66` |
| `P2` | `65` |
| `Z1` | `58` |
| `Q` | `58` |
| `v3` | `58` |
| `Q3` | `56` |
| `d1` | `56` |
| `i3` | `52` |
| `k4` | `51` |
| `E3` | `49` |
| `S3` | `49` |

### AIDL / Binder IPC Stubs

- `android.os.ICancellationSignal$Stub`
- `android.os.ICancellationSignal$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `9` | **Receivers**: `3` | **Providers**: `4`
- **Uses Permissions**: `20` | **Custom Permissions**: `3` | **Shared Libraries**: `2`

### Services (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.guardprovider.manager.SecurityService` | `true` | `com.miui.guardprovider.action.antivirusservice`, `com.miui.guardprovider.action.urlscan` |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.miui.guardprovider.server.VirusScanService` | `true` | `com.miui.guardprovider.action.antivirusservice_NG` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.guardprovider.GuardProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `com.miui.guardprovider.server.db.VirusScanContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.guardprovider.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.guardprovider.permission.Guard_Provider`
- `com.miui.guardprovider.permission.VirusScanNG`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `com.google.android.gms.version`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.sc_allow_conn`
- `ro.miui.customized.region`
- `ro.product.device`
- `ro.product.mod_device`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.riskyapp.riskyappprovider/risk_app_app_name`
- `content://guard/virus`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.guardprovider.action.antivirusservice`
- `com.miui.guardprovider.action.urlscan`
- `miui.intent.action.TRACK_ANTIVURS_DATA`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libflamingo.so` | `2.11 MB` |

### Bundled Assets (`3` total, top 40 shown)

- `assets/PublicSuffixDatabase.list` (`129.6 KB`)
- `assets/dexopt/baseline.prof` (`2.6 KB`)
- `assets/dexopt/baseline.profm` (`0.4 KB`)

