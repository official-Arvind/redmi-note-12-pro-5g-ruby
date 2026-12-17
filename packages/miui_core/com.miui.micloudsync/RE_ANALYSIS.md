# Deep Reverse Engineering Analysis: `com.miui.micloudsync`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.micloudsync` |
| **Label** | `MiCloudSync` |
| **APK Path** | `/product/app/MIUIMiCloudSync/MIUIMiCloudSync.apk` |
| **APK Size** | `1.15 MB` (`1,201,189` bytes) |
| **SHA-256** | `8663838a0c88269cbcd2ca345c654f2eec81aad962a7c9b3739cd1514942f78c` |
| **Version** | `1.12.0.1.15` (code `112000115`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `com.miui.cloudservice` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `885` | **Methods**: `6,657` | **Fields**: `2,344` | **Strings**: `7,505`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `y` | `58` |
| `android.support.v4.media` | `50` |
| `x` | `41` |
| `n` | `37` |
| `com.miui.micloudsync.miprofile` | `33` |
| `v` | `32` |
| `c1` | `23` |
| `h1` | `23` |
| `g0` | `22` |
| `h` | `22` |
| `androidx.core.app` | `21` |
| `micloud.compat.independent.request` | `21` |
| `u0` | `20` |
| `n0` | `19` |
| `j0` | `17` |
| `m` | `17` |
| `z0` | `17` |
| `a1` | `16` |
| `micloud.compat.v18.backup` | `16` |
| `k` | `15` |
| `r1` | `15` |
| `l` | `14` |
| `y0` | `14` |
| `q0` | `13` |
| `g` | `11` |
| `i` | `11` |
| `micloud.compat.v18.finddevice` | `11` |
| `b` | `10` |
| `e0` | `10` |
| `j` | `10` |
| `o` | `9` |
| `d0` | `8` |
| `e1` | `8` |
| `k1` | `8` |
| `r0` | `8` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `11` | **Receivers**: `5` | **Providers**: `4`
- **Uses Permissions**: `39` | **Custom Permissions**: `0` | **Shared Libraries**: `7`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.micloudsync.MonkeyActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.MONKEY` |

### Services (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.micloudsync.antispam.AntiSpamSyncService` | `true` | — |
| `com.miui.micloudsync.calendar.CalendarSyncService` | `true` | — |
| `com.miui.micloudsync.contacts.ContactsSyncService` | `true` | — |
| `com.miui.micloudsync.calllog.CallLogSyncService` | `true` | — |
| `com.miui.micloudsync.miprofile.MiProfileService` | `true` | — |
| `com.miui.micloudsync.personalAssistant.AssistantSyncService` | `true` | — |
| `com.miui.micloudsync.wifi.WifiSyncService` | `true` | — |
| `com.miui.micloudsync.clipboard.ClipboardService` | `implicit` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.miui.micloudsync.mms.MmsSmsSyncService` | `true` | — |

### Broadcast Receivers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.micloudsync.miprofile.MiProfileReceiver` | `true` | `com.miui.cloudservice.miprofile.action.DELETE` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.miui.micloudsync.push.PushReceiver` | `true` | — |
| `com.miui.micloudsync.push.PushServiceStartedReceiver` | `true` | — |
| `com.miui.micloudsync.sync.AccountChangedReceiver` | `true` | `android.intent.category.DEFAULT` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.micloudsync.provider.LazyFileProvider` | `false` | — |
| `com.miui.micloudsync.push.MicloudPushProviderImpl` | `implicit` | — |
| `miui.cloud.common.DumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Shared & Native Library Dependencies

- `com.miui.bugreport.LOG_DIR`
- `com.miui.system`
- `micloud-sdk`
- `miui.supportGetPermissionState`
- `miui.supportRequiredModifiable`
- `org.apache.http.legacy`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.ui.version.code`
- `ro.product.marketname`

### ContentProvider URIs

- `content://b2c-address`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.input.provider`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.micloud/sync_settings`
- `content://favorite/record`
- `content://favorite/shopping`
- `content://miui.phrase/phrase/synced`
- `content://miui.phrase/phrase/unsynced`
- `content://miui.yellowpage/antispam_number_view`
- `content://personal_assistant/cloudservice`
- `content://rms`
- `content://rms/rms_log`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.miui.cloudservice.miprofile.action.DELETE`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.action.DATA_IN_TRANSFER`
- `com.xiaomi.action.PRIVACY_DENIED`
- `miui.intent.action.MICLOUD_NETWORK_AVAILABILITY_CHANGED`

