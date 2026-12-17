> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`72,954` classes, `582,059` methods, `19` native libs)

# `com.google.android.apps.maps`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Maps integration on Android 14.

- **Package Identifier**: `com.google.android.apps.maps`
- **Application UID / AppID**: `10197`
- **Installation Path**: `/data/app/~~FM4nfA8KM65gEJrihmSzjA==/com.google.android.apps.maps-xBO7WYn9FQBLcBAUzreYBw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `26.44.06.1006895251` (`1068856906`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.stargate, com.google.android.gms, com.google.android.googlequicksearchbox, com.google.android.carassistant, com.google.android.apps.speechservices, com.google.android.projection.gearhead, com.waze, com.felicanetworks.mfc...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `16` | `Exported/Internal UI` |
| **Services** | `20` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `41` | `System Event Listeners` |
| **Content Providers** | `10` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .UgcTabActivity
- androidx.media3.session.BluetoothValidationActivity
- com.google.android.apps.gmm.ar.glasses.GlassesMapsActivity
- com.google.android.apps.gmm.car.firstrun.GmmProjectedFirstRunActivity
- com.google.android.apps.gmm.car.projected.firstrun.GmmProjectedFirstRunActivity
- com.google.android.apps.gmm.directions.appwidget.CreateDirectionsShortcutActivity
- com.google.android.apps.gmm.locationsharing.widget.LocationSharingCreateShortcutActivity
- com.google.android.apps.gmm.locationsharing.widget.SelectedPersonCreateShortcutActivity
- com.google.android.apps.gmm.navigation.ui.freenav.shortcut.FreeNavCreateShortcutActivity
- com.google.android.apps.gmm.traffic.shortcut.TrafficHubCreateShortcutActivity
- com.google.android.libraries.strictmode.penalties.notification.FullStackTraceActivity
- com.google.android.maps.MapsActivity
- com.google.android.maps.MapsPreviewActivity
- com.google.android.maps.PlacesActivity
- com.google.android.maps.driveabout.app.DestinationActivity
... and 1 more activities.
```

### Background & IPC Services
```
- com.google.android.apps.gmm.ar.glasses.GlassesMapsService
- com.google.android.apps.gmm.car.GmmCarProjectionService
- com.google.android.apps.gmm.car.LimitedGmmCarProjectionService
- com.google.android.apps.gmm.car.WidescreenWidgetLimitedGmmCarProjectionService
- com.google.android.apps.gmm.car.assistant.service.AssistantEndpointService
- com.google.android.apps.gmm.car.projected.auxiliarymap.GmmCarAuxiliaryProjectionService
- com.google.android.apps.gmm.car.projected.service.CarNavigationProviderService
- com.google.android.apps.gmm.cloudmessage.receiver.FcmService
- com.google.android.apps.gmm.location.federatedlocation.FederatedLocationResultHandlingService
- com.google.android.apps.gmm.location.federatedlocation.MoonlanderExampleStoreService
- com.google.android.apps.gmm.navigation.assistant.NavAssistantEndpointService
- com.google.android.apps.gmm.place.timeline.service.postvisitbadge.PostVisitBadgeService
- com.google.android.apps.gmm.ugc.phototaken.PhotoTakenNotifierService
- com.google.android.apps.gmm.wearable.GmmWearableListenerService
- com.google.android.build.data.PropertiesServiceHolder
... and 5 more services.
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.gmm.ataplace.notifications.AtAPlaceNotificationReceiver
- com.google.android.apps.gmm.backup.GmmBackupBroadcastReceiver
- com.google.android.apps.gmm.cloudmessage.chime.ChimeCloudMessageReceiver
- com.google.android.apps.gmm.features.directions.commute.notification.CommuteNotificationReceiver
- com.google.android.apps.gmm.geofence.GeofenceBroadcastReceiver
- com.google.android.apps.gmm.geofence.GeofenceLocationAvailabilityManager$LocationProviderChangeBroadcastReceiver
- com.google.android.apps.gmm.geofence.RestartDetectionBroadcastReceiver
- com.google.android.apps.gmm.kits.location.csl.CurrentSemanticLocationReceiver
- com.google.android.apps.gmm.kits.location.intelligence.impl.PulpCacheBroadcastReceiver
- com.google.android.apps.gmm.locationsharing.reporting.LsrBroadcastReceiver
- com.google.android.apps.gmm.locationsharing.reporting.RestartDetectionBroadcastReceiver
- com.google.android.apps.gmm.locationsharing.usr.LocationAvailabilityChecker$LocationProvidersChangedBroadcastReceiver
... and 26 more receivers.
```

### Content Providers
```
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- androidx.startup.InitializationProvider
- com.google.android.apps.gmm.directions.livetrips.ondevicesignal.filesharer.SafeFileProvider
- com.google.android.apps.gmm.navigation.feedback.impl.SafeFileProvider
- com.google.android.apps.gmm.util.fileprovider.SafeFileProvider
- com.google.android.gms.learning.internal.BackgroundProcessDetectorContentProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
- com.google.android.libraries.sharing.sharekit.provider.ShareKitContentProvider
- com.google.android.maps.MapsActivity
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.maps.permission.TIMELINE_POST_VISIT_BADGE` | `signature` |
| `com.google.android.apps.maps.permission.ASSISTANT_GRPC_SYNC` | `normal` |
| `com.google.android.apps.maps.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|524288]
- com.google.android.gms.permission.CAR_SPEED: granted=true, flags=[ USER_SET]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACTIVITY_RECOGNITION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_BACKGROUND_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
... and 9 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.android.extensions.xr`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `libOpenCL.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.maps
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.maps
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~FM4nfA8KM65gEJrihmSzjA==/com.google.android.apps.maps-xBO7WYn9FQBLcBAUzreYBw==/base.apk .` and decompile using `jadx -d out com.google.android.apps.maps.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.maps` or shared UID `10197`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s maps:V`
