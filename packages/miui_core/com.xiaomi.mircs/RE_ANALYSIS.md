# Deep Reverse Engineering Analysis: `com.xiaomi.mircs`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.mircs` |
| **Label** | `Mi RCS` |
| **APK Path** | `/product/priv-app/MIUIMiRcsGlobal/MIUIMiRcsGlobal.apk` |
| **APK Size** | `22.78 MB` (`23,883,447` bytes) |
| **SHA-256** | `d38f50438494305aa9de0378090588e829d9765bf19d9de246c3df8bf1c2c24c` |
| **Version** | `15.0.0.2` (code `15000002`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `5,555` | **Methods**: `45,476` | **Fields**: `90,283` | **Strings**: `56,604`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.protobuf` | `246` |
| `com.juphoon.cmcc.lemon` | `176` |
| `androidx.appcompat.widget` | `165` |
| `com.xiaomi.rcs.utils` | `146` |
| `com.google.gson.internal` | `128` |
| `androidx.recyclerview.widget` | `110` |
| `com.xiaomi.rcs.ui` | `105` |
| `androidx.fragment.app` | `104` |
| `kotlinx.coroutines.flow` | `88` |
| `miuix.preference` | `88` |
| `androidx.preference` | `82` |
| `v1` | `76` |
| `miuix.appcompat.internal.app` | `74` |
| `f0` | `69` |
| `com.juphoon.chatbot` | `62` |
| `z1` | `62` |
| `miuix.appcompat.app` | `59` |
| `com.xiaomi.rcs.contacts` | `57` |
| `com.xiaomi.rcs.tool` | `55` |
| `androidx.appcompat.app` | `54` |
| `androidx.lifecycle` | `53` |
| `com.juphoon.rcs.app` | `52` |
| `miuix.animation.controller` | `51` |
| `o0` | `51` |
| `com.android.vcard` | `50` |
| `pl.droidsonroids.gif` | `50` |
| `miuix.appcompat.internal.view` | `49` |
| `r` | `47` |
| `miuix.animation.internal` | `46` |
| `r4` | `46` |
| `androidx.window.layout` | `44` |
| `com.android.ex.editstyledtext` | `44` |
| `miuix.animation` | `44` |
| `com.google.gson` | `40` |
| `androidx.constraintlayout.widget` | `39` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.juphoon.service.cap.IRcsCapService$Stub`
- `com.juphoon.service.cap.IRcsCapService$Stub$Proxy`
- `com.juphoon.service.cprof.IRcsCprofService$Stub`
- `com.juphoon.service.cprof.IRcsCprofService$Stub$Proxy`
- `com.juphoon.service.im.IRcsImService$Stub`
- `com.juphoon.service.im.IRcsImService$Stub$Proxy`
- `com.juphoon.service.rcs.IRcsService$Stub`
- `com.juphoon.service.rcs.IRcsService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `13` | **Services**: `10` | **Receivers**: `0` | **Providers**: `3`
- **Uses Permissions**: `52` | **Custom Permissions**: `9` | **Shared Libraries**: `7`

### Activities (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.juphoon.service.settings.MainActivity` | `implicit` | — |
| `com.juphoon.service.settings.MainSettingActivity` | `implicit` | — |
| `com.xiaomi.rcs.contacts.prof.RcsQRCodeCardEditorActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsGroupNotificationListActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsBackupPreferenceActivity` | `true` | — |
| `com.xiaomi.rcs.ui.RcsBackupAutoPreferenceActivity` | `true` | — |
| `com.xiaomi.rcs.ui.RmsDeliveryStatusActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsViewAttachmentActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.group.ui.RcsGroupChatListActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsGroupDetailsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsMultiPersonPickerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsCreateGroupActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.rcs.ui.RcsMessageReportActivity` | `true` | `com.xiaomi.rcs.action.MESSAGE_REPORT`, `android.intent.category.DEFAULT` |

### Services (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.juphoon.service.rcs.RcsService` | `true` | `android.intent.category.DEFAULT` |
| `com.juphoon.service.im.RcsImService` | `true` | `android.intent.category.DEFAULT` |
| `com.juphoon.service.cprof.RcsCprofService` | `true` | `android.intent.category.DEFAULT` |
| `com.juphoon.service.cap.RcsCapService` | `true` | `android.intent.category.DEFAULT` |
| `com.cmcc.sso.service.SsoService` | `true` | `android.intent.category.DEFAULT` |
| `com.cmcc.sso.service.LogService` | `implicit` | — |
| `com.xiaomi.rcs.receiver.RcsImReceiverService` | `false` | — |
| `com.xiaomi.rcs.receiver.RcsReceiverService` | `false` | — |
| `com.xiaomi.rcs.transaction.RcsBackupService` | `implicit` | — |
| `com.juphoon.rcs.app.tool.RcsSchedulerService` | `implicit` | — |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.rcs.provider.RcsGroupProvider` | `true` | — |
| `com.xiaomi.rcs.provider.NumbersProvider` | `true` | — |
| `com.xiaomi.rcs.provider.ChatbotProvider` | `true` | — |

### Custom Permissions Declared

- `com.cmcc.ccs.READ_CCS_MESSAGE`
- `com.cmcc.ccs.READ_GROUP_CHAT`
- `com.cmcc.ccs.READ_PROFILE`
- `com.cmcc.ccs.WRITE_CCS_MESSAGE`
- `com.cmcc.ccs.WRITE_GROUP_CHAT`
- `com.cmcc.ccs.WRITE_PROFILE`
- `com.xiaomi.rcs.MiRcsApplication`
- `com.xiaomi.rcs.permission.SERVICE`
- `org.gsma.joyn.READ_RCS_STATE`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.system`
- `devicebaseinfo`
- `micloud-sdk`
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
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://blacklist/blacklist`
- `content://calllog_black/logs`
- `content://capability/capability`
- `content://chatbotinfo/chatbot_info`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.miui.powercenter.provider`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://favorite-mms`
- `content://favorite-mms-sms`
- `content://favorite-rms`
- `content://favorite-rms/rms_log`
- `content://favorite-rms/rms_log_group`
- `content://favorite-sms`
- `content://mms-sms/canonical-address`
- `content://mms-sms/canonical-addresses`
- `content://mms-sms/conversations/messages`
- `content://mms-sms/threadID`
- `content://mms-sms/threadPriority`
- `content://numbers/numbers`
- `content://phoneinfo/phone_info`
- `content://profile_accounts/profile_accounts`
- `content://profile_pcc/profile_pcc`
- `content://profile_qrcard/profile_qrcard`
- `content://rcsgroup/group_chat_members`
- `content://rcsgroup/rms_log_group`
- `content://rms`
- `content://rms/rms_log`
- `content://rms/rms_log_group_notification`
- `content://sms/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DATA_SMS_RECEIVED`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.REMOVE_BLACKLIST`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.SIM_STATE_CHANGED_NOTIFY`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.xiaomi.action.WARN_INVALID_DEVICE_ID`
- `com.xiaomi.micloud.action.SYNC_COMMAND`
- `com.xiaomi.rcs.action.LOCATE`
- `com.xiaomi.rcs.action.MESSAGE_REPORT`
- `com.xiaomi.rcs.action.group_chat`
- `miui.intent.action.ACTION_DEFAULT_DATA_SLOT_CHANGED`
- `miui.intent.action.APP_PERM_EDITOR`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`8`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libkh.so` | `68.7 KB` |
| `lib/arm64-v8a/libmtccommon.so` | `8.99 MB` |
| `lib/arm64-v8a/libmtccp.so` | `220.6 KB` |
| `lib/arm64-v8a/libmtccprof.so` | `121.4 KB` |
| `lib/arm64-v8a/libmtcmsg.so` | `1.86 MB` |
| `lib/arm64-v8a/libmtcpa.so` | `105.4 KB` |
| `lib/arm64-v8a/libmtcxdmcommon.so` | `583.9 KB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `42.0 KB` |

### Bundled Assets (`5` total, top 40 shown)

- `assets/assets_file_config.property` (`0.2 KB`)
- `assets/cacert.pem` (`0.8 KB`)
- `assets/license.sign` (`0.5 KB`)
- `assets/root-cert.pem` (`0.3 KB`)
- `assets/unicode_to_hanyu_pinyin.txt` (`259.3 KB`)

