# Deep Reverse Engineering Analysis: `com.miui.yellowpage`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.yellowpage` |
| **Label** | `Yellow pages` |
| **APK Path** | `/product/priv-app/MIUIYellowPageGlobal/MIUIYellowPageGlobal.apk` |
| **APK Size** | `5.30 MB` (`5,557,179` bytes) |
| **SHA-256** | `87d7be5fdf723bed2fe44371ef7d02081c6ed24e172a42278997dbe16b63ace2` |
| **Version** | `16.202505080` (code `202505080`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,609` | **Methods**: `31,558` | **Fields**: `21,950` | **Strings**: `28,241`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `166` |
| `androidx.fragment.app` | `129` |
| `miuix.appcompat.internal.app` | `120` |
| `com.miui.yellowpage.utils` | `119` |
| `androidx.recyclerview.widget` | `115` |
| `miuix.appcompat.app` | `115` |
| `androidx.core.view` | `90` |
| `com.miui.yellowpage.ui` | `89` |
| `miuix.appcompat.internal.view` | `89` |
| `androidx.preference` | `84` |
| `m2` | `76` |
| `f0` | `68` |
| `androidx.appcompat.app` | `63` |
| `miuix.appcompat.app.floatingactivity` | `61` |
| `androidx.lifecycle` | `59` |
| `miuix.preference` | `55` |
| `miuix.animation.controller` | `54` |
| `miuix.animation.internal` | `48` |
| `miuix.appcompat.widget` | `47` |
| `miuix.animation` | `45` |
| `miuix.animation.property` | `37` |
| `miuix.pickerwidget.widget` | `37` |
| `r3` | `37` |
| `a4` | `35` |
| `kotlinx.coroutines.internal` | `34` |
| `miuix.animation.utils` | `34` |
| `androidx.core.widget` | `33` |
| `androidx.appcompat.view.menu` | `32` |
| `miuix.animation.physics` | `32` |
| `miuix.animation.easing` | `31` |
| `androidx.constraintlayout.widget` | `29` |
| `com.miui.yellowpage.openapi` | `29` |
| `miuix.animation.function` | `28` |
| `miuix.animation.motion` | `28` |
| `androidx.core.app` | `27` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `3` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `43` | **Custom Permissions**: `2` | **Shared Libraries**: `10`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.yellowpage.activity.MarkNumberActivity` | `true` | `miui.intent.action.MARK_ANTISPAM`, `android.intent.category.DEFAULT` |
| `com.miui.yellowpage.activity.UserNoticeActivity` | `true` | `com.miui.yellowpage.intent.action.USER_NOTICE`, `android.intent.category.DEFAULT` |
| `com.miui.yellowpage.activity.InternalWebActivity` | `true` | `com.miui.yellowppage.action.LOAD_WEBVIEW`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.yellowpage.openapi.OpenWebActivity` | `false` | `com.miui.yellowpage.action.LOAD_OPEN_WEBVIEW`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.yellowpage.activity.SettingActivity` | `true` | `miui.intent.action.TURN_ON_SMART_ANTISPAM`, `android.intent.category.DEFAULT` |
| `com.miui.yellowpage.activity.PrivacySettingActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.yellowpage.job.YellowPageJobService` | `true` | — |
| `com.miui.yellowpage.backup.cloudbackup.YellowPageSettingsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.miui.yellowpage.providers.yellowpage.YellowPageDatabaseHelper$EmptyService` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.yellowpage.events.AccountChangeReciver` | `true` | `miui.action.yellowpage.ACCOUNT_ACTION` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.yellowpage.providers.yellowpage.YellowPageProvider` | `true` | — |
| `com.miui.yellowpage.providers.invocation.InvocationProxy` | `true` | — |

### Custom Permissions Declared

- `com.miui.yellowpage.permission.ACCESS_YELLOWPAGE`
- `com.miui.yellowpage.permission.BROADCAST_EVENT`

### Shared & Native Library Dependencies

- `android.max_aspect`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.system`
- `devicebaseinfo`
- `micloud-sdk`
- `miui.supportAppContinuity`
- `miui.supportDisabled`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.has_cust_partition`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://com.lbe.security.miui.autostartmgr`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://miui.yellowpage/`
- `content://miui.yellowpage//data_status`
- `content://miui.yellowpage//number_identify`
- `content://miui.yellowpage/ANTISPAM_NUMBER_CACHE`
- `content://miui.yellowpage/antispam_number_view`
- `content://miui.yellowpage/antispam_restore_data`
- `content://miui.yellowpage/uuid`
- `content://miui.yellowpage/web/service`
- `content://miui.yellowpage/web/static`
- `content://miui.yellowpage/web/static/js/api/capi.js`
- `content://ui.email.android.com/view/mailbox`

### Framework / Broadcast Actions

- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.DIAL`
- `android.intent.action.INSERT`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_LICENSE`
- `com.miui.yellowpage.action.LOAD_OPEN_WEBVIEW`
- `com.miui.yellowpage.action.ORDER`
- `com.miui.yellowpage.action.PICK_ADDRESS`
- `com.miui.yellowpage.action.REMIND_MARK_NUMBER`
- `com.miui.yellowpage.action.VIEW`
- `com.miui.yellowppage.action.LOAD_WEBVIEW`
- `com.xiaomi.action.WARN_INVALID_DEVICE_ID`
- `miui.action.yellowpage.ACCOUNT_ACTION`
- `miui.intent.action.APP_PERM_EDITOR`
- `miui.intent.action.MARK_ANTISPAM`
- `miui.intent.action.MIUI_REGION_CHANGED`
- `miui.intent.action.NETWORKASSISTANT_ENTRANCE`
- `miui.intent.action.SYSTEM_PERMISSION_DECLARE`
- `miui.intent.action.TURN_ON_SMART_ANTISPAM`
- `miui.intent.action.VIEW_LICENSE`

