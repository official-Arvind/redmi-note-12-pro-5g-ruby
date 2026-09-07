# `com.xiaomi.glgm`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Glgm functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.glgm`
- **Application UID / AppID**: `10210`
- **Installation Path**: `/data/app/~~7zW0Wmc7ka4gGT9tNUEf8g==/com.xiaomi.glgm-S9y6Z8I0S0LTnSURHl_ULw==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `3.9.7` (`2026070306`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.tencent.mm, com.tencent.mobileqq, com.facebook.katana, com.sina.weibo...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `11` | `Exported/Internal UI` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `19` | `System Event Listeners` |
| **Content Providers** | `16` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.mig.play.Icon0
- com.mig.play.Icon1
- com.mig.play.Icon2
- com.mig.play.Icon3
- com.mig.play.Icon4
- com.mig.play.Icon5
- com.mig.play.MainActivity
- com.mig.play.game.GameDetailActivity
- com.mig.play.game.deeplink.GameDpActivity
- com.mig.play.instant.InstantGameActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- com.google.firebase.messaging.FirebaseMessagingService
- com.mig.play.firebase.FirebaseFCMService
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
- com.mig.play.FirstLaunchReceiver
- com.mig.play.NotifyCancelReceiver
- com.mig.play.appwidget.AcceleratorWidgetProvider
- com.mig.play.appwidget.AppWidgetReceiver
- com.mig.play.appwidget.FavouriteAndHistoryWidgetProvider
- com.mig.play.appwidget.RecommendWidgetProvider
... and 4 more receivers.
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.mig.play.ad.SystemAdContentProvider
- com.mig.play.game.cdnCache.CdnZipProvider
- com.mig.play.home.db.GamesDBProvider
- com.mig.play.search.searchable.SearchableProvider
- com.my.target.common.MyTargetContentProvider
- com.netease.nimlib.ipc.NIMContentProvider
- com.netease.nimlib.ipc.NIMContentProviderV2
- com.netease.nimlib.ipc.cp.provider.PreferenceContentProvider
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
| `com.xiaomi.glgm.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- disabledComponents:
- com.applovin.creative.MaxCreativeDebuggerActivity
- com.yandex.mobile.ads.features.debugpanel.ui.IntegrationInspectorActivity
- com.applovin.mediation.MaxDebuggerUnifiedFlowActivity
- com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity
- com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity
- com.yandex.mobile.ads.common.AdActivity
- com.my.target.common.MyTargetContentProvider
... and 24 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `micloud-sdk`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `android.ext.adservices`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.xiaomi.glgm
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.xiaomi.glgm
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~7zW0Wmc7ka4gGT9tNUEf8g==/com.xiaomi.glgm-S9y6Z8I0S0LTnSURHl_ULw== .` and decompile using `jadx -d out com.xiaomi.glgm.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.glgm` or shared UID `10210`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s glgm:V`
