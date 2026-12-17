# Deep Reverse Engineering Analysis: `com.android.deskclock`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.deskclock` |
| **Label** | `Clock` |
| **APK Path** | `/data/app/~~_5250nteIhRO6O_KI2kvsw==/com.android.deskclock-k_HtdHjvkpxPjVNG5Xzfxw==/base.apk` |
| **APK Size** | `17.35 MB` (`18,193,193` bytes) |
| **SHA-256** | `9f394dab948349294a11ef70d5aadea283d9f77aa764628a7bac1e361cf8a24e` |
| **Version** | `16.55.0` (code `1304005500`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `17,629` | **Methods**: `151,718` | **Fields**: `171,410` | **Strings**: `174,676`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlin.reflect.jvm.internal` | `1912` |
| `com.google.android.material` | `1286` |
| `com.google.common.collect` | `1101` |
| `com.google.android.appfunctions` | `583` |
| `com.android.deskclock.alarm` | `355` |
| `com.google.common.util` | `325` |
| `kotlinx.coroutines.flow` | `296` |
| `androidx.appcompat.widget` | `263` |
| `androidx.recyclerview.widget` | `230` |
| `androidx.core.app` | `214` |
| `androidx.core.view` | `200` |
| `kotlinx.coroutines` | `183` |
| `com.google.common.base` | `165` |
| `androidx.fragment.app` | `152` |
| `androidx.lifecycle` | `149` |
| `androidx.transition` | `145` |
| `androidx.collection` | `138` |
| `kotlin.collections` | `133` |
| `com.android.deskclock.worldclock` | `129` |
| `com.google.common.cache` | `128` |
| `com.google.common.graph` | `126` |
| `kotlinx.coroutines.channels` | `125` |
| `com.android.deskclock.util` | `124` |
| `miuix.appcompat.internal.app` | `120` |
| `miuix.navigator` | `120` |
| `com.android.deskclock.addition` | `119` |
| `miuix.preference` | `118` |
| `androidx.preference` | `115` |
| `com.android.deskclock` | `115` |
| `miuix.appcompat.app` | `115` |
| `kotlin` | `114` |
| `androidx.appsearch.app` | `113` |
| `androidx.appcompat.app` | `99` |
| `com.google.common.hash` | `93` |
| `kotlin.jvm.internal` | `92` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$Proxy`
- `android.content.pm.IPackageInstallObserver2$Stub`
- `android.content.pm.IPackageInstallObserver2$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.deskclock.console.IAlarmConsoleV1$Stub`
- `com.android.deskclock.console.IAlarmConsoleV1$Stub$Proxy`
- `com.android.deskclock.console.IAlarmConsoleV1Callback$Stub`
- `com.android.deskclock.console.IAlarmConsoleV1Callback$Stub$Proxy`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub$Proxy`
- `com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService$Stub`
- `com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`
- `com.xiaomi.settingsdk.backup.IBackupRestoreSettings$Stub`
- `com.xiaomi.settingsdk.backup.IBackupRestoreSettings$Stub$Proxy`
- `com.xiaomi.smarthome.binder.ICallback$Stub`
- `com.xiaomi.smarthome.binder.ICallback$Stub$Proxy`
- `com.xiaomi.smarthome.binder.IClockService$Stub`
- `com.xiaomi.smarthome.binder.IClockService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `22` | **Services**: `12` | **Receivers**: `7` | **Providers**: `7`
- **Uses Permissions**: `66` | **Custom Permissions**: `3` | **Shared Libraries**: `51`

### Activities (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.deskclock.DeskClockTabActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.deskclock.AlarmClock` | `true` | — |
| `com.android.alarmclock.AlarmClock` | `true` | — |
| `com.android.deskclock.MyAiActionActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.ShortcutTrampolineActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.deskclock.worldclock.TimezoneSearchBSActivity` | `false` | — |
| `com.android.deskclock.worldclock.TimezoneSearchActivity` | `false` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.worldclock.WorldClockEditActivity` | `true` | `android.intent.action.EDIT`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.settings.SettingsActivity` | `true` | `android.intent.action.MAIN`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.settings.AlarmSettingsActivity` | `false` | — |
| `com.android.deskclock.settings.PrivacySettingsActivity` | `false` | — |
| `com.android.deskclock.settings.PermissionDescActivity` | `false` | — |
| `com.android.deskclock.addition.monitor.MonitorTestActivity` | `true` | — |
| `com.android.deskclock.addition.monitor.TestActivity` | `implicit` | — |
| `com.android.deskclock.alarm.alert.AlarmAlertFullScreenActivity` | `true` | — |
| `com.android.deskclock.alarm.lifepost.LifePostSettingActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.HandleSetAlarmActivity` | `true` | `miui.intent.action.DISMISS_TIMER`, `android.intent.action.SET_ALARM`, `android.intent.action.SHOW_ALARMS` |
| `com.android.deskclock.HandleActivityIntent` | `true` | `android.intent.category.DEFAULT` |
| `com.android.deskclock.settings.AlarmRingtonePickerActivity` | `true` | `miui.intent.action.ALARM_RINGTONE_PICKER`, `android.intent.category.DEFAULT` |
| `com.android.deskclock.alarm.bedtime.BedtimeManageActivity` | `true` | — |
| `com.android.deskclock.alarm.bedtime.BedtimeGuideActivity` | `true` | — |
| `com.android.deskclock.alarm.bedtime.BedtimeSettingsActivity` | `false` | — |

### Services (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.deskclock.alarm.alert.AlarmService` | `false` | — |
| `com.android.deskclock.alarm.lifepost.RecommendIntentService` | `false` | — |
| `com.android.deskclock.settings.RingtonePlayService` | `false` | — |
| `com.android.deskclock.addition.resource.ResourceLoadService` | `false` | — |
| `com.android.deskclock.addition.monitor.MonitorJobScheduler` | `false` | — |
| `com.android.deskclock.addition.backup.ClockBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.android.deskclock.KeepLiveService` | `false` | — |
| `com.android.deskclock.timer.TimerService` | `false` | — |
| `com.android.deskclock.JobSchedulerService` | `false` | — |
| `miuix.appcompat.app.floatingactivity.multiapp.FloatingService` | `true` | — |
| `com.google.android.appfunctions.service.MainAppFunctionService` | `true` | — |
| `com.xiaomi.smarthome.ClockService` | `true` | — |

### Broadcast Receivers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.deskclock.AlarmReceiver` | `false` | — |
| `com.android.deskclock.AlarmInitReceiver` | `false` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED`, `android.intent.action.ACTION_SHUTDOWN` |
| `com.android.deskclock.AlarmBootInitReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED`, `miui.action.WAKE_CLOCK` |
| `com.miui.voiceassist.mvs.client.MvsClientReceiver` | `true` | — |
| `com.android.deskclock.MiShowReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `miui.settings.commonlib.ApplicationReceiverStub` | `true` | `miui.intent.action.RESTART_APP_STUB`, `android.intent.category.DEFAULT` |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.deskclock.AlarmProvider` | `true` | — |
| `com.android.deskclock.alarm.bedtime.BedtimeProvider` | `true` | — |
| `com.android.deskclock.addition.AdditionProvider` | `true` | — |
| `com.android.deskclock.alarm.lifepost.model.LifePostProvider` | `false` | — |
| `com.android.deskclock.settings.ClockSettingSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.android.deskclock.MyAiActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.deskclock.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `miui.permission.ACCESS_ALARM_PROVIDER`
- `miui.permission.ALARM_RINGTONE_PICKER`

### Shared & Native Library Dependencies

- `adapt_force_start`
- `android.max_aspect`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_description_content`
- `app_description_title`
- `appcompat`
- `bottomsheet`
- `cardview`
- `com.android.deskclock.voiceclock`
- `com.android.extensions.appfunctions`
- `com.android.thememanager.PRIV_PATH_RES`
- `com.hyperos.AI_ACTION_DESCRIPTION`
- `com.miui.system`
- `core`
- `dynamicoverscroller`
- `flexible`
- `folme`
- `graphics`
- `gson.jar`
- `haptic`
- `miui.continuity.policy`
- `miui.dynamic_dpi_relaunch`
- `miui.screenOrientation`
- `miui.supportAppContinuity`
- `miui.supportFlipFullScreen`
- `miui_keyguard_shortcuts`
- `miuixbasewidget`
- `miuixstretchablewidget`
- `navigation`
- `navigator`
- `nest`
- `nestedheader`
- `pickerwidget`
- `pinyin`
- `popupwidget`
- `recyclerview`
- `recyclerview.layoutmanager`
- `recyclerview_animator`
- `recyclerview_card`
- `required_permissions`
- `slidingwidget`
- `smooth`
- `springback`
- `support_xiao_ai_ringtone`
- `support_xiao_ai_update_ringtone`
- `viewpager`
- `viewpager2`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.country`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.deskclock.lifepost/lifepost`
- `content://com.android.deskclock/alarm`
- `content://com.android.deskclock/alarm_alert`
- `content://com.android.deskclock/alarm_backup`
- `content://com.android.deskclock/alarm_modify`
- `content://com.android.deskclock/common_timers`
- `content://com.android.deskclock/common_timers_new`
- `content://com.android.deskclock/gallery`
- `content://com.android.deskclock/news`
- `content://com.android.deskclock/sleep_alarms`
- `content://com.android.deskclock/sleep_alarms_db`
- `content://com.android.deskclock/stopwatch`
- `content://com.android.deskclock/timer_history`
- `content://com.android.deskclock/timercountdown`
- `content://com.android.deskclock/worldclock`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info`
- `content://com.android.thememanager.fileprovider`
- `content://com.android.thememanager.theme_provider`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main`
- `content://com.mi.health.provider.main/sleep`
- `content://com.mi.health.provider.main/sleep/config`
- `content://com.mi.health.provider.main/sleep/homepage`
- `content://com.mi.health.provider.main/sleep/record`
- `content://com.mi.health.provider.main/sleep/report`
- `content://com.mi.health.provider.main/sleep/schedule`
- `content://com.miui.analytics.OneTrackProvider/insId`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.ALARM_CHANGED`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DISMISS_ALARM`
- `android.intent.action.ENABLE_WAKE_ALARM`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`18` total, top 40 shown)

- `assets/alarm/weather_alarm_time_axis_v2.json` (`3.0 KB`)
- `assets/alarm/weather_alarm_time_axis_v4.json` (`5.2 KB`)
- `assets/alarmClock.json` (`9.6 KB`)
- `assets/alarmclock_anim.json` (`9.6 KB`)
- `assets/app_function.xml` (`4.8 KB`)
- `assets/bell_anim.json` (`5.1 KB`)
- `assets/bell_anim_night.json` (`44.5 KB`)
- `assets/bell_light.json` (`4.8 KB`)
- `assets/city_timezone` (`21.3 KB`)
- `assets/dexopt/baseline.prof` (`2.9 KB`)
- `assets/dexopt/baseline.profm` (`0.3 KB`)
- `assets/fonts/Mitype2019-40.ttf` (`4.3 KB`)
- `assets/fonts/Mitype2019-50.ttf` (`4.3 KB`)
- `assets/fonts/Mitype2019-60.ttf` (`4.3 KB`)
- `assets/fonts/Mitype2019-70.ttf` (`4.3 KB`)
- `assets/fonts/MitypeMono-DemiBold.otf` (`4.0 KB`)
- `assets/locations.json` (`17.7 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)

### `res/xml/` Configuration Files (`11`)

- `res/xml/aiaction_data_activity.xml` (`540` B)
- `res/xml/aiaction_data_provider.xml` (`804` B)
- `res/xml/mi_quicksearch_hints.xml` (`2912` B)
- `res/xml/miui_keyguard_shortcuts.xml` (`1140` B)
- `res/xml/permission_desc_fragment.xml` (`804` B)
- `res/xml/privacy_settings_fragment.xml` (`780` B)
- `res/xml/settings_alarm_fragment_miui12.xml` (`1852` B)
- `res/xml/settings_bedtime_fragment_miui12.xml` (`1624` B)
- `res/xml/settings_fragment_miui12.xml` (`2060` B)
- `res/xml/settings_life_post_fragment_lite.xml` (`704` B)
- `res/xml/shortcuts.xml` (`1956` B)

