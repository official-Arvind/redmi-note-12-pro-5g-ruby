> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`18,419` classes, `94,265` methods, `6` native libs)

# `com.miui.bugreport`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Bugreport functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.bugreport`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/data/app/~~Iv2gYpMoCdSw58CPEab1yQ==/com.miui.bugreport-rJrRfQs3JBCKcRmqazoE4Q==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `17.0.7.10` (`17000710`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `18` | `Exported/Internal UI` |
| **Services** | `6` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `22` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .AiActionFeedbackActivity
- .deeplink.DeeplinkActivity
- .ui.CatchFullLogActivity
- .ui.FeedbackActivity
- .ui.FeedbackAnswerDetailsActivity
- .ui.FeedbackDetailActivity
- .ui.FeedbackEmptySubmitActivity
- .ui.FeedbackListActivity
- .ui.MainTabActivity
- .ui.MiuiFcPreviewActivity
- com.miui.feedback.HomeActivity
- com.miui.feedback.activity.AskDetailActivity
- com.miui.feedback.activity.ModuleActivity
- com.xiaomi.miui.feedback.ui.activity.FeedbackAppTagActivity
- com.xiaomi.miui.feedback.ui.activity.FeedbackDeviceActivity
... and 3 more activities.
```

### Background & IPC Services
```
- .service.DFSLogService
- .service.FeedbackFCMPushService
- com.google.firebase.messaging.FirebaseMessagingService
- com.miui.global.module_push.FirebaseMessagingService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Broadcast Receivers
```
- .receiver.BugreportGenerateReceiver
- .receiver.BugreportGenerateReceiverExported
- .receiver.BugreportPushMessageReceiver
- .receiver.DFSReceiver
- .receiver.FeedbackComposeReceiver
- .receiver.LocaleChangeReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
... and 7 more receivers.
```

### Content Providers
```
- .logprovider.DumpLogProvider
- .provider.AIActionProvider
- .provider.FeedbackCTAProvider
- .provider.FeedbackDataProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.market.sdk.LazyFileProvider
- com.xiaomi.channel.commonutils.android.MIPushProvider
- com.xiaomi.passport.ui.internal.PassportUIInitProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.BUGREPORT` | `signature|privileged` |
| `com.miui.bugreport.permission.DUMP_CACHED_LOG` | `signature` |
| `com.miui.bugreport.permission.MIPUSH_RECEIVE` | `signature` |
| `hyper.permission.SEND_HYPER_SECRET_CODE` | `normal` |
| `com.miui.bugreport.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.bugreport
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.bugreport
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Iv2gYpMoCdSw58CPEab1yQ==/com.miui.bugreport-rJrRfQs3JBCKcRmqazoE4Q==/base.apk .` and decompile using `jadx -d out com.miui.bugreport.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.bugreport` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s bugreport:V`
