> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`26,631` classes, `200,050` methods, `15` native libs)

# `com.google.android.inputmethod.latin`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Latin integration on Android 14.

- **Package Identifier**: `com.google.android.inputmethod.latin`
- **Application UID / AppID**: `10177`
- **Installation Path**: `/data/app/~~MAuODFrsfZHEdWSreiLZ7A==/com.google.android.inputmethod.latin-v4KSmw0xCGw8AiT0ePd6Ew==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `18.5.4.993608717-release-arm64-v8a` (`176049702`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.inputmethod.datahound.app, com.google.android.inputmethod.keyboarddevutils, com.google.android.as, com.google.android.apps.village.boond, com.google.android.apps.pixel.customizationbundle, com.google.android.apps.pixel.creativeassistant, com.google.android.googlequicksearchbox, com.google.android.apps.bard...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `10` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `9` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.google.android.apps.inputmethod.latin.firstrun.LatinFirstRunActivity
- com.google.android.apps.inputmethod.latin.sharing.LinkReceivingLauncherActivity
- com.google.android.apps.inputmethod.latin.spelling.LatinSpellCheckerSettingsActivity
- com.google.android.apps.inputmethod.libs.sharing.SharingLinkReceiveActivity
- com.google.android.libraries.inputmethod.launcher.LauncherActivity
- com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorSettingActivity
- com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorToggleActivity
```

### Background & IPC Services
```
- com.android.inputmethod.latin.LatinIME
- com.android.inputmethod.latin.spellcheck.AndroidSpellCheckerService
- com.google.android.apps.inputmethod.libs.trainingcache.examplestoreservice.ExampleStoreServiceMultiplexer
- com.google.android.apps.inputmethod.libs.trainingcache.replaycache.precomputedfeature.speech.examplestoreservice.SpeechPrecomputedFeatureExampleStoreService
- com.google.android.apps.inputmethod.libs.trainingcache.replaycache.sanitycheckeval.nwpp13n.examplestoreservice.NwpSanityCheckEvalExampleStoreService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.gms.learning.internal.training.InAppTrainingService
- com.google.android.libraries.inputmethod.trainingcache.localcomputation.LocalComputationResultHandlingService
- com.google.android.libraries.inputmethod.trainingcache.trainer.dynamictrainer.FederatedResultHandlingService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.inputmethod.latin.core.ApkUpdatedReceiver
- com.google.android.apps.inputmethod.libs.kcm.InputDeviceReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.inputmethod.accounts.checker.AccountsCapabilitiesChangedReceiver
- com.google.android.libraries.inputmethod.workprofile.CanInteractAcrossProfilesBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

### Content Providers
```
- com.google.android.apps.inputmethod.latin.preference.SettingsSearchIndexablesProvider
- com.google.android.apps.inputmethod.libs.clipboard.ClipboardContentProvider
- com.google.android.apps.inputmethod.libs.keyhound.InputActionFileProvider
- com.google.android.apps.inputmethod.libs.swissarmyknife.CrashResistantSwissArmyKnifeFileProvider
- com.google.android.libraries.inputmethod.fileprovider.CrashResistantFileProvider
- com.google.android.libraries.inputmethod.startup.MainProcessInitializationProvider
- com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider
- com.google.android.libraries.inputmethod.webdebugbridge.WebDebugBridgeContentProvider
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.inputmethod.latin.pixelbundle.RECEIVER` | `signature|knownSigner` |
| `com.google.android.inputmethod.latin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_CONTACTS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.libraries.inputmethod.launcher.LauncherActivity
- enabledComponents:
- com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorToggleActivity
- com.google.android.apps.inputmethod.latin.preference.SettingsSearchIndexablesProvider
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
- com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorSettingActivity
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `libOpenCL.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.inputmethod.latin
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.inputmethod.latin
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~MAuODFrsfZHEdWSreiLZ7A==/com.google.android.inputmethod.latin-v4KSmw0xCGw8AiT0ePd6Ew==/base.apk .` and decompile using `jadx -d out com.google.android.inputmethod.latin.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.inputmethod.latin` or shared UID `10177`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s latin:V`
