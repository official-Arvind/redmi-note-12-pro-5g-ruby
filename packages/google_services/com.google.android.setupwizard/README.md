# `com.google.android.setupwizard`

> **Category**: `google_services` | **Partition**: `system_ext` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Setupwizard integration on Android 14.

- **Package Identifier**: `com.google.android.setupwizard`
- **Application UID / AppID**: `10227`
- **Installation Path**: `/system_ext/priv-app/SetupWizard/SetupWizard.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `235.696410383` (`32781`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `116` | `Exported/Internal UI` |
| **Services** | `10` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `14` | `System Event Listeners` |
| **Content Providers** | `12` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ProxyWrapper
- .SetupWizardActivity
- .SetupWizardExitActivity
- .SetupWizardOrchestratorActivity
- .WizardManagerActivity
- .accessibility.VoiceDownloadWrapper
- .accessibility.VoiceSetupWrapper
- .account.AccountCheck
- .account.AccountSetupWrapper
- .account.AuthEarlyUpdateRollback
- .account.CheckFrp
- .account.CheckUserUnlock
- .account.FinalHold
- .account.GmsAccountCheckin
- .account.KidPostSetupWrapper
... and 101 more activities.
```

### Background & IPC Services
```
- .carrier.PartnerSetupService
- .compat.SetupCompatService
- .initialsetup.InitialOngoingService
- .notification.SetupNotificationService
- .pairing.NearbyBackupService
- .tasks.SetupWizardOnboardingTaskManagerService
- .util.NetworkInterceptService
- com.android.onboarding.process.onboardinghost.KeepAliveControllerService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .PackageUpdatedBroadcastReceiver
- .deferred.ComponentStateMitigationReceiver
- .deferred.PostSetupLifecycleBootReceiver
- .pairing.PairingBootReceiver
- .util.SetupWizardUserInitReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

### Content Providers
```
- .SetupWizardStateProvider
- .account.AccountProvider
- .account.CapabilityProvider
- .deferred.DeferredSuggestionSummaryProvider
- .deviceorigin.provider.DeviceOriginProvider
- .feature.FeatureStateProvider
- .partner.PartnerCustomizationProvider
- .phenotype.PhenotypeProvider
- .provision.provider.SilentProvisioningProvider
- .util.PhysicalMetricLogProvider
- androidx.startup.InitializationProvider
- com.android.onboarding.bedsteadonboarding.providers.TestContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.setupwizard.READ_DEVICE_ORIGIN_FIRST_PARTY` | `normal` |
| `com.google.android.setupwizard.READ_DEVICE_ORIGIN` | `signature|privileged` |
| `com.google.android.setupwizard.WRITE_DEVICE_ORIGIN` | `signature|privileged` |
| `com.google.android.setupwizard.READ_DEFERRED_SETUP_REASON` | `signature|privileged` |
| `com.google.android.setupwizard.PARTNER_SETUP` | `signature|privileged` |
| `com.google.android.setupwizard.SETUP` | `signature` |
| `com.google.android.setupwizard.SETUP_COMPAT_SERVICE` | `normal` |
| `com.google.android.setupwizard.SETUP_PROGRESS_SERVICE` | `signature|privileged` |
| `com.google.android.setupwizard.SETUP_BTS` | `signature` |
| `com.google.android.setupwizard.pairing.NEARBY_BACKUP_SERVICE` | `signature` |
| `com.google.android.setupwizard.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- android.permission.ACCESS_FINE_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.NEARBY_WIFI_DEVICES: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.BLUETOOTH_CONNECT: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CALL_PHONE: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.CAMERA: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.ACCESS_BACKGROUND_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.google.android.setupwizard.predeferred.PreDeferredLifecycleScheduler
- com.google.android.setupwizard.SetupWizardActivity
- com.google.android.setupwizard.deferred.ComponentStateMitigationReceiver
- com.google.android.setupwizard.deferred.DeferredSettingsSuggestionActivity
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.setupwizard
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.setupwizard
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /system_ext/priv-app/SetupWizard/SetupWizard.apk .` and decompile using `jadx -d out com.google.android.setupwizard.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.setupwizard` or shared UID `10227`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s setupwizard:V`
