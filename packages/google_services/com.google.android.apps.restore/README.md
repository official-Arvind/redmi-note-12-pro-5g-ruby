> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`16,332` classes, `103,165` methods, `0` native libs)

# `com.google.android.apps.restore`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Restore integration on Android 14.

- **Package Identifier**: `com.google.android.apps.restore`
- **Application UID / AppID**: `10137`
- **Installation Path**: `/data/app/~~Oh_TetMT5rVxgv8pMfziHQ==/com.google.android.apps.restore-ztrRPjqA81CkwBR9rI5oaw==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.0.695429499` (`674478`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `28` | `Exported/Internal UI` |
| **Services** | `14` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `15` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .backup.optin.general.GeneralOptIn
- .crossoem.oemexportservice.CrossOemExportGateway
- .headstart.HeadStart
- .onboarding.ace.ProactiveAssistance
- .onboarding.bestofgoogleai.BestOfGoogleAi
- .onboarding.personalization.PersonalizationOnboarding
- .onboarding.setupcompanion.SetupCompanion
- .onboarding.setupcompanion.trampoline.Trampoline
- .onboarding.suggestedactions.SuggestedActions
- .osmigration.export.ExportGateway
- .osmigration.importer.accountapps.AccountAppsGateway
- .osmigration.importer.accountselector.AccountSelectionGateway
- .qs.finishrestore.FinishRestore
- .qs.startrestore.StartRestore
- .qs.unsupportedsource.UnsupportedSource
... and 13 more activities.
```

### Background & IPC Services
```
- .crossoem.agent.CrossOemBackupAndRestoreService
- .crossoem.oemexportservice.CrossOemExportService
- .osmigration.data.credentials.importer.recovery.CredentialRecoveryService
- .osmigration.oemimportflow.OemImportFlowService
- .restoreprogress.RestoreProgressService
- .restoresummary.RestoreSummaryEndpointService
- .tasks.RestoreTaskManagerService
- .transport.BackupTransportService
- com.google.android.apps.pixelmigrate.migrate.ios.appdatareader.AppDataReaderService
- com.google.android.apps.pixelmigrate.migrate.ios.appdatatester.AppDataTesterService
- com.google.android.apps.pixelmigrate.migrate.ios.appdatawriter.AppDataWriterService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.gms.tapandpay.issuer.GeneratePaymentCredentialsService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .backup.photos.datastore.PhotosBackupAccountReceiver_Receiver
- .csat.RestoreCsatSetupWizardFinishedReceiver_Receiver
- .onboarding.personalization.AppInstallReceiver_Receiver
- .osmigration.data.credentials.importer.SetupWizardFinishedReceiver_Receiver
- .osmigration.oemvalidation.ValidationReceiver_Receiver
- .restoreanytime.availability.SettingEntryUpdateReceiver_Receiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.pixelmigrate.component.LauncherRestoreFinishReceiver
- com.google.android.apps.pixelmigrate.component.LauncherRestoreStartReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
- com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver
- com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver
```

### Content Providers
```
- .fileprovider.RestoreFileProvider
- .settingscard.SuggestionCardStateProvider
- androidx.startup.InitializationProvider
- com.google.android.apps.pixelmigrate.common.component.LauncherLayoutContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.pixelmigrate.RESET_FLOW_PERMISSION` | `signature` |
| `com.google.android.apps.restore.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_CALL_LOG: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.NEARBY_WIFI_DEVICES: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.WRITE_CALL_LOG: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.restore
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.restore
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Oh_TetMT5rVxgv8pMfziHQ==/com.google.android.apps.restore-ztrRPjqA81CkwBR9rI5oaw==/base.apk .` and decompile using `jadx -d out com.google.android.apps.restore.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.restore` or shared UID `10137`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s restore:V`
