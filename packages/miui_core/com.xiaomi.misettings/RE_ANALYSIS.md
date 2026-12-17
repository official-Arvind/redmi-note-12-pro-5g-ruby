# Deep Reverse Engineering Analysis: `com.xiaomi.misettings`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.misettings` |
| **Label** | `Settings` |
| **APK Path** | `/product/app/MISettings/MISettings.apk` |
| **APK Size** | `25.82 MB` (`27,075,235` bytes) |
| **SHA-256** | `1c50facc013164114cc1d5a20073c5174a7f7eba8ff3d316d7a1edf4defc7289` |
| **Version** | `14.232.92.7360-phone` (code `250109120`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `10,908` | **Methods**: `57,298` | **Fields**: `123,717` | **Strings**: `81,212`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.exoplayer2` | `501` |
| `androidx.core.app` | `335` |
| `com.xiaomi.misettings.usagestats` | `236` |
| `androidx.appcompat.widget` | `232` |
| `com.android.settings.coolsound` | `171` |
| `android.support.v4.media` | `164` |
| `androidx.recyclerview.widget` | `137` |
| `androidx.fragment.app` | `126` |
| `jg` | `115` |
| `androidx.preference` | `106` |
| `com.xiaomi.misettings.features` | `104` |
| `n0` | `101` |
| `com.xiaomi.misettings.base` | `95` |
| `androidx.lifecycle` | `92` |
| `com.xiaomi.onetrack.util` | `90` |
| `miuix.appcompat.app` | `90` |
| `miuix.preference` | `86` |
| `s3` | `81` |
| `miuix.appcompat.internal.app` | `79` |
| `androidx.annotation` | `77` |
| `androidx.appcompat.app` | `73` |
| `androidx.transition` | `72` |
| `androidx.room` | `70` |
| `c6` | `67` |
| `x1` | `65` |
| `ha` | `63` |
| `v3` | `62` |
| `com.xiaomi.onetrack.api` | `60` |
| `o3` | `58` |
| `androidx.core.view` | `57` |
| `h5` | `56` |
| `n2` | `55` |
| `com.xiaomi.misettings.password` | `54` |
| `yj` | `54` |
| `d9` | `53` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `miui.process.IActivityChangeListener$Stub`
- `miui.process.IActivityChangeListener$Stub$Proxy`
- `miui.process.IForegroundInfoListener$Stub`
- `miui.process.IForegroundInfoListener$Stub$Proxy`
- `miui.process.IForegroundWindowListener$Stub`
- `miui.process.IForegroundWindowListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `52` | **Services**: `21` | **Receivers**: `17` | **Providers**: `11`
- **Uses Permissions**: `29` | **Custom Permissions**: `7` | **Shared Libraries**: `18`

### Activities (`52`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.misettings.usagestats.FocusSettingsMainActivity` | `true` | — |
| `com.android.settings.coolsound.CoolSoundPhoneActivity` | `true` | `miui.intent.action.COOL_SOUND_PHONE`, `miui.intent.action.COOL_SOUND_PHONE_SEARCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.DeviceTimeoverActivity` | `true` | `miui.intent.action.USAGE_STATS_DEVICE_TIMEOVER`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.TimeoverActivity` | `true` | `miui.intent.action.USAGE_STATS_TIMEOVER`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.focusmode.port.FocusModeTimingPortActivity` | `true` | `miui.intent.action.FOCUS_MODE_TIMING`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.focusmode.port.FocusModePortActivity` | `false` | `miui.intent.action.FOCUS_MODE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.focusmode.land.FocusModeLandActivity` | `false` | `miui.intent.action.FOCUS_MODE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.focusmode.land.FocusModeTimingLandActivity` | `true` | `miui.intent.action.FOCUS_MODE_TIMING`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.focusmode.FocusModeFinishActivity` | `implicit` | — |
| `com.xiaomi.misettings.usagestats.focusmode.FocusSettingsActivity` | `true` | `miui.intent.action.FOCUS_MODE_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.home.ui.NewSubSettings` | `implicit` | — |
| `com.android.settings.coolsound.AreaAnimalSoundActivity` | `implicit` | — |
| `com.android.settings.coolsound.AreaAnimalSoundPadActivity` | `implicit` | — |
| `com.android.settings.coolsound.CoolSoundMixMatchSettings` | `implicit` | — |
| `com.android.settings.MultiSimRingtoneActivity` | `implicit` | — |
| `com.xiaomi.misettings.usagestats.home.ui.PreferenceSubSettings` | `implicit` | — |
| `com.xiaomi.misettings.features.visualhealth.ui.VisualHealthDetailPage` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.features.screentime.ui.ScreenTimeDetailPage` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.UsageStatsMainActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.misettings.features.HomePage` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.MONKEY` |
| `com.xiaomi.misettings.features.screentime.ui.AppUsageLimitPage` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.ui.NewAppCategoryListActivity` | `true` | `miui.action.usagestas.NEW_APP_CATEGORY_LIST`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.features.screentime.ui.NameAndCategoryDetailPage` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.features.screentime.ui.DeviceLimitPage` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.usagestats.ExitMultiWindowActivity` | `true` | — |
| `com.xiaomi.misettings.features.visualhealth.sensor.remind.lock.LockActivity` | `false` | — |
| `com.xiaomi.misettings.display.ScreenExpertActivity` | `true` | `miui.intent.action.SCREEN_EXPERT`, `miui.intent.action.SCREEN_EXPERT_SEARCH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.display.RefreshRate.RefreshRateActivity` | `true` | `miui.intent.action.SCREEN_REFRESH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.display.RefreshRate.HighRefreshOptionsActivity` | `true` | `miui.intent.action.HIGH_REFRESH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.display.AntiFlickerMode.AntiFlickerActivity` | `true` | `miui.intent.action.ANTI_FLICKER`, `android.intent.category.DEFAULT` |
| `com.xiaomi.easymode.EasyModeActivity` | `true` | `com.xiaomi.action.ENTER_ELDERLY_MODE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.password.appcontrol.ui.AccessCheckActivity` | `true` | `miui.intent.action.MISETTINGS_CONTROL_CHECK_ACCESS_CONTROL`, `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.password.appcontrol.ui.PasswordSetActivity` | `false` | — |
| `com.xiaomi.misettings.password.appcontrol.ui.PasswordSelectActivity` | `false` | — |
| `com.xiaomi.misettings.password.applicationlock.ConfirmAccountActivity` | `false` | — |
| `com.xiaomi.misettings.password.appcontrol.ui.PasswordManageActivity` | `false` | — |
| `com.miui.appcontrol.ui.provision.StartControlProvisionActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.misettings.StartControlProvisionActivity` | `true` | — |
| `com.miui.appcontrol.ui.MiddleActivity` | `true` | `com.miui.parentalcontrol.action.MIDDLE`, `android.intent.category.DEFAULT` |
| `com.miui.appcontrol.ui.AccessCheckActivity` | `true` | `miui.intent.action.PARENTAL_CONTROL_CHECK_ACCESS_CONTROL`, `android.intent.category.DEFAULT` |
| `com.miui.appcontrol.ui.provision.BindEmailProvisionActivity` | `false` | — |
| `com.miui.appcontrol.ui.provision.PasswordSetProvisionActivity` | `false` | — |
| `com.miui.appcontrol.ui.provision.PickControlAppsProvisionActivity` | `false` | — |
| `com.miui.appcontrol.ui.FirstStartAppControlActivity` | `false` | — |
| `com.miui.appcontrol.ui.BindEmailActivity` | `false` | — |

*...and 7 additional activities omitted for brevity.*

### Services (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.misettings.usagestats.focusmode.service.FocusModeForeBackGroundMonitorService` | `implicit` | — |
| `com.xiaomi.misettings.usagestats.home.service.FetchAppNameService` | `false` | — |
| `org.hapjs.features.channel.ChannelService` | `true` | `org.hapjs.features.channel.action.BIND` |
| `com.xiaomi.misettings.usagestats.devicelimit.DeviceLimitMonitorService` | `false` | — |
| `com.xiaomi.misettings.usagestats.devicelimit.DeviceLimitProlongAppService` | `false` | — |
| `com.xiaomi.misettings.usagestats.devicelimit.CurrentNoLimitAppMonitorService` | `false` | — |
| `com.xiaomi.misettings.usagestats.controller.AppLimitService` | `false` | — |
| `com.xiaomi.misettings.usagestats.loadappname.LoadAppNameService` | `true` | — |
| `com.android.settings.coolsound.CoolSoundPreloadService` | `true` | — |
| `com.xiaomi.misettings.usagestats.widget.desktop.service.UsageStatsUpdateService` | `implicit` | — |
| `com.xiaomi.misettings.usagestats.service.AppCategoryLimitService` | `false` | — |
| `com.miui.greenguard.upload.UploadAppDataService` | `implicit` | — |
| `com.android.settings.banner.infos.MiTransferBannerJobService` | `false` | — |
| `com.xiaomi.misettings.usagestats.service.MainProcessService` | `implicit` | — |
| `com.xiaomi.misettings.features.visualhealth.sensor.VisualSensorService` | `true` | — |
| `com.miui.greenguard.devicelimit.DeviceLimitMonitorService` | `implicit` | — |
| `com.xiaomi.misettings.usagestats.service.SteadyOnService` | `implicit` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |

### Broadcast Receivers (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.misettings.usagestats.AppTimerReceiver` | `true` | `android.intent.action.LOCALE_CHANGED`, `miui.intent.action.settings.SCHEDULE_DEVICE_USAGE_MONITOR`, `miui.intent.action.settings.SCHEDULE_APP_LIMIT` |
| `com.android.settings.ThemeUpgradeReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.xiaomi.misettings.usagestats.widget.desktop.widget.SimpleUsageStatsWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.INNER_UPDATE` |
| `com.xiaomi.misettings.usagestats.widget.desktop.widget.NormalUsageStatsWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.INNER_UPDATE` |
| `com.android.settings.banner.infos.MiTransferBannerReceiver` | `false` | `android.provision.action.PROVISION_COMPLETE` |
| `com.xiaomi.misettings.usagestats.AppStartTimerReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED`, `miui.android.intent.action.SCREEN_OFF` |
| `com.miui.greenguard.manager.account.AccountStatusChangeReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.easymode.EasyModeReceiver` | `true` | `com.xiaomi.action.DESKTOP_LAUNCH_ELDERLY_MODE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `miui.settings.commonlib.ApplicationReceiverStub` | `true` | `miui.intent.action.RESTART_APP_STUB`, `android.intent.category.DEFAULT` |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.misettings.usagestats.dataprovider.ScreenTimeContentProvider` | `true` | — |
| `com.xiaomi.misettings.usagestats.dataprovider.ScreenTimeMainProcessProvider` | `implicit` | — |
| `com.xiaomi.misettings.MiSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.misettings.usagestats.provider.CompatFileProvider` | `false` | — |
| `com.xiaomi.misettings.usagestats.focusmode.data.TimerContentProvider` | `true` | — |
| `com.xiaomi.misettings.usagestats.widget.desktop.sp.PreferencesProvider` | `implicit` | — |
| `com.miui.greenguard.provider.ControlProvider` | `true` | — |
| `com.android.settings.banner.BannerProvider` | `true` | `miui.intent.action.SETTINGS_NOTIFICATION_PROVIDER` |
| `com.xiaomi.misettings.usagestats.provider.SharePreferencesProvider` | `implicit` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.misettings.usagestats.aiaction.AIActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |

### Custom Permissions Declared

- `com.xiaomi.misettings.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.misettings.SETTINGS_BANNER`
- `com.xiaomi.misettings.parental`
- `com.xiaomi.misettings.permission.ACCESS_SENSOR_SERVICE`
- `com.xiaomi.misettings.permission.EASYMODE`
- `com.xiaomi.misettings.permission.FOCUS_MODE`
- `com.xiaomi.misettings.screentime`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `cardview`
- `com.miui.okhttp`
- `com.miui.system`
- `core`
- `dynamicoverscroller`
- `folme`
- `graphics`
- `haptic`
- `nest`
- `nestedheader`
- `pinyin`
- `smooth`
- `spring`
- `springback`
- `textutilities`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.dfps.level`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.google.csp`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.remove_uri_80_flag`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.fps.switch.default`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data`
- `content://com.android.thememanager.theme_provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.desktop_widget.sp/boolean/key_has_accredit/false`
- `content://com.miui.powerkeeper.configure/highRefreshRateTable`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.Joyose.provider/game_list`
- `content://com.xiaomi.misetting.sp/get/boolean/`
- `content://com.xiaomi.misettings.usagestats.focusmode.data.TimerContentProvider`
- `content://com.xiaomi.misettings.usagestats.focusmode.data.TimerContentProvider/focus_mode_timers`
- `content://com.xiaomi.misettings.usagestats.focusmode.data.TimerContentProvider/focus_mode_timers/`
- `content://com.xiaomi.misettings.usagestats.screentimecontentprovider`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.RINGTONE_PICKER`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmmkv.so` | `509.8 KB` |

### Bundled Assets (`82` total, top 40 shown)

- `assets/afternoon.json` (`187.2 KB`)
- `assets/afternoon_s.json` (`187.6 KB`)
- `assets/dexopt/baseline.prof` (`2.1 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/door.json` (`13.8 KB`)
- `assets/door2_land.json` (`15.8 KB`)
- `assets/door2_port.json` (`12.8 KB`)
- `assets/fps_120hz.json` (`113.0 KB`)
- `assets/fps_144hz.json` (`73.1 KB`)
- `assets/fps_60hz.json` (`65.5 KB`)
- `assets/fps_90hz.json` (`74.7 KB`)
- `assets/fps_new.json` (`70.2 KB`)
- `assets/fps_new_pad.json` (`142.8 KB`)
- `assets/hourglass.json` (`7.5 KB`)
- `assets/image_door/img_0.png` (`4.1 KB`)
- `assets/image_door/img_1.png` (`4.1 KB`)
- `assets/image_door/img_2.png` (`7.7 KB`)
- `assets/image_door/img_3.png` (`6.9 KB`)
- `assets/image_door/img_4.png` (`6.6 KB`)
- `assets/image_door/img_5.png` (`7.8 KB`)
- `assets/image_door/img_6.png` (`13.8 KB`)
- `assets/image_empty/img_0.png` (`79.4 KB`)
- `assets/images/img_0.png` (`46.3 KB`)
- `assets/images/img_1.png` (`52.3 KB`)
- `assets/images_afternoon/img_0.png` (`0.4 KB`)
- `assets/images_afternoon/img_1.png` (`1.1 KB`)
- `assets/images_afternoon/img_2.png` (`1.0 KB`)
- `assets/images_afternoon_small/img_0.png` (`0.4 KB`)
- `assets/images_afternoon_small/img_1.png` (`1.1 KB`)
- `assets/images_afternoon_small/img_2.png` (`1.0 KB`)
- `assets/images_door2_land/img_0.png` (`0.7 KB`)
- `assets/images_door2_land/img_1.png` (`0.7 KB`)
- `assets/images_door2_land/img_2.png` (`2.9 KB`)
- `assets/images_door2_land/img_3.png` (`2.4 KB`)
- `assets/images_door2_land/img_4.png` (`2.8 KB`)
- `assets/images_door2_land/img_5.png` (`1.1 KB`)
- `assets/images_door2_port/img_0.png` (`0.7 KB`)
- `assets/images_door2_port/img_1.png` (`0.7 KB`)
- `assets/images_door2_port/img_2.png` (`2.9 KB`)
- `assets/images_door2_port/img_3.png` (`2.4 KB`)

