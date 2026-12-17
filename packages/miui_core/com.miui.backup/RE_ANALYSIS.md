# Deep Reverse Engineering Analysis: `com.miui.backup`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.backup` |
| **Label** | `Backup` |
| **APK Path** | `/data/app/~~RCdLS50xXshO3Wl3d9487A==/com.miui.backup-rclUNai-T-GYvPBHBfy8rQ==/base.apk` |
| **APK Size** | `17.06 MB` (`17,891,939` bytes) |
| **SHA-256** | `0ec88b961f0ba7036d753ef3a3f0a87cf7588e1bc953705285b2d4895f38642c` |
| **Version** | `6.5.5.9-OS2` (code `6559`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.backup` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `11,523` | **Methods**: `105,792` | **Fields**: `98,198` | **Strings**: `113,787`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.netty.handler.codec` | `422` |
| `com.bumptech.glide.load` | `393` |
| `kotlinx.coroutines.flow` | `291` |
| `androidx.recyclerview.widget` | `213` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `192` |
| `kotlinx.coroutines` | `179` |
| `io.netty.util.internal` | `162` |
| `androidx.fragment.app` | `153` |
| `androidx.transition` | `149` |
| `com.xiaomi.accountsdk.account` | `149` |
| `androidx.core.app` | `146` |
| `kotlin.collections` | `137` |
| `kotlinx.coroutines.channels` | `136` |
| `org.apache.commons.lang` | `132` |
| `io.netty.channel` | `127` |
| `com.google.gson.internal` | `122` |
| `miuix.appcompat.internal.app` | `120` |
| `miuix.preference` | `119` |
| `miuix.appcompat.app` | `118` |
| `androidx.preference` | `115` |
| `kotlin` | `112` |
| `com.miui.backup.service` | `110` |
| `io.netty.handler.ssl` | `110` |
| `androidx.lifecycle` | `96` |
| `androidx.appcompat.app` | `90` |
| `kotlin.jvm.internal` | `89` |
| `miuix.appcompat.internal.view` | `89` |
| `androidx.constraintlayout.core.motion` | `87` |
| `io.netty.buffer` | `85` |
| `kotlin.sequences` | `85` |
| `com.xiaomi.accountsdk.request` | `77` |
| `com.miui.backup.utils` | `73` |
| `cn.kuaipan.android.kss` | `72` |
| `com.xiaomi.accountsdk.utils` | `72` |

### AIDL / Binder IPC Stubs

- `android.app.backup.IBackupManager$Stub`
- `android.app.backup.IBackupManager$Stub$Proxy`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.fileexplorer.service.IDirParse$Stub`
- `com.android.fileexplorer.service.IDirParse$Stub$Proxy`
- `com.android.fileexplorer.service.IQueryCallBack$Stub`
- `com.android.fileexplorer.service.IQueryCallBack$Stub$Proxy`
- `com.miui.backup.service.IBRService$Stub`
- `com.miui.backup.service.IBRService$Stub$Proxy`
- `com.miui.backup.service.IBRServiceListener$Stub`
- `com.miui.backup.service.IBRServiceListener$Stub$Proxy`
- `com.miui.backup.service.ITransFileService$Stub`
- `com.miui.backup.service.ITransFileService$Stub$Proxy`
- `com.miui.backup.service.ITransFileServiceListener$Stub`
- `com.miui.backup.service.ITransFileServiceListener$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub$Proxy`
- `com.xiaomi.micloudkeybag.IMiCloudKeyBagService$Stub`
- `com.xiaomi.micloudkeybag.IMiCloudKeyBagService$Stub$Proxy`
- `com.xiaomi.micloudkeybag.IOnKeyBagCallFinishedListener$Stub`
- `com.xiaomi.micloudkeybag.IOnKeyBagCallFinishedListener$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `19` | **Services**: `4` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `85` | **Custom Permissions**: `2` | **Shared Libraries**: `9`

### Activities (`19`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.backup.auto.AutoBackupActivity` | `true` | — |
| `com.miui.backup.ui.MiAsistAlertActivity` | `implicit` | — |
| `com.miui.backup.ui.AuthAlertActivity` | `implicit` | — |
| `com.miui.backup.ui.DetailActivity` | `implicit` | — |
| `com.miui.backup.auto.AutoBackupChoose` | `implicit` | — |
| `com.miui.backup.settings.MoreSettingsActivity` | `true` | `miui.intent.backup.LOCAL_SETTINGS_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.backup.settings.PrivacySettingsActivity` | `true` | — |
| `com.miui.backup.settings.PermissionDescActivity` | `true` | — |
| `com.miui.backup.local.LocalHomeActivity` | `true` | `miui.intent.backup.LOCAL_HOME_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.backup.local.LocalRestoreSelectActivity` | `implicit` | — |
| `com.miui.backup.activity.CompatibilityActivity` | `implicit` | — |
| `com.miui.backup.settings.LocalBackupManagerActivity` | `implicit` | — |
| `com.miui.backup.usb.UsbHomeActivity` | `true` | `miui.intent.backup.USB_HOME_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.backup.usb.UsbRestoreSelectActivity` | `implicit` | — |
| `com.miui.backup.activity.ProgressPageActivity` | `implicit` | — |
| `com.miui.backup.pc.PCBackupActivity` | `true` | `miui.intent.backup.PC_HOME_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.backup.settings.AutoBackupChooseActivity` | `implicit` | — |
| `com.miui.backup.settings.GlobalPermissionDeclareActivity` | `true` | — |
| `com.miui.backup.brokenscreenservice.BrokenScreenRescueServiceActivity` | `true` | — |

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.backup.service.MiAsistService` | `false` | `miui.intent.action.MIASIST_PROXY` |
| `com.miui.backup.service.BRService` | `false` | — |
| `com.miui.backup.service.TransFileService` | `false` | — |
| `com.miui.backup.auto.AutoBackupService` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.backup.auto.AutoBackupReceiver` | `true` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `miui.permission.BACKUP_FILE_SERVER`
- `miui.permission.BACKUP_PROXY`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.bugreport.LOG_DIR`
- `com.miui.system`
- `micloud-sdk`
- `miui.screenOrientation`
- `miui.supportAppContinuity`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.brokenscreenservice.disable`
- `persist.sys.force_32bit_install`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`
- `ro.vendor.mi_fake_32bit_support`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.thememanager.theme_provider`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.hybrid.HybridTokenProvider`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.micloud/status_info`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.miwallpaper.wallpaper`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://miui.phrase/phrase/synced`
- `content://miui.phrase/phrase/unsynced`
- `content://records/records`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`

