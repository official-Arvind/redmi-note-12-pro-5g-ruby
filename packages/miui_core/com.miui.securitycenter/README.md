> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`41,541` classes, `280,033` methods, `22` native libs)

# `com.miui.securitycenter`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

HyperOS master security center, managing app permissions, memory cleanup, game turbo engine, second space, virus scan, and startup permissions.

- **Package Identifier**: `com.miui.securitycenter`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/data/app/~~N4pmHLGt3gnSlS-nIpsxDg==/com.miui.securitycenter-pOg5iVhSoECP3RB9gUjeBg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `11.2.1-260701.1.1` (`40001121`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.chrome, com.facebook.katana, com.xiaomi.migameservice, com.xiaomi.mi_connect_service`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `107` | `Exported/Internal UI` |
| **Services** | `24` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `15` | `System Event Listeners` |
| **Content Providers** | `43` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.antispam.ui.activity.AddAntiSpamActivity
- com.miui.antispam.ui.activity.AntiSpamNewSettingsActivity
- com.miui.antispam.ui.activity.BlackListActivity
- com.miui.antispam.ui.activity.CallInterceptSettingsActivity
- com.miui.antispam.ui.activity.MainActivity
- com.miui.antispam.ui.activity.RemoveBlacklistActivity
- com.miui.antivirus.activity.MainActivity
- com.miui.antivirus.activity.MonitoredAppSettingsActivity
- com.miui.antivirus.activity.SettingsActivity
- com.miui.antivirus.whitelist.WhiteListActivity
- com.miui.appcompatibility.AppExcepitonTipsActivity
- com.miui.applicationlock.ConfirmAccessControl
- com.miui.applicationlock.FirstUseAppLockActivity
- com.miui.applicationlock.LockChooseAccessControl
- com.miui.applicationlock.TransitionHelper
... and 92 more activities.
```

### Background & IPC Services
```
- .cloudbackup.SettingsCloudBackupService
- .memory.MemoryCheckService
- .service.GameTurboCapabilityService
- .service.NotificationLinkService
- .service.NotificationService
- com.google.firebase.messaging.FirebaseMessagingService
- com.miui.antivirus.service.DialogService
- com.miui.bubbles.services.BubbleRemoteService
- com.miui.bubbles.services.BubblesService
- com.miui.cleanmaster.CleanerHandleService
- com.miui.dock.DockMonitorService
- com.miui.gamebooster.gbservices.AntiMsgAccessibilityService
- com.miui.gamebooster.mutiwindow.FreeformWindowService
- com.miui.gamebooster.service.DockWindowManagerService
- com.miui.gamebooster.service.GameBoosterService
... and 9 more services.
```

### Broadcast Receivers
```
- .receiver.BootReceiver
- .receiver.LauncherLoadingFinishedReceiver
- .receiver.MiShowResetReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.miui.analytics.RemoteAnalyticsReceiver
- com.miui.antivirus.receiver.UpdaterReceiver
- com.miui.permcenter.DeviceOwnerChangedReceiver
- com.miui.permcenter.install.PackageVerificationReceiver
- com.miui.permcenter.privacymanager.widget.BehaviorWidget
- com.miui.permcenter.root.RootUpdateReceiver
- com.miui.powercenter.provider.DateResetReceiver
- com.miui.securityadd.input.ProvisionCompleteReceiver
- com.miui.securityscan.cards.DownloadInstallReceiver
- com.xiaomi.push.service.receivers.PingReceiver
```

### Content Providers
```
- .SystemAdContentProvider
- .WidgetProvider
- .provider.DeviceCredentialProvider
- .provider.SecSettingsSearchProvider
- .provider.SecurityCenterProvider
- .provider.ThirdMonitorProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.antispam.db.AntiSpamProvider
- com.miui.common.persistence.DataMigrateProvider
- com.miui.common.persistence.PinnedAppsProvider
- com.miui.common.persistence.RemoteProvider
- com.miui.common.persistence.SidebarPositionProvider
- com.miui.earthquakewarning.db.EarthquakeContentProvider
- com.miui.earthquakewarning.db.EarthquakeContentProvider2
- com.miui.gamebooster.provider.GameBoosterProvider
- com.miui.globalsatisfaction.provider.GsProvider
- com.miui.idprovider.IdProvider
- com.miui.monthreport.MonthReportProvider
- com.miui.networkassistant.provider.NetworkAssistantProvider
- com.miui.permcenter.permissions.acrossterminal.AcrossTerminalPermissionContentProvider
- com.miui.permcenter.permissions.alertnative.AlterPermissionContentProvider
- com.miui.powercenter.autotask.AutoTaskProvider
- com.miui.powercenter.batteryhistory.BatteryHistoryProvider
- com.miui.powercenter.powersaver.PowerSaverProvider
- com.miui.powercenter.provider.PowerCenterProvider
- com.miui.privacyapps.PrivacyAppsProvider
- com.miui.sec.external.InstallProvider
- com.miui.securityadd.input.InputProvider
- com.miui.warningcenter.disasterwarning.db.DisasterAreaProvider
- com.miui.warningcenter.disasterwarning.db.DisasterContentProvider
- com.miui.warningcenter.disasterwarning.db.DisasterSubscribeProvider
- com.miui.warningcenter.provider.WarningCenterProvider
- com.miui.zman.ZmanProvider
- com.miui.zman.ui.ZmanFileProvider
- com.my.target.common.MyTargetContentProvider
- com.xiaomi.channel.commonutils.android.MIPushProvider
- com.xiaomi.continuity.InitializationProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.securitycenter.permission.GT_POPUP` | `signature|privileged` |
| `com.miui.globalguard.permission.DEVICE_GUARD_EVENT` | `signature|privileged` |
| `miui.securitycenter.permission.ANALYTICS` | `signature|privileged` |
| `miui.permission.MEMORY_CHECK` | `signature|privileged` |
| `com.miui.securitycenter.permission.SWITCH_DEV_MODE` | `signature|privileged` |
| `com.miui.securitycenter.permission.ACCESS_SECURITY_CENTER_PROVIDER` | `signature|privileged` |
| `com.miui.monthreport.permission.DATA_MONTH_REPORT` | `signature|privileged` |
| `com.miui.securitycenter.permission.NOTIFICATION_SERVICE` | `signature|privileged` |
| `com.miui.powercenter.permission.POWER_DATA` | `signature|privileged` |
| `com.miui.securitrycenter.permission.EXTERNAL_ANLYTICS` | `signature` |
| `miui.permission.EXTRA_NETWORK` | `signature|privileged` |
| `com.miui.powercenter.permission.POWER_COMMAND` | `signature|privileged` |
| `com.miui.securitycenter.permission.RECEIVE_TRACK_EVERYWEEK` | `signature|privileged` |
| `com.miui.securitycenter.permission.CONTROL_VPN` | `signature|privileged` |
| `com.miui.antispam.permission.CONTENTPROVIDER` | `signature|privileged` |
| `com.miui.antispam.permission.DATA_MONTH_REPORT` | `signature|privileged` |
| `com.miui.securitycenter.permission.MEDIA_SERVER_KILL` | `normal` |
| `com.miui.securitycenter.permission.GAMEBOOSTER_PROVIDER` | `signature|privileged` |
| `com.miui.securitycenter.permission.PERM_USE_INFO` | `normal` |
| `com.miui.securitycenter.permission.SYSTEM_PERMISSION_DECLARE` | `signature|privileged` |
| *... and 28 more* | *...* |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `micloud-sdk`, `android-support-v7-recyclerview.jar`, `protobuf.jar`, `org.apache.http.legacy`, `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.securitycenter
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.securitycenter
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~N4pmHLGt3gnSlS-nIpsxDg==/com.miui.securitycenter-pOg5iVhSoECP3RB9gUjeBg==/base.apk .` and decompile using `jadx -d out com.miui.securitycenter.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.securitycenter` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s securitycenter:V`
