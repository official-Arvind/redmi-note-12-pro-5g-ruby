> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`19,029` classes, `90,065` methods, `0` native libs)

# `com.google.ambient.streaming`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Streaming integration on Android 14.

- **Package Identifier**: `com.google.ambient.streaming`
- **Application UID / AppID**: `10153`
- **Installation Path**: `/data/app/~~Hjri80eVF2bcX6Pgfn5LIw==/com.google.ambient.streaming-uFe5uMN8UXmBoxMTqtinnw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.0.1393.1036324617` (`100144660`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `8` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .appstreaming.core.StreamControlActivity
- .core.CompanionDeviceSetupActivity
- .multidevicesync.appcast.receiver.RemoteAppListActivity
- .multidevicesync.appcast.receiver.launcher.AppCastTrampolineActivity
- .multidevicesync.appcast.receiver.launcher.RemoteAppsLauncherActivity
- .multidevicesync.debug.ui.DeviceLinkDebugActivity
- .multidevicesync.devicelink.dtdi.DtdiIncomingConnectionWakeupActivity
- .multidevicesync.notificationsync.NotificationSyncSettingsActivity
```

### Background & IPC Services
```
- .api.ExoNearbySignalingService
- .appstreaming.cast.CastMirroringService
- .appstreaming.services.ExoCompanionDeviceService
- .multidevicesync.companion.CrossDeviceServicesCompanionDeviceService
- .service.CdsNotificationListenerService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .appstreaming.core.IncantationReceiver
- .appstreaming.core.StateRefreshReceiver
- .multidevicesync.appcast.broadcast.AppCastInitializer
- .multidevicesync.common.tidepool.InitializerBroadcastReceiver
- .multidevicesync.debug.broadcast.DebugInitializer
- .multidevicesync.devicelink.dtdi.broadcast.DeviceLinkBroadcastReceiver
- .multidevicesync.notificationsync.broadcastreceivers.MirroredNotificationBodyClickReceiver
- .multidevicesync.notificationsync.broadcastreceivers.NotificationSyncSetupActionReceiver
- .multidevicesync.notificationsync.broadcastreceivers.OpenRemoteSettingsServiceReceiver
- .multidevicesync.notificationsync.broadcastreceivers.RemoteNotificationActionBroadcastReceiver
- .multidevicesync.quickaccess.broadcast.QuickAccessInitializer
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
... and 1 more receivers.
```

### Content Providers
```
- .multidevicesync.appcast.receiver.search.AppCastFileProvider
- .multidevicesync.quickaccess.QuickAccessDocumentsProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.ambient.streaming.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.NEARBY_WIFI_DEVICES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_ADVERTISE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.UWB_RANGING: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_MEDIA_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
... and 5 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.ambient.streaming
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.ambient.streaming
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Hjri80eVF2bcX6Pgfn5LIw==/com.google.ambient.streaming-uFe5uMN8UXmBoxMTqtinnw==/base.apk .` and decompile using `jadx -d out com.google.ambient.streaming.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.ambient.streaming` or shared UID `10153`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s streaming:V`
