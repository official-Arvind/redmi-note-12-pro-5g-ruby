> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`29,936` classes, `214,821` methods, `41` native libs)

# `com.miui.gallery`

> **Category**: `multimedia` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Stock gallery application with hardware-accelerated MediaTek APU photo classification, video editing, and MiCloud sync.

- **Package Identifier**: `com.miui.gallery`
- **Application UID / AppID**: `10145`
- **Installation Path**: `/data/app/~~j8w6pIgqFKBim96J0kJ4Og==/com.miui.gallery-IgXpRV4WHuPC43iRK-sukQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `4.2.3.7-global` (`528487`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.gallery.storagetest, com.android.contacts, com.google.android.dialer, com.miui.securitycenter, com.miui.cloudservice, com.google.android.apps.photos, de.robv.android.xposed.installer, com.saurik.substrate...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `40` | `Exported/Internal UI` |
| **Services** | `10` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `34` | `System Event Listeners` |
| **Content Providers** | `23` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .activity.AlbumDetailActivity
- .activity.AlbumNewPhotoDetailActivity
- .activity.AlbumPageMainActivity
- .activity.AlbumPermissionActivity
- .activity.AllPhotosActivity
- .activity.BackupDetailActivity
- .activity.CleanerActivity
- .activity.CloudSettingsActivity
- .activity.CloudSpaceStatusActivity
- .activity.EmptyActivity
- .activity.ExternalPhotoPageActivity
- .activity.ExternalSplitScreenPhotoPageActivity
- .activity.GallerySettingsActivity
- .activity.HomePageActivity
- .activity.InternalPhotoPageActivity
... and 25 more activities.
```

### Background & IPC Services
```
- .base.service.AsyncUpDownloadService
- .base.service.GallerySyncCommandService
- .base.service.GallerySyncService
- .data.ExternalSettingSecretService
- .scanner.core.MediaScannerService
- .settingsbackup.GallerySettingsBackupService
- .util.GalleryBackgroundService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.dist.handoff.sdk.HandoffClientService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Broadcast Receivers
```
- .base.receiver.CloudPrivacyAgreementDeniedReceiver
- .base.receiver.GalleryResumeSyncReceiver
- .base.receiver.GallerySyncCommandReceiver
- .cleaner.slim.SlimUpgradeUtils$VipPurchaseSuccessReceiver
- .cloud.account.AccountBroadcastReceiver
- .cloud.space.MiCloudStatusInfoReceiver
- .gallerywidget.CustomWidgetProvider2_2
- .gallerywidget.CustomWidgetProvider2_3
- .gallerywidget.CustomWidgetProvider4_2
- .gallerywidget.CustomWidgetProvider4_4
- .gallerywidget.RecommendWidgetProvider2_2
- .gallerywidget.RecommendWidgetProvider2_3
- .gallerywidget.RecommendWidgetProvider4_2
- .gallerywidget.RecommendWidgetProvider4_4
- .push.GalleryPushReceiver
... and 19 more receivers.
```

### Content Providers
```
- .activity.ExternalPhotoPageActivity
- .activity.HomePageActivity
- .provider.BabyLockWallpaperProvider
- .provider.GalleryOpenApiProvider
- .provider.GalleryOpenHelperProvider
- .provider.GalleryOpenProvider
- .provider.GalleryProvider
- .provider.GalleryProviderForAiToolbox
- .provider.GalleryWidgetOpenProvider
- .provider.SearchProvider
- .provider.SettingsSearchProvider
- .provider.aiaciton.AIActionProvider
- .provider.mishow.MiShowProvider
- .scanner.provider.GalleryMediaScannerProvider
- .startup.EditorInitializationProvider
- .startup.WidgetInitializationProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.mediaeditor.api.GalleryProviderForMediaEditor
- com.xiaomi.channel.commonutils.android.MIPushProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.gallery.permission.SCAN` | `signature` |
| `com.miui.gallery.permission.MEDIA_SCANNER` | `signature|privileged` |
| `com.miui.gallery.permission.SECRET_ALBUM` | `signature|privileged` |
| `com.miui.gallery.permission.CAMERA_CAPTURE` | `signature` |
| `com.miui.gallery.permission.ALBUM_PICK` | `signature|privileged` |
| `com.xiaomi.gallery.permission.CLOUD` | `signature|privileged` |
| `com.miui.gallery.permission.DELETE_IMAGE` | `signature|privileged` |
| `com.miui.gallery.permission.SEND_STAT` | `signature|privileged` |
| `com.miui.gallery.permission.SHOW_IMAGE_INFO` | `signature|privileged` |
| `com.miui.gallery.permission.USE_API` | `signature|privileged` |
| `com.miui.gallery.permission.BIND_SERVICE` | `signature` |
| `com.miui.gallery.permission.SEARCH` | `signature|privileged` |
| `com.miui.gallery.permission.CLEAN_PHOTO` | `signature|privileged` |
| `com.miui.gallery.permission.SHOW_TRASH` | `signature|privileged` |
| `com.miui.gallery.permission.ACCESS_AI_TOOLBOX` | `signature|privileged` |
| `com.miui.gallery.permission.MI_SHOW` | `signature|privileged` |
| `com.miui.gallery.permission.MIPUSH_RECEIVE` | `signature` |
| `com.miui.gallery.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.miui.mishare.PERMISSION.ALL` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.READ_MEDIA_VIDEO: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- disabledComponents:
- com.xiaomi.push.service.XMPushService
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.rom`, `com.miui.system`, `miui-cameraopt`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`, `/system_ext/framework/miui-cameraopt.jar`, `/system/framework/org.apache.http.legacy.jar`, `libapuwareutils_v2.mtk.so`, `libneuronusdk_adapter.mtk.so`, `libOpenCL.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.gallery
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.gallery
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~j8w6pIgqFKBim96J0kJ4Og==/com.miui.gallery-IgXpRV4WHuPC43iRK-sukQ==/base.apk .` and decompile using `jadx -d out com.miui.gallery.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.gallery` or shared UID `10145`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s gallery:V`
