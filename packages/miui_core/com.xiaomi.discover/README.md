# `com.xiaomi.discover`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Xiaomi App Mall / Discover preinstalled background recommendation engine and auto-update service.

- **Package Identifier**: `com.xiaomi.discover`
- **Application UID / AppID**: `10187`
- **Installation Path**: `/data/app/~~dluDGqZHQowF9LjYfu6saA==/com.xiaomi.discover-kQIl8OiKg7GaM5uKLwFuyg==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `26.06.24.878` (`2000878`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `12` | `Exported/Internal UI` |
| **Services** | `10` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `22` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.xiaomi.global.payment.ui.FeedBackActivity
- com.xiaomi.global.payment.ui.OrdersListActivity
- com.xiaomi.global.payment.ui.PayMethodManagerActivity
- com.xiaomi.global.payment.ui.PaymentActivity
- com.xiaomi.global.payment.ui.PaymentSettingActivity
- com.xiaomi.global.payment.ui.SubscriptionDetailActivity
- com.xiaomi.global.payment.ui.SubscriptionListActivity
- com.xiaomi.market.ui.JoinActivity
- com.xiaomi.market.ui.MeteredUpdateConfirmActivity
- com.xiaomi.market.ui.SettingsActivity
- com.xiaomi.market.ui.UpdateAndActiveAbility
- com.xiaomi.market.ui.UpdateAppsActivityInner
```

### Background & IPC Services
```
- com.google.firebase.messaging.FirebaseMessagingService
- com.miui.referrer.GetAppsReferrerInfoService
- com.xiaomi.global.payment.service.MiGlobalPayService
- com.xiaomi.market.data.AppArrangeService
- com.xiaomi.market.data.AppDownloadService
- com.xiaomi.market.data.MarketDownloadService
- com.xiaomi.market.installsupport.MarketInstallerService
- com.xiaomi.market.service.AppActiveStatService
- com.xiaomi.market.testsupport.DebugService
- com.xiaomi.mipicks.openstore.core.process.OpenProcessService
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
- com.market.sdk.DownloadCompleteReceiver
- com.xiaomi.market.data.ConnectivityChangedReceiver
- com.xiaomi.market.data.DiscoverUpdateManager
- com.xiaomi.market.data.DownloadCompleteReceiver
- com.xiaomi.market.data.MyPackageMonitor
- com.xiaomi.market.data.StartupReceiver
... and 7 more receivers.
```

### Content Providers
```
- com.market.sdk.LazyFileProvider
- com.xiaomi.market.provider.MarketExternalProvider
- com.xiaomi.market.provider.MarketFileProvider
- com.xiaomi.market.provider.MarketProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.discover.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.google.android.gms.measurement.AppMeasurementReceiver
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.xiaomi.discover
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.xiaomi.discover
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~dluDGqZHQowF9LjYfu6saA==/com.xiaomi.discover-kQIl8OiKg7GaM5uKLwFuyg== .` and decompile using `jadx -d out com.xiaomi.discover.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.discover` or shared UID `10187`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s discover:V`
