# Deep Reverse Engineering Analysis: `com.android.server.telecom`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.server.telecom` |
| **Label** | `Phone Calls` |
| **APK Path** | `/system/priv-app/MtkTelecom/MtkTelecom.apk` |
| **APK Size** | `6.88 MB` (`7,214,393` bytes) |
| **SHA-256** | `51f14a4b58cbe427f8537648dcd0a1886b00383f5c7c6bc57d7956409ba9fa47` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,425` | **Methods**: `22,431` | **Fields**: `16,819` | **Strings**: `31,909`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.server.telecom` | `876` |
| `androidx.appcompat.widget` | `147` |
| `androidx.fragment.app` | `112` |
| `miuix.appcompat.internal.app` | `96` |
| `androidx.core.view` | `82` |
| `miuix.appcompat.internal.view` | `79` |
| `androidx.appcompat.app` | `59` |
| `miuix.appcompat.app` | `59` |
| `miuix.animation` | `56` |
| `miuix.appcompat.app.floatingactivity` | `53` |
| `androidx.lifecycle` | `45` |
| `androidx.appcompat.view.menu` | `43` |
| `miuix.animation.controller` | `40` |
| `miuix.animation.property` | `34` |
| `miuix.animation.internal` | `33` |
| `androidx.core.widget` | `29` |
| `com.mediatek.server.telecom` | `29` |
| `miuix.animation.utils` | `27` |
| `miuix.animation.physics` | `25` |
| `androidx.core.provider` | `23` |
| `miuix.view.animation` | `21` |
| `miuix.internal.widget` | `18` |
| `miuix.view` | `18` |
| `androidx.activity` | `16` |
| `miuix.autodensity` | `16` |
| `miuix.internal.view` | `16` |
| `androidx.collection` | `15` |
| `androidx.core.app` | `15` |
| `androidx.core.view.accessibility` | `15` |
| `androidx.appcompat.view` | `14` |
| `miuix.appcompat.widget.dialoganim` | `14` |
| `miuix.smooth` | `14` |
| `androidx.core.content.res` | `13` |
| `miuix.appcompat` | `13` |
| `androidx.core.graphics.drawable` | `11` |

### AIDL / Binder IPC Stubs

- `miui.lights.ILightsManager$Stub`
- `miui.lights.ILightsManager$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `11` | **Services**: `1` | **Receivers**: `5` | **Providers**: `2`
- **Uses Permissions**: `51` | **Custom Permissions**: `12` | **Shared Libraries**: `5`

### Activities (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.telecom.settings.BlockedNumbersActivity` | `true` | `android.telecom.action.MANAGE_BLOCKED_NUMBERS`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.settings.CallBlockDisabledActivity` | `implicit` | — |
| `com.android.server.telecom.components.UserCallActivity` | `true` | `android.intent.action.CALL`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.EmergencyCallActivity` | `true` | `android.intent.action.CALL_EMERGENCY`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.PrivilegedCallActivity` | `true` | `android.intent.action.CALL_PRIVILEGED`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.RespondViaSmsSettings` | `true` | `android.intent.action.MAIN`, `android.telecom.action.SHOW_RESPOND_VIA_SMS_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.settings.EnableAccountPreferenceActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.server.telecom.components.ErrorDialogActivity` | `implicit` | — |
| `com.android.server.telecom.ui.ConfirmCallDialogActivity` | `implicit` | — |
| `com.android.server.telecom.ui.CallRedirectionTimeoutDialogActivity` | `implicit` | — |
| `com.android.server.telecom.ui.TelecomDeveloperMenu` | `false` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.telecom.components.TelecomService` | `true` | — |

### Broadcast Receivers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.telecom.components.TelecomBroadcastReceiver` | `false` | — |
| `com.android.server.telecom.components.AppUninstallBroadcastReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.android.server.telecom.TelecomUiReceiver` | `true` | — |
| `com.android.server.telecom.PartnerReceiver` | `true` | `com.google.android.euicc.action.PARTNER_CUSTOMIZATION` |
| `com.android.server.telecom.PhoneLogReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.telecom.TelecomProvider` | `true` | — |
| `com.android.server.telecom.MiuiAiActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |

### Custom Permissions Declared

- `android.permission.BROADCAST_CALLLOG_INFO`
- `android.permission.BROADCAST_PHONE_ACCOUNT_REGISTRATION`
- `android.permission.HANDLE_CALL_INTENT`
- `android.permission.PROCESS_CALLLOG_INFO`
- `android.permission.PROCESS_PHONE_ACCOUNT_REGISTRATION`
- `com.android.server.telecom.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.phone.ACTION_NOTIFY_ANTI_FRAUD_MISSED_CALL`
- `miui.intent.action.ACCESS_TELECOMM_STATISTIC`
- `miui.intent.action.FIREWALL_UPDATED`
- `miui.permission.ACCESS_TELECOMM_SERVICE`
- `miui.permission.ACCESS_TELECOMM_STATISTIC`
- `miui.phone.ACTION_ALARM`

### Shared & Native Library Dependencies

- `android.telecom.supports_xiaoai_incallui`
- `com.hyperos.AI_ACTION_DESCRIPTION`
- `com.miui.system`
- `miui.focusNotificationVersion`
- `telecom.supportPrivateRinger`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.ims.disableADBLogs`
- `persist.vendor.ims.disableDebugLogs`
- `persist.vendor.ims.disableIMSLogs`
- `persist.vendor.ims.disableQXDMLogs`
- `persist.vendor.ims.loglevel`
- `persist.vendor.ims.rtp.enableqxdm`
- `persist.vendor.ims.vt.enableadb`
- `persist.vendor.ims.vt.loglevel`
- `persist.vendor.log.tel_dbg`
- `persist.vendor.mtk_rtt_force_speaker`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.vendor.audio.extendtonecallendedlength`

### ContentProvider URIs

- `content://antispam/allow_repeat`
- `content://com.xiaomi.aiasst.service.aicall.provider`
- `content://icc/adn/`

### Framework / Broadcast Actions

- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_EMERGENCY`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DIAL`
- `android.intent.action.DIAL_EMERGENCY`
- `android.intent.action.DOCK_EVENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.NEW_OUTGOING_CALL`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.RESPOND_VIA_MESSAGE`
- `android.intent.action.SEARCH`
- `android.intent.action.SENDTO`
- `android.intent.action.SERVICE_STATE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_STARTING`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`10`)

- `res/xml/activity_blocked_numbers.xml` (`2544` B)
- `res/xml/add_blocked_number_dialog.xml` (`1124` B)
- `res/xml/aiaction_data_contentprovider.xml` (`1092` B)
- `res/xml/blocking_suppressed_butterbar.xml` (`1776` B)
- `res/xml/enable_account_preference.xml` (`276` B)
- `res/xml/enhanced_call_blocking_settings.xml` (`1368` B)
- `res/xml/layout_blocked_number.xml` (`1120` B)
- `res/xml/layout_customized_listview.xml` (`452` B)
- `res/xml/layout_divider.xml` (`476` B)
- `res/xml/respond_via_sms_settings.xml` (`1096` B)

