# Deep Reverse Engineering Analysis: `com.google.android.projection.gearhead`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.projection.gearhead` |
| **Label** | `Android Auto` |
| **APK Path** | `/data/app/~~Fe-VxV8Wfrppv5-RrvqRmg==/com.google.android.projection.gearhead-AoM6YKulGlDauhobrKWITg==/base.apk` |
| **APK Size** | `33.71 MB` (`35,346,471` bytes) |
| **SHA-256** | `3672cf8a73a9ad869ea80acdd2b82826c4f970af37e8d85ea5ddaa03ebf757e1` |
| **Version** | `18.1.664444-release` (code `181664444`) |
| **SDK** | min `N/A` / target `37` |
| **Shared User ID** | `com.google.android.projection.gearhead` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `5`
- **Total Classes**: `28,593` | **Methods**: `204,227` | **Fields**: `126,036` | **Strings**: `150,121`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `25834` |
| `com.google.android.libraries` | `418` |
| `com.google.android.apps` | `300` |
| `com.google.android.gms` | `258` |
| `j$.util.stream` | `175` |
| `org.chromium.net.impl` | `165` |
| `androidx.car.app.model` | `133` |
| `j$.util` | `96` |
| `com.google.android.projection` | `91` |
| `org.chromium.net` | `66` |
| `org.apache.commons.logging` | `63` |
| `android.support.annotation` | `61` |
| `j$.nio.file` | `60` |
| `com.google.android.material` | `53` |
| `j$.nio.file.attribute` | `51` |
| `androidx.car.app` | `43` |
| `com.android.car.libraries` | `37` |
| `j$.time.chrono` | `36` |
| `j$.time` | `35` |
| `j$.time.format` | `35` |
| `androidx.car.app.navigation` | `32` |
| `j$.util.concurrent` | `31` |
| `com.google.android.gearhead` | `29` |
| `androidx.car.app.hardware` | `29` |
| `android.support.v7.widget` | `27` |
| `java.util.function` | `25` |
| `j$.time.temporal` | `23` |
| `j$.util.function` | `23` |
| `androidx.preference` | `22` |
| `j$.desugar.sun.nio` | `17` |
| `androidx.car.app.media` | `15` |
| `android.support.v4.media` | `14` |
| `androidx.media` | `9` |
| `java.nio.file` | `9` |
| `android.support.v4.app` | `8` |

### AIDL / Binder IPC Stubs

- `androidx.car.app.IAppHost$Stub`
- `androidx.car.app.IAppHost$Stub$Proxy`
- `androidx.car.app.IAppManager$Stub`
- `androidx.car.app.IAppManager$Stub$Proxy`
- `androidx.car.app.ICarApp$Stub`
- `androidx.car.app.ICarApp$Stub$Proxy`
- `androidx.car.app.ICarHost$Stub`
- `androidx.car.app.ICarHost$Stub$Proxy`
- `androidx.car.app.IOnDoneCallback$Stub`
- `androidx.car.app.IOnDoneCallback$Stub$Proxy`
- `androidx.car.app.IOnRequestPermissionsListener$Stub`
- `androidx.car.app.IOnRequestPermissionsListener$Stub$Proxy`
- `androidx.car.app.IStartCarApp$Stub`
- `androidx.car.app.IStartCarApp$Stub$Proxy`
- `androidx.car.app.ISurfaceCallback$Stub`
- `androidx.car.app.ISurfaceCallback$Stub$Proxy`
- `androidx.car.app.constraints.IConstraintHost$Stub`
- `androidx.car.app.constraints.IConstraintHost$Stub$Proxy`
- `androidx.car.app.hardware.ICarHardwareHost$Stub`
- `androidx.car.app.hardware.ICarHardwareHost$Stub$Proxy`
- `androidx.car.app.hardware.ICarHardwareResult$Stub`
- `androidx.car.app.hardware.ICarHardwareResult$Stub$Proxy`
- `androidx.car.app.hardware.ICarHardwareResultTypes$Stub`
- `androidx.car.app.hardware.ICarHardwareResultTypes$Stub$Proxy`
- `androidx.car.app.media.ICarAudioCallback$Stub`
- `androidx.car.app.media.ICarAudioCallback$Stub$Proxy`
- `androidx.car.app.media.IMediaPlaybackHost$Stub`
- `androidx.car.app.media.IMediaPlaybackHost$Stub$Proxy`
- `androidx.car.app.messaging.model.IConversationCallback$Stub`
- `androidx.car.app.messaging.model.IConversationCallback$Stub$Proxy`
- `androidx.car.app.model.IAlertCallback$Stub`
- `androidx.car.app.model.IAlertCallback$Stub$Proxy`
- `androidx.car.app.model.IInputCallback$Stub`
- `androidx.car.app.model.IInputCallback$Stub$Proxy`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub$Proxy`
- `androidx.car.app.model.IOnClickListener$Stub`
- `androidx.car.app.model.IOnClickListener$Stub$Proxy`
- `androidx.car.app.model.IOnContentRefreshListener$Stub`
- `androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `56` | **Services**: `89` | **Receivers**: `43` | **Providers**: `13`
- **Uses Permissions**: `86` | **Custom Permissions**: `5` | **Shared Libraries**: `2`

### Activities (`56`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.projection.gearhead.companion.AndroidAutoActivity` | `true` | — |
| `com.google.android.projection.gearhead.companion.settings.SettingsActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.settings.Material3SettingsActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.settings.DefaultSettingsActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.APPLICATION_PREFERENCES`, `com.android.settings.action.IA_SETTINGS` |
| `com.google.android.projection.gearhead.companion.settings.LegalInfoActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.settings.LauncherAppSettingsActivity` | `false` | — |
| `com.google.android.apps.auto.components.widgets.EarthPickerActivity` | `true` | — |
| `com.google.android.apps.auto.components.widgets.EarthCompanionActivity` | `true` | — |
| `com.google.android.projection.gearhead.companion.settings.AddAssistantShortcutActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.RequestManifestPermissionsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.projection.gearhead.companion.RequestNotificationAccessActivity` | `true` | — |
| `com.google.android.projection.gearhead.companion.devsettings.DeveloperSettingsActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.devsettings.AppQualityTesterActivity` | `false` | — |
| `com.google.android.projection.gearhead.frx.SetupActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.CAR_PROJECTION` |
| `com.google.android.apps.auto.client.activity.ghost.GhostActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.feedback.FeedbackListActivity` | `false` | — |
| `com.google.android.projection.gearhead.companion.feedback.FeedbackEditorActivity` | `false` | — |
| `com.google.android.gearhead.vanagon.VnLaunchPadInternalActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gearhead.vanagon.VnLaunchPadActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.android.gearhead.vanagon.VnDrivingModeLauncherActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.companion.settings.EngineerSettingsActivity` | `false` | — |
| `com.google.android.apps.auto.components.externalkeyboard.phone.PhoneKeyboardActivity` | `false` | — |
| `com.google.android.apps.auto.carservice.car.window.composition.ProjectionRootActivity` | `false` | — |
| `com.google.android.apps.auto.components.carhome.ProjectedHomeActivity` | `false` | — |
| `com.google.android.apps.auto.components.crossprofile.CrossProfilePermissionFlowTrampolineActivity` | `false` | — |
| `com.google.android.apps.auto.components.frx.phonescreen.TapHeadUnitActivity` | `false` | — |
| `com.google.android.apps.auto.components.frx.phonescreen.WirelessConnectingActivity` | `true` | — |
| `com.google.android.apps.auto.components.frx.phonescreen.WirelessPreflightActivity` | `false` | — |
| `com.google.android.apps.auto.components.permission.prompt.PermissionPromptPhoneActivity` | `false` | — |
| `com.google.android.apps.auto.components.settings.connectacar.ConnectACarActivity` | `false` | — |
| `com.google.android.apps.auto.components.settings.connectacar.CarDetailsActivity` | `false` | — |
| `com.google.android.apps.auto.components.settings.troubleshooter.TroubleshooterActivity` | `false` | — |
| `com.google.android.apps.auto.wireless.setup.service.impl.WirelessStartupActivity` | `false` | — |
| `com.google.android.apps.auto.carservice.car.activity.virtualdevice.CarVirtualDeviceActivity` | `false` | — |
| `com.google.android.apps.auto.carservice.gmscorecompat.FirstActivityImpl` | `true` | `android.intent.action.MAIN`, `android.hardware.usb.action.USB_ACCESSORY_ATTACHED`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.carsetup.SetupActivityImpl` | `false` | — |
| `com.google.android.gms.carsetup.CarErrorDisplayActivityImpl` | `false` | — |
| `com.google.android.apps.auto.carservice.gmscorecompat.PreSetupActivityImpl` | `false` | — |
| `com.google.android.apps.auto.components.bugreport.BugreportHandlerActivity` | `true` | `android.intent.action.SEND_MULTIPLE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.auto.components.feedback.csat.postdrive.CsatPostdriveActivity` | `false` | — |
| `com.google.android.apps.auto.components.feedback.csat.postdrive.LegacyCsatPostdriveActivity` | `false` | — |
| `com.google.android.apps.auto.components.feedback.hats.HatsSurveyActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |
| `com.google.android.apps.auto.components.preflight.phone.PreflightPhoneErrorActivity` | `false` | — |
| `com.google.android.apps.auto.components.preflight.phone.PreflightPhoneWelcomeActivity` | `false` | — |

*...and 11 additional activities omitted for brevity.*

### Services (`89`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.projection.gearhead.setup.SetupService` | `false` | `android.intent.action.MAIN`, `android.intent.category.HOME` |
| `com.google.android.projection.gearhead.placeholder.PlaceholderService` | `false` | — |
| `com.google.android.projection.gearhead.service.GearheadService` | `false` | — |
| `com.google.android.projection.gearhead.system.GhLifecycleService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.RecoveryLifecycleService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.apps.auto.components.lifetime.service.GhLifetimeService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.applauncher.GhAppLauncherService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.ProjectionTrampolineInitialService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.ProjectionTrampolineFallbackService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.apps.auto.components.system.navigation.fallback.NavigationFallbackCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.secondary.SecondaryScreenTurnCardCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.auxiliarydisplay.PrototypeAuxiliaryDisplayNavigationCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.auxiliarydisplay.PrototypeAuxiliaryDisplayTurnCardCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.auxiliarydisplay.AuxiliaryDisplayTurnCardCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.auxiliarydisplay.AuxiliaryDisplayNavigationCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.system.cluster.ClusterTurnCardCarActivityService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.telecom.TelecomService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.apps.auto.components.phone.incall.InCallCarAppService` | `false` | — |
| `com.google.android.projection.gearhead.media.MediaService` | `false` | `android.intent.action.MAIN`, `android.media.action.MEDIA_PLAY_FROM_SEARCH` |
| `com.google.android.apps.auto.components.settings.ui.CarSettingsService` | `false` | — |
| `com.google.android.apps.auto.components.system.applauncher.LauncherCarAppService` | `false` | — |
| `com.google.android.apps.auto.components.calendar.CalendarCarAppService` | `false` | — |
| `com.google.android.apps.auto.components.carcontrol.demo.CarControlCarAppService` | `false` | — |
| `com.google.android.apps.auto.components.hvac.HvacCarActivityService` | `false` | — |
| `com.google.android.apps.auto.components.integratedoverlay.IntegratedOverlayService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.apps.auto.components.gearsnacks.GearSnacksService` | `false` | — |
| `com.google.android.apps.auto.components.media.template.MediaSearchTemplateService` | `false` | — |
| `com.google.android.projection.gearhead.apphost.TemplateService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplateNavigationService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplateFullScreenImmersiveService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplatePartialImmersiveService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplateImmersiveService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplateClusterService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.apphost.TemplateAuxiliaryDisplayService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.ux.PrototypeService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.messaging.SmsMessagingService` | `false` | — |
| `com.google.android.projection.gearhead.oem.OEMExitService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.oem.AllCarAppsService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.input.TouchInputMethodService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.input.RotaryInputMethodService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.projection.gearhead.companion.DeveloperHeadUnitNetworkService` | `false` | — |
| `com.google.android.gearhead.appdecor.AppDecorService` | `true` | — |
| `com.google.android.gearhead.demand.DemandClientService` | `true` | — |
| `com.google.android.gearhead.feedback.CrashReporterReceiver$CollectFeedbackService` | `false` | — |
| `com.google.android.apps.auto.components.projectionstate.ProjectionStateService` | `false` | — |

*...and 44 additional services omitted for brevity.*

### Broadcast Receivers (`43`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.auto.components.telecom.impl.DoNotDisturbCallManagerImpl$NotificationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.telecom.impl.VoipUtilsImpl$VoipSettingsBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.system.GhPendingIntentReceiver` | `false` | — |
| `com.google.android.gearhead.feedback.CrashReporterReceiver` | `false` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.gearhead.telemetry.InstallReferrerReceiver` | `true` | — |
| `com.google.android.apps.auto.components.config.phenotype.receiver.FlagUpdaterReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.auto.components.connectivity.impl.ConnectivityEventHandlerImpl$ConnectivityEventBroadcastReceiver` | `true` | `android.bluetooth.device.action.ACL_CONNECTED`, `android.bluetooth.device.action.ACL_DISCONNECTED`, `android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED` |
| `com.google.android.apps.auto.components.connectivity.impl.ConnectivityEventHandlerImpl$ConnectivityEventBroadcastReceiverNonExported` | `false` | — |
| `com.google.android.apps.auto.components.crossprofile.CrossProfileNotificationPromptManager$NotificationActionHandler` | `false` | — |
| `com.google.android.apps.auto.components.demand.suggestions.PendingIntentFactory$AssistantSuggestionActionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.firstdrive.FirstDriveNotificationManager$Receiver` | `false` | — |
| `com.google.android.apps.auto.components.headunit.HeadUnitUpdateManager$NotificationActionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.permission.impl.RecordPermissionsReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.auto.components.softminversion.SoftMinversionManager$NotificationActionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.softminversion.SoftMinversionManager$ProjectionNotificationActionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.auto.carservice.frx.FrxReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.auto.carservice.gmscorecompat.CarBluetoothReceiver` | `true` | `android.bluetooth.device.action.ACL_CONNECTED`, `android.bluetooth.device.action.ACL_DISCONNECTED`, `android.bluetooth.device.action.UUID` |
| `com.google.android.apps.auto.carservice.gmscorecompat.CarUsbReceiver` | `false` | `android.hardware.usb.action.USB_STATE`, `android.hardware.usb.action.USB_ACCESSORY_ATTACHED` |
| `com.google.android.apps.auto.carservice.gmscorecompat.CarUsbReceiverTPlus` | `false` | `android.hardware.usb.action.USB_ACCESSORY_HANDSHAKE` |
| `com.google.android.apps.auto.carservice.gmscorecompat.ComponentInitReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.auto.carservice.service.impl.GearheadCarServiceCallbacks$CarModeBroadcastReceiver` | `false` | `android.app.action.ENTER_CAR_MODE`, `android.app.action.EXIT_CAR_MODE` |
| `com.google.android.apps.auto.components.bugreport.BugreporterReceiver` | `false` | `android.intent.action.BUG_REPORT`, `android.intent.action.ATTACH_DATA` |
| `com.google.android.apps.auto.components.bugreport.BugreporterReceiver$ShowToastReceiver` | `false` | — |
| `com.google.android.apps.auto.components.bugreport.BugreportProjectionNotificationReceiver` | `true` | — |
| `com.google.android.apps.auto.components.bugreport.BugreportTitleTranscriptionReceiver` | `false` | — |
| `com.google.android.apps.auto.components.bugreport.BugreportRequester$RetrieveBugreportReceiver` | `false` | — |
| `com.google.android.apps.auto.components.connectivity.reset.ConnectionResetReceiver` | `false` | — |
| `com.google.android.apps.auto.components.connectivity.usbtrigger.CarUsbTriggerReceiver` | `false` | `android.hardware.usb.action.USB_STATE`, `android.hardware.usb.action.USB_ACCESSORY_HANDSHAKE` |
| `com.google.android.apps.auto.components.feedback.impl.FeedbackNotificationHelper$NotificationCancelReceiver` | `false` | — |
| `com.google.android.apps.auto.components.preflight.phone.PreflightPhoneWelcomeActivity$RestoreNotificationReceiver` | `false` | — |
| `com.google.android.apps.auto.wireless.bluetooth.WifiBluetoothReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED`, `android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED` |
| `com.google.android.apps.auto.wireless.bluetooth.WifiBluetoothReceiver$WifiBluetoothReceiverNonExported` | `false` | — |
| `com.google.android.apps.auto.wireless.setup.receiver.WirelessStartupReceiver` | `true` | — |
| `com.google.android.gms.car.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `androidx.car.app.notification.CarAppNotificationBroadcastReceiver` | `false` | — |
| `androidx.core.telecom.internal.MuteStateReceiver` | `true` | `android.media.action.MICROPHONE_MUTE_CHANGED` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.test.services.storage.outputfiles.ExportedContentProvider` | `false` | — |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `com.google.android.projection.gearhead.companion.devsettings.DeveloperSettingsFileProvider` | `false` | — |
| `com.google.android.projection.gearhead.companion.settings.SettingsSearchProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.auto.components.projectionstate.ProjectionStateProvider` | `true` | — |
| `com.google.android.projection.gearhead.startup.GearheadInitializationProvider` | `false` | — |
| `com.google.android.apps.auto.components.demand.audio.GhMicrophoneContentProvider` | `true` | — |
| `com.google.android.apps.auto.components.config.preferences.contentprovider.SharedPreferencesProvider` | `true` | — |
| `com.google.android.apps.auto.components.troubleshooter.contentprovider.TroubleshooterContentProvider` | `true` | — |
| `com.google.android.apps.auto.components.coolwalk.provider.CoolwalkColorsProvider` | `true` | — |
| `com.google.android.apps.auto.components.bugreport.BugreportFileProvider` | `false` | — |
| `com.google.android.libraries.auto.template.icons.proxy.ProxyContentProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |

### Custom Permissions Declared

- `androidx.car.app.ACCESS_SURFACE`
- `androidx.car.app.MAP_TEMPLATES`
- `androidx.car.app.NAVIGATION_TEMPLATES`
- `com.google.android.projection.gearhead.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.projection.gearhead.permission.START_PROJECTED_ACTIVITY`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.android.contacts/contacts`
- `content://com.android.contacts/data/`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.settings/partner`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.ATTACH_DATA`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.BUG_REPORT`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_SEARCH`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.NAVIGATE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`561` total, top 40 shown)

- `assets/AltFormats_255` (`0.1 KB`)
- `assets/AltFormats_27` (`0.0 KB`)
- `assets/AltFormats_30` (`0.0 KB`)
- `assets/AltFormats_31` (`0.2 KB`)
- `assets/AltFormats_34` (`0.1 KB`)
- `assets/AltFormats_350` (`0.0 KB`)
- `assets/AltFormats_351` (`0.1 KB`)
- `assets/AltFormats_352` (`0.0 KB`)
- `assets/AltFormats_358` (`0.2 KB`)
- `assets/AltFormats_359` (`0.1 KB`)
- `assets/AltFormats_36` (`0.1 KB`)
- `assets/AltFormats_372` (`0.1 KB`)
- `assets/AltFormats_373` (`0.1 KB`)
- `assets/AltFormats_380` (`0.3 KB`)
- `assets/AltFormats_381` (`0.2 KB`)
- `assets/AltFormats_385` (`0.2 KB`)
- `assets/AltFormats_39` (`0.1 KB`)
- `assets/AltFormats_43` (`0.8 KB`)
- `assets/AltFormats_44` (`0.3 KB`)
- `assets/AltFormats_49` (`11.6 KB`)
- `assets/AltFormats_505` (`0.0 KB`)
- `assets/AltFormats_506` (`0.0 KB`)
- `assets/AltFormats_52` (`0.2 KB`)
- `assets/AltFormats_54` (`0.4 KB`)
- `assets/AltFormats_55` (`0.1 KB`)
- `assets/AltFormats_58` (`0.0 KB`)
- `assets/AltFormats_595` (`0.2 KB`)
- `assets/AltFormats_61` (`0.1 KB`)
- `assets/AltFormats_62` (`0.3 KB`)
- `assets/AltFormats_64` (`0.1 KB`)
- `assets/AltFormats_66` (`0.0 KB`)
- `assets/AltFormats_675` (`0.0 KB`)
- `assets/AltFormats_676` (`0.0 KB`)
- `assets/AltFormats_679` (`0.0 KB`)
- `assets/AltFormats_7` (`0.6 KB`)
- `assets/AltFormats_81` (`0.2 KB`)
- `assets/AltFormats_84` (`0.1 KB`)
- `assets/AltFormats_855` (`0.1 KB`)
- `assets/AltFormats_856` (`0.1 KB`)
- `assets/AltFormats_90` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`10216` B)

