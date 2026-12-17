# Deep Reverse Engineering Analysis: `com.miui.analytics`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.analytics` |
| **Label** | `Analytics` |
| **APK Path** | `/data/app/~~zm_G-ofl2UJk15pVOOqIkA==/com.miui.analytics-nNk9PqVQ4MGSN1ZfioGLlQ==/base.apk` |
| **APK Size** | `513.3 KB` (`525,597` bytes) |
| **SHA-256** | `a3656199f013e2f68bc20022f941122a13ce99e33c5df1cef054c9267189d73f` |
| **Version** | `6.33.0` (code `2026091500`) |
| **SDK** | min `N/A` / target `36` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `811` | **Methods**: `4,922` | **Fields**: `2,216` | **Strings**: `8,073`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `a.b.a.e` | `257` |
| `a.b.a.c` | `114` |
| `a.b.a.g` | `63` |
| `a.b.a.f` | `47` |
| `b` | `46` |
| `com.miui.analytics` | `37` |
| `b.g0.j` | `36` |
| `a.b.a.d` | `33` |
| `c` | `29` |
| `com.miui.analytics.internal` | `22` |
| `com.miui.analytics.onetrack` | `18` |
| `com.xiaomi.security.devicecredential` | `17` |
| `b.g0.g` | `15` |
| `b.g0.h` | `10` |
| `b.g0.k` | `10` |
| `b.g0.i` | `8` |
| `b.g0` | `5` |
| `b.g0.f` | `5` |
| `b.g0.m` | `5` |
| `a.b.a.h` | `4` |
| `com.miui.analytics.tz` | `4` |
| `a.b.a.a` | `3` |
| `a.b.a.b` | `3` |
| `android.app.usage` | `3` |
| `d.a.a.a` | `3` |
| `okhttp3.internal.http2` | `3` |
| `okhttp3` | `2` |
| `okio` | `2` |
| `a.a.a.a` | `1` |
| `androidx.annotation` | `1` |
| `b.g0.l` | `1` |
| `com.miui.analytics.log` | `1` |
| `com.miui.bugreport.logprovider` | `1` |
| `okhttp3.internal.connection` | `1` |
| `okhttp3.internal.publicsuffix` | `1` |

### AIDL / Binder IPC Stubs

- `com.miui.analytics.ICore$Stub`
- `com.miui.analytics.ICore$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.analytics.ITrackBinder$Stub`
- `com.miui.analytics.ITrackBinder$Stub$Proxy`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `7` | **Receivers**: `2` | **Providers**: `3`
- **Uses Permissions**: `43` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Services (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.analytics.AnalyticsService` | `true` | `com.miui.action.ANALYTICS_SERVICE` |
| `com.miui.analytics.onetrack.OneTrackService` | `true` | `com.miui.action.ONETRACK_SERVICE` |
| `com.miui.analytics.onetrack.TrackService` | `true` | `onetrack.action.TRACK_EVENT` |
| `com.miui.analytics.EventService` | `true` | — |
| `com.miui.analytics.internal.WakeupService` | `implicit` | — |
| `com.miui.analytics.AppenderService` | `true` | `miui.intent.action.analytics.ANALYTICS_DOWNLOAD`, `android.intent.action.PACKAGE_FIRST_LAUNCH`, `miui.intent.action.analytics.APPEND_USAGE` |
| `com.miui.analytics.internal.JobSchedulerService` | `implicit` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.analytics.AnalyticsReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.ACTION_SHUTDOWN`, `android.provision.action.PROVISION_COMPLETE` |
| `com.miui.analytics.internal.ApkReceiver` | `true` | `miui.intent.action.PACKAGE_FIRST_LAUNCH` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.analytics.AnalyticsProvider` | `true` | — |
| `com.miui.analytics.onetrack.db.OneTrackProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.miui.analytics.onetrack.TRACK_EVENT`
- `com.miui.analytics.permission.REPORT_HYBRID_STATE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.cota.carrier`
- `persist.sys.language`
- `persist.sys.modem`
- `persist.sys.multi_display_type`
- `persist.sys.xms.version`
- `ro.miui.business.version`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.model.real`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`

### ContentProvider URIs

- `content://com.google.settings/partner`
- `content://com.miui.micloud`
- `content://com.miui.securitycenter.provider`
- `content://com.xiaomi.finddevice.provider`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SIM_STATE_CHANGED`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.analytics.intent.DEBUG_OFF`
- `com.xiaomi.analytics.intent.DEBUG_ON`
- `com.xiaomi.analytics.intent.EXPIRE_POLICY_CONFIG`
- `com.xiaomi.analytics.intent.STAGING_OFF`
- `com.xiaomi.analytics.intent.STAGING_ON`
- `com.xiaomi.analytics.intent.USAGE_HELPER_DEBUG_OFF`
- `com.xiaomi.analytics.intent.USAGE_HELPER_DEBUG_ON`
- `com.xiaomi.finddevice.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `miui.intent.action.PACKAGE_FIRST_LAUNCH`
- `miui.intent.action.POWER_SAVE_MODE_CHANGED`
- `miui.intent.action.ad.AAID_RESET`
- `miui.intent.action.analytics.ANALYTICS_DOWNLOAD`
- `miui.intent.action.analytics.REPORT_HYBRID_STATE`
- `miui.intent.action.oaid_changed`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`4`)

- `res/xml/default_log_paths.xml` (`300` B)
- `res/xml/log_paths.xml` (`428` B)
- `res/xml/network_security_config.xml` (`264` B)
- `res/xml/remote_config_defaults.xml` (`3552` B)

