# Deep Reverse Engineering Analysis: `com.xiaomi.calendar`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.calendar` |
| **Label** | `Calendar` |
| **APK Path** | `/data/app/~~NNb4tqZZIYdSNZXf-pV7cw==/com.xiaomi.calendar-qDPcXJ-XIzRPo4qU6lHHww==/base.apk` |
| **APK Size** | `26.73 MB` (`28,031,861` bytes) |
| **SHA-256** | `1101730992608889b3e011698bc55f2606e0286db65a38b5764ba18ddbd1676e` |
| **Version** | `16.14.0` (code `161400000`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a armeabi-v7a x86` |
| **Signing Certs** | `META-INF/RELEASEK.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `19,405` | **Methods**: `139,121` | **Fields**: `67,038` | **Strings**: `109,187`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlin.reflect.jvm.internal` | `1646` |
| `com.google.common.collect` | `1101` |
| `com.google.android.material` | `667` |
| `com.google.android.appfunctions` | `588` |
| `net.fortuna.ical4j.model` | `415` |
| `com.android.calendar.event` | `397` |
| `org.apache.commons.collections4` | `339` |
| `com.google.common.util` | `327` |
| `kotlinx.coroutines.flow` | `296` |
| `org.conscrypt` | `287` |
| `com.android.calendar.homepage` | `256` |
| `com.android.calendar.cards` | `245` |
| `com.miui.calendar.util` | `225` |
| `com.miui.maml.elements` | `197` |
| `com.bumptech.glide.load` | `191` |
| `com.xiaomi.passport.ui` | `186` |
| `kotlinx.coroutines` | `183` |
| `org.xbill.DNS` | `178` |
| `com.miui.maml` | `172` |
| `androidx.appcompat.widget` | `170` |
| `com.google.common.base` | `165` |
| `org.apache.commons.lang3` | `160` |
| `com.android.calendar.common` | `146` |
| `com.android.calendar.syncer` | `146` |
| `androidx.core.view` | `135` |
| `androidx.fragment.app` | `133` |
| `androidx.lifecycle` | `131` |
| `com.google.common.cache` | `128` |
| `com.google.gson.internal` | `128` |
| `com.google.common.graph` | `126` |
| `kotlinx.coroutines.channels` | `125` |
| `androidx.recyclerview.widget` | `124` |
| `com.miui.calendar.view` | `123` |
| `com.xiaomi.accountsdk.account` | `121` |
| `miuix.appcompat.app` | `101` |

### AIDL / Binder IPC Stubs

- `at.bitfire.cert4android.ICustomCertService$Stub`
- `at.bitfire.cert4android.ICustomCertService$Stub$Proxy`
- `at.bitfire.cert4android.IOnCertificateDecision$Stub`
- `at.bitfire.cert4android.IOnCertificateDecision$Stub$Proxy`
- `com.miui.analytics.ICore$Stub`
- `com.miui.analytics.ICore$Stub$Proxy`
- `com.xiaomi.ad.feedback.IAdFeedbackListener$Stub`
- `com.xiaomi.ad.feedback.IAdFeedbackListener$Stub$Proxy`
- `com.xiaomi.ad.feedback.IAdFeedbackService$Stub`
- `com.xiaomi.ad.feedback.IAdFeedbackService$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `86` | **Services**: `31` | **Receivers**: `25` | **Providers**: `7`
- **Uses Permissions**: `83` | **Custom Permissions**: `5` | **Shared Libraries**: `16`

### Activities (`86`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.calendar.detail.SubscribeGroupActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.calendar.alerts.NotificationMiddleActivity` | `true` | — |
| `com.android.calendar.homepage.CalendarTinyRouteInterceptActivity` | `true` | — |
| `com.android.calendar.homepage.AllInOneActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.calendar.AllInOneActivity` | `true` | — |
| `com.miui.calendar.permission.RequestPermissionsActivity` | `false` | — |
| `com.android.calendar.event.EventInfoActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.calendar.common.ShareActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.calendar.event.EditEventActivity` | `true` | `android.intent.action.EDIT`, `android.intent.action.INSERT`, `android.intent.category.DEFAULT` |
| `com.android.calendar.event.CalendarAccountActivity` | `false` | — |
| `com.android.calendar.event.GoogleCalendarUriIntentFilter` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.calendar.selectcalendars.SelectVisibleCalendarsActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.calendar.selectcalendars.GlobalSelectVisibleCalendarsActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.calendar.selectcalendars.CalendarAccountSettingActivity` | `false` | `com.miui.action.CALENDAR_ACCOUNT_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.calendar.holiday.HolidayInfoActivity` | `implicit` | — |
| `com.android.calendar.settings.CalendarActionbarSettingsActivity` | `true` | `miui.intent.action.APP_SETTINGS` |
| `com.android.calendar.settings.ReminderModeActivity` | `true` | — |
| `com.android.calendar.settings.PopupAlertSettingActivity` | `true` | — |
| `com.android.calendar.settings.AlarmDefaultEventPreferencesActivity` | `true` | — |
| `com.android.calendar.settings.FeatureSettingsActionbarActivity` | `true` | — |
| `com.android.calendar.locale.LocaleCalendarListActivity` | `false` | — |
| `com.android.calendar.settings.GlobalFestivalActivity` | `false` | — |
| `com.android.calendar.settings.SmsImportActionbarActivity` | `true` | — |
| `com.android.calendar.settings.TimeZoneActionbarActivity` | `true` | — |
| `com.android.calendar.settings.UserExperienceActionBarActivity` | `true` | — |
| `com.android.calendar.settings.PrivacyPermissionActivity` | `true` | — |
| `com.android.calendar.settings.AboutCalendarActivity` | `true` | — |
| `com.android.calendar.settings.PermissionDescriptionActivity` | `true` | — |
| `com.android.calendar.settings.NoPermissionCalendarActivity` | `true` | — |
| `com.android.calendar.dragview.DragViewActivity` | `true` | — |
| `com.android.calendar.widget.MonthWidgetSettings` | `true` | `android.appwidget.action.APPWIDGET_CONFIGURE` |
| `com.android.calendar.alerts.AlertActivity` | `true` | — |
| `com.android.calendar.widget.edit.WidgetDateEditActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.calendar.huangli.HuangLiDetailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.miui.calendar.detail.CardDetailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.miui.calendar.repeats.RepeatActivity` | `true` | — |
| `com.miui.calendar.repeats.CustomRepeatActivity` | `true` | — |
| `com.miui.calendar.repeats.RepeatEndActivity` | `true` | — |
| `com.miui.calendar.detail.HoroscopeSelectActivity` | `true` | — |
| `com.miui.calendar.detail.FortuneSettingsActivity` | `true` | — |
| `com.miui.calendar.limit.LimitSettingsActivity` | `true` | — |
| `com.android.calendar.selectcalendars.AccountSettingsActivity` | `true` | — |
| `com.miui.calendar.shift.ShiftSettingsActivity` | `true` | — |
| `com.miui.calendar.holiday.HolidayDetailActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.calendar.birthday.ContactBirthdayActivity` | `true` | — |

*...and 41 additional activities omitted for brevity.*

### Services (`31`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.calendar.widget.AgendaWidgetService` | `false` | — |
| `com.android.calendar.widget.MonthWidgetService` | `false` | — |
| `com.android.calendar.widget.MonthWidgetEventService` | `false` | — |
| `com.android.calendar.alerts.DismissAlarmsService` | `false` | — |
| `com.android.calendar.common.AsyncQueryServiceHelper` | `implicit` | — |
| `com.android.calendar.common.CacheService` | `false` | — |
| `com.miui.calendar.detail.UpdateUserCardService` | `false` | — |
| `com.miui.calendar.insertevent.InsertEventService` | `false` | — |
| `com.miui.calendar.job.RemoteJobService` | `true` | — |
| `com.miui.calendar.job.LimitJobService` | `true` | — |
| `com.miui.calendar.job.StatJobService` | `true` | — |
| `com.miui.calendar.job.StatDailyJobService` | `true` | — |
| `com.miui.calendar.job.DaysOffJobService` | `true` | — |
| `com.miui.calendar.job.DataMigrationAnniversaryJobService` | `true` | — |
| `com.miui.calendar.job.WidgetImageJobService` | `true` | — |
| `com.miui.calendar.holiday.HolidayService` | `false` | — |
| `com.miui.calendar.holiday.CommonJobIntentService` | `false` | — |
| `com.miui.calendar.alerts.AlertMigrationService` | `false` | — |
| `com.miui.calendar.thirdparty.ThirdPartyEventService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.calendar.event.travel.FlightCheckInService` | `false` | — |
| `com.android.calendar.syncer.account.AccountAuthenticatorService` | `false` | — |
| `com.android.calendar.syncer.adapter.CalendarSyncAdapterService` | `true` | — |
| `com.android.calendar.syncer.CalDavService` | `implicit` | — |
| `at.bitfire.cert4android.CustomCertService` | `implicit` | — |
| `com.google.android.appfunctions.service.MainAppFunctionService` | `true` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`25`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.calendar.widget.MonthWidgetReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED`, `com.miui.action.MIDNIGHT`, `android.intent.action.TIME_SET` |
| `com.android.calendar.widget.AgendaWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `android.intent.action.TIMEZONE_CHANGED`, `com.miui.action.MIDNIGHT` |
| `com.android.calendar.widget.MonthWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.intent.action.MONTH_CHANGED_NEXT`, `miui.intent.action.MONTH_CHANGED_PREV` |
| `com.android.calendar.widget.AgendaWidgetService$CalendarFactory` | `true` | `android.intent.action.TIMEZONE_CHANGED`, `com.miui.action.MIDNIGHT`, `android.intent.action.TIME_SET` |
| `com.android.calendar.alerts.AlertReceiver` | `true` | `android.intent.action.EVENT_REMINDER`, `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET` |
| `com.android.calendar.alerts.AlertLaterReceiver` | `true` | — |
| `com.miui.calendar.job.CalendarJobReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.miui.action.MIDNIGHT` |
| `com.android.calendar.common.LocaleChangeReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.miui.calendar.sms.SmsReceiver` | `true` | — |
| `com.miui.calendar.ad.DownloadInstallReceiver` | `true` | — |
| `com.miui.unifiedAdSdk.UpdateBroadCast` | `true` | `miui.intent.action.ad.UNIFIED_AD_UPDATING` |
| `com.android.calendar.common.retrofit.MockBroadcastReceiver` | `true` | — |
| `com.android.calendar.common.MidnightReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.android.calendar.common.ShortcutsReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.miui.action.MIDNIGHT`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.calendar.alarm.CalendarAlarmReceiver` | `true` | `com.miui.action.CALENDARALARM` |
| `com.market.sdk.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.calendar.common.CalendarRecentSuggestionsProvider` | `implicit` | — |
| `com.miui.calendar.util.CompatFileProvider` | `false` | — |
| `com.miui.calendar.provider.MiuiCalendarProvider` | `true` | — |
| `com.android.calendar.settings.CalendarSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.android.calendar.permission.MIPUSH_RECEIVE`
- `com.miui.calendar.permission.ALERT_REMINDER_LATER`
- `com.xiaomi.calendar.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.calendar.permission.READ_CALENDAR`
- `com.xiaomi.calendar.permission.WRITE_CALENDAR`

### Shared & Native Library Dependencies

- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `blurdrawable`
- `com.android.extensions.appfunctions`
- `com.google.android.backup.api_key`
- `com.miui.bugreport.DEFAULT_LOG_DIR`
- `com.miui.system`
- `devicebaseinfo`
- `log`
- `miui.screenOrientation`
- `miui.supportFlipFullScreen`
- `miui.supportRequiredModifiable`
- `org.apache.http.legacy`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.cpu.abi`
- `ro.product.cpu.abi2`
- `ro.product.cpu.abilist`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://calendar.miui.com/new_agenda`
- `content://calendar.miui.com/next_agenda`
- `content://calendar.miui.com/setup`
- `content://com.android.calendar/events`
- `content://com.android.calendar/time/`
- `content://com.android.calendar/user_notice_agreed`
- `content://com.android.email.provider/message`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.mi.health.provider.menstruation`
- `content://com.miui.calendar/ctaPermission`
- `content://com.miui.home.app.hide`
- `content://com.miui.maml.provider`
- `content://com.miui.personalassistant.travel/external/enabled`
- `content://com.miui.todo.provider/todo`
- `content://com.miui.todo.provider/todo/out_finish`
- `content://com.miui.todo.provider/todo/outer`
- `content://com.xiaomi.aicr.action.provider`
- `content://com.xiaomi.aicr.provider.CalendarCapabilityProvider`
- `content://weather/getWeatherByLocation`
- `content://weather/weather`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EDIT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.NEW_OUTGOING_CALL`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.PACKAGE_FULLY_REMOVED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`8`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libMiMainColor.so` | `354.2 KB` |
| `lib/arm64-v8a/libconscrypt_jni.so` | `1.95 MB` |
| `lib/arm64-v8a/libmiuiblursdk.so` | `930.4 KB` |
| `lib/armeabi-v7a/libMiMainColor.so` | `225.8 KB` |
| `lib/armeabi-v7a/libconscrypt_jni.so` | `1.20 MB` |
| `lib/armeabi-v7a/libmiuiblursdk.so` | `553.9 KB` |
| `lib/x86/libMiMainColor.so` | `369.8 KB` |
| `lib/x86/libconscrypt_jni.so` | `2.09 MB` |

### Bundled Assets (`25` total, top 40 shown)

- `assets/app_function.xml` (`3.0 KB`)
- `assets/cake.json` (`8.6 KB`)
- `assets/cake_dark.json` (`8.6 KB`)
- `assets/dexopt/baseline.prof` (`1.5 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/flag.json` (`4.0 KB`)
- `assets/flag_dark.json` (`4.0 KB`)
- `assets/fonts/Mitype2018-60.otf` (`4.0 KB`)
- `assets/fonts/Mitype2018-70.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-90.otf` (`4.1 KB`)
- `assets/huangli.idf` (`201.6 KB`)
- `assets/maml/darkMode/bg.png` (`0.9 KB`)
- `assets/maml/darkMode/bgmask.png` (`9.6 KB`)
- `assets/maml/darkMode/board.png` (`2.8 KB`)
- `assets/maml/darkMode/manifest.xml` (`4.1 KB`)
- `assets/maml/darkMode/shape.png` (`0.5 KB`)
- `assets/maml/normalMode/bg.png` (`0.8 KB`)
- `assets/maml/normalMode/bgmask.png` (`25.5 KB`)
- `assets/maml/normalMode/board.png` (`2.9 KB`)
- `assets/maml/normalMode/manifest.xml` (`4.1 KB`)
- `assets/maml/normalMode/shape.png` (`0.5 KB`)
- `assets/star.json` (`7.6 KB`)
- `assets/star_dark.json` (`7.6 KB`)
- `assets/tick.json` (`4.3 KB`)
- `assets/tick_dark.json` (`4.3 KB`)

