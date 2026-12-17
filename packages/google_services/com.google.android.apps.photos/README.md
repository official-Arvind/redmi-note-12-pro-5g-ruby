> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`77,293` classes, `544,355` methods, `20` native libs)

# `com.google.android.apps.photos`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Photos integration on Android 14.

- **Package Identifier**: `com.google.android.apps.photos`
- **Application UID / AppID**: `10209`
- **Installation Path**: `/data/app/~~eGGB2HvDqdPf0fFWjk0ORA==/com.google.android.apps.photos-N8TwVHcwQCwJB3nh3Cq2LA==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `8.4.0.1038368332` (`52841733`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.gms, com.android.vending, com.google.android.googlequicksearchbox, com.google.android.apps.photos.scanner, com.google.ar.core, com.google.android.apps.photosxr, com.google.android.apps.restore, com.google.android.apps.tips...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `48` | `Exported/Internal UI` |
| **Services** | `15` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `41` | `System Event Listeners` |
| **Content Providers** | `18` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .archive.view.deeplink.ArchivedPhotosDeepLinkActivityAlias
- .autoadd.api.LiveAlbumCreationActivityAlias
- .autobackup.datatransparency.DataTransparencyActivity
- .cloudstorage.buystorage.googleone.GoogleOneBuyFlowDeepLinkActivityAlias
- .collageeditor.ui.CollageEditorActivityAlias
- .create.movie.assistivecreation.deeplink.AssistiveMovieDeepLinkActivityAlias
- .editor.bluejay.kefir.deeplink.RemixConsentDeepLinkActivityAlias
- .editor.intents.EditActivity
- .editor.intents.EditVideoActivity
- .ellmann.deeplink.AskPhotosDeepLinkActivityAlias
- .ellmann.mft.deeplink.MftDeepLinkActivityAlias
- .envelope.AlbumActivity
- .envelope.LegacyFdlIntentHandler
- .envelope.PrivateAlbumDeepLinkActivity
- .flyingsky.deeplink.FlyingSkyDeepLinkActivityAlias
... and 33 more activities.
```

### Background & IPC Services
```
- .appfunctions.PhotosAppFunctionService
- .backup.apiservice.PhotosBackupApiService
- .backup.apiservice.PhotosCustomBackupApiService
- .backup.apiservice.extensions.BackupExtensionsApiService
- .daydream.PhotosDreamService
- .importsurfaces.osmigration.service.SourceEndpointService
- .importsurfaces.osmigration.service.TargetEndpointService
- .restore.apiservice.PhotosRestoreApiService
- .watchface.preview.OpenPhotosWatchFaceConfigurationWearableListenerService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.gms.metadata.ModuleDependencies
- com.google.android.libraries.mediaprovenance.service.MediaProvenanceService
- com.google.android.libraries.notifications.platform.entrypoints.firebase.FirebaseMessagingServiceImpl
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- .account.full.FetchAccountPropertiesAppUpgradeBroadcastReceiver
- .account.full.RefreshAccountsReceiver
- .account.full.SyncAccountsForLoginBroadcastReceiver
- .actionqueue.impl.SystemReceiver
- .analytics.install.InstallReceiver
- .backup.persistentstatus.NotificationActionReceiver
- .diskcache.cacheresize.CacheResizeReceiver
- .download.PhotosDownloadReceiver
- .experiments.phenotype.full.PhenotypeUpdateBroadcastReceiver
- .flowers.bouquet.CollabCamNotificationBlockStateReceiver
- .jobqueue.JobServiceBroadcastReceiver
- .localization.LocaleChangedReceiver
- .mediastore.reset.impl.MediaStoreClearedReceiver
- .metasync.periodic.PackageUpdatedReceiver
- .notificationchannels.AppUpdateBroadcastReceiver
... and 26 more receivers.
```

### Content Providers
```
- .backup.apiservice.status.BackupStatusContentProvider
- .cloudpicker.CloudMediaProviderWrapper
- .contentprovider.impl.MediaContentProvider
- .devicemanagement.contentprovider.FreeUpSpaceContentProvider
- .editor.contentprovider.EditMediaContentProvider
- .home.HomeActivity
- .mars.contentprovider.impl.LocalLockedMediaStoreProvider
- .mars.contentprovider.impl.MarsStoreProvider
- .memoriesapi.MemoriesContentProvider
- .pager.HostPhotoPagerActivity
- .partnercontentprovider.PartnerContentProvider
- .photoeditor.cachedfileprovider.impl.CachedFileProvider
- .photoeditor.localeditcontentprovider.LocalEditContentProvider
- .photoeditor.renderedimageprovider.RenderedImageContentProvider
- .share.sharousel.contentprovider.SharouselContentProvider
- androidx.core.content.FileProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.photos.permission.C2D_MESSAGE` | `signature` |
| `com.google.android.apps.photos.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
... and 33 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.google.android.chromeos`, `com.android.extensions.appfunctions`, `androidx.camera.extensions.impl`, `wear-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `libOpenCL.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.photos
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.photos
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~eGGB2HvDqdPf0fFWjk0ORA==/com.google.android.apps.photos-N8TwVHcwQCwJB3nh3Cq2LA==/base.apk .` and decompile using `jadx -d out com.google.android.apps.photos.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.photos` or shared UID `10209`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s photos:V`
