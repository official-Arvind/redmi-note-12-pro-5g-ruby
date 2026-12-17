# Deep Reverse Engineering Analysis: `com.xiaomi.glgm`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.glgm` |
| **Label** | `Game Center` |
| **APK Path** | `/product/app/GameCenterGlobal/GameCenterGlobal.apk` |
| **APK Size** | `17.89 MB` (`18,754,211` bytes) |
| **SHA-256** | `5e207f3be607f0b4c0e6986ed8e631881c4d4742292b07b2e914b41fc741ef38` |
| **Version** | `3.6.7.9` (code `2024101705`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a x86_64` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `29,121` | **Methods**: `183,515` | **Fields**: `99,662` | **Strings**: `135,828`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `7989` |
| `com.google.android.exoplayer2` | `867` |
| `com.google.android.material` | `754` |
| `com.google.common.collect` | `642` |
| `io.reactivex.internal.operators` | `591` |
| `io.grpc.internal` | `369` |
| `com.xiaomi.passport.ui` | `363` |
| `androidx.datastore.preferences.protobuf` | `354` |
| `androidx.core.view` | `279` |
| `kotlinx.coroutines.flow` | `271` |
| `androidx.core.app` | `259` |
| `com.google.firebase.crashlytics` | `254` |
| `androidx.appcompat.widget` | `253` |
| `com.bumptech.glide.load` | `214` |
| `androidx.room` | `210` |
| `androidx.recyclerview.widget` | `203` |
| `com.google.protobuf` | `196` |
| `com.xiaomi.accountsdk.account` | `194` |
| `androidx.fragment.app` | `165` |
| `androidx.navigation` | `164` |
| `androidx.transition` | `162` |
| `io.grpc` | `161` |
| `androidx.lifecycle` | `160` |
| `kotlinx.coroutines` | `150` |
| `p4` | `133` |
| `com.google.firebase.inappmessaging` | `128` |
| `androidx.appcompat.app` | `120` |
| `androidx.webkit.internal` | `119` |
| `com.mig.play.game` | `116` |
| `com.google.firebase.sessions` | `114` |
| `com.google.common.base` | `112` |
| `kotlinx.coroutines.channels` | `111` |
| `com.xiaomi.miglobaladsdk.nativead` | `108` |
| `miuix.appcompat.internal.app` | `108` |
| `kotlinx.serialization.internal` | `105` |

### AIDL / Binder IPC Stubs

- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub`
- `androidx.work.multiprocess.IWorkManagerImplCallback$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub$Proxy`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub$Proxy`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub$Proxy`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub$Proxy`
- `com.xiaomi.accounts.IAccountManagerService$Stub`
- `com.xiaomi.accounts.IAccountManagerService$Stub$Proxy`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountIntentHandler$Stub$Proxy`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub`
- `com.xiaomi.accountsdk.guestaccount.IGuestAccountService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `19` | **Services**: `19` | **Receivers**: `14` | **Providers**: `8`
- **Uses Permissions**: `52` | **Custom Permissions**: `1` | **Shared Libraries**: `5`

### Activities (`19`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.glgm.home.ui.SplashActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mig.play.MainActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.mig.play.game.GameDetailActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.mig.play.game.deeplink.GameDpActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.mig.play.instant.InstantGameActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.mig.play.WebViewActivity` | `false` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.my.target.common.MyTargetActivity` | `implicit` | — |
| `com.xiaomi.passport.ui.internal.PickCountryCodeActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserAvatarUpdateActivity` | `false` | — |
| `com.xiaomi.passport.ui.sns.WXEntryActivity` | `true` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.page.AccountLoginActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserInfoActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportJsbWebViewActivity` | `false` | — |
| `com.miui.global.module_push.PushRouteActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.gms.ads.OutOfContextTestingActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.appopenad.OpenNativeAdActivity` | `false` | — |

### Services (`19`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mig.play.firebase.FirebaseFCMService` | `false` | — |
| `com.xiaomi.downloader.service.DownloadService` | `false` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.miui.global.module_push.FirebaseMessagingService` | `false` | — |
| `com.miui.global.module_push.jobservice.NotificationJobService` | `implicit` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mig.play.instant.service.InstallResultBroadcastReceiver` | `true` | `com.xiaomi.glgm.action.INSTALL_FINISHED` |
| `com.mig.play.NotifyCancelReceiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.mig.play.home.db.GamesDBProvider` | `false` | — |
| `com.mig.play.game.cdnCache.CdnZipProvider` | `false` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.miui.global.module_push.provider.LifecycleProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.glgm.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `dynamicoverscroller`
- `folme`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cta`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libglide-webp.so` | `438.3 KB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `42.0 KB` |
| `lib/x86_64/libglide-webp.so` | `574.6 KB` |
| `lib/x86_64/libpl_droidsonroids_gif.so` | `42.3 KB` |

### Bundled Assets (`7` total, top 40 shown)

- `assets/alist` (`1.6 KB`)
- `assets/default-style-config.txt` (`6.2 KB`)
- `assets/dexopt/baseline.prof` (`5.2 KB`)
- `assets/dexopt/baseline.profm` (`0.4 KB`)
- `assets/fix` (`0.7 KB`)
- `assets/jlist` (`157.7 KB`)
- `assets/performance` (`9.6 KB`)

