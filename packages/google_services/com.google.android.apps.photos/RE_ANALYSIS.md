# Deep Reverse Engineering Analysis: `com.google.android.apps.photos`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.photos` |
| **Label** | `Photos` |
| **APK Path** | `/data/app/~~eGGB2HvDqdPf0fFWjk0ORA==/com.google.android.apps.photos-N8TwVHcwQCwJB3nh3Cq2LA==/base.apk` |
| **APK Size** | `127.90 MB` (`134,111,348` bytes) |
| **SHA-256** | `61082e92128a6700a78f2766b29eda7185cad302824c472451670e29057e40cd` |
| **Version** | `8.4.0.1038368332` (code `52841733`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `12`
- **Total Classes**: `77,293` | **Methods**: `544,355` | **Fields**: `411,209` | **Strings**: `412,620`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `71177` |
| `app.morphe.extension.shared` | `1484` |
| `com.google.android.apps` | `1018` |
| `app.linkedin.extension` | `262` |
| `j$.util.stream` | `202` |
| `com.google.android.libraries` | `181` |
| `kotlin.collections` | `134` |
| `com.google.android.gms` | `127` |
| `kotlin` | `123` |
| `androidx.media.filterfw` | `119` |
| `kotlin.jvm.internal` | `98` |
| `j$.util` | `93` |
| `kotlin.sequences` | `87` |
| `kotlin.text` | `83` |
| `org.chromium.support_lib_boundary` | `82` |
| `app.morphe.extension.gphotos` | `81` |
| `app.loki.extension` | `75` |
| `org.chromium.net` | `66` |
| `com.google.android.material` | `62` |
| `j$.nio.file` | `62` |
| `kotlin.time` | `61` |
| `androidx.camera.camera2.compat` | `60` |
| `kotlin.reflect` | `57` |
| `j$.nio.file.attribute` | `49` |
| `androidx.media.filterpacks.image` | `47` |
| `kotlin.ranges` | `42` |
| `com.google.android.setupdesign` | `39` |
| `j$.time` | `38` |
| `j$.time.chrono` | `38` |
| `kotlin.io` | `38` |
| `j$.time.format` | `37` |
| `kotlin.io.path` | `34` |
| `j$.util.concurrent` | `32` |
| `com.google.research.xeno` | `31` |
| `java.util.function` | `28` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `328` | **Services**: `66` | **Receivers**: `52` | **Providers**: `19`
- **Uses Permissions**: `103` | **Custom Permissions**: `2` | **Shared Libraries**: `24`

### Activities (`328`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.photos.access.dialog.PermanentDeleteConfirmationActivity` | `true` | — |
| `com.google.android.apps.photos.album.albumpicker.AlbumPickerActivity` | `false` | — |
| `com.google.android.apps.photos.album.enrichment.ui.EnrichmentEditingActivity` | `false` | — |
| `com.google.android.apps.photos.album.enrichment.ui.AddPlaceEnrichmentsActivity` | `false` | — |
| `com.google.android.apps.photos.album.highlight.editor.HighlightEditorActivity` | `true` | — |
| `com.google.android.apps.photos.albums.grid.DeviceFoldersActivity` | `false` | — |
| `com.google.android.apps.photos.allphotos.gridcontrols.GridControlsSettingsActivity` | `false` | — |
| `com.google.android.apps.photos.archive.view.deeplink.ArchivedPhotosDeepLinkActivity` | `true` | — |
| `com.google.android.apps.photos.archive.view.deeplink.ArchivedPhotosDeepLinkActivityAlias` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.photos.archive.view.ArchivedPhotosActivity` | `false` | — |
| `com.google.android.apps.photos.autoadd.api.LiveAlbumCreationGatewayActivity` | `false` | — |
| `com.google.android.apps.photos.autoadd.api.LiveAlbumCreationActivityAlias` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.photos.autoadd.rulebuilder.AutoAddRuleBuilderActivity` | `false` | — |
| `com.google.android.apps.photos.autobackup.datatransparency.DataTransparencyActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.photos.backup.activeupload.ActiveUploadModeActivity` | `false` | — |
| `com.google.android.apps.photos.backup.apiservice.permission.BackupServiceRequiredRuntimePermissionsCheckerActivity` | `false` | — |
| `com.google.android.apps.photos.backup.devicefolders.promo.ReviewDeviceFolderSettingsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.overview.impl.BackupOverviewActivity` | `false` | — |
| `com.google.android.apps.photos.backup.selectivebackup.view.SelectiveBackupActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.AutoBackupSettingsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.FolderBackupSettingsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.BackupQualitySettingsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.BackupModeSettingsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.BackupOptionsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.CustomBackupOptionsActivity` | `false` | — |
| `com.google.android.apps.photos.backup.settings.cellular.CellularDataConfigurationActivity` | `false` | — |
| `com.google.android.apps.photos.burst.secondarygrid.SecondaryGridActivity` | `false` | — |
| `com.google.android.apps.photos.cinematics.ui.CinematicPhotoEditorActivity` | `false` | — |
| `com.google.android.apps.photos.cloudonlydelete.CloudOnlyDeleteActivity` | `false` | — |
| `com.google.android.apps.photos.cloudonlydelete.progress.CloudOnlyDeleteProgressActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.buystorage.googleone.directflow.impl.GoogleOneOfferDirectFlowActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.buystorage.googleone.GoogleOneBuyFlowDeepLinkActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.buystorage.googleone.GoogleOneBuyFlowDeepLinkActivityAlias` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.photos.cloudstorage.buystorage.googleone.GoogleOnePaywallUnderstandingActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.dupebuster.DupebusterActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.kirby.KirbyActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.promo.clifford.GuidedBrokenStateExperienceDay1Activity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.recoverstorage.RecoverStorageActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.storagesweeper.SwipeActivity` | `false` | — |
| `com.google.android.apps.photos.cloudstorage.ui.exitpathoptions.ExitPathOptionsActivity` | `false` | — |
| `com.google.android.apps.photos.collageeditor.ui.CollageEditorActivity` | `false` | — |
| `com.google.android.apps.photos.collageeditor.ui.CollageEditorActivityAlias` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.photos.collectionstab.collectionscustomizepage.CollectionsCustomizeActivity` | `false` | — |
| `com.google.android.apps.photos.collectionstab.collectionsgridpage.abuse.SuspiciousAlbumsActivity` | `false` | — |
| `com.google.android.apps.photos.collectionstab.collectionsgridpage.CollectionsGridPageActivity` | `false` | — |

*...and 283 additional activities omitted for brevity.*

### Services (`66`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.metadata.ModuleDependencies` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.photos.account.full.SyncAccountsForLoginService` | `false` | — |
| `com.google.android.apps.photos.actionqueue.impl.OnlineActionJobsService` | `false` | — |
| `com.google.android.apps.photos.appfunctions.PhotosAppFunctionService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.extensions.BackupExtensionsApiService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.grpc.PhotosBackupGrpcService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.grpc.PhotosSmuiBackupGrpcService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.hybridrestore.HybridRestoreApiService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.PhotosBackupApiService` | `true` | — |
| `com.google.android.apps.photos.backup.apiservice.PhotosCustomBackupApiService` | `true` | `com.google.android.gms.backup.action.CUSTOM_BACKUP`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.photos.backup.apiservice.sdk.PhotosSdkBackupApiService` | `true` | — |
| `com.google.android.apps.photos.backup.core.AutobackupJobService` | `false` | — |
| `com.google.android.apps.photos.backup.core.BackupRetryJobService` | `false` | — |
| `com.google.android.apps.photos.backup.core.UriTriggeredBackupJob` | `false` | — |
| `com.google.android.apps.photos.backup.core.UserInitiatedBackupJobService` | `false` | — |
| `com.google.android.apps.photos.backup.persistentstatus.UploadStatusNotificationForegroundService` | `false` | — |
| `com.google.android.apps.photos.backup.video.impl.VideoCompressionJobService` | `false` | — |
| `com.google.android.apps.photos.backup.video.impl.VideoCompressionNotificationForegroundService` | `false` | — |
| `com.google.android.apps.photos.cameraassistant.CameraAssistantService` | `true` | — |
| `com.google.android.apps.photos.cast.impl.CastPresentationService` | `false` | — |
| `com.google.android.apps.photos.curatedwallpapers.apiservice.PhotosCuratedWallpapersApiService` | `true` | — |
| `com.google.android.apps.photos.daydream.PhotosDreamService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.photos.dbprocessor.impl.DatabaseProcessorJobService` | `false` | — |
| `com.google.android.apps.photos.devicemanagement.foregroundservice.impl.FreeUpSpaceForegroundService` | `false` | — |
| `com.google.android.apps.photos.devicemanagement.overdrive.DeletionService` | `true` | — |
| `com.google.android.apps.photos.download.multidownload.DownloadForegroundService` | `false` | — |
| `com.google.android.apps.photos.importsurfaces.osmigration.service.SourceEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.photos.importsurfaces.osmigration.service.TargetEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.photos.jobqueue.PhotosJobQueueJobsService` | `false` | — |
| `com.google.android.apps.photos.jobqueue.PhotosOfflineJobQueueJobsService` | `false` | — |
| `com.google.android.apps.photos.mdd.MddDownloadForegroundService` | `false` | — |
| `com.google.android.apps.photos.mediametadataservice.MediaMetadataService` | `false` | — |
| `com.google.android.apps.photos.mediastore.monitor.BackgroundThreadNotifierIntentService` | `false` | — |
| `com.google.android.libraries.social.mediamonitor.MediaMonitorJobSchedulerService` | `false` | — |
| `com.google.android.apps.photos.metasync.async.DeltaSyncJobService` | `false` | — |
| `com.google.android.apps.photos.pagingapi.apiservice.PhotosPagingApiService` | `true` | — |
| `com.google.android.apps.photos.partneraccount.rpc.ReadPartnerMediaJobService` | `false` | — |
| `com.google.android.apps.photos.restore.apiservice.PhotosRestoreApiService` | `true` | — |
| `com.google.android.apps.photos.restore.service.RestoreServiceInternal` | `false` | — |
| `com.google.android.apps.photos.share.apiservice.grpc.PhotosMediaShareService` | `true` | — |
| `com.google.android.apps.photos.slideshow.SlideshowService` | `false` | — |
| `com.google.android.apps.photos.upload.albumupload.impl.UploadSchedulerService` | `false` | — |
| `com.google.android.apps.photos.videocomposition.export.impl.VideoExportForegroundService` | `false` | — |
| `com.google.android.apps.photos.watchface.preview.OpenPhotosWatchFaceConfigurationWearableListenerService` | `true` | — |

*...and 21 additional services omitted for brevity.*

### Broadcast Receivers (`52`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.photos.account.full.FetchAccountPropertiesAppUpgradeBroadcastReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.account.full.SyncAccountsForLoginBroadcastReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.account.full.RefreshAccountsReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.actionqueue.impl.SystemReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.backup.core.BackupAlarmReceiver` | `false` | — |
| `com.google.android.apps.photos.backup.notifications.FolderBackupReceiver` | `false` | — |
| `com.google.android.apps.photos.backup.persistentstatus.NotificationActionReceiver` | `false` | — |
| `com.google.android.apps.photos.devicemanagement.FreeUpSpaceStopBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.diskcache.cacheresize.CacheResizeReceiver` | `true` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `com.google.android.apps.photos.download.PhotosDownloadReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.apps.photos.download.multidownload.DownloadNotificationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.experiments.phenotype.full.PhenotypeUpdateBroadcastReceiver` | `true` | — |
| `com.google.android.apps.photos.flowers.bouquet.CollabCamNotificationBlockStateReceiver` | `false` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED` |
| `com.google.android.apps.photos.jobqueue.JobServiceBroadcastReceiver` | `true` | — |
| `com.google.android.apps.photos.localization.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.photos.mediastore.reset.impl.MediaStoreClearedReceiver` | `true` | `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.google.android.apps.photos.metasync.periodic.PackageUpdatedReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.notificationchannels.AppUpdateBroadcastReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.notificationchannels.BootCompleteBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.photos.notifications.DismissNotificationBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.pixel.offer.full.PixelOfferReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.printingskus.common.notification.PrintingNotificationHandlingBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.restore.service.RestoreRestartReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.scheduler.LpbjWorkSchedulerOnBroadcast` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.photos.sdcard.envcache.ExternalStorageStateChangeBroadcastReceiver` | `true` | `android.intent.action.MEDIA_BAD_REMOVAL`, `android.intent.action.MEDIA_MOUNTED`, `android.intent.action.MEDIA_REMOVED` |
| `com.google.android.apps.photos.settings.connectedapps.AppUninstallBroadcastReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.google.android.apps.photos.settings.notifications.PhotosNotificationManager$NotificationAlarmReceiver` | `false` | — |
| `com.google.android.apps.photos.share.handler.system.SharesheetBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.share.integrations.snap.SnapBroadcastReceiver` | `false` | — |
| `com.google.android.apps.photos.widget.people.WidgetProviderPeoplePets` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.apps.photos.widget.pinning.WidgetPinnedReceiver` | `false` | — |
| `com.google.android.apps.photos.widget.WidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.apps.photos.widget.WidgetClickHandlerReceiver` | `false` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.social.jobscheduler.JobSchedulerOnPackageUpgrade` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |

*...and 7 additional broadcast receivers omitted for brevity.*

### Content Providers (`19`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `com.google.android.apps.photos.backup.apiservice.status.BackupStatusContentProvider` | `true` | — |
| `com.google.android.apps.photos.cloudpicker.CloudMediaProviderWrapper` | `true` | `android.content.action.CLOUD_MEDIA_PROVIDER` |
| `com.google.android.apps.photos.contentprovider.impl.MediaContentProvider` | `false` | — |
| `com.google.android.apps.photos.devicemanagement.contentprovider.FreeUpSpaceContentProvider` | `true` | — |
| `com.google.android.apps.photos.editor.contentprovider.EditMediaContentProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.google.android.apps.photos.mars.contentprovider.impl.MarsStoreProvider` | `true` | — |
| `com.google.android.apps.photos.mars.contentprovider.impl.LocalLockedMediaStoreProvider` | `false` | — |
| `com.google.android.apps.photos.memoriesapi.MemoriesContentProvider` | `true` | — |
| `com.google.android.apps.photos.partnercontentprovider.PartnerContentProvider` | `true` | — |
| `com.google.android.apps.photos.photoeditor.cachedfileprovider.impl.CachedFileProvider` | `false` | — |
| `com.google.android.apps.photos.photoeditor.localeditcontentprovider.LocalEditContentProvider` | `false` | — |
| `com.google.android.apps.photos.photoeditor.renderedimageprovider.RenderedImageContentProvider` | `false` | — |
| `com.google.android.apps.photos.share.sharousel.contentprovider.SharouselContentProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |
| `app.morphe.extension.shared.diagnostics.DiagnosticProvider` | `false` | — |
| `app.loki.extension.MenuProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.apps.photos.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.photos.permission.C2D_MESSAGE`

### Shared & Native Library Dependencies

- `android.app.appfunctions.schema`
- `android.max_aspect`
- `androidx.camera.extensions.impl`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.appfunctions`
- `com.google.android.backup.api_key`
- `com.google.android.chromeos`
- `com.google.android.geo.API_KEY`
- `com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME`
- `libOpenCL-car.so`
- `libOpenCL-pixel.so`
- `libOpenCL.so`
- `lib_aion_buffer.so`
- `libcdsprpc.so`
- `libedgetpu_client.google.so`
- `libedgetpu_util.so`
- `libqdMetaData.so`
- `moto_cli_default_display_mode`
- `org.apache.http.legacy`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.cli.display_cutout`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.device_for_attestation`
- `ro.product.manufacturer`
- `ro.product.model`
- `ro.product.model_for_attestation`
- `ro.product.name`
- `ro.product.name_for_attestation`
- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/thermal`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://GPhotos/actors`
- `content://GPhotos/all_photos`
- `content://GPhotos/all_private_media`
- `content://GPhotos/auto_complete`
- `content://GPhotos/backup_resumed`
- `content://GPhotos/collage_templates`
- `content://GPhotos/collections`
- `content://GPhotos/collectionstab/settings`
- `content://GPhotos/dynamic_dedup_key_cache`
- `content://GPhotos/ellmann/agent_automations`
- `content://GPhotos/geo`
- `content://GPhotos/google_one_members`
- `content://GPhotos/guidedPerson`
- `content://GPhotos/guidedThings`
- `content://GPhotos/local_face_clusters`
- `content://GPhotos/memories`
- `content://GPhotos/oem_data`
- `content://GPhotos/ongoing_candidates`
- `content://GPhotos/printing/data`
- `content://GPhotos/printstore/storefront_landing_data`
- `content://GPhotos/search`
- `content://GPhotos/shared_libraries`
- `content://GPhotos/shared_photos`
- `content://GPhotos/stamp`
- `content://GPhotos/suggested_actions`
- `content://GPhotos/suggestions`
- `content://GPhotos/unseen_shared_content`
- `content://Gphotos/media_store_extension`
- `content://androidx.car.app.connection`
- `content://app.revanced.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ATTACH_DATA`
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
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOOK_UP_TEXT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`20`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.0 KB` |
| `lib/arm64-v8a/libcamerax_image_processing_util_jni.so` | `37.3 KB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `9.4 KB` |
| `lib/arm64-v8a/libfilterframework_jni.so` | `67.6 KB` |
| `lib/arm64-v8a/libgraphics-core.so` | `71.7 KB` |
| `lib/arm64-v8a/libmedia3EffectJNI.so` | `18.6 KB` |
| `lib/arm64-v8a/libnative.so` | `57.72 MB` |
| `lib/arm64-v8a/libnative_crash_handler_jni.so` | `51.7 KB` |
| `lib/arm64-v8a/liboliveoil.so` | `83.8 KB` |
| `lib/arm64-v8a/libsqlite3x.so` | `1.71 MB` |
| `lib/arm64/libandroidx.graphics.path.so (external)` | `10.0 KB` |
| `lib/arm64/libcamerax_image_processing_util_jni.so (external)` | `37.3 KB` |
| `lib/arm64/libdatastore_shared_counter.so (external)` | `9.4 KB` |
| `lib/arm64/libfilterframework_jni.so (external)` | `67.6 KB` |
| `lib/arm64/libgraphics-core.so (external)` | `71.7 KB` |
| `lib/arm64/libmedia3EffectJNI.so (external)` | `18.6 KB` |
| `lib/arm64/libnative.so (external)` | `57.72 MB` |
| `lib/arm64/libnative_crash_handler_jni.so (external)` | `51.7 KB` |
| `lib/arm64/liboliveoil.so (external)` | `83.8 KB` |
| `lib/arm64/libsqlite3x.so (external)` | `1.71 MB` |

### Bundled Assets (`699` total, top 40 shown)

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

- `res/xml/splits0.xml` (`7968` B)

