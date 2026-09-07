# `com.miui.player`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Player functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.player`
- **Application UID / AppID**: `10145`
- **Installation Path**: `/product/priv-app/MIUIMusicGlobal/MIUIMusicGlobal.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `9.27.02.103122i` (`5413`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_TASK_REPARENTING ALLOW_CLEAR_USER_DATA ALLOW_BACKUP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.tencent.mm, com.tencent.mobileqq, com.facebook.katana, com.sina.weibo...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `10` | `Exported/Internal UI` |
| **Services** | `6` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `17` | `System Event Listeners` |
| **Content Providers** | `19` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .phone.ui.AudioPicker
- .phone.ui.AudioPreview
- .phone.ui.FolderPickerActivity
- .phone.ui.MusicSettings
- .ui.MusicActivity
- .ui.MusicBrowserActivity
- .ui.PrivacyPolicyActivity
- com.android.providers.downloads.ui.DownloadList
- com.moengage.integrationverifier.internal.IntegrationVerificationActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- .newplayer.service.PlayerService
- com.google.firebase.messaging.FirebaseMessagingService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.assemble.control.MiFirebaseMessagingService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
- io.appmetrica.analytics.internal.AppMetricaService
```

### Broadcast Receivers
```
- .NetworkStateReceiver
- .download.MusicDownloadReceiver
- .receiver.OnlineStateChangedReceiver
- .widget.MusicBigWidgetProvider
- .widget.MusicMiddleWidgetProvider
- .widget.MusicPlayAndRecommendWidgetProvider
- .widget.MusicPlayIconWidgetProvider
- .widget.MusicSmallWidgetProvider
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
... and 2 more receivers.
```

### Content Providers
```
- .content.FreeDownloadProvider
- .content.MusicHybridProvider
- .content.MusicPrivateProvider
- .content.SystemAdContentProvider
- .easyfloat.EasyFloatInitializer
- .player.ShareProvider
- .selfupgrade.MiUpdateSDKFileProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.liulishuo.okdownload.OkDownloadProvider
- com.my.target.common.MyTargetContentProvider
- com.nct.report.base.GtcProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.player.permission.MIPUSH_RECEIVE` | `signature` |
| `android.permission.music.ACCESS_DOWNLOAD_MANAGER` | `signature|privileged` |
| `com.miui.player.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- com.moengage.pushbase.internal.activity.PermissionActivity
- com.applovin.creative.MaxCreativeDebuggerActivity
- com.facebook.ads.AudienceNetworkContentProvider
- com.moengage.core.internal.data.reports.DataSyncJob
- com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity
... and 54 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.player
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.player
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/MIUIMusicGlobal/MIUIMusicGlobal.apk .` and decompile using `jadx -d out com.miui.player.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.player` or shared UID `10145`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s player:V`
