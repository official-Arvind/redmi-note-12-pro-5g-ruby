# Deep Reverse Engineering Analysis: `com.xiaomi.xmsf`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.xmsf` |
| **Label** | `Xiaomi service framework` |
| **APK Path** | `/data/app/~~pEdFNTqZq6cLdBrB9tfNUg==/com.xiaomi.xmsf-fk-sYaFcwbgL61BcAECOWQ==/base.apk` |
| **APK Size** | `2.60 MB` (`2,726,143` bytes) |
| **SHA-256** | `3e7abb632de88896358d72ef306a844d859cac46d75c87b4d96f755ad55e1dcb` |
| **Version** | `6.2.67-G` (code `60002067`) |
| **SDK** | min `N/A` / target `36` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,130` | **Methods**: `24,688` | **Fields**: `12,370` | **Strings**: `25,347`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `343` |
| `kotlinx.coroutines.flow` | `296` |
| `m6` | `201` |
| `kotlinx.coroutines` | `181` |
| `com.google.gson.internal` | `138` |
| `h1` | `125` |
| `kotlinx.coroutines.channels` | `125` |
| `org.apache.log4j.lf5` | `94` |
| `b2` | `84` |
| `retrofit2` | `83` |
| `androidx.datastore.preferences.protobuf` | `81` |
| `kotlinx.coroutines.internal` | `79` |
| `x4` | `64` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `e3` | `53` |
| `com.google.gson` | `45` |
| `v7` | `42` |
| `org.apache.log4j` | `42` |
| `q` | `37` |
| `org.apache.log4j.pattern` | `37` |
| `o` | `35` |
| `org.apache.log4j.helpers` | `33` |
| `c8` | `32` |
| `kotlinx.coroutines.debug.internal` | `31` |
| `kotlinx.coroutines.selects` | `31` |
| `z1` | `28` |
| `androidx.fragment.app` | `26` |
| `i8` | `25` |
| `n5` | `25` |
| `retrofit2.http` | `25` |
| `kotlin.jvm.internal` | `24` |
| `org.apache.log4j.spi` | `24` |
| `w3` | `24` |
| `l7` | `23` |
| `f0` | `23` |

### AIDL / Binder IPC Stubs

- `android.app.IMiuiActivityObserver$Stub`
- `android.app.IMiuiActivityObserver$Stub$Proxy`
- `android.app.IProcessObserver$Stub`
- `android.app.IProcessObserver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `15` | **Receivers**: `8` | **Providers**: `8`
- **Uses Permissions**: `72` | **Custom Permissions**: `12` | **Shared Libraries**: `5`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.xmsf.payment.PaymentInterceptDialogActivity` | `false` | — |
| `com.xiaomi.xmsf.payment.PaymentInterceptDebugActivity` | `false` | — |
| `com.xiaomi.xmsf.PrivacyChangeActivity` | `false` | — |

### Services (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.xmsf.push.service.HttpService` | `true` | — |
| `com.xiaomi.xmsf.push.service.StatService` | `true` | — |
| `com.xiaomi.xmsf.push.service.XMPushService` | `true` | — |
| `com.xiaomi.push.service.XMPushService` | `true` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `com.xiaomi.xmsf.push.service.MiuiPushActivateService` | `true` | — |
| `com.xiaomi.xmsf.sync.BindMiCloudPushService` | `true` | — |
| `com.xiaomi.xmsf.push.service.notificationcollection.NotificationListener` | `true` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.xmsf.push.service.receivers.NotificationEventReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.xiaomi.xmsf.push.service.receivers.MiuiPushMessageReceiver` | `true` | — |
| `com.xiaomi.xmsf.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.category.HOME` |
| `com.xiaomi.xmsf.PrivacyNotifDeleteReceiver` | `true` | — |
| `com.xiaomi.xmsf.receiver.RegionChangeReceiver` | `true` | `miui.intent.action.MIUI_REGION_CHANGED` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `com.xiaomi.push.providers.TrafficProvider` | `true` | — |
| `com.xiaomi.xmsf.push.service.log.XmsfProvider` | `true` | — |
| `com.xiaomi.xmsf.push.service.log.LogProvider` | `true` | — |
| `com.xiaomi.xmsf.provider.MiCloudSettingsProvider` | `true` | — |
| `com.xiaomi.xmsf.pushcontrol.PushControlProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.xiaomi.mipicks.permission.NEW_USER_TIMESTAMP`
- `com.xiaomi.permission.ACTIVATE_SIM`
- `com.xiaomi.xmsf.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.xmsf.permission.INTELLIGENT_HB`
- `com.xiaomi.xmsf.permission.LOG_PROVIDER`
- `com.xiaomi.xmsf.permission.MIPUSH_RECEIVE`
- `com.xiaomi.xmsf.permission.NEW_USER_STRATEGY_BROADCAST`
- `com.xiaomi.xmsf.permission.NOTIFICATION_ACTIVE`
- `com.xiaomi.xmsf.permission.READ_XMSF_LOG`
- `com.xiaomi.xmsf.permission.USE_XMSF_TRAFFIC`
- `com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD`
- `miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `com.google.android.gms.version`
- `com.miui.core`
- `com.miui.system`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.country`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `ro.miui.build.region`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.country.region`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.vendor.oplus.regionmark`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.micloudsdk.provider.MiCloudSettingsProvider`
- `content://com.xiaomi.mipicks.NEW_USER_TIMESTAMP/timestamps`
- `content://com.xiaomi.push.providers.TrafficProvider/traffic`
- `content://com.xiaomi.xmsf.log/log/`
- `content://com.xiaomi.xmsf.pushcontrol.PushControlProvider/control`
- `content://statusbar.notification`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.xiaomi.action.ACTIVATE_STATUS_CHANGED`
- `com.xiaomi.action.MICLOUD_SIM_STATE_CHANGED`
- `com.xiaomi.simactivate.service.action.BIND`
- `com.xiaomi.xmsf.action.NEW_USER_STRATEGY_BROADCAST`
- `miui.action.CLOUD_BACKUP_SETTINGS`
- `miui.action.CLOUD_RESTORE_SETTINGS`
- `miui.intent.action.NETWORK_BLOCKED`
- `miui.intent.action.NETWORK_CONNECTED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`4` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.1 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)
- `assets/en_US/diagnosisDetail.html` (`1.4 KB`)
- `assets/zh_CN/diagnosisDetail.html` (`1.3 KB`)

