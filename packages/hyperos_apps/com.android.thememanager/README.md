> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`75,385` classes, `527,138` methods, `31` native libs)

# `com.android.thememanager`

> **Category**: `hyperos_apps` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Thememanager capabilities.

- **Package Identifier**: `com.android.thememanager`
- **Application UID / AppID**: `6101`
- **Shared User Setting**: `SharedUserSetting{10dcda7 android.uid.theme/6101}`
- **Installation Path**: `/data/app/~~hRlDmZPbo853zDeOlFBJKQ==/com.android.thememanager-V06WrTKGv9Ab436AlfxHdQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.15.10.21-global` (`2151021`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.android.fashiongallery, com.miui.fliphome, com.xiaomi.mipicks, com.xiaomi.discover, com.facebook.katana, com.xiaomi.aicr`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `25` | `Exported/Internal UI` |
| **Services** | `9` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `24` | `System Event Listeners` |
| **Content Providers** | `27` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ThemeResourceTabActivity
- .activity.DebugModeActivity
- .activity.ThemeDetailActivity
- .activity.ThemeGateActivity
- .activity.ThemeGlobalSearchActivity
- .activity.ThemeSettingsActivity
- .activity.ThemeTabActivity
- .activity.WallpaperDetailActivity
- .ad.pointsmall.PointsMallActivity
- .basemodule.ui.CtaDialogActivity
- .mine.designer.home.DesignerActivity
- .mine.local.customize.ComponentActivity
- .mine.settings.FontSettingsActivity
- .search.ThemeSearchActivity
- .settings.WallpaperSettingsActivity
... and 10 more activities.
```

### Background & IPC Services
```
- .basemodule.depthvideo.service.DepthVideoDownloadService
- .basemodule.externalresourcedownload.service.ExternalResourceDownloadService
- .basemodule.service.VideoWallpaperService
- .cloudbackup.ThemeCloudBackupService
- .push.firebase.ThemeFirebaseMessagingService
- .service.ThemeService
- com.google.firebase.messaging.FirebaseMessagingService
- com.miui.global.module_push.FirebaseMessagingService
- io.appmetrica.analytics.internal.AppMetricaService
```

### Broadcast Receivers
```
- .CotaSolutionOperatorReceiver
- .ResourceDownloadReceiver
- .ThemeBugreportDumpReceiver
- .appwidget.provider.RingtoneAddProvider_2x2
- .appwidget.provider.RingtoneNewProvider_2x2
- .appwidget.provider.ThemeMoreProvider_4x2
- .appwidget.provider.ThemePopularProvider_2x2
- .appwidget.provider.ThemeRecommendProvider_4x2
- .basemodule.resource.PriorityStorageBroadcastReceiver
- .miuixcompat.AppReplacedReceiver
- .miuixcompat.ThemeReplacedReceiver
- .service.ThemeTaskReceiver
- .trial.ThemeTrialReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
... and 9 more receivers.
```

### Content Providers
```
- .appwidget.WidgetContentProvider
- .basemodule.ai.AiSupportProvider
- .basemodule.miuixcompat.MiuixCheckProvider
- .controller.RemoteIconProvider
- .maml.MamlDataProvider
- .mine.settings.wallpaper.external.AodPreviewProvider
- .mine.settings.wallpaper.settingsearch.SettingsSearchProvider
- .service.OnlineProvider
- .service.ThemeGlimProvider
- .service.ThemeGlobalSearchProvider
- .service.ThemeOtaUpdateProvider
- .service.ThemeProvider
- .service.ThemeRuntimeDataProvider
- .service.provider.SystemAdContentProvider
- .wallpaper.WallpaperServiceProvider
- .wallpaper.subscription.provider.AutoChangeWallpaperProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.market.sdk.LazyFileProvider
- com.theme.pet.maml.AiPetProvider
- com.theme.pet.maml.MamlTrackProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider
- com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.thememanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `miui.keyguard.editor.WRITE_EDITOR_FILE` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.thememanager
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.thememanager
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~hRlDmZPbo853zDeOlFBJKQ==/com.android.thememanager-V06WrTKGv9Ab436AlfxHdQ==/base.apk .` and decompile using `jadx -d out com.android.thememanager.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.thememanager` or shared UID `6101`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s thememanager:V`
