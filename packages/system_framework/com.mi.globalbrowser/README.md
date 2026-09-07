# `com.mi.globalbrowser`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Globalbrowser support services.

- **Package Identifier**: `com.mi.globalbrowser`
- **Application UID / AppID**: `10161`
- **Installation Path**: `/product/priv-app/MIBrowserGlobal_builtin_before_2021/MIBrowserGlobal_builtin_before_2021.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14.39.0.3-gn` (`202508010`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.chrome, com.facebook.katana`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `38` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `13` | `System Event Listeners` |
| **Content Providers** | `19` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .Main
- .Main_icon_1
- .Main_icon_10
- .Main_icon_11
- .Main_icon_12
- .Main_icon_13
- .Main_icon_14
- .Main_icon_15
- .Main_icon_16
- .Main_icon_17
- .Main_icon_18
- .Main_icon_2
- .Main_icon_3
- .Main_icon_4
- .Main_icon_5
... and 23 more activities.
```

### Background & IPC Services
```
- com.android.browser.backup.BrowserBackupService
- com.android.browser.customtabs.CustomTabsConnectionService
- com.google.firebase.messaging.FirebaseMessagingService
- com.mict.instantweb.service.CustomTabsConnectionService
- com.xiaomi.dist.handoff.sdk.HandoffClientService
- io.appmetrica.analytics.internal.AppMetricaService
- miui.browser.cloud.BrowserSyncService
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
- com.android.browser.MiAccountsChangedReceiver
- com.android.browser.widget.DeskTopWidget
- com.android.browser.widget.ShortcurtsWidget
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.mig.play.game.shortcut.ShortcutReceiver
```

### Content Providers
```
- .Main
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.android.browser.data.provider.GameCenterProvider
- com.android.browser.data.provider.NewsFlowProvider
- com.android.browser.provider.BrowserProvider2
- com.android.browser.provider.QuicklinksContentProvider
- com.android.browser.provider.SnapshotProvider
- com.android.browser.search.SearchEngineContentProvider
- com.android.browser.webapps.db.WebappsContentProvider
- com.android.fileexplorer.provider.FileContentProvider
- com.android.fileexplorer.provider.FileExplorerFileProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.my.target.common.MyTargetContentProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
- miui.browser.viewer.ThirdImageViewerActivity
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mi.globalbrowser.permission.WRITE_PROVIDER` | `signature|privileged` |
| `com.mi.globalbrowser.permission.DOWNLOAD_SERVICE` | `signature|privileged` |
| `com.mi.globalbrowser.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.mi.globalbrowser.permission.CHILD_SERVICE` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- com.facebook.ads.AudienceNetworkContentProvider
- com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity
... and 47 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.android.qualcomm.modemwarmup`, `org.apache.http.legacy`, `micloud-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.mi.globalbrowser
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.mi.globalbrowser
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/MIBrowserGlobal_builtin_before_2021/MIBrowserGlobal_builtin_before_2021.apk .` and decompile using `jadx -d out com.mi.globalbrowser.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mi.globalbrowser` or shared UID `10161`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s globalbrowser:V`
