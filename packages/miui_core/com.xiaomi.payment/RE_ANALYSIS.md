# Deep Reverse Engineering Analysis: `com.xiaomi.payment`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.payment` |
| **Label** | `Mi Coin` |
| **APK Path** | `/product/app/PaymentService_Global/PaymentService_Global.apk` |
| **APK Size** | `15.43 MB` (`16,175,957` bytes) |
| **SHA-256** | `6821421a22e7ff1b87258a63dbd72c73e3f63720c5e07f63f783b8eb0fefd574` |
| **Version** | `1.13.0-global` (code `1048047`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a x86_64` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `8,438` | **Methods**: `60,970` | **Fields**: `98,950` | **Strings**: `62,449`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `rx.internal.operators` | `427` |
| `com.bumptech.glide.load` | `411` |
| `com.xiaomi.passport.ui` | `361` |
| `androidx.appcompat.widget` | `217` |
| `com.xiaomi.accountsdk.account` | `191` |
| `androidx.core.app` | `177` |
| `android.support.v4.media` | `168` |
| `androidx.core.view` | `150` |
| `com.xiaomi.payment.ui` | `144` |
| `androidx.fragment.app` | `141` |
| `com.google.gson.internal` | `121` |
| `androidx.media` | `96` |
| `com.mipay.common.data` | `92` |
| `androidx.appcompat.app` | `88` |
| `androidx.constraintlayout.core.motion` | `79` |
| `miuix.appcompat.internal.app` | `79` |
| `rx` | `78` |
| `androidx.core.graphics` | `77` |
| `com.xiaomi.accounts` | `76` |
| `com.xiaomi.accountsdk.utils` | `72` |
| `com.xiaomi.passport.jsb` | `69` |
| `androidx.lifecycle` | `67` |
| `com.xiaomi.payment.task` | `67` |
| `miuix.appcompat.app` | `66` |
| `com.mipay.common.base` | `65` |
| `com.xiaomi.payment.pay` | `65` |
| `miuix.appcompat.internal.view` | `65` |
| `com.xiaomi.passport.uicontroller` | `62` |
| `androidx.annotation` | `59` |
| `com.bumptech.glide.request` | `59` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `com.xiaomi.accountsdk.guestaccount` | `55` |
| `androidx.core.view.accessibility` | `54` |
| `rx.functions` | `52` |
| `androidx.constraintlayout.widget` | `50` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi26`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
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
- `com.xiaomi.passport.IPassportCommonService$Stub`
- `com.xiaomi.passport.IPassportCommonService$Stub$Proxy`
- `com.xiaomi.passport.IPassportServiceTokenService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `30` | **Services**: `3` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `35` | **Custom Permissions**: `0` | **Shared Libraries**: `8`

### Activities (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mibi.ocr.ui.CaptureActivity` | `implicit` | — |
| `com.xiaomi.payment.hybrid.MibiHybridActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PhoneRechargeDialogActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PaymentActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PaymentFloatingActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PaymentCommonActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PaymentOrderInfoActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.PadFixedWidthActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.RechargeMethodEntryActivity` | `implicit` | — |
| `com.xiaomi.payment.MiliCenterEntryActivity` | `true` | `com.xiaomi.action.VIEW_MILI_CENTER`, `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.payment.PaymentOrderEntryActivity` | `true` | — |
| `com.xiaomi.payment.PaymentOrderResponseEntryActivity` | `true` | — |
| `com.xiaomi.payment.CommonEntryActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.payment.QrEntryActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.mipay.sdk.app.MipayWebActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.MibiLicenseActivity` | `implicit` | — |
| `com.xiaomi.payment.ui.MibiKrLicenseActivity` | `implicit` | — |
| `com.mipay.common.ui.PhoneCommonActivity` | `implicit` | — |
| `com.mipay.common.ui.TranslucentActivity` | `implicit` | — |
| `com.mipay.common.hybrid.MipayHybridActivity` | `implicit` | — |
| `com.mipay.common.ui.AccountInteractActivity` | `implicit` | — |
| `com.xiaomi.passport.ui.internal.PickCountryCodeActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserAvatarUpdateActivity` | `false` | — |
| `com.xiaomi.passport.ui.sns.WXEntryActivity` | `true` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.page.AccountLoginActivity` | `false` | — |
| `com.xiaomi.passport.ui.page.UserInfoActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.PassportJsbWebViewActivity` | `false` | — |
| `com.mibi.sdk.web.MibiWebActivity` | `implicit` | — |
| `com.mibi.sdk.app.MibiTransitionActivity` | `implicit` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.payment.PaymentService` | `true` | `com.xiaomi.xmsf.action.PAYMENT` |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.payment.receiver.TaskReceiver` | `implicit` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.payment.provider.AppEnableSettingProvider` | `true` | — |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |

### Shared & Native Library Dependencies

- `android.max_aspect`
- `com.miui.core`
- `com.miui.system`
- `miui.supportAppContinuity`
- `notch.config`
- `org.apache.http.legacy`
- `payment_version`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.muiltdisplay_type`
- `persist.sys.user_mode`
- `ro.miui.cust_variant`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.secure`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://com.miui.analytics.server.AnalyticsProvider`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.scanbarcode`
- `com.miui.securitycenter.action.INVISIBLE_SETTING`
- `com.miui.securitycenter.action.TRANSITION`
- `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2`
- `com.xiaomi.account.action.BIND_GUEST_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.BIND_XIAOMI_UDEVID_SERVICE`
- `com.xiaomi.account.action.COMMON_SERVICE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`3`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libdigit_ocr.so` | `749.9 KB` |
| `lib/arm64-v8a/libmiuiblursdk.so` | `930.4 KB` |
| `lib/x86_64/libdigit_ocr.so` | `766.2 KB` |

### Bundled Assets (`17` total, top 40 shown)

- `assets/Digital_OCR_svm_2.model` (`252.5 KB`)
- `assets/Digital_OCR_svm_9.model` (`555.3 KB`)
- `assets/fonts/miui_digit2.ttf` (`5.5 KB`)
- `assets/fonts/miui_digit_bold.ttf` (`5.2 KB`)
- `assets/fonts/miui_digit_light.ttf` (`5.3 KB`)
- `assets/fonts/miui_digit_normal.ttf` (`5.4 KB`)
- `assets/fonts/miui_normal1.ttf` (`5.2 KB`)
- `assets/manifest/account/MANIFEST.MF` (`0.2 KB`)
- `assets/manifest/bundles` (`0.0 KB`)
- `assets/manifest/common/MANIFEST.MF` (`0.1 KB`)
- `assets/manifest/core/MANIFEST.MF` (`0.1 KB`)
- `assets/manifest/core/sample_plugin.xml` (`1.7 KB`)
- `assets/manifest/mibi/MANIFEST.MF` (`0.2 KB`)
- `assets/manifest/mibi/plugin.xml` (`0.9 KB`)
- `assets/manifest/ocr/MANIFEST.MF` (`0.1 KB`)
- `assets/manifest/ocr/plugin.xml` (`0.3 KB`)
- `assets/mibi_gif_loading.gif` (`10.4 KB`)

