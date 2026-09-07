# `com.miui.securitycenter`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

HyperOS master security center, managing app permissions, memory cleanup, game turbo engine, second space, virus scan, and startup permissions.

- **Package Identifier**: `com.miui.securitycenter`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{7277cb1 android.uid.system/1000}`
- **Installation Path**: `/data/app/~~qB3m0yeQQ2pH5tHHqo6d3w==/com.miui.securitycenter-EQECG34nESnONW5RX-ufdw==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `13.5.3-260822.0.1` (`40001353`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.securitycenter, com.os.demo, com.xiaomi.aicr, com.xiaomi.migameservice, com.xiaomi.mi_connect_service`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `152` | `Exported/Internal UI` |
| **Services** | `29` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `22` | `System Event Listeners` |
| **Content Providers** | `52` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.antipeeping.v1.ui.activity.AntiPeepingActivity
- com.miui.antipeeping.v1.ui.activity.AntiPeepingSplashActivity
- com.miui.antipeeping.v2.ui.PeepProtectionIntroActivity
- com.miui.antipeeping.v2.ui.PeepProtectionMainActivity
- com.miui.antispam.ui.activity.AddAntiSpamActivity
- com.miui.antispam.ui.activity.AntiSpamCallSettingsNewActivity
- com.miui.antispam.ui.activity.AntiSpamFirstSettingsActivity
- com.miui.antispam.ui.activity.AntiSpamNewSettingsActivity
- com.miui.antispam.ui.activity.BlackListActivity
- com.miui.antispam.ui.activity.CallInterceptSettingsActivity
- com.miui.antispam.ui.activity.MainActivity
- com.miui.antispam.ui.activity.MsgInterceptNewSettingsActivity
- com.miui.antispam.ui.activity.RemoveBlacklistActivity
- com.miui.antivirus.activity.MainActivity
- com.miui.antivirus.activity.MonitoredAppSettingsActivity
... and 137 more activities.
```

### Background & IPC Services
```
- .cloudbackup.SettingsCloudBackupService
- .memory.MemoryCheckService
- .service.NotificationLinkService
- .service.NotificationService
- androidx.appfunctions.service.ExtensionAppFunctionService
- androidx.appfunctions.service.PlatformAppFunctionService
- com.miui.antipeeping.v2.ui.PeepProtectionTileService
- com.miui.antivirus.service.DialogService
- com.miui.bubbles.services.BubbleRemoteService
- com.miui.bubbles.services.BubblesNotificationListenerService
- com.miui.bubbles.services.BubblesService
- com.miui.cleanmaster.CleanerHandleService
- com.miui.dock.DockMonitorService
- com.miui.gamebooster.gbservices.AntiMsgAccessibilityService
- com.miui.gamebooster.mutiwindow.FreeformWindowService
... and 14 more services.
```

### Broadcast Receivers
```
- .receiver.BootReceiver
- .receiver.LauncherLoadingFinishedReceiver
- .receiver.MiShowResetReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.miui.antifraud.AntiFraudReceiver
- com.miui.antipeeping.v2.PeepProtectionDebugReceiver
- com.miui.antivirus.receiver.UpdaterReceiver
- com.miui.apppredict.receiver.CognitionSceneReceiver
- com.miui.apppredict.widget.AppPredictWidget2x4
- com.miui.carsickness.broadcastreceiver.CarsicknessReliefReceiver
- com.miui.permcenter.DeviceOwnerChangedReceiver
- com.miui.permcenter.install.PackageVerificationReceiver
- com.miui.permcenter.privacymanager.widget.BehaviorWidget
... and 7 more receivers.
```

### Content Providers
```
- .SystemAdContentProvider
- .WidgetProvider
- .provider.DeviceCredentialProvider
- .provider.SecSettingsSearchProvider
- .provider.SecurityAddFeatureStateProvider
- .provider.SecurityCenterProvider
- .provider.ThirdMonitorProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.miui.antipeeping.v2.PeepProtectionBannerProvider
- com.miui.antipeeping.v2.provider.PeepProtectionPageProvider
- com.miui.antipeeping.v2.provider.PeepProtectionRemoteProvider
- com.miui.antispam.db.AntiSpamProvider
- com.miui.apppredict.db.WidgetBlackListContentProvider
- com.miui.autotask.provider.AutoTaskProvider
- com.miui.autotask.provider.AutoTaskServiceProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.common.persistence.RemoteProvider
- com.miui.earthquakewarning.db.EarthquakeContentProvider
- com.miui.earthquakewarning.db.EarthquakeContentProvider2
- com.miui.earthquakewarning.service.EarthDumpLogProvider
- com.miui.gamebooster.provider.GameBoosterProvider
- com.miui.gamebooster.provider.GameBoosterSharedPreferencesProvider
- com.miui.globalsatisfaction.provider.GsProvider
- com.miui.idprovider.IdProvider
- com.miui.luckymoney.provider.LuckyMoneyProvider
- com.miui.monthreport.MonthReportProvider
- com.miui.networkassistant.provider.NetworkAssistantProvider
- com.miui.nfcaccess.NfcAccessProvider
- com.miui.permcenter.permissions.acrossterminal.AcrossTerminalPermissionContentProvider
- com.miui.permcenter.privacycenter.PrivacyCenterProvider
- com.miui.permcenter.privacymanager.behaviorrecord.PackageBehaviorContentProvider
- com.miui.powercenter.AIActionProvider
- com.miui.powercenter.autotask.AutoTaskProvider
- com.miui.powercenter.batteryhistory.BatteryHistoryProvider
- com.miui.powercenter.powersaver.PowerSaverProvider
- com.miui.powercenter.provider.PowerCenterProvider
- com.miui.privacyapps.PrivacyAppsProvider
- com.miui.riskcontrol.SensitiveWordDetectProvider
- com.miui.sec.external.InstallProvider
- com.miui.securityadd.input.InputProvider
- com.miui.warningcenter.disasterwarning.db.DisasterAreaProvider
- com.miui.warningcenter.disasterwarning.db.DisasterContentProvider
- com.miui.warningcenter.disasterwarning.db.DisasterSubscribeProvider
- com.miui.warningcenter.provider.WarningCenterProvider
- com.miui.zman.ZmanProvider
- com.miui.zman.ui.ZmanFileProvider
- com.xiaomi.continuity.InitializationProvider
- com.xiaomi.game.predownload.downloader.DownloadFileProvider
- com.xiaomi.game.predownload.provider.PredownloadProvider
- com.xiaomi.security.xsof.XSOFProvider
- com.xiaomi.security.xsof.frauddetection.provider.FraudDetectionProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.securitycenter.permission.READ_APP_BEHAVIORS` | `signature|privileged` |
| `miui.permission.NOTIFICATION_VERIFY` | `signature|privileged` |
| `miui.permission.ACCESSIBILITY_SERVICE` | `signature|privileged` |
| `miui.permission.APP_PREDICT_VERIFY` | `signature|privileged` |
| `com.miui.autotask.permission.CONTENTPROVIDER` | `signature|privileged` |
| `com.xiaomi.permission.miuibatteryintelligence` | `signature|privileged` |
| `com.miui.securitycenter.permission.NFC_READER_ACCESS` | `signature|privileged` |
| `com.miui.securitycenter.permission.CAR_SICKNESS_RELIEF_ACCESS` | `signature|privileged` |
| `com.miui.security.manager.SHORTCUT` | `signature|privileged` |
| `miui.permission.TVM` | `normal` |
| `com.miui.security.manager.AI_PERMISSION_CONTROL` | `signature|privileged` |
| `com.miui.securitycenter.permission.ACCESS_PEEP_PROTECTION` | `signature|privileged` |
| `miui.securitycenter.permission.ANALYTICS` | `signature|privileged` |
| `miui.permission.MEMORY_CHECK` | `signature|privileged` |
| `com.miui.securitycenter.permission.SWITCH_DEV_MODE` | `signature|privileged` |
| `com.miui.securitycenter.permission.ACCESS_SECURITY_CENTER_PROVIDER` | `signature|privileged` |
| `com.miui.securitycenter.permission.ACCESS_SECURITYADD_FEATURE_STATE` | `signature|privileged` |
| `com.miui.monthreport.permission.DATA_MONTH_REPORT` | `signature|privileged` |
| `com.miui.securitycenter.permission.NOTIFICATION_SERVICE` | `signature|privileged` |
| `com.miui.powercenter.permission.POWER_DATA` | `signature|privileged` |
| *... and 40 more* | *...* |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `vendor.xiaomi.hardware.misecurity-V1.0-java`, `micloud-sdk`, `android-support-v7-recyclerview.jar`, `protobuf.jar`, `org.apache.http.legacy`, `com.miui.system`, `com.android.extensions.appfunctions`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.securitycenter
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.securitycenter
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~qB3m0yeQQ2pH5tHHqo6d3w==/com.miui.securitycenter-EQECG34nESnONW5RX-ufdw== .` and decompile using `jadx -d out com.miui.securitycenter.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.securitycenter` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s securitycenter:V`
