# Deep Reverse Engineering Analysis: `com.android.providers.calendar`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.calendar` |
| **Label** | `Calendar storage` |
| **APK Path** | `/system/priv-app/CalendarProvider/CalendarProvider.apk` |
| **APK Size** | `401.4 KB` (`411,042` bytes) |
| **SHA-256** | `3e9d33a22b82d7e5cb8379eec6aafc03857fdac24eadde299907f09ef8e8dc7c` |
| **Version** | `13.0.1.2` (code `13000102`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.calendar` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `82` | **Methods**: `1,035` | **Fields**: `205` | **Strings**: `2,340`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.calendar` | `41` |
| `com.miui.calendar.util` | `40` |
| `com.android.common.content` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `1` | **Receivers**: `4` | **Providers**: `1`
- **Uses Permissions**: `31` | **Custom Permissions**: `0` | **Shared Libraries**: `2`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `CalendarDebug` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `CalendarDebugActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `CalendarProviderJobService` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `CalendarReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.provision.action.SERVICE_STATEMENT_COMPLETE` |
| `CalendarDebugReceiver` | `true` | `com.miui.core.intent.ACTION_DUMP_CACHED_LOG` |
| `CalendarUpgradeReceiver` | `true` | `android.intent.action.PRE_BOOT_COMPLETED`, `android.provision.action.SERVICE_STATEMENT_COMPLETE` |
| `CalendarProviderBroadcastReceiver` | `true` | `com.android.providers.calendar.intent.CalendarProvider2`, `android.provision.action.SERVICE_STATEMENT_COMPLETE`, `android.intent.action.EVENT_REMINDER` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `CalendarProvider2` | `true` | — |

### Shared & Native Library Dependencies

- `android.test.runner`
- `com.miui.system`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.EVENT_REMINDER`
- `android.intent.action.MAIN`
- `android.intent.action.PRE_BOOT_COMPLETED`
- `android.intent.action.PROVIDER_CHANGED`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `com.miui.core.intent.ACTION_DUMP_CACHED_LOG`
- `com.xiaomi.action.MICLOUD_PRIVACY_DENIED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/provider_paths.xml` (`412` B)
- `res/xml/syncadapter.xml` (`368` B)

