# `com.mi.globalminusscreen`

> **Category**: `hyperos_apps` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Globalminusscreen capabilities.

- **Package Identifier**: `com.mi.globalminusscreen`
- **Application UID / AppID**: `10160`
- **Installation Path**: `/data/app/~~PRKYoO8fXF3S-EORVyEgaw==/com.mi.globalminusscreen-LJ6TOMtcGwvIgnA7fBpFWg==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `13.73.0` (`20260722`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.googlequicksearchbox, com.xiaomi.aicr`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `20` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `40` | `System Event Listeners` |
| **Content Providers** | `34` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .LauncherAlias
- .maml.EditMamlWidgetActivity
- .picker.business.detail.PickerDetailActivity
- .picker.business.home.pages.PickerHomeActivity
- .picker.business.home.pages.ReplaceMamlWidgetActivity
- .picker.business.list.activity.PickerMaMlListActivity
- .service.cricket.allscores.CricketCardAllScoresActivity
- .service.cricket.settings.CricketSettingActivity
- .service.globalsearch.GlobalSearchActivity
- .service.screentime.ui.ScreenTimeDetailPage
- .service.top.shortcuts.DownloadDialogActivity
- .service.top.shortcuts.card.CabActivity
- .settings.PASettingActivity
- .settings.PASettingEntranceActivity
- .utils.DispatchActivity
... and 5 more activities.
```

### Background & IPC Services
```
- .core.overlay.AssistantOverlayService
- .push.fcmpush.MiFirebaseMessagingService
- com.google.firebase.messaging.FirebaseMessagingService
- com.mi.appfinder.ui.drawer.service.AppFinderService
- com.mict.instantweb.service.CustomTabsConnectionService
- com.miui.global.module_push.FirebaseMessagingService
- io.branch.search.internal.multiprocess.BranchSearchService
```

### Broadcast Receivers
```
- .devmode.DevModeReceiver
- .service.advancedtools.AdvancedToolsWidgetProvider
- .service.booking.BookingWidgetProvider2x2
- .service.booking.BookingWidgetProvider4x2
- .service.constellation.ConstellationWidgetProvider
- .service.constellation.ConstellationWidgetProvider2x1
- .service.cricket.CricketWidgetProvider
- .service.ecommerce.EcommerceWidgetProvider4x2
- .service.ecommercedpa.DiffSizeIconEcommerceWidgetDpaProvider4x2
- .service.ecommercedpa.EcommerceWidgetDpaProvider
- .service.ecommercedpa.SameIconEcommerceWidgetDpaProvider4x4
- .service.free.FreeWidget2x2
- .service.free.FreeWidget2x2_2
- .service.health.HealthWidgetProvider
- .service.health.HealthWidgetProvider_2x1
... and 25 more receivers.
```

### Content Providers
```
- .maml.expand.appversion.AppVersionQueryProvider
- .maml.expand.cloud.MaMlCloudProvider
- .maml.expand.external.MamlExternalProvider
- .maml.expand.external.MamlExternalTrackProvider
- .maml.expand.external.MamlSystemInfoProvider
- .maml.expand.preadd.MaMlPreAddImageLoadProvider
- .maml.expand.preadd.MaMlPreAddProgressProvider
- .maml.expand.preadd.MaMlPreAddUpdateProvider
- .maml.expand.preloadweb.MaMlPreloadWebProvider
- .maml.expand.screentime.MaMlScreenTimeProvider
- .maml.expand.sticker.MaMlStickerProvider
- .maml.expand.storage.MaMlStorageProvider
- .maml.expand.track.MaMlTrackProvider
- .maml.expand.util.MamlUtilProvider
- .provider.AppvaultProvider
- .service.globalsearch.GlobalSearchProvider
- .service.health.MaMLHealthDataProvider
- .widget.provider.WidgetExternalProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.mi.ai.search.business.answers.provider.AiSearchFileProvider
- com.mi.appfinder.ui.drawer.FinderProvider
- com.mi.appfinder.ui.globalsearch.migration.HistoryDataProvider
- com.mi.appfinder.ui.globalsearch.migration.PreferenceDataProvider
- com.mict.utils.MictFileProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider
- io.branch.search.internal.control.BranchAdbProvider
- io.branch.search.internal.multiprocess.BncContentProvider
- io.branch.search.internal.multiprocess.ImageLoadingContentProvider
- io.branch.search.internal.multiprocess.UserAgentProvider
- io.sentry.android.core.SentryInitProvider
- io.sentry.android.core.SentryPerformanceProvider
- me.jessyan.autosize.InitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mi.globalminusscreen.permission.WIDGET_READ_SETTINGS` | `signature|privileged` |
| `com.mi.globalminusscreen.permission.WIDGET_WRITE_SETTINGS` | `signature|privileged` |
| `com.mi.globalminusscreen.permission.ACCESS_ACTIVITY` | `signature|privileged` |
| `com.mi.appfinder.normal.permission.FINDER_ACCESS` | `signature|privileged` |
| `com.mi.globalminusscreen.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_FIXED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- io.branch.search.internal.control.BranchAdbProvider
... and 36 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.camera.extensions.impl`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.mi.globalminusscreen
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.mi.globalminusscreen
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~PRKYoO8fXF3S-EORVyEgaw==/com.mi.globalminusscreen-LJ6TOMtcGwvIgnA7fBpFWg== .` and decompile using `jadx -d out com.mi.globalminusscreen.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mi.globalminusscreen` or shared UID `10160`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s globalminusscreen:V`
