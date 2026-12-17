> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`19,405` classes, `139,121` methods, `8` native libs)

# `com.xiaomi.calendar`

> **Category**: `hyperos_apps` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Calendar capabilities.

- **Package Identifier**: `com.xiaomi.calendar`
- **Application UID / AppID**: `10166`
- **Installation Path**: `/data/app/~~NNb4tqZZIYdSNZXf-pV7cw==/com.xiaomi.calendar-qDPcXJ-XIzRPo4qU6lHHww==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `16.14.0` (`161400000`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.tencent.mm, com.tencent.mobileqq, com.facebook.katana, com.sina.weibo...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `34` | `Exported/Internal UI` |
| **Services** | `6` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `24` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.calendar.common.ShareActivity
- com.android.calendar.datecalculate.DateCalculateInfoActivity
- com.android.calendar.event.EditEventActivity
- com.android.calendar.event.EditTrainEventActivity
- com.android.calendar.event.EventInfoActivity
- com.android.calendar.event.GoogleCalendarUriIntentFilter
- com.android.calendar.homepage.AllInOneActivity
- com.android.calendar.selectcalendars.CalendarAccountSettingActivity
- com.android.calendar.selectcalendars.GlobalSelectVisibleCalendarsActivity
- com.android.calendar.selectcalendars.SelectVisibleCalendarsActivity
- com.android.calendar.settings.CalendarActionbarSettingsActivity
- com.android.calendar.web.CalendarWebViewActivity
- com.android.calendar.widget.MonthWidgetSettings
- com.android.calendar.widget.edit.WidgetDateEditActivity
- com.miui.calendar.detail.CardDetailActivity
... and 19 more activities.
```

### Background & IPC Services
```
- com.android.calendar.syncer.account.AccountAuthenticatorService
- com.android.calendar.syncer.adapter.CalendarSyncAdapterService
- com.google.android.appfunctions.service.MainAppFunctionService
- com.miui.calendar.thirdparty.ThirdPartyEventService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.android.calendar.alerts.AlertLaterReceiver
- com.android.calendar.alerts.AlertReceiver
- com.android.calendar.common.LocaleChangeReceiver
- com.android.calendar.common.MidnightReceiver
- com.android.calendar.common.ShortcutsReceiver
- com.android.calendar.common.retrofit.MockBroadcastReceiver
- com.android.calendar.widget.AgendaWidgetProvider
... and 9 more receivers.
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.calendar.common.CalendarRecentSuggestionsProvider
- com.android.calendar.settings.CalendarSettingsSearchProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.calendar.provider.MiuiCalendarProvider
- com.miui.calendar.util.CompatFileProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.calendar.permission.READ_CALENDAR` | `signature|privileged` |
| `com.xiaomi.calendar.permission.WRITE_CALENDAR` | `signature|privileged` |
| `com.android.calendar.permission.MIPUSH_RECEIVE` | `signature` |
| `com.miui.calendar.permission.ALERT_REMINDER_LATER` | `signature|privileged` |
| `com.xiaomi.calendar.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CALENDAR: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- enabledComponents:
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `com.android.extensions.appfunctions`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.calendar
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.calendar
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~NNb4tqZZIYdSNZXf-pV7cw==/com.xiaomi.calendar-qDPcXJ-XIzRPo4qU6lHHww==/base.apk .` and decompile using `jadx -d out com.xiaomi.calendar.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.calendar` or shared UID `10166`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s calendar:V`
