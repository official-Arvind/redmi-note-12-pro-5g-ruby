# `com.google.android.apps.wellbeing`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Wellbeing integration on Android 14.

- **Package Identifier**: `com.google.android.apps.wellbeing`
- **Application UID / AppID**: `10155`
- **Installation Path**: `/data/app/~~Dk8V7kB0czv9uTVXFwtrvw==/com.google.android.apps.wellbeing-32wmIpXu4s6xpBn4nAzHgA==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.46.949667801 (865347)` (`865347`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.maps, com.google.android.apps.kids.familylink, com.google.android.apps.kids.familylinkhelper, com.google.android.gms`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `37` | `Exported/Internal UI` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `67` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .appconfig.suspend.gateway.SuspendedAppDetailsDeepLink
- .appdetails.AppInfoSettingsActivity
- .appindexing.impl.UrlHandlerActivity
- .applimits.ui.AppLimitsSettingsActivity
- .autodnd.impl.FirstAutoDndNotificationActionActivity
- .autodnd.ui.AutoDndActivity
- .autodnd.ui.AutoDndGesturesSettingsActivity
- .autodnd.ui.AutoDndNotificationEntryActivity
- .common.ui.quicksettings.QuickSettingsTileLongPressActivity
- .coughandsnore.consent.ui.ConsentGatewayActivity
- .dashboard.DashboardSettingsActivity
- .datamanagement.accessrequest.ExternalAccessRequestActivity
- .datamanagement.optin.ui.ExportedBedtimeDataOptInActivity
- .datamanagement.ui.ExportedDataAccessSettingsActivity
- .focusmode.quicksettings.ui.FocusModeQuickSettingsOnboardingActivity
... and 22 more activities.
```

### Background & IPC Services
```
- .azr.impl.AzrConditionProviderService
- .focusmode.quicksettings.FocusModeTileService
- .screen.ui.GrayscaleTileService
- .web.wellbeing.impl.WellbeingService
- androidx.appfunctions.ExtensionAppFunctionService
- androidx.appfunctions.PlatformAppFunctionService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .alarm.NextAlarmClockChangedReceiver_Receiver
- .ambientcontext.AmbientContextEventDetectedReceiver_Receiver
- .api.launcher.impl.LauncherActionBroadcastReceiver_Receiver
- .appconfig.limit.impl.AppUsageLimitObserverBroadcastReceiver_Receiver
- .appconfig.limit.impl.AppUsageObserverBroadcastReceiver_Receiver
- .appconfig.limit.impl.MidnightAlarmBroadcastReceiver_Receiver
- .appconfig.service.impl.UsageLimitServicePackageReplacedBroadcastReceiver_Receiver
- .appconfig.sessiontimer.impl.SessionEndedBroadcastReceiver_Receiver
- .appconfig.sessiontimer.impl.SessionStepBroadcastReceiver_Receiver
- .appconfig.suspend.impl.PackageUnsuspendedManuallyBroadcastReceiver_Receiver
- .appindexing.impl.WellbeingAppIndexingUpdateReceiver_Receiver
- .autodnd.discovery.AutoDndDiscoveryNotificationDismissedReceiver_Receiver
- .autodnd.impl.AutoDndFenceBroadcastReceiver_Receiver
- .bedtime.manager.SyncBedtimeBroadcastReceiver_Receiver
- .common.notification.channelstate.NotificationChannelStateChangeReceiver_Receiver
... and 52 more receivers.
```

### Content Providers
```
- .api.impl.WellbeingSettingsProvider
- .autodnd.ui.SettingsContentProvider
- .searchindexables.impl.WellbeingSearchIndexablesProvider
- .slices.impl.WellbeingSliceProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.wellbeing.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|GRANTED_BY_ROLE]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACTIVITY_RECOGNITION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_BACKGROUND_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.google.android.apps.wellbeing.speedbumps.confirmapplaunch.ConfirmAppLaunchSpeedbumpsDeepLink
- com.google.android.apps.wellbeing.powerstate.impl.PowerStateNestDockSignalsReceiver_Receiver
- com.google.android.apps.wellbeing.settings.LauncherActivity
- com.google.android.apps.wellbeing.settings.MultiPaneLauncherActivity
- com.google.android.apps.wellbeing.autodnd.ui.AutoDndGesturesSettingsActivity
- enabledComponents:
- com.google.android.apps.wellbeing.sleepinsights.ui.SleepInsightsDailyViewGatewayActivity
... and 7 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.android.extensions.appfunctions`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.apps.wellbeing
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.apps.wellbeing
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~Dk8V7kB0czv9uTVXFwtrvw==/com.google.android.apps.wellbeing-32wmIpXu4s6xpBn4nAzHgA== .` and decompile using `jadx -d out com.google.android.apps.wellbeing.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.wellbeing` or shared UID `10155`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s wellbeing:V`
