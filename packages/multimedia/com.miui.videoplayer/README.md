# `com.miui.videoplayer`

> **Category**: `multimedia` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS media subsystem component for audio/video processing and Videoplayer services.

- **Package Identifier**: `com.miui.videoplayer`
- **Application UID / AppID**: `10164`
- **Installation Path**: `/product/priv-app/MIUIVideoPlayer/MIUIVideoPlayer.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2025022508(MiVideo-GROM)` (`2025022598`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.chrome, com.mi.globalbrowser, com.whatsapp, com.facebook.katana, com.facebook.orca, com.instagram.android, com.google.android.youtube, com.snapchat.android...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `13` | `Exported/Internal UI` |
| **Services** | `9` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `19` | `System Event Listeners` |
| **Content Providers** | `17` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.video.biz.player.local.recommend.RecommendVideoActivity
- com.miui.video.biz.player.local.router.core.LocalJumperActivity
- com.miui.video.biz.videoplus.app.VideoPlusMainActivity
- com.miui.video.gallery.galleryvideo.FrameLocalPlayActivity
- com.miui.video.gallery.galleryvideo.GalleryEditActivity
- com.miui.video.global.activity.SchemeFilterActivity
- com.miui.video.global.app.LauncherAlias
- com.miui.video.global.searchable.SearchActivity
- com.miui.video.player.service.localvideoplayer.GalleryPlayerActivity
- com.miui.video.service.browser.activity.DeepLinkIntentActivity
- com.miui.video.service.browser.activity.GlobalIntentActivity
- com.miui.video.service.browser.activity.SimpleWebViewActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- com.blankj.utilcode.util.MessengerUtils$ServerService
- com.google.firebase.messaging.FirebaseMessagingService
- com.miui.global.module_push.FirebaseMessagingService
- com.miui.video.biz.videoplus.music.session.MediaPlaybackService
- com.miui.video.player.service.localvideoplayer.mediasession.LocalVideoPlaybackService
- com.miui.video.service.push.fcm.MiPushFirebaseService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
- io.appmetrica.analytics.internal.AppMetricaService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.miui.video.biz.livetv.widget.DeskTopWidgetProvider
- com.miui.video.biz.livetv.widget.FourColumnsWidgetProvider
- com.miui.video.biz.livetv.widget.TwoColumnsWidgetProvider
- com.miui.video.biz.videoplus.music.medaibutton.MediaButtonReceiver
- com.miui.video.global.receiver.DownloadPushReceiver
- com.miui.video.global.receiver.GalleryPushReceiver
... and 4 more receivers.
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- androidx.startup.InitializationProvider
- com.blankj.utilcode.util.UtilsFileProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.miui.video.base.ad.mediation.config.SystemAdContentProvider
- com.miui.video.biz.livetv.widget.data.ColumnsWidgetContentProvider
- com.miui.video.biz.player.local.recommend.provider.GalleryRecommendProvider
- com.miui.video.biz.shortvideo.provider.YContentProvider
- com.miui.video.global.searchable.MyCustomSuggestionProvider
- com.mivideo.sdk.core.InitContentProvider
- com.my.target.common.MyTargetContentProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.videoplayer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_ADVERTISE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- com.facebook.ads.AudienceNetworkContentProvider
- com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity
- com.amazon.device.ads.DTBInterstitialActivity
- com.facebook.ads.AudienceNetworkActivity
... and 25 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `libmialgo_utils.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.videoplayer
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.videoplayer
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/MIUIVideoPlayer/MIUIVideoPlayer.apk .` and decompile using `jadx -d out com.miui.videoplayer.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.videoplayer` or shared UID `10164`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s videoplayer:V`
