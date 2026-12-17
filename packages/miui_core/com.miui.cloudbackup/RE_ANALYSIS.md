# Deep Reverse Engineering Analysis: `com.miui.cloudbackup`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.cloudbackup` |
| **Label** | `Cloud backup` |
| **APK Path** | `/product/priv-app/MIUICloudBackupGlobal/MIUICloudBackupGlobal.apk` |
| **APK Size** | `7.45 MB` (`7,807,299` bytes) |
| **SHA-256** | `18deaae6b93e567833c1f6f9a774e395d0ca560ad5bbb6f57ea69f5861f9414e` |
| **Version** | `1.12.1.6.25.0` (code `1120106250`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,600` | **Methods**: `33,972` | **Fields**: `16,274` | **Strings**: `20,638`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.cloudbackup.task` | `209` |
| `androidx.appcompat.widget` | `165` |
| `androidx.fragment.app` | `120` |
| `d2` | `119` |
| `androidx.recyclerview.widget` | `116` |
| `androidx.core.view` | `90` |
| `miuix.appcompat.internal.app` | `90` |
| `miuix.appcompat.app` | `85` |
| `androidx.preference` | `84` |
| `j2` | `79` |
| `g4` | `75` |
| `h0` | `68` |
| `o1` | `67` |
| `com.miui.cloudbackup.ui` | `60` |
| `androidx.appcompat.app` | `58` |
| `t1` | `56` |
| `miuix.animation.controller` | `54` |
| `androidx.lifecycle` | `53` |
| `miuix.appcompat.internal.view` | `51` |
| `miuix.preference` | `49` |
| `miuix.animation.internal` | `48` |
| `i1` | `45` |
| `miuix.animation` | `45` |
| `com.miui.cloudbackup.server` | `38` |
| `i6` | `37` |
| `miuix.animation.property` | `37` |
| `miuix.pickerwidget.widget` | `37` |
| `x0` | `37` |
| `com.miui.cloudbackup.infos` | `36` |
| `kotlinx.coroutines.internal` | `34` |
| `miuix.animation.utils` | `34` |
| `androidx.core.widget` | `33` |
| `androidx.appcompat.view.menu` | `32` |
| `h1` | `32` |
| `miuix.animation.physics` | `32` |

### AIDL / Binder IPC Stubs

- `com.miui.analytics.ICore$Stub`
- `com.miui.analytics.ICore$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `8` | **Services**: `10` | **Receivers**: `9` | **Providers**: `4`
- **Uses Permissions**: `55` | **Custom Permissions**: `1` | **Shared Libraries**: `12`

### Activities (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudbackup.ui.SystemRestoreActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudbackup.ui.ManageSpaceActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudbackup.ui.AuthorizationManageActivity` | `implicit` | — |
| `com.miui.cloudbackup.ui.MoreBackupOptionsActivity` | `implicit` | — |
| `com.miui.cloudbackup.ui.ProvisionRestoreActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudbackup.ui.StartBackupProxyActivity` | `false` | — |
| `com.miui.cloudbackup.ui.CloudBackupDetailActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.MONKEY` |
| `com.miui.cloudbackup.ui.AlertDialogActivity` | `implicit` | — |

### Services (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudbackup.service.RestoreService` | `implicit` | — |
| `com.miui.cloudbackup.service.BackupService` | `implicit` | — |
| `com.miui.cloudbackup.service.AutoBackupJobService` | `implicit` | — |
| `com.miui.cloudbackup.cloudcontrol.FetchCloudConfigJobService` | `implicit` | — |
| `com.miui.cloudbackup.service.QuotaWarningNotificationCheckJobService` | `implicit` | — |
| `com.miui.cloudbackup.service.NotBackupNotificationCheckJobService` | `implicit` | — |
| `com.miui.cloudbackup.service.RecommendWeChatBackupCheckJobService` | `implicit` | — |
| `com.miui.cloudbackup.service.AppDataRecordDumpService` | `implicit` | — |
| `com.miui.cloudbackup.service.ReportAutoBackupStatusJobService` | `implicit` | — |
| `com.miui.cloudbackup.miuisettings.SettingsBackupDebugService` | `true` | — |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudbackup.receiver.RestoreControlReceiver` | `true` | `com.miui.home.action.on_delete`, `com.miui.home.action.on_click`, `miui.intent.action.APPLICATION_PROGRESS_QUERY` |
| `com.miui.cloudbackup.receiver.BootCompletedOrLauncherReadyReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.miui.cloudbackup.receiver.MemberStatusUpdateReceiver` | `true` | `com.miui.cloudservice.action.USER_LEVEL_DETAIL` |
| `com.miui.cloudbackup.receiver.AccountChangedReceiver` | `true` | — |
| `com.miui.cloudbackup.receiver.SyncStatusReceiver` | `true` | — |
| `com.miui.cloudbackup.receiver.ApkInstallReceiver` | `implicit` | — |
| `com.miui.cloudbackup.alarm.BackupAlarmUpdatePoster` | `implicit` | — |
| `com.miui.cloudbackup.receiver.CreateShortcutReceiver` | `true` | `com.miui.cloudbackup.action.CREATE_SHORTCUT` |
| `com.miui.cloudbackup.receiver.AppDataRecordDumpReceiver` | `true` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudbackup.provider.RestoreAppStorage` | `false` | — |
| `com.miui.cloudbackup.provider.CloudBackupProvider` | `true` | — |
| `miui.cloud.common.DumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.miui.cloudbackup.permission.RESTORE_SESSION_RECEIVER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.bugreport.LOG_DIR`
- `micloud-sdk`
- `miui.dynamic_dpi_relaunch`
- `miui.screenInnerOrientation`
- `miui.supportAppContinuity`
- `miui.supportGetPermissionState`
- `miui.supportRequiredModifiable`
- `org.apache.http.legacy`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.country`
- `persist.sys.force_32bit_install`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.has_gmscore`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.cpu.abi`
- `ro.product.cpu.abi2`
- `ro.product.cpu.abilist`
- `ro.product.first_api_level`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.mi_fake_32bit_support`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/thermal/thermal_message/board_sensor_temp`

### ContentProvider URIs

- `content://com.lbe.security.miui.autostartmgr`
- `content://com.miui.cloudbackup`
- `content://com.miui.cloudbackup.restoreapp`
- `content://com.miui.cloudservice.memberinfo/getMemberLevel`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.micloud`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://restore/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_ID_READY`
- `android.intent.action.MAIN`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.cloudbackup.action.CLOUD_RESTORE_FINISH`
- `com.miui.cloudservice.action.QUERY_MEMBER_STATUS`
- `com.miui.cloudservice.action.USER_LEVEL_DETAIL`
- `com.miui.fliphome.action.BACKUP_FLIP_HOME`
- `com.miui.fliphome.action.RESTORE_FLIP_HOME`
- `com.miui.home.action.BACKUP_HOME`
- `com.miui.home.action.RESTORE_HOME`
- `com.miui.home.action.on_click`
- `com.miui.home.action.on_delete`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.action.DATA_IN_TRANSFER`
- `com.xiaomi.action.MICLOUD_MEMBER`
- `com.xiaomi.action.PRIVACY_DENIED`
- `com.xiaomi.analytics.intent.DEBUG_OFF`
- `com.xiaomi.analytics.intent.DEBUG_ON`

