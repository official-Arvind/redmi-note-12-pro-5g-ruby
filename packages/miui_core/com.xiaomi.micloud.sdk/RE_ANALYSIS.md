# Deep Reverse Engineering Analysis: `com.xiaomi.micloud.sdk`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.micloud.sdk` |
| **APK Path** | `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk` |
| **APK Size** | `260.5 KB` (`266,725` bytes) |
| **SHA-256** | `6a2d2b3ec35ffdf0e650fdab971836702408f6995c0dd4819703697a2f79ca8a` |
| **Version** | `2.0.0.0` (code `20`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `305` | **Methods**: `1,951` | **Fields**: `959` | **Strings**: `3,576`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `miui.cloud.finddevice` | `58` |
| `miui.cloud.provider` | `52` |
| `com.xiaomi.accountsdk.activate` | `50` |
| `miui.cloud.app.backup` | `26` |
| `com.xiaomi.settingsdk.backup` | `20` |
| `com.xiaomi.micloudsdk.utils` | `13` |
| `miui.cloud.sync.providers` | `13` |
| `miui.cloud.app` | `10` |
| `miui.cloud.content` | `9` |
| `miui.cloud.push` | `8` |
| `com.xiaomi.micloud.sdk` | `5` |
| `com.xiaomi.micloudsdk.sync` | `5` |
| `com.xiaomi.micloudsdk.provider` | `4` |
| `miui.cloud.os` | `4` |
| `miui.cloud.telephony` | `4` |
| `miui.cloud.util` | `4` |
| `miui.cloud` | `3` |
| `miui.cloud.sync` | `3` |
| `miui.cloud.helper` | `2` |
| `miui.cloud.stat` | `2` |
| `miui.cloud.system` | `2` |
| `com.xiaomi.micloudsdk` | `1` |
| `com.xiaomi.micloudsdk.os` | `1` |
| `miui.cloud.accounts` | `1` |
| `miui.cloud.hybrid` | `1` |
| `miui.cloud.net` | `1` |
| `miui.cloud.preference` | `1` |
| `miui.cloud.sync.data` | `1` |
| `miui.cloud.view` | `1` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.accountsdk.activate.IActivateService$Stub`
- `com.xiaomi.accountsdk.activate.IActivateService$Stub$Proxy`
- `com.xiaomi.accountsdk.activate.IActivateServiceResponse$Stub`
- `com.xiaomi.accountsdk.activate.IActivateServiceResponse$Stub$Proxy`
- `com.xiaomi.accountsdk.activate.legacy.IDataMigrationInService$Stub`
- `com.xiaomi.accountsdk.activate.legacy.IDataMigrationInService$Stub$Proxy`
- `com.xiaomi.accountsdk.activate.legacy.IDataMigrationOutService$Stub`
- `com.xiaomi.accountsdk.activate.legacy.IDataMigrationOutService$Stub$Proxy`
- `com.xiaomi.micloudsdk.sync.IMiCloudPushService$Stub`
- `com.xiaomi.micloudsdk.sync.IMiCloudPushService$Stub$Proxy`
- `com.xiaomi.settingsdk.backup.IBackupRestoreSettings$Stub`
- `com.xiaomi.settingsdk.backup.IBackupRestoreSettings$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceInfoCallback$Stub`
- `miui.cloud.finddevice.IFindDeviceInfoCallback$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceInfoWithLockMessageCallback$Stub`
- `miui.cloud.finddevice.IFindDeviceInfoWithLockMessageCallback$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceOperationResultCallback$Stub`
- `miui.cloud.finddevice.IFindDeviceOperationResultCallback$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceStatusManager$Stub`
- `miui.cloud.finddevice.IFindDeviceStatusManager$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceStatusManagerAsync$Stub`
- `miui.cloud.finddevice.IFindDeviceStatusManagerAsync$Stub$Proxy`
- `miui.cloud.push.ISecurityContextManager$Stub`
- `miui.cloud.push.ISecurityContextManager$Stub$Proxy`
- `miui.cloud.push.ISecurityContextManagerUpdateResultCallback$Stub`
- `miui.cloud.push.ISecurityContextManagerUpdateResultCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `0` | **Custom Permissions**: `4` | **Shared Libraries**: `1`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.micloudsdk.provider.MiCloudSettingsProvider` | `true` | — |

### Custom Permissions Declared

- `com.miui.cloudservice.permission.FIND_DEVICE`
- `com.miui.sdk.manifest`
- `com.xiaomi.micloudsdk.SdkApplication`
- `com.xiaomi.permission.CLOUD_MANAGER`

### Shared & Native Library Dependencies

- `com.miui.system`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.ui.version.code`

### ContentProvider URIs

- `content://com.android.quicksearchbox.cloud`
- `content://com.miui.browser`
- `content://com.miui.cloudservice.StatProvider/internal`
- `content://com.miui.cloudservice.StatProvider/open_switch_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.SyncSettingStatusProvider`
- `content://com.miui.gallery.cloud.provider`
- `content://com.miui.gallery.open_api/secret_album`
- `content://com.miui.micloud/sync_pause`
- `content://com.miui.micloud/sync_pause_except`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.player.cloud`
- `content://com.xiaomi.finddevice.provider`
- `content://com.xiaomi.micloudsdk.provider.MiCloudSettingsProvider`
- `content://com.xiaomi.xmsf.provider.MiCloudSettingsProvider`
- `content://favorite/record`
- `content://mms`
- `content://personal_assistant`
- `content://personal_assistant/cloudservice`
- `content://rms/rms_log`
- `content://sms`
- `content://wifi/wifi`
- `content://wifi/wifi_share`
- `content://wifi/wifi_sync`

### Framework / Broadcast Actions

- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.XIAOMI_ACTIVATE_PHONE`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.action.ACTION_SET_ACTIVATE_PROGRESS_CALLBACK`
- `com.xiaomi.action.ACTIVATE_DATA_MIGRATION_IN`
- `com.xiaomi.action.ACTIVATE_DATA_MIGRATION_OUT`
- `com.xiaomi.action.ACTIVATE_STATUS_CHANGED`
- `com.xiaomi.action.ACTIVATION_SMS_RECEIVED`
- `com.xiaomi.action.CN_PRIVACY_DENIED`
- `com.xiaomi.action.DATA_IN_TRANSFER`
- `com.xiaomi.action.DISABLE_FIND_DEVICE`
- `com.xiaomi.action.ENABLE_FIND_DEVICE`
- `com.xiaomi.action.ENABLE_FIND_DEVICE_COMPLETED`
- `com.xiaomi.action.FIND_DEVICE_STATUS_CHANGED`
- `com.xiaomi.action.MICLOUD_FIND_DEVICE_GUIDE`
- `com.xiaomi.action.MICLOUD_INFO_SETTINGS`
- `com.xiaomi.action.MICLOUD_MAIN`
- `com.xiaomi.action.MICLOUD_MEMBER`
- `com.xiaomi.action.MICLOUD_SIM_STATE_CHANGED`
- `com.xiaomi.action.MICLOUD_STAT`
- `com.xiaomi.action.MICLOUD_WIPE_DATA_CONFIRM`
- `com.xiaomi.action.PRIVACY_DENIED`
- `com.xiaomi.action.PROMPT_ACTIVATE_SIM`
- `com.xiaomi.action.SYNC_RESUME`
- `com.xiaomi.action.WARN_INVALID_DEVICE_ID`
- `com.xiaomi.finddevice.action.LAST_STATUS_CHANGED`
- `com.xiaomi.simactivate.service.action.BIND`
- `miui.action.CLOUD_BACKUP_SETTINGS`
- `miui.action.CLOUD_RESTORE_SETTINGS`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/miui_manifest.xml` (`368` B)

