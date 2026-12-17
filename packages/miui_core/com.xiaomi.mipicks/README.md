> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`39,781` classes, `269,234` methods, `10` native libs)

# `com.xiaomi.mipicks`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

GetApps (Xiaomi official app store client for global markets) background updater and recommendation daemon.

- **Package Identifier**: `com.xiaomi.mipicks`
- **Application UID / AppID**: `10215`
- **Installation Path**: `/product/app/MIUIMiPicks/MIUIMiPicks.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `39.6.6.1` (`4003966`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.tencent.mm, com.tencent.mobileqq, com.facebook.katana, com.sina.weibo...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `27` | `Exported/Internal UI` |
| **Services** | `21` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `24` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .AppMallAlias
- .DefaultAlias
- .Festival1Alias
- .Festival2Alias
- .Festival3Alias
- .HoliAlias
- .MiPicksAlias
- .NewUserAlias
- .minicard.activity.MiniCardActivity
- .minicard.openweb.OpenWebActivity
- com.braintreepayments.api.BraintreeDeepLinkActivity
- com.xiaomi.global.payment.ui.DeepLinkDispatchActivity
- com.xiaomi.global.payment.ui.FeedBackActivity
- com.xiaomi.global.payment.ui.OrdersListActivity
- com.xiaomi.global.payment.ui.PayMethodManagerActivity
... and 12 more activities.
```

### Background & IPC Services
```
- com.google.firebase.messaging.FirebaseMessagingService
- com.mict.instantweb.service.CustomTabsConnectionService
- com.miui.global.module_push.FirebaseMessagingService
- com.miui.referrer.GetAppsReferrerInfoService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.assemble.control.FCMFirebaseMessagingService
- com.xiaomi.global.payment.service.MiGlobalPayService
- com.xiaomi.market.MarketExternalService
- com.xiaomi.market.data.AppArrangeService
- com.xiaomi.market.data.AppDownloadService
- com.xiaomi.market.data.CheckDownloadService
- com.xiaomi.market.data.CheckUpdateService
- com.xiaomi.market.data.DesktopRecommendService
- com.xiaomi.market.data.MarketDownloadService
- com.xiaomi.market.installsupport.MarketInstallerService
... and 6 more services.
```

### Broadcast Receivers
```
- .common.receiver.SystemInfoMonitor
- .downloadinstall.install.SessionInstallReceiver
- .minicard.receiver.MiniCardDownloadReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.market.sdk.DownloadCompleteReceiver
- com.mig.play.game.shortcut.ShortcutReceiver
- com.xiaomi.market.data.MyPackageMonitor
... and 9 more receivers.
```

### Content Providers
```
- .common.provider.MarketFileProvider
- androidx.startup.InitializationProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.market.sdk.LazyFileProvider
- com.xiaomi.market.provider.DumpLogProviderEx
- com.xiaomi.market.provider.LazyFileProvider
- com.xiaomi.market.provider.MarketProvider
- com.xiaomi.market.provider.MipicksSettingsSearchProvider
- com.xiaomi.market.provider.SecurityCenterFeatureProvider
- com.xiaomi.market.ui.JoinActivity
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.market.permission.EXTERNAL_QUERY` | `normal` |
| `miui.permission.USE_INTERNAL_GENERAL_API` | `signature|privileged` |
| `com.xiaomi.mipicks.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- enabledComponents:
- com.xiaomi.mipicks.DefaultAlias
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.mipicks
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.mipicks
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUIMiPicks/MIUIMiPicks.apk .` and decompile using `jadx -d out com.xiaomi.mipicks.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.mipicks` or shared UID `10215`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mipicks:V`
