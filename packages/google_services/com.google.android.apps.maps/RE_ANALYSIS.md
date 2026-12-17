# Deep Reverse Engineering Analysis: `com.google.android.apps.maps`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.maps` |
| **Label** | `Ungoogled Maps` |
| **APK Path** | `/data/app/~~FM4nfA8KM65gEJrihmSzjA==/com.google.android.apps.maps-xBO7WYn9FQBLcBAUzreYBw==/base.apk` |
| **APK Size** | `87.06 MB` (`91,285,972` bytes) |
| **SHA-256** | `42109bebdf6e792a429c569d53c0cc0b164ef902c2bcef7cd80ddf8d1ac11a47` |
| **Version** | `26.44.06.1006895251` (code `1068856906`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `com.google.android.apps.maps` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `13`
- **Total Classes**: `72,954` | **Methods**: `582,059` | **Fields**: `482,527` | **Strings**: `370,464`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `68661` |
| `com.google.android.gms` | `565` |
| `com.google.android.libraries` | `508` |
| `org.ungoogled.ui` | `374` |
| `j$.util.stream` | `304` |
| `com.google.android.apps` | `281` |
| `com.google.ar.core` | `244` |
| `com.google.android.glasses` | `194` |
| `androidx.car.app.model` | `133` |
| `j$.util` | `110` |
| `org.chromium.support_lib_boundary` | `75` |
| `com.google.android.ambient` | `68` |
| `org.chromium.net` | `66` |
| `androidx.camera.camera2.compat` | `57` |
| `j$.nio.file.attribute` | `51` |
| `j$.nio.file` | `51` |
| `com.google.android.material` | `44` |
| `androidx.car.app` | `41` |
| `androidx.appsearch.builtintypes` | `40` |
| `androidx.xr.arcore.openxr` | `39` |
| `com.google.android.setupdesign` | `39` |
| `com.spotify.protocol.types` | `38` |
| `java.util.function` | `38` |
| `com.garmin.android.connectiq` | `36` |
| `j$.time` | `36` |
| `j$.time.chrono` | `36` |
| `j$.time.format` | `35` |
| `j$.util.concurrent` | `32` |
| `androidx.car.app.navigation` | `31` |
| `com.google.geo.imagery` | `31` |
| `j$.util.function` | `28` |
| `androidx.camera.video.internal` | `26` |
| `j$.time.temporal` | `24` |
| `android.support.v7.widget` | `22` |
| `org.jni_zero` | `21` |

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
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy`
- `androidx.car.app.model.IOnSelectedListener$Stub`
- `androidx.car.app.model.IOnSelectedListener$Stub$Proxy`
- `androidx.car.app.model.ISearchCallback$Stub`
- `androidx.car.app.model.ISearchCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `103` | **Services**: `48` | **Receivers**: `58` | **Providers**: `9`
- **Uses Permissions**: `211` | **Custom Permissions**: `15` | **Shared Libraries**: `10`

### Activities (`103`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.maps.MapsActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.APP_MAPS` |
| `com.google.android.maps.PlacesActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.maps.driveabout.app.DestinationActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.maps.RiddlerUgcActivity` | `false` | — |
| `com.google.android.apps.maps.EditAliasActivity` | `false` | — |
| `com.google.android.apps.maps.EventNotificationActivity` | `false` | — |
| `com.google.android.apps.maps.EditPublishedActivity` | `false` | — |
| `com.google.android.apps.maps.PlaceQaActivity` | `false` | — |
| `com.google.android.apps.maps.PlacesheetTabActivity` | `false` | — |
| `com.google.android.apps.maps.MessagingActivity` | `false` | — |
| `com.google.android.apps.maps.FactualModerationActivity` | `false` | — |
| `com.google.android.apps.maps.ReviewActivity` | `false` | — |
| `com.google.android.apps.maps.UgcTabActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.maps.PhotoUpdatesNotificationActivity` | `false` | — |
| `com.google.android.apps.maps.ChallengeCommunityMilestoneNotificationActivity` | `false` | — |
| `com.google.android.apps.maps.DidntGoHereActivity` | `false` | — |
| `com.google.android.apps.maps.ExploreActivity` | `false` | — |
| `com.google.android.apps.maps.ServiceAreaBusinessActivity` | `false` | — |
| `com.google.android.apps.maps.LocationShareReceivedIntentActivity` | `false` | — |
| `com.google.android.apps.maps.PendingIncomingLocationShareIntentActivity` | `false` | — |
| `com.google.android.apps.maps.LocationShareFixConfigIntentActivity` | `false` | — |
| `com.google.android.apps.maps.RequestLocationIntentActivity` | `false` | — |
| `com.google.android.apps.maps.LocationShareBurstingActivity` | `false` | — |
| `com.google.android.apps.maps.LocationShareShortcutActivity` | `true` | — |
| `com.google.android.apps.maps.ShowSharedLocationsScreenActivity` | `true` | — |
| `com.google.android.apps.maps.ShowLocationSharingSettingsActivity` | `false` | — |
| `com.google.android.apps.maps.ShowLocationSharingAlertsListActivity` | `false` | — |
| `com.google.android.apps.maps.LocationSharesForPersonalSafetyShortcutActivity` | `true` | — |
| `com.google.android.apps.maps.OpenSearchActivity` | `true` | — |
| `com.google.android.apps.maps.WidgetSearchActionActivity` | `true` | — |
| `com.google.android.apps.maps.TrafficWidgetActivity` | `true` | — |
| `com.google.android.apps.maps.InAppUpdateActivity` | `false` | — |
| `com.google.android.apps.maps.GmbPromotionActivity` | `false` | — |
| `com.google.android.apps.maps.TodoPhotoActivity` | `false` | — |
| `com.google.android.apps.maps.CommuteSettingsActivity` | `false` | — |
| `com.google.android.apps.maps.StartCommuteSetupActivity` | `false` | — |
| `com.google.android.apps.maps.ShowSearchAlongRouteActivity` | `true` | — |
| `com.google.android.apps.maps.TimelineNotificationActivity` | `false` | — |
| `com.google.android.apps.maps.TrafficHubActivity` | `true` | — |
| `com.google.android.apps.maps.ParkingLocationActivity` | `false` | — |
| `com.google.android.apps.maps.LauncherShortcutActivity` | `false` | — |
| `com.google.android.apps.maps.LocalStreamContinuationActionActivity` | `false` | — |
| `com.google.android.apps.maps.LocalStreamFocusItemActionActivity` | `false` | — |
| `com.google.android.apps.maps.MissionsActivity` | `false` | — |
| `com.google.android.apps.maps.PostTripQuestionsActivity` | `false` | — |

*...and 58 additional activities omitted for brevity.*

### Services (`48`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.gmm.util.systemhealth.impl.SystemHealthService` | `false` | — |
| `com.google.android.apps.gmm.wearable.GmmWearableListenerService` | `true` | — |
| `com.google.android.apps.gmm.cloudmessage.receiver.FcmService` | `false` | — |
| `com.google.android.apps.gmm.cloudmessage.chime.common.GmmChimeTaskService` | `false` | — |
| `com.google.android.apps.gmm.ugc.phototaken.PhotoTakenNotifierService` | `false` | — |
| `com.google.android.apps.gmm.ugc.phototaken.PhotoTakenObserverService` | `true` | — |
| `com.google.android.apps.gmm.ugc.phototaken.PhotoTakenBackfillService` | `false` | — |
| `com.google.android.apps.gmm.place.timeline.service.detection.LocalLocationSignalDetectorService` | `false` | — |
| `com.google.android.apps.gmm.place.timeline.service.SaveVisitBadgeLocationSurveyService` | `false` | — |
| `com.google.android.apps.gmm.place.timeline.service.postvisitbadge.PostVisitBadgeService` | `true` | — |
| `com.google.android.apps.gmm.car.GmmCarProjectionService` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.APP_MAPS` |
| `com.google.android.apps.gmm.car.LimitedGmmCarProjectionService` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.gmm.car.WidescreenWidgetLimitedGmmCarProjectionService` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.gmm.car.projected.auxiliarymap.GmmCarAuxiliaryProjectionService` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.gmm.car.projected.service.CarNavigationProviderService` | `true` | `android.intent.action.MAIN` |
| `com.google.android.libraries.geophotouploader.UploadService` | `false` | — |
| `com.google.android.libraries.geophotouploader.NotificationReceiverService` | `false` | — |
| `com.google.android.apps.gmm.directions.livetrips.service.LiveTripsService` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.ReporterService` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.BoundReporterService` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.FlpLocationUploadService` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.interprocess.impl.LocationSharingReportingService` | `true` | — |
| `com.google.android.apps.gmm.car.evprofile.FetchEvConnectorsDataService` | `false` | — |
| `com.google.android.apps.gmm.car.assistant.service.AssistantEndpointService` | `true` | `grpc.io.action.BIND` |
| `com.google.android.apps.gmm.navigation.assistant.NavAssistantEndpointService` | `true` | `grpc.io.action.BIND` |
| `com.google.ar.imp.featurelevelchecker.FeatureLevelCheckerService` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.gmm.ar.glasses.GlassesMapsService` | `false` | `android.intent.action.MAIN` |
| `com.google.android.apps.gmm.features.media.upload.service.MediaPreprocessingService` | `false` | — |
| `com.google.android.apps.gmm.location.federatedlocation.MoonlanderExampleStoreService` | `false` | — |
| `com.google.android.apps.gmm.location.federatedlocation.FederatedLocationResultHandlingService` | `false` | — |
| `com.google.android.apps.gmm.offline.update.OfflineAutoUpdateJobService` | `true` | — |
| `com.google.android.apps.gmm.offline.update.OfflineAutoUpdateJobServiceV2` | `true` | — |
| `com.google.android.apps.gmm.offline.update.OfflineManualDownloadJobService` | `false` | — |
| `com.google.android.apps.gmm.offline.update.OfflineManualDownloadService` | `false` | — |
| `com.google.android.gms.metadata.ModuleDependencies` | `false` | — |
| `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.geo.navcore.service.base.NavigationService` | `false` | — |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |

*...and 3 additional services omitted for brevity.*

### Broadcast Receivers (`58`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.gmm.geofence.GeofenceBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.geofence.RestartDetectionBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.geofence.GeofenceLocationAvailabilityManager$LocationProviderChangeBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.geo.navcore.navinfo.NavigationInfoBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.navigation.service.detection.StartDetectionReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.navigation.service.detection.ActivityRecognitionReceiver` | `false` | — |
| `com.google.android.apps.gmm.majorevents.notification.dismissreceiver.DismissEventNotificationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.notification.channels.NotificationChannelBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.gmm.cloudmessage.chime.ChimeCloudMessageReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.gmm.notification.log.NotificationLoggingReceiver` | `false` | — |
| `com.google.android.apps.gmm.notification.feedback.NotificationInlineFeedbackBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.notification.receiver.CancelNotificationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.ugc.clientnotification.review.ReviewAtAPlaceNotificationDidntGoHereActionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.ataplace.notifications.AtAPlaceNotificationReceiver` | `false` | — |
| `com.google.android.apps.gmm.notification.log.NotificationBlockStateReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED` |
| `com.google.android.apps.gmm.ugc.clientnotification.phototaken.NotificationIntentProxyReceiver` | `false` | — |
| `com.google.android.apps.gmm.ugc.phototaken.StartPhotoTakenNotifierServiceReceiver` | `true` | `android.hardware.action.NEW_PICTURE`, `android.hardware.action.NEW_VIDEO` |
| `com.google.android.apps.gmm.parkinglocation.ParkingLocationNotificationReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.ugc.clientnotification.review.ReviewAtAPlaceNotificationUpdater` | `false` | — |
| `com.google.android.apps.gmm.systems.reportaproblem.service.DismissNotificationBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.parkinglocation.ParkingLocationDismissReceiver` | `false` | — |
| `com.google.android.apps.gmm.parkinglocation.ParkingLocationExpireWarningReceiver` | `false` | — |
| `com.google.android.apps.gmm.parkinglocation.ParkingLocationExpireAlertReceiver` | `false` | — |
| `com.google.android.apps.gmm.parkinglocation.ParkingLocationUpdateNotificationReceiver` | `false` | — |
| `com.google.android.apps.gmm.features.directions.commute.notification.CommuteNotificationReceiver` | `false` | — |
| `com.google.android.apps.gmm.widget.SearchWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.apps.gmm.widget.traffic.TrafficWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.apps.gmm.locationsharing.reporting.RestartDetectionBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.locationsharing.reporting.ActivityRecognitionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.ActivityTransitionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.LocationCollectedBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.usr.FixMisconfigurationsThatDoNotRequireUiBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.usr.UsrNotificationDismissedBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.geo.navcore.service.logging.ActivityRecognitionForLoggingBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.locationsharing.usr.LocationAvailabilityChecker$LocationProvidersChangedBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.features.inferreddirections.location.LocationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.gmm.systems.clientparam.fetcher.ClientParametersOnIntentUpdater` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.util.systemhealth.shaders.ShaderContinuumMigrationBroadcastReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.offline.appindex.OfflineAppIndexingReceiver` | `true` | — |
| `com.google.android.apps.gmm.kits.location.csl.CurrentSemanticLocationReceiver` | `false` | — |
| `com.google.android.apps.gmm.settings.language.impl.ScheduleSyncApplicationLocalesPeriodicWorkReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.backup.GmmBackupBroadcastReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.gmm.kits.location.intelligence.impl.PulpCacheBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.locationsharing.reporting.LsrBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmm.offline.update.StartAutoUpdatesCheckingReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |

*...and 13 additional broadcast receivers omitted for brevity.*

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.apps.gmm.directions.livetrips.ondevicesignal.filesharer.SafeFileProvider` | `false` | — |
| `com.google.android.apps.gmm.navigation.feedback.impl.SafeFileProvider` | `false` | — |
| `com.google.android.apps.gmm.util.fileprovider.SafeFileProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |
| `com.google.android.libraries.sharing.sharekit.provider.ShareKitContentProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |

### Custom Permissions Declared

- `android.max_aspect`
- `android.telephony.PROPERTY_SATELLITE_DATA_OPTIMIZED`
- `com.google.android.apps.gmm.base.app.GoogleMapsApplication`
- `com.google.android.apps.maps.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.maps.permission.ASSISTANT_GRPC_SYNC`
- `com.google.android.apps.maps.permission.TIMELINE_POST_VISIT_BADGE`
- `com.google.android.backup.api_key`
- `com.google.android.geo.API_KEY`
- `com.google.android.gms.car.application`
- `com.google.android.gms.wallet.api.enabled`
- `com.google.location.beacon.API_KEY`
- `com.google.location.beacon.ENV`
- `com.samsung.android.support.ongoing_activity`
- `firebase_analytics_collection_enabled`
- `google_analytics_adid_collection_enabled`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.xr`
- `com.google.ar.core.min_apk_version`
- `libOpenCL-car.so`
- `libOpenCL-pixel.so`
- `libOpenCL.so`
- `libopenxr.google.so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.driverlicense`
- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.settings/partner`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGE_NETWORK_USAGE`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_SHARED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.NAVIGATE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`19`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.1 KB` |
| `lib/arm64-v8a/libarcore_sdk_c.so` | `98.6 KB` |
| `lib/arm64-v8a/libarcore_sdk_jni.so` | `149.2 KB` |
| `lib/arm64-v8a/libbase_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libbridge_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libclearcut_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `10.3 KB` |
| `lib/arm64-v8a/libelements.so` | `3.55 MB` |
| `lib/arm64-v8a/libfilesystem_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libflagging_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libframesequence.so` | `278.3 KB` |
| `lib/arm64-v8a/libgmm-jni.so` | `18.3 KB` |
| `lib/arm64-v8a/libgoogle3.so` | `36.67 MB` |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | `31.8 KB` |
| `lib/arm64-v8a/liblogging_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libmappedcountercacheversionjni.so` | `18.3 KB` |
| `lib/arm64-v8a/libnative_crash_handler_jni.so` | `52.6 KB` |
| `lib/arm64-v8a/libsurface_util_jni.so` | `4.8 KB` |
| `lib/arm64-v8a/libvalidation_native.so` | `18.2 KB` |

### Bundled Assets (`36` total, top 40 shown)

- `assets/ProductSans-Regular.ttf` (`136.3 KB`)
- `assets/art-profile/baseline.prof` (`61.3 KB`)
- `assets/decision_rules.bin` (`0.1 KB`)
- `assets/dexopt/baseline.prof` (`61.7 KB`)
- `assets/dexopt/baseline.profm` (`1.4 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/lighter-properties.txt` (`0.0 KB`)
- `assets/lists/level_0_gpu_allowlist` (`29.1 KB`)
- `assets/lists/level_0_gpu_blocklist` (`1.7 KB`)
- `assets/lists/level_1_gpu_allowlist` (`29.4 KB`)
- `assets/lists/level_1_gpu_blocklist` (`0.8 KB`)
- `assets/lists/level_2_gpu_allowlist` (`29.3 KB`)
- `assets/lists/level_2_gpu_blocklist` (`0.6 KB`)
- `assets/lists/level_3_gpu_allowlist` (`27.4 KB`)
- `assets/lists/level_3_gpu_blocklist` (`2.6 KB`)
- `assets/phenotype/com_google_android_apps_gmmwearable_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_gmscompliance_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_notifications_platform_package_metadata.binarypb` (`1.0 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_consent_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_search_rendering_xuikit_device_package_metadata.binarypb` (`1.4 KB`)
- `assets/phenotype/com_google_android_libraries_sharing_sharekit_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_social_connections_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_social_peoplekit_package_metadata.binarypb` (`0.3 KB`)
- `assets/phenotype/com_google_android_libraries_social_populous_package_metadata.binarypb` (`0.7 KB`)
- `assets/phenotype/com_google_geo_apps_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_geougc_igmm_text_classification_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_lighter_android_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_privacy_ptoken_ondevice_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/geller_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/gmm_android_device_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/gmm_android_user_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/profile_primitives_android_package_metadata.binarypb` (`0.1 KB`)

