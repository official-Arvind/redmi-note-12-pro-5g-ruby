> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`28,593` classes, `204,227` methods, `0` native libs)

# `com.google.android.projection.gearhead`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Gearhead integration on Android 14.

- **Package Identifier**: `com.google.android.projection.gearhead`
- **Application UID / AppID**: `10130`
- **Shared User Setting**: `SharedUserSetting{f34a612 com.google.android.projection.gearhead/10130}`
- **Installation Path**: `/data/app/~~Fe-VxV8Wfrppv5-RrvqRmg==/com.google.android.projection.gearhead-AoM6YKulGlDauhobrKWITg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `18.1.664444-release` (`181664444`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.maps`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `13` | `Exported/Internal UI` |
| **Services** | `55` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `27` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .companion.RequestManifestPermissionsActivity
- .companion.settings.DefaultSettingsActivity
- .frx.SetupActivity
- com.android.settingslib.service.CatalystLaunchpadActivity
- com.google.android.apps.auto.carservice.gmscorecompat.FirstActivityImpl
- com.google.android.apps.auto.components.bugreport.BugreportHandlerActivity
- com.google.android.apps.auto.components.frx.phonescreen.WirelessPreflightActivity
- com.google.android.apps.auto.wireless.deeplink.DeepLinkResolver
- com.google.android.gearhead.vanagon.VnDrivingModeLauncherActivity
- com.google.android.gearhead.vanagon.VnLaunchPadActivity
- com.google.android.gearhead.vanagon.VnLaunchPadInternalActivity
- com.google.android.libraries.performance.primes.debug.PrimesEventActivity
- com.google.android.libraries.strictmode.penalties.notification.FullStackTraceActivity
```

### Background & IPC Services
```
- .apphost.TemplateAuxiliaryDisplayService
- .apphost.TemplateClusterService
- .apphost.TemplateFullScreenImmersiveService
- .apphost.TemplateImmersiveService
- .apphost.TemplateNavigationService
- .apphost.TemplatePartialImmersiveService
- .apphost.TemplateService
- .input.RotaryInputMethodService
- .input.TouchInputMethodService
- .media.MediaService
- .oem.AllCarAppsService
- .oem.OEMExitService
- .setup.SetupService
- .system.GhLifecycleService
- .system.ProjectionTrampolineFallbackService
... and 40 more services.
```

### Broadcast Receivers
```
- androidx.core.telecom.internal.MuteStateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.auto.carservice.frx.FrxReceiver
- com.google.android.apps.auto.carservice.gmscorecompat.CarBluetoothReceiver
- com.google.android.apps.auto.carservice.gmscorecompat.CarUsbReceiver
- com.google.android.apps.auto.carservice.gmscorecompat.CarUsbReceiverTPlus
- com.google.android.apps.auto.carservice.gmscorecompat.ComponentInitReceiver
- com.google.android.apps.auto.carservice.service.impl.GearheadCarServiceCallbacks$CarModeBroadcastReceiver
- com.google.android.apps.auto.components.bugreport.BugreportProjectionNotificationReceiver
- com.google.android.apps.auto.components.bugreport.BugreporterReceiver
- com.google.android.apps.auto.components.config.phenotype.receiver.FlagUpdaterReceiver
- com.google.android.apps.auto.components.connectivity.impl.ConnectivityEventHandlerImpl$ConnectivityEventBroadcastReceiver
- com.google.android.apps.auto.components.connectivity.impl.ConnectivityEventHandlerImpl$ConnectivityEventBroadcastReceiverNonExported
- com.google.android.apps.auto.components.connectivity.reset.ConnectionResetReceiver
... and 12 more receivers.
```

### Content Providers
```
- .companion.devsettings.DeveloperSettingsFileProvider
- .companion.settings.SettingsSearchProvider
- .startup.GearheadInitializationProvider
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- com.google.android.apps.auto.components.bugreport.BugreportFileProvider
- com.google.android.apps.auto.components.config.preferences.contentprovider.SharedPreferencesProvider
- com.google.android.apps.auto.components.coolwalk.provider.CoolwalkColorsProvider
- com.google.android.apps.auto.components.demand.audio.GhMicrophoneContentProvider
- com.google.android.apps.auto.components.projectionstate.ProjectionStateProvider
- com.google.android.apps.auto.components.troubleshooter.contentprovider.TroubleshooterContentProvider
- com.google.android.libraries.auto.template.icons.proxy.ProxyContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.projection.gearhead.permission.START_PROJECTED_ACTIVITY` | `signature` |
| `com.google.android.projection.gearhead.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.car.app.ACCESS_SURFACE` | `normal` |
| `androidx.car.app.NAVIGATION_TEMPLATES` | `normal` |
| `androidx.car.app.MAP_TEMPLATES` | `normal` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.projection.gearhead
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.projection.gearhead
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Fe-VxV8Wfrppv5-RrvqRmg==/com.google.android.projection.gearhead-AoM6YKulGlDauhobrKWITg==/base.apk .` and decompile using `jadx -d out com.google.android.projection.gearhead.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.projection.gearhead` or shared UID `10130`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s gearhead:V`
