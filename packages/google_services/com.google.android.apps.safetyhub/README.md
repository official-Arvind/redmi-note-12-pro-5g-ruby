> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`17,634` classes, `117,723` methods, `1` native libs)

# `com.google.android.apps.safetyhub`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Safetyhub integration on Android 14.

- **Package Identifier**: `com.google.android.apps.safetyhub`
- **Application UID / AppID**: `10148`
- **Installation Path**: `/data/app/~~ZrNuNOZ5y4v-jWCE_lZ7Vg==/com.google.android.apps.safetyhub-TenHmIEQScX7ukurml7Seg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2026.10.01.991548865.0-release_gms` (`100918613`)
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
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ANSWER_PHONE_CALLS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CALL_PHONE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
- com.google.android.apps.safetyhub.emergencydialer.ui.ImeiOnLockscreenCapabilityReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.safetyhub
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.safetyhub
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~ZrNuNOZ5y4v-jWCE_lZ7Vg==/com.google.android.apps.safetyhub-TenHmIEQScX7ukurml7Seg==/base.apk .` and decompile using `jadx -d out com.google.android.apps.safetyhub.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.safetyhub` or shared UID `10148`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s safetyhub:V`
