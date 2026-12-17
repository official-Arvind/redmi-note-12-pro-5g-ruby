# Deep Reverse Engineering Analysis: `com.google.ambient.streaming`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.ambient.streaming` |
| **Label** | `Cross-Device Services` |
| **APK Path** | `/data/app/~~Hjri80eVF2bcX6Pgfn5LIw==/com.google.ambient.streaming-uFe5uMN8UXmBoxMTqtinnw==/base.apk` |
| **APK Size** | `11.46 MB` (`12,019,810` bytes) |
| **SHA-256** | `824acfe8f4ac73b414505548e03c18e32f75664e6cd759b04a69eeb6e4b5bdcb` |
| **Version** | `1.0.1393.1036324617` (code `100144660`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `19,029` | **Methods**: `90,065` | **Fields**: `51,476` | **Strings**: `58,954`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `17888` |
| `org.webrtc` | `144` |
| `j$.util.stream` | `74` |
| `com.google.android.gms` | `73` |
| `org.chromium.net` | `66` |
| `j$.util` | `65` |
| `j$.nio.file` | `51` |
| `j$.nio.file.attribute` | `49` |
| `com.google.ambient.streaming` | `47` |
| `com.google.android.setupdesign` | `39` |
| `com.google.android.material` | `36` |
| `j$.time.chrono` | `36` |
| `j$.time` | `34` |
| `j$.time.format` | `34` |
| `j$.util.concurrent` | `30` |
| `com.google.android.libraries` | `26` |
| `j$.time.temporal` | `24` |
| `java.util.function` | `21` |
| `j$.desugar.sun.nio` | `20` |
| `android.support.v7.widget` | `19` |
| `androidx.preference` | `16` |
| `j$.util.function` | `16` |
| `com.google.android.chimera` | `14` |
| `com.google.webrtc.hwcodec` | `11` |
| `androidx.appsearch.usagereporting` | `10` |
| `androidx.media` | `9` |
| `com.android.settingslib.widget` | `9` |
| `java.nio.file` | `8` |
| `j$.time.zone` | `8` |
| `com.google.android.apps` | `7` |
| `com.google.android.cast` | `7` |
| `j$.nio.channels` | `7` |
| `com.google.android.setupcompat` | `6` |
| `org.jni_zero` | `6` |
| `org.webrtc.audio` | `6` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `18` | **Services**: `15` | **Receivers**: `20` | **Providers**: `3`
- **Uses Permissions**: `88` | **Custom Permissions**: `5` | **Shared Libraries**: `2`

### Activities (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.ambient.streaming.appstreaming.core.StreamControlActivity` | `true` | `com.google.ambient.streaming.action.STOP_STREAMING`, `android.intent.category.DEFAULT` |
| `com.google.ambient.streaming.appstreaming.permission.PermissionRequestActivity` | `false` | — |
| `com.google.ambient.streaming.appstreaming.toolbar.AppPickerActivity` | `false` | — |
| `com.google.ambient.streaming.appstreaming.touchpad.TouchpadActivity` | `false` | — |
| `com.google.ambient.streaming.core.CompanionDeviceSetupActivity` | `true` | `com.google.ambient.streaming.core.action.ACCOUNT_ASSOCIATION`, `android.intent.category.DEFAULT`, `com.google.ambient.streaming.core.action.ACCOUNT_DISASSOCIATION` |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.RemoteAppListActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.AppCastActivity` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.PortraitAppCastActivity` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.LandscapeAppCastActivity` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.launcher.AppCastTrampolineActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.launcher.RemoteAppsLauncherActivity` | `true` | `android.launcher.action.SHOW_REMOTE_APPS_OVERLAY` |
| `com.google.ambient.streaming.multidevicesync.appcast.permission.AppCastPermissionActivity` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.debug.ui.DeviceLinkDebugActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.ambient.streaming.multidevicesync.devicelink.dtdi.DtdiIncomingConnectionWakeupActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.ambient.streaming.multidevicesync.notificationsync.NotificationSyncSettingsActivity` | `true` | `android.app.action.BRIDGED_NOTIFICATION_PREFERENCES`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |

### Services (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.ambient.streaming.api.ExoNearbySignalingService` | `true` | `com.google.ambient.streaming.action.BIND_SIGNALING` |
| `com.google.ambient.streaming.appstreaming.cast.CastMirroringService` | `true` | `com.google.ambient.streaming.action.BIND_CAST_MIRRORING` |
| `com.google.ambient.streaming.appstreaming.cast.StreamingSessionManagerService` | `false` | — |
| `com.google.ambient.streaming.appstreaming.services.ExoCompanionDeviceService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.companion.CrossDeviceServicesCompanionDeviceService` | `true` | — |
| `com.google.ambient.streaming.multidevicesync.devicelink.ipc.DeviceLinkService` | `true` | — |
| `com.google.ambient.streaming.multidevicesync.devicelink.dtdi.foreground.ForegroundDiscoveryService` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.devicelink.testcontroller.service.DeviceLinkMoblyTestControllerService` | `false` | — |
| `com.google.ambient.streaming.service.CdsNotificationListenerService` | `true` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.mediarouter.media.MediaTransferReceiver` | `false` | — |
| `com.google.ambient.streaming.appstreaming.core.IncantationReceiver` | `false` | `com.google.ambient.streaming.appstreaming.core.action.POST_TEST_NOTIFICATION`, `com.google.ambient.streaming.appstreaming.core.action.RECEIVE_ACTION_INVOCATION`, `com.google.ambient.streaming.appstreaming.core.action.RECEIVE_ACTION_INVOCATION_OPEN` |
| `com.google.ambient.streaming.appstreaming.core.StateRefreshReceiver` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.appcast.broadcast.AppCastInitializer` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.ambient.streaming.multidevicesync.common.tidepool.InitializerBroadcastReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.ambient.streaming.multidevicesync.debug.broadcast.DebugInitializer` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.ambient.streaming.multidevicesync.devicelink.dtdi.broadcast.DeviceLinkBroadcastReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.ambient.streaming.multidevicesync.notificationsync.broadcastreceivers.RemoteNotificationActionBroadcastReceiver` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.notificationsync.broadcastreceivers.OpenRemoteSettingsServiceReceiver` | `true` | `android.app.action.BRIDGED_NOTIFICATION_PREFERENCES` |
| `com.google.ambient.streaming.multidevicesync.notificationsync.broadcastreceivers.MirroredNotificationBodyClickReceiver` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.notificationsync.broadcastreceivers.NotificationSyncSetupActionReceiver` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.quickaccess.broadcast.QuickAccessInitializer` | `true` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.ambient.streaming.multidevicesync.scamcheck.ScamCheckNotificationDismissedReceiver` | `false` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.ambient.streaming.multidevicesync.appcast.receiver.search.AppCastFileProvider` | `true` | — |
| `com.google.ambient.streaming.multidevicesync.quickaccess.QuickAccessDocumentsProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |

### Custom Permissions Declared

- `REQUIRE_SECURE_ENV`
- `android.companion.vendor_icon`
- `android.companion.vendor_name`
- `com.google.ambient.streaming.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.gms.container.apps.crossdeviceservices.CrossDeviceServicesApplication`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.ambient.streaming.multidevicesync.quickaccess`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAMERA_BUTTON`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.LOOK_UP_TEXT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`16` total, top 40 shown)

- `assets/ChimeraManifest.pb` (`2.8 KB`)
- `assets/dexopt/baseline.prof` (`3.8 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_ambient_streaming_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_exo_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_gaia_experiments_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_gmslogger_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_gmsplatform_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_googlesettings_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_multidevice_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_privacy_ptoken_ondevice_package_metadata.binarypb` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

