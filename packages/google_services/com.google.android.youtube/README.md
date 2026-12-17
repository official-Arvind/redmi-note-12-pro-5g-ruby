> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`66,501` classes, `613,903` methods, `185` native libs)

# `com.google.android.youtube`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Youtube integration on Android 14.

- **Package Identifier**: `com.google.android.youtube`
- **Application UID / AppID**: `10211`
- **Installation Path**: `/data/app/~~Ezfp6t01VVjZ7H44bomEKA==/com.google.android.youtube-jEtX5qHixWtWH0Spj35OLg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `21.35.448` (`1561295329`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.youtube.music, com.google.android.apps.youtube.gaming, com.google.android.apps.youtube.kids, com.google.android.apps.youtube.unplugged, com.google.android.apps.youtube.creator, com.google.android.apps.youtube.mango, com.google.android.apps.youtube.producer, com.android.vending...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `13` | `Exported/Internal UI` |
| **Services** | `10` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `14` | `System Event Listeners` |
| **Content Providers** | `6` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ManageNetworkUsageActivity
- .UrlActivity
- .app.honeycomb.Shell$HomeActivity
- com.google.android.apps.youtube.app.application.Shell$ResultsActivity
- com.google.android.apps.youtube.app.application.Shell_LiveCreationActivity
- com.google.android.apps.youtube.app.application.Shell_MediaSearchActivity
- com.google.android.apps.youtube.app.application.Shell_MultipleUploadsActivity
- com.google.android.apps.youtube.app.application.Shell_SettingsActivity
- com.google.android.apps.youtube.app.application.Shell_UploadActivity
- com.google.android.apps.youtube.app.extensions.upload.UploadActivity
- com.google.android.apps.youtube.app.watchwhile.WatchWhileActivity
- com.google.android.libraries.accountlinking.activity.AccountLinkingActivity
- com.google.cardboard.sdk.HeadsetDetectionActivity
```

### Background & IPC Services
```
- com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.GlCapabilityCheckService
- com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.MediaEngineCapabilityCheckService
- com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.XenoCapabilityCheckService
- com.google.android.apps.youtube.app.common.notification.FcmMessageListenerService
- com.google.android.apps.youtube.app.extensions.mediabrowser.impl.MainAppMediaBrowserService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.mediaprovenance.service.MediaProvenanceService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
- com.google.android.libraries.youtube.mdx.mediaroute.providerservice.MdxMediaRouteProviderService
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.youtube.app.application.backup.PackageReplacedReceiver
- com.google.android.apps.youtube.app.widget.YtQuickActionsWidgetProvider
- com.google.android.apps.youtube.app.widget.YtSearchWidgetProvider
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
- com.google.android.libraries.youtube.account.service.AccountsChangedReceiver
- com.google.android.libraries.youtube.common.locale.LocaleChangedBroadcastReceiver
- com.google.android.libraries.youtube.mdx.background.MdxBackgroundScanBootReceiver
- com.google.android.libraries.youtube.mdx.notification.continueontv.ContinueWatchingOnTvNotificationBroadcastReceiver
- com.google.android.libraries.youtube.player.ui.mediasession.MediaButtonIntentReceiverProvider$DefaultMediaButtonIntentReceiver
- com.google.android.libraries.youtube.upload.service.UploadsBootReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
```

### Content Providers
```
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- com.google.android.apps.youtube.app.common.util.MainAppFileProviderCompat
- com.google.android.apps.youtube.app.search.suggest.YouTubeSuggestionProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
- com.google.android.libraries.user.profile.photopicker.common.fileprovider.PhotoPickerFileProvider
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.youtube.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.google.android.youtube.permission.C2D_MESSAGE` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- androidx.mediarouter.media.MediaTransferReceiver
... and 5 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.youtube
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.youtube
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Ezfp6t01VVjZ7H44bomEKA==/com.google.android.youtube-jEtX5qHixWtWH0Spj35OLg==/base.apk .` and decompile using `jadx -d out com.google.android.youtube.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.youtube` or shared UID `10211`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s youtube:V`
