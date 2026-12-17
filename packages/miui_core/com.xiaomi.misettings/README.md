> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`10,908` classes, `57,298` methods, `1` native libs)

# `com.xiaomi.misettings`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Misettings functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.misettings`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/MISettings/MISettings.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14.232.92.7360-phone` (`250109120`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `26` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .display.AntiFlickerMode.AntiFlickerActivity
- .display.RefreshRate.HighRefreshOptionsActivity
- .display.RefreshRate.RefreshRateActivity
- .display.ScreenExpertActivity
- .features.HomePage
- .features.screentime.ui.AppUsageLimitPage
- .features.screentime.ui.DeviceLimitPage
- .features.screentime.ui.NameAndCategoryDetailPage
- .features.screentime.ui.ScreenTimeDetailPage
- .features.visualhealth.ui.VisualHealthDetailPage
- .password.appcontrol.ui.AccessCheckActivity
- .usagestats.DeviceTimeoverActivity
- .usagestats.TimeoverActivity
- .usagestats.UsageStatsMainActivity
- .usagestats.focusmode.FocusSettingsActivity
... and 11 more activities.
```

### Background & IPC Services
```
- .features.visualhealth.sensor.VisualSensorService
- .usagestats.loadappname.LoadAppNameService
- com.android.settings.coolsound.CoolSoundPreloadService
- org.hapjs.features.channel.ChannelService
```

### Broadcast Receivers
```
- .usagestats.AppStartTimerReceiver
- .usagestats.AppTimerReceiver
- .usagestats.widget.desktop.widget.NormalUsageStatsWidget
- .usagestats.widget.desktop.widget.SimpleUsageStatsWidget
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.android.settings.ThemeUpgradeReceiver
- com.android.settings.banner.infos.MiTransferBannerReceiver
- com.miui.greenguard.manager.account.AccountStatusChangeReceiver
- com.xiaomi.easymode.EasyModeReceiver
... and 1 more receivers.
```

### Content Providers
```
- .MiSettingsSearchProvider
- .usagestats.aiaction.AIActionProvider
- .usagestats.dataprovider.ScreenTimeContentProvider
- .usagestats.dataprovider.ScreenTimeMainProcessProvider
- .usagestats.focusmode.data.TimerContentProvider
- .usagestats.provider.CompatFileProvider
- .usagestats.provider.SharePreferencesProvider
- .usagestats.widget.desktop.sp.PreferencesProvider
- androidx.startup.InitializationProvider
- com.android.settings.banner.BannerProvider
- com.miui.greenguard.provider.ControlProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.misettings.SETTINGS_BANNER` | `signature|privileged` |
| `com.xiaomi.misettings.screentime` | `signature` |
| `com.xiaomi.misettings.permission.FOCUS_MODE` | `signature` |
| `com.xiaomi.misettings.permission.ACCESS_SENSOR_SERVICE` | `signature|privileged` |
| `com.xiaomi.misettings.permission.EASYMODE` | `signature` |
| `com.xiaomi.misettings.parental` | `signature|privileged` |
| `com.xiaomi.misettings.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `com.miui.okhttp`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.misettings
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.misettings
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MISettings/MISettings.apk .` and decompile using `jadx -d out com.xiaomi.misettings.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.misettings` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s misettings:V`
