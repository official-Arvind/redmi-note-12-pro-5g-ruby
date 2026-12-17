# Deep Reverse Engineering Analysis: `com.miui.notification`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.notification` |
| **Label** | `Notifications` |
| **APK Path** | `/product/app/MIUINotificationCenterT/MIUINotificationCenterT.apk` |
| **APK Size** | `11.66 MB` (`12,227,563` bytes) |
| **SHA-256** | `fcf46ecdd8a09f72aacd6e3b004f83ab32e7a24bedbe841887acb5b215876469` |
| **Version** | `1.1.6.76` (code `1010676`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,672` | **Methods**: `46,405` | **Fields**: `21,137` | **Strings**: `33,402`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines.flow` | `290` |
| `kotlinx.coroutines` | `177` |
| `androidx.appcompat.widget` | `162` |
| `g3` | `141` |
| `kotlinx.coroutines.channels` | `136` |
| `androidx.recyclerview.widget` | `127` |
| `androidx.fragment.app` | `123` |
| `d5` | `118` |
| `m3` | `106` |
| `g4` | `99` |
| `miuix.appcompat.internal.app` | `89` |
| `com.xiaomi.onetrack.util` | `88` |
| `f0` | `86` |
| `androidx.preference` | `84` |
| `miuix.preference` | `80` |
| `kotlinx.coroutines.internal` | `78` |
| `m1` | `74` |
| `p3` | `74` |
| `n4` | `72` |
| `x0` | `68` |
| `z3` | `66` |
| `androidx.lifecycle` | `65` |
| `miuix.appcompat.app` | `65` |
| `v3` | `65` |
| `d4` | `64` |
| `e4` | `63` |
| `kotlinx.coroutines.flow.internal` | `63` |
| `androidx.appcompat.app` | `61` |
| `z4` | `61` |
| `h1` | `55` |
| `b5` | `54` |
| `com.xiaomi.onetrack.api` | `54` |
| `k2` | `52` |
| `miuix.animation.controller` | `51` |
| `miuix.appcompat.internal.view` | `51` |

### AIDL / Binder IPC Stubs

- `android.app.INotificationManager$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `10` | **Services**: `0` | **Receivers**: `3` | **Providers**: `4`
- **Uses Permissions**: `12` | **Custom Permissions**: `1` | **Shared Libraries**: `26`

### Activities (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.notification.management.activity.settings.AiNotificationIllustrateActivity` | `false` | `com.android.settings.action.AI_ENHANCED_SETTINGS`, `android.intent.category.DEFAULT` |
| `miui.notification.management.fragment.settings.AiNotificationInternalTestActivity` | `false` | — |
| `miui.notification.management.activity.NotificationAppListActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.MONKEY` |
| `miui.notification.management.activity.AiNotificationSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `miui.notification.management.activity.LockScreenNotificationsActivity` | `true` | `android.intent.category.DEFAULT` |
| `miui.notification.management.activity.FloatNotificationsActivity` | `true` | `android.intent.category.DEFAULT` |
| `miui.notification.management.activity.ShowBadgeNotificationsActivity` | `true` | `android.intent.category.DEFAULT` |
| `miui.notification.management.activity.NotificationDisplaySettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `miui.notification.management.activity.settings.FoldSettingActivity` | `true` | — |
| `miui.notification.management.activity.settings.AppNotificationRuleActivity` | `true` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.notification.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.miui.notification.AccountReceive` | `true` | — |
| `com.miui.notification.DownloadModelCompletedReceiver` | `true` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.notification.NotificationCenterProvider` | `true` | — |
| `miui.notification.management.search.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `miui.notification.permission.ACCESS_PROVIDER`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `appcompat`
- `cardview`
- `core`
- `dynamicoverscroller`
- `flexible`
- `folme`
- `graphics`
- `haptic`
- `miuixbasewidget`
- `miuixstretchablewidget`
- `nest`
- `pickerwidget`
- `popupwidget`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `slidingwidget`
- `smooth`
- `spring`
- `springback`
- `viewpager`
- `visualcheck`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.notification_rank`
- `persist.sys.notification_ver`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.notification.notificationUsage/notification_usage`
- `content://com.miui.notification.provider/notification_usage`
- `content://com.miui.notification.provider/pkgConfig`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.aicr.provider.OpenCapabilityProvider`
- `content://statusbar.notification`
- `content://statusbar.notification/foldImportance`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

