> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`14,506` classes, `98,874` methods, `6` native libs)

# `com.google.android.tts`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Tts integration on Android 14.

- **Package Identifier**: `com.google.android.tts`
- **Application UID / AppID**: `10196`
- **Installation Path**: `/data/app/~~sPT2_ZkSJ6ld_-KGR9NhTQ==/com.google.android.tts-OsTaiNbmwd20mI-2ekjuVQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `googletts.google-speech-apk_20261109.02_p0.1017739697` (`210701400`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `13` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `8` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- androidx.media3.session.BluetoothValidationActivity
- com.android.settingslib.service.CatalystLaunchpadActivity
- com.google.android.apps.speech.tts.googletts.local.voicepack.ui.VoiceDataInstallActivity
- com.google.android.apps.speech.tts.googletts.service.GoogleTTSActivity
- com.google.android.apps.speech.tts.googletts.settings.CheckVoiceData
- com.google.android.apps.speech.tts.googletts.settings.EngineSettings
- com.google.android.apps.speech.tts.googletts.settings.GetSampleText
- com.google.android.apps.speech.tts.googletts.settings.asr.ForceEnableTntComponentsActivity
- com.google.android.apps.speech.tts.googletts.settings.privacydashboard.PrivacyDashboardActivity
- com.google.android.libraries.speech.modelmanager.languagepack.legacy.DownloadActivity
- com.google.android.libraries.speech.modelmanager.languagepack.settings.AddLanguagesActivity
- com.google.android.libraries.speech.modelmanager.languagepack.settings.SettingsActivity
- com.google.devtools.compliance.wear.bundledlicense.displaylib.WearLicenseMenuActivityLite
```

### Background & IPC Services
```
- com.android.settingslib.appfunctions.DeviceStateAppFunctionService
- com.android.settingslib.service.PlatformPreferenceService
- com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService
- com.google.android.apps.speech.tts.googletts.service.GoogleTtsService
- com.google.android.apps.speech.tts.googletts.settings.asr.voiceime.VoiceInputMethodService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.speech.tts.googletts.local.voicepack.VoicepackUpdater_Receiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
- com.google.android.libraries.speech.modelmanager.languagepack.legacy.LanguagePackDetailsReceiver_Receiver
- com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver
```

### Content Providers
```
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- com.android.car.ui.core.CarUiInstaller
- com.android.car.ui.core.SearchResultsProvider
- com.google.android.libraries.speech.transcription.recording.AudioRecordingProvider$AudioRecordingFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.tts.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECORD_AUDIO: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|GRANTED_BY_ROLE]
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.android.extensions.appfunctions`, `wear-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.tts
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.tts
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~sPT2_ZkSJ6ld_-KGR9NhTQ==/com.google.android.tts-OsTaiNbmwd20mI-2ekjuVQ==/base.apk .` and decompile using `jadx -d out com.google.android.tts.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.tts` or shared UID `10196`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s tts:V`
