# Deep Reverse Engineering Analysis: `com.xiaomi.account`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.account` |
| **Label** | `Xiaomi Account` |
| **APK Path** | `/data/app/~~D_6mg17JmBl3t0aW_MlIUw==/com.xiaomi.account-SiFgkxmpMU07MbJCx30GOw==/base.apk` |
| **APK Size** | `21.73 MB` (`22,781,365` bytes) |
| **SHA-256** | `88c957c115cd9a367f159dc92bac5dff428750751b54c1bba954379e46193a9c` |
| **Version** | `RG-26.10.10.00` (code `326101000`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `20,200` | **Methods**: `131,724` | **Fields**: `79,096` | **Strings**: `102,689`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `2096` |
| `com.google.common.collect` | `953` |
| `com.google.android.appfunctions` | `551` |
| `com.xiaomi.account.ui` | `423` |
| `com.xiaomi.passport.ui` | `414` |
| `com.google.common.util` | `316` |
| `com.google.android.datatransport` | `310` |
| `miuix.appcompat.app` | `251` |
| `androidx.compose.ui.platform` | `243` |
| `com.geetest.gtc4` | `240` |
| `com.xiaomi.continuity.netbus` | `227` |
| `androidx.appcompat.widget` | `215` |
| `com.google.common.base` | `169` |
| `android.support.v4.media` | `167` |
| `com.facebook.internal` | `163` |
| `com.facebook` | `162` |
| `androidx.core.view` | `149` |
| `com.xiaomi.account.utils` | `149` |
| `y` | `146` |
| `miuix.appcompat.internal.app` | `144` |
| `com.google.common.graph` | `138` |
| `com.google.gson.internal` | `129` |
| `androidx.fragment.app` | `128` |
| `miuix.preference` | `127` |
| `com.google.common.cache` | `123` |
| `androidx.recyclerview.widget` | `118` |
| `com.google.firebase.messaging` | `116` |
| `J0` | `114` |
| `com.facebook.login` | `113` |
| `androidx.transition` | `108` |
| `S3` | `108` |
| `miuix.miuixbasewidget.widget` | `101` |
| `com.xiaomi.passport.v2` | `100` |
| `miuix.popupwidget.widget` | `98` |
| `androidx.lifecycle` | `94` |

### AIDL / Binder IPC Stubs

- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IPostMessageService$Stub`
- `android.support.customtabs.IPostMessageService$Stub$Proxy`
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
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$a`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$a`
- `com.facebook.ppml.receiver.IReceiverService$Stub`
- `com.facebook.ppml.receiver.IReceiverService$Stub$Proxy`
- `com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub`
- `com.google.android.finsky.externalreferrer.IGetInstallReferrerService$Stub$Proxy`
- `com.google.android.gms.auth.blockstore.restorecredential.internal.IClearRestoreCredentialCallback$Stub`
- `com.google.android.gms.auth.blockstore.restorecredential.internal.ICreateRestoreCredentialCallback$Stub`
- `com.google.android.gms.auth.blockstore.restorecredential.internal.IGetRestoreCredentialCallback$Stub`
- `com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService$Stub`
- `com.google.android.gms.auth.blockstore.restorecredential.internal.IRestoreCredentialService$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `62` | **Services**: `30` | **Receivers**: `8` | **Providers**: `13`
- **Uses Permissions**: `108` | **Custom Permissions**: `8` | **Shared Libraries**: `31`

### Activities (`62`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.account.ui.AccountSettingsActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.settings.AgreementAndPrivacyActivity` | `false` | — |
| `com.xiaomi.account.settings.SystemAdActivity` | `false` | — |
| `com.xiaomi.account.ui.AuthorizeNativeActivity` | `true` | — |
| `com.xiaomi.account.ui.AuthAddAccountEntryActivity` | `false` | — |
| `com.xiaomi.account.ui.KRPermissionActivity` | `false` | — |
| `com.xiaomi.account.ui.KRLicenseActivity` | `false` | — |
| `com.xiaomi.account.ui.AccountWebActivity` | `true` | `android.intent.action.VIEW`, `com.xiaomi.account.action.XIAOMI_ACCOUNT_WEB`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.ChangePasswordActivity` | `true` | `com.xiaomi.account.action.CHANGE_PASSWORD`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.LoginActivity` | `true` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_WELCOME`, `com.xiaomi.account.action.XIAOMI_ACCOUNT_LOGIN`, `com.xiaomi.account.action.XIAOMI_ACCOUNT_REG` |
| `com.xiaomi.account.ui.AreaCodePickerActivity` | `true` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_AREA_CODE`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.QuickLoginActivity` | `true` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_QUICK_LOGIN`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.AccountUnactivatedActivity` | `true` | `com.xiaomi.account.action.XIAOMI_ACCOUNT_UNACTIVATED`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.NoAccountOrSkipActivity` | `false` | — |
| `com.xiaomi.passport.ui.LicenseActivity` | `true` | `com.xiaomi.account.action.VIEW_LICENSE`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.xiaomi.account.ui.SetPasswordActivity` | `true` | `com.xiaomi.account.action.SET_PASSWORD`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.PassTokenExpiredDialog` | `true` | — |
| `com.xiaomi.account.ui.AccountSecurityActivity` | `true` | `com.xiaomi.account.action.MI_ACCOUNT_SETTINGS`, `com.xiaomi.account.action.ACCOUNT_SECURITY_INFO`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.fido2.passkey.PasskeyActivity` | `false` | — |
| `com.xiaomi.account.fido2.passkey.PasskeyDetailActivity` | `false` | — |
| `com.xiaomi.account.ui.SystemAccountAuthDialogActivity` | `true` | `com.xiaomi.account.action.SYSTEM_ACCOUNT_LOGIN_AUTH`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.remoteui.RemoteDialogActivity` | `true` | `com.xiaomi.account.action.REMOTE_DIALOG_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.LogoutDeleteCardDialogActivity` | `false` | `com.xiaomi.account.action.LOGOUT_DELETE_CARD_DIALOG`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.RemoveAccountDialogActivity` | `false` | — |
| `com.xiaomi.account.ui.UserPhoneInfoActivity` | `true` | `com.xiaomi.account.action.VIEW_BIND_PHONE_INFO`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.BindPhoneActivity` | `false` | — |
| `com.xiaomi.account.ui.BindSafeEmailActivity` | `false` | — |
| `com.xiaomi.account.ui.UserDetailInfoActivity` | `true` | `com.xiaomi.account.action.USER_AVATAR_UPDATE`, `com.xiaomi.account.action.USER_INFO_DETAIL`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.DeviceDetailInfoActivity` | `false` | — |
| `com.xiaomi.account.ui.PassportJsbWebViewActivity` | `true` | `com.xiaomi.account.action.PASSPORT_JSB_WEBVIEW`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.DeviceSettingListActivity` | `true` | `com.xiaomi.account.action.MY_DEVICE`, `com.xiaomi.account.action.DEVICE_LIST`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.SnsListActivity` | `true` | `com.xiaomi.account.action.BIND_SNS_ACCOUNTS`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.SnsAccountActivity` | `true` | `com.xiaomi.action.SNS_NOTIFICATION_REDIRECTION`, `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.SnsAddAccountActivity` | `false` | — |
| `com.xiaomi.account.ui.ShowPushCodeDialogActivity` | `false` | — |
| `com.xiaomi.account.ui.PushAuthActivity` | `false` | — |
| `com.xiaomi.account.ui.SettingsSearchResultProxyActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.AccountWebViewActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.InviteMemberActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.facebook.FacebookActivity` | `implicit` | — |
| `com.facebook.CustomTabActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.xiaomi.account.ui.AiActionProxyActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.xiaomi.account.ui.SmsUplinkConfirmActivity` | `false` | — |
| `com.xiaomi.account.upgrade.AccountApkUpdateDialogActivity` | `false` | — |
| `com.xiaomi.passport.ui.internal.ConfirmCredentialActivity` | `false` | — |

*...and 17 additional activities omitted for brevity.*

### Services (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.account.nearfield.AccountContinuityService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.account.authquicklogin.XiaomiAccountAuthService` | `true` | `com.xiaomi.account.action.SERVICE_QUICK_LOGIN_AUTH` |
| `com.xiaomi.account.push.AccountPushMessageService` | `false` | — |
| `androidx.credentials.playservices.CredentialProviderMetadataHolder` | `false` | — |
| `androidx.appfunctions.service.PlatformAppFunctionService` | `true` | — |
| `androidx.appfunctions.service.ExtensionAppFunctionService` | `true` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.xiaomi.account.mover.MiMoverDelayJobService` | `false` | — |
| `com.xiaomi.account.privacy.FetchPrivacyPolicyJobService` | `false` | — |
| `com.xiaomi.account.config.notification.LoginPushJobService` | `false` | — |
| `com.xiaomi.account.service.AccountPhoneNumberManagerService` | `true` | — |
| `com.xiaomi.account.guestaccount.GuestAccountService` | `true` | `com.xiaomi.account.action.BIND_GUEST_ACCOUNT_SERVICE` |
| `com.xiaomi.account.authenticator.XmAuthenticationService` | `true` | — |
| `com.xiaomi.account.PassportServiceTokenService` | `true` | `com.xiaomi.account.action.SERVICE_TOKEN_OP` |
| `com.xiaomi.account.service.PassportCommonService` | `true` | `com.xiaomi.account.action.COMMON_SERVICE` |
| `com.xiaomi.passport.MiPassportUIControllerService` | `true` | `com.xiaomi.account.action.UI_CONTROLLER_SERVICE` |
| `com.xiaomi.account.XiaomiAccountService` | `true` | `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE` |
| `com.xiaomi.udevid.UDevIdService` | `true` | `com.xiaomi.account.action.BIND_XIAOMI_UDEVID_SERVICE` |
| `com.xiaomi.account.XiaomiAuthService` | `true` | `miui.intent.action.XIAOMI_ACCOUNT_AUTHORIZE` |
| `com.xiaomi.account.XiaomiAccountTaskService` | `false` | `com.xiaomi.account.action.QUERY_USER_INFO`, `com.xiaomi.account.action.UPLOAD_DEVICE_INFO`, `com.xiaomi.account.action.QUERY_USER_PASSWORD_STATE` |
| `com.xiaomi.account.tzservice.SecurityDeviceSignService` | `true` | `com.xiaomi.account.action.SECURITY_DEVICE_SIGN` |
| `com.xiaomi.account.service.SystemAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE` |
| `com.xiaomi.account.finddevice.FindDeviceRemoveAccountService` | `true` | `com.xiaomi.account.action.BIND_FIND_DEVICE_REMOVE_ACCOUNT_SERVICE` |
| `com.xiaomi.account.finddevice.LoginSuccessTaskService` | `false` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.account.receiver.FindDeviceStatusUpdateReceiver` | `true` | `com.xiaomi.account.action.UPDATE_FIND_DEVICE_STATUS` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.facebook.CurrentAccessTokenExpirationBroadcastReceiver` | `false` | — |
| `com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.xiaomi.account.config.notification.NotificationConfigChangedReceiver` | `true` | — |
| `com.xiaomi.account.config.notification.LoginPushNotificationDeleteReceiver` | `false` | — |

### Content Providers (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.account.provider.AIActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.account.provider.DeviceManagerProvider` | `true` | — |
| `com.xiaomi.account.provider.AccountDataProvider` | `true` | — |
| `com.xiaomi.account.mover.MiMoverProvider` | `true` | — |
| `com.xiaomi.account.provider.XiaomiAccountSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.account.provider.XiaomiAccountLogoutPageProvider` | `false` | `com.xiaomi.account.action.LOGOUT_PAGE_PROVIDER` |
| `com.xiaomi.account.provider.XiaomiAccountLoginPageProvider` | `false` | `com.xiaomi.account.action.LOGIN_PAGE_PROVIDER` |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.account.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.account.permission.GUARD_LOGIN`
- `com.xiaomi.account.permission.MIPUSH_RECEIVE`
- `com.xiaomi.account.permission.MI_MOVER`
- `com.xiaomi.account.permission.RECEIVE_FIND_DEVICE_STATUS`
- `com.xiaomi.account.permission.REMOVE_ACCOUNT_AUTHENTICATOR`
- `com.xiaomi.account.permission.SEND_ACCOUNT_POST_CHANGE_BROADCAST`
- `com.xiaomi.permission.AUTH_SERVICE`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `appcompat`
- `bottomsheet`
- `cardview`
- `com.android.extensions.appfunctions`
- `core`
- `flexible`
- `graphics`
- `haptic`
- `micloud-sdk`
- `miuixbasewidget`
- `miuixpreference`
- `miuixstretchablewidget`
- `nest`
- `nestedheader`
- `org.apache.http.legacy`
- `os_private_label`
- `pickerwidget`
- `popupwidget`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `slidingwidget`
- `smooth`
- `springback`
- `theme`
- `transition`
- `viewpager`
- `viewpager2`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.bionic_material_supported`
- `persist.sys.identifierid.supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.support_window_mishadow`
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
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.facebook.app.FacebookContentProvider`
- `content://com.facebook.katana.provider.AttributionIdProvider`
- `content://com.facebook.orca.provider.MessengerPlatformProvider/versions`
- `content://com.facebook.wakizashi.provider.AttributionIdProvider`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main`
- `content://com.mi.health.provider.main/activity/steps/brief`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.browser.global`
- `content://com.miui.cloudbackup/cloud_backup_info`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.micloud/status_info`
- `content://com.miui.micloud/synced_data`
- `content://com.miui.permcenter.privacycenter`
- `content://com.miui.powerkeeper.configure`
- `content://com.miui.tsmclient.provider.public`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://com.xiaomi.finddevice.provider`
- `content://com.xiaomi.payment.provider/app_enable`
- `content://miui.phrase/phrase/synced`
- `content://miui.phrase/phrase/unsynced`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PICK`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.WEB_SEARCH`
- `android.intent.action.XIAOMI_ACTIVATE_PHONE`
- `android.intent.action.scanbarcode`
- `com.miui.tsmclientsdk.action.MI_TSM_SERVICE`
- `com.xiaomi.account.action.ACTIVITY_XIAOMI_ACCOUNT_OAUTH_QUICK_LOGIN`
- `com.xiaomi.account.action.APPFUNCTION_ROUTER`
- `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE`
- `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libgtc4core.so` | `1.10 MB` |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.97 MB` |
| `lib/arm64-v8a/libmievent.so` | `4.3 KB` |
| `lib/armeabi-v7a/libgtc4core.so` | `517.8 KB` |
| `lib/armeabi-v7a/libmicontinuity_sdk.so` | `1.51 MB` |
| `lib/armeabi-v7a/libmievent.so` | `3.0 KB` |

### Bundled Assets (`9` total, top 40 shown)

- `assets/app_functions.xml` (`0.8 KB`)
- `assets/app_functions_schema.xsd` (`5.6 KB`)
- `assets/app_functions_v2.xml` (`34.1 KB`)
- `assets/dexopt/baseline.prof` (`5.3 KB`)
- `assets/dexopt/baseline.profm` (`0.6 KB`)
- `assets/fonts/misymbol_vf.ttf` (`131.8 KB`)
- `assets/gt4-index.html` (`13.3 KB`)
- `assets/gt4-loading.gif` (`30.5 KB`)
- `assets/gt4.js` (`15.0 KB`)

