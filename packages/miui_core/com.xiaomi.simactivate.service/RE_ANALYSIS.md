# Deep Reverse Engineering Analysis: `com.xiaomi.simactivate.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.simactivate.service` |
| **Label** | `Xiaomi SIM Activation Service` |
| **APK Path** | `/data/app/~~jP3XTCyCcV5yEM0IKXm7Ig==/com.xiaomi.simactivate.service-wwpl9nKqA9slttnXXlQlVw==/base.apk` |
| **APK Size** | `6.91 MB` (`7,247,839` bytes) |
| **SHA-256** | `68d949ce1ddc4d302b7f0651448f0094b6111e9dd11c69dc218c545ef8000e0f` |
| **Version** | `26.08.04-R` (code `1260804`) |
| **SDK** | min `N/A` / target `36` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,698` | **Methods**: `37,437` | **Fields**: `19,139` | **Strings**: `27,329`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.passport.ui` | `196` |
| `androidx.appcompat.widget` | `176` |
| `android.support.v4.media` | `167` |
| `androidx.fragment.app` | `127` |
| `com.google.gson.internal` | `122` |
| `com.xiaomi.accountsdk.account` | `100` |
| `miuix.appcompat.internal.app` | `90` |
| `com.xiaomi.onetrack.util` | `89` |
| `androidx.core.view` | `88` |
| `miuix.appcompat.app` | `80` |
| `androidx.appcompat.app` | `71` |
| `miuix.appcompat.internal.view` | `63` |
| `com.xiaomi.onetrack.api` | `60` |
| `androidx.media` | `59` |
| `com.xiaomi.accounts` | `59` |
| `miuix.animation.controller` | `54` |
| `androidx.lifecycle` | `52` |
| `com.google.i18n.phonenumbers` | `51` |
| `androidx.core.app` | `50` |
| `q1` | `50` |
| `miuix.animation.internal` | `48` |
| `s` | `48` |
| `androidx.constraintlayout.motion.widget` | `47` |
| `miuix.animation` | `45` |
| `d1` | `42` |
| `com.xiaomi.accountsdk.activate` | `41` |
| `com.xiaomi.onetrack.c` | `41` |
| `miuix.appcompat.app.floatingactivity` | `41` |
| `com.google.gson` | `40` |
| `com.xiaomi.passport.accountmanager` | `40` |
| `androidx.viewpager.widget` | `39` |
| `miuix.appcompat.widget` | `39` |
| `b1` | `37` |
| `k3` | `37` |
| `miuix.animation.property` | `37` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$a`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$a`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$a`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub`
- `com.xiaomi.account.passportsdk.account_lib.IAccountExchangeService$Stub$a`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub`
- `com.xiaomi.accounts.IAccountAuthenticator$Stub$a`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub`
- `com.xiaomi.accounts.IAccountAuthenticatorResponse$Stub$a`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub`
- `com.xiaomi.accounts.IAccountManagerResponse$Stub$a`
- `com.xiaomi.accounts.IAccountManagerService$Stub`
- `com.xiaomi.accounts.IAccountManagerService$Stub$a`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub`
- `com.xiaomi.accounts.ILocalFeatureManagerResponse$Stub$a`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub$a`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub$a`
- `com.xiaomi.accountsdk.activate.IActivateService$Stub`
- `com.xiaomi.accountsdk.activate.IActivateService$Stub$a`
- `com.xiaomi.accountsdk.activate.IActivateServiceResponse$Stub`
- `com.xiaomi.accountsdk.activate.IActivateServiceResponse$Stub$a`
- `com.xiaomi.accountsdk.activate.legacy.IDataMigrationInService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `9` | **Services**: `5` | **Receivers**: `2` | **Providers**: `3`
- **Uses Permissions**: `43` | **Custom Permissions**: `3` | **Shared Libraries**: `3`

### Activities (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.activate.ui.ActivatePopupActivity` | `true` | `com.xiaomi.action.PROMPT_ACTIVATE_SIM`, `android.intent.category.DEFAULT` |
| `com.xiaomi.activate.ui.PermissionRequestActivity` | `implicit` | — |
| `com.xiaomi.activate.ui.ActivateHistoryActivity` | `implicit` | — |
| `com.xiaomi.passport.ui.internal.PickCountryCodeActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserAvatarUpdateActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.page.AccountLoginActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserInfoActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportJsbWebViewActivity` | `false` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.activate.service.SimActivateService` | `true` | `com.xiaomi.simactivate.service.action.SimActivateService` |
| `com.xiaomi.activate.ActivateService` | `true` | `com.xiaomi.action.INTERNAL_NOTIFY_SIM_STATE_CHANGED`, `com.xiaomi.action.INTERNAL_NOTIFY_SUBSCRIPTION_CHANGED`, `com.xiaomi.action.ACTION_SET_ACTIVATE_PROGRESS_CALLBACK` |
| `com.xiaomi.activate.service.ActivationReportJobService` | `false` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.activate.SimStateReceiver` | `true` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.xiaomi.activate.ActivationSmsReceiver` | `true` | `com.xiaomi.action.ACTIVATION_SMS_RECEIVED` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.activate.other.sdks.DumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.simactivate.service.ACTIVATE_SIM`
- `com.xiaomi.simactivate.service.PERMISSION_PHONE`
- `com.xiaomi.simactivate.service.SYSTEM_PHONE_SERVICE`

### Shared & Native Library Dependencies

- `gson.jar`
- `micloud-sdk`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://xiaomi-old-activate-info/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.RADIO_TECHNOLOGY`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.XIAOMI_ACTIVATE_PHONE`
- `com.miui.voip.action.ACTIVATE_VOIP_ROUTER`
- `com.miui.voip.action.VOIP_LICENSE`
- `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.COMMON_SERVICE`
- `com.xiaomi.account.action.PASSPORT_JSB_WEBVIEW`
- `com.xiaomi.account.action.QUERY_USER_INFO`
- `com.xiaomi.account.action.SECURITY_DEVICE_SIGN`
- `com.xiaomi.account.action.SERVICE_TOKEN_OP`
- `com.xiaomi.account.action.XIAOMI_ACCOUNT_LOGIN`

