> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`17,629` classes, `151,718` methods, `0` native libs)

# `com.android.deskclock`

> **Category**: `hyperos_apps` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Deskclock capabilities.

- **Package Identifier**: `com.android.deskclock`
- **Application UID / AppID**: `10179`
- **Installation Path**: `/data/app/~~_5250nteIhRO6O_KI2kvsw==/com.android.deskclock-k_HtdHjvkpxPjVNG5Xzfxw==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `16.55.0` (`1304005500`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.weather2, com.miui.player, com.xiaomi.smarthome, com.lbe.security.miui, com.android.thememanager, com.mi.health, com.miui.voiceassist, com.xiaomi.wearable...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `10` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `7` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .DeskClockTabActivity
- .HandleActivityIntent
- .HandleSetAlarmActivity
- .MyAiActionActivity
- .ShortcutTrampolineActivity
- .alarm.lifepost.LifePostSettingActivity
- .settings.AlarmRingtonePickerActivity
- .settings.SettingsActivity
- .worldclock.TimezoneSearchActivity
- .worldclock.WorldClockEditActivity
```

### Background & IPC Services
```
- .addition.backup.ClockBackupService
- .alarm.alert.AlarmService
- com.google.android.appfunctions.service.MainAppFunctionService
```

### Broadcast Receivers
```
- .AlarmBootInitReceiver
- .AlarmInitReceiver
- .AlarmReceiver
- .MiShowReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- com.miui.voiceassist.mvs.client.MvsClientReceiver
- miui.settings.commonlib.ApplicationReceiverStub
```

### Content Providers
```
- .AlarmProvider
- .MyAiActionProvider
- .addition.AdditionProvider
- .alarm.bedtime.BedtimeProvider
- .alarm.lifepost.model.LifePostProvider
- .settings.ClockSettingSearchProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.ACCESS_ALARM_PROVIDER` | `signature|privileged` |
| `miui.permission.ALARM_RINGTONE_PICKER` | `signature|privileged` |
| `com.android.deskclock.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- enabledComponents:
- com.android.deskclock.AlarmBootInitReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`, `com.android.extensions.appfunctions`
- **Library File Dependencies**: `/system_ext/framework/gson.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.deskclock
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.deskclock
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~_5250nteIhRO6O_KI2kvsw==/com.android.deskclock-k_HtdHjvkpxPjVNG5Xzfxw==/base.apk .` and decompile using `jadx -d out com.android.deskclock.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.deskclock` or shared UID `10179`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s deskclock:V`
