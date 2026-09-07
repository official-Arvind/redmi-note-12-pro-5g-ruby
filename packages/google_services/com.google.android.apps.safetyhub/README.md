# `com.google.android.apps.safetyhub`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Safetyhub integration on Android 14.

- **Package Identifier**: `com.google.android.apps.safetyhub`
- **Application UID / AppID**: `10150`
- **Installation Path**: `/data/app/~~OhFpUW7vHLR_oUGBzH3coQ==/com.google.android.apps.safetyhub-zEvDFnsyTb031ebQyfsrBA==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2026.07.23.955891548.2-release_gms` (`100877857`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.maps, com.google.android.apps.gmm, com.google.android.apps.gmm.fishfood, com.google.android.apps.gmm.dev, com.android.emergency, com.google.android.apps.wear.companion, com.google.android.apps.chrome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `27` | `Exported/Internal UI` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `26` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .LauncherActivity
- .emergencycall.settings.LegacyEmergencyCallSettingsActivity
- .emergencycontacts.settings.EmergencyContactSettings
- .emergencycontacts.settings.EmergencyContactsPlatformSettings
- .emergencydialer.ui.EmergencyDialerActivity
- .emergencyrecording.settings.EmergencyRecordingSettingsActivity
- .emergencysharing.checkin.CheckinActivity
- .emergencysharing.onboarding.IncidentOnboardingActivity
- .emergencysharing.settings.EmergencySharingSettingsActivity
- .emergencysharing.settings.SafetyCheckSettingsActivity
- .emergencysharing.ui.CurrentIncidentActivity
- .emergencysos.settings.EmergencySosSettings
- .emergencysos.settings.EmergencySosSettingsActivity
- .emergencysos.settings.EmergencySosSettingsTipsEntry
- .emergencysos.ui.EmergencySosActivity
... and 12 more activities.
```

### Background & IPC Services
```
- .els.SafetyHubProvideAdditionalEmergencyInformationService
- .emergencyrecording.postprocess.impl.RecordingPostProcessService
- .emergencysharing.foregroundservice.IncidentForegroundService
- .fcmreceiver.FcmReceiverService
- .setupflow.safetysuw.tasks.SafetyOnboardingTaskManagerService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- .common.devicestatus.dataservice.impl.DeviceStatusBroadcastReceiver_Receiver
- .common.notification.impl.NotificationDismissalReceiver_Receiver
- .emergencycall.receiver.ESosEmergencyCallEndBroadcastReceiver_Receiver
- .emergencydialer.ui.ImeiOnLockscreenCapabilityReceiver
- .emergencysharing.receiver.IncidentCommandBroadcastReceiver_Receiver
- .emergencysharing.receiver.IncidentTimezoneChangedBroadcastReceiver_Receiver
- .emergencysharing.receiver.LsrBroadcastReceiver_Receiver
- .emergencysos.receiver.EsosDontShowNotificationAgainReceiver_Receiver
- .localechange.LocaleChangedBroadcastReceiver_Receiver
- .startup.StartupBroadcastReceiver_Receiver
- .userpref.backup.impl.UserPrefInitBroadcastReceiver_Receiver
- android.content.BroadcastReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
... and 11 more receivers.
```

### Content Providers
```
- .common.debug.DebugProvider
- .emergencycontacts.settings.EmergencyContactsSettingSummaryContentProvider
- .emergencyrecording.data.impl.EmergencyRecordingFileProvider
- .platformsettings.EmergencyInfoSuggestionStateProvider
- .platformsettings.search.EmergencySearchIndexablesProvider
- androidx.core.content.FileProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
- com.google.firebase.provider.FirebaseInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.safetyhub.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ANSWER_PHONE_CALLS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CALL_PHONE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- com.google.android.apps.safetyhub.crisis.settings.CrisisSettings
- com.google.android.apps.safetyhub.crisis.settings.CrisisPlatformSettings
- com.google.android.apps.safetyhub.emergencydialer.ui.ImeiOnLockscreenCapabilityReceiver
- enabledComponents:
- android.content.BroadcastReceiver
... and 2 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.apps.safetyhub
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.apps.safetyhub
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~OhFpUW7vHLR_oUGBzH3coQ==/com.google.android.apps.safetyhub-zEvDFnsyTb031ebQyfsrBA== .` and decompile using `jadx -d out com.google.android.apps.safetyhub.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.safetyhub` or shared UID `10150`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s safetyhub:V`
