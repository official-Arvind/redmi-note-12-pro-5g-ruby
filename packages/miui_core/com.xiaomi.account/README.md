> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`20,200` classes, `131,724` methods, `6` native libs)

# `com.xiaomi.account`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Account functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.account`
- **Application UID / AppID**: `10189`
- **Installation Path**: `/data/app/~~D_6mg17JmBl3t0aW_MlIUw==/com.xiaomi.account-SiFgkxmpMU07MbJCx30GOw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `RG-26.10.10.00` (`326101000`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.miui.greenguard, com.mipay.wallet, com.tencent.mm, com.xiaomi.vipaccount...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `28` | `Exported/Internal UI` |
| **Services** | `21` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `6` | `System Event Listeners` |
| **Content Providers** | `13` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .appfunction.RouterActivity
- .authquicklogin.ui.XiaomiAccountOAuthQuickLoginActivity
- .message.MessageListActivity
- .push.PushMessageProxyActivity
- .remoteui.RemoteDialogActivity
- .ui.AccountSecurityActivity
- .ui.AccountSettingsActivity
- .ui.AccountUnactivatedActivity
- .ui.AccountWebActivity
- .ui.AccountWebViewActivity
- .ui.AiActionProxyActivity
- .ui.AreaCodePickerActivity
- .ui.ChangePasswordActivity
- .ui.DeviceSettingListActivity
- .ui.InviteMemberActivity
... and 13 more activities.
```

### Background & IPC Services
```
- .PassportServiceTokenService
- .XiaomiAccountService
- .XiaomiAccountTaskService
- .XiaomiAuthService
- .authenticator.XmAuthenticationService
- .authquicklogin.XiaomiAccountAuthService
- .finddevice.FindDeviceRemoveAccountService
- .guestaccount.GuestAccountService
- .nearfield.AccountContinuityService
- .push.AccountPushMessageService
- .service.AccountPhoneNumberManagerService
- .service.AppAccountExchangeService
- .service.PassportCommonService
- .service.SystemAccountExchangeService
- .tzservice.SecurityDeviceSignService
... and 6 more services.
```

### Broadcast Receivers
```
- .config.notification.NotificationConfigChangedReceiver
- .receiver.FindDeviceStatusUpdateReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- com.facebook.AuthenticationTokenManager$CurrentAuthenticationTokenChangedBroadcastReceiver
- com.facebook.CurrentAccessTokenExpirationBroadcastReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
```

### Content Providers
```
- .mover.MiMoverProvider
- .provider.AIActionProvider
- .provider.AccountDataProvider
- .provider.DeviceManagerProvider
- .provider.XiaomiAccountLoginPageProvider
- .provider.XiaomiAccountLogoutPageProvider
- .provider.XiaomiAccountSettingsSearchProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.continuity.InitializationProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.account.permission.REMOVE_ACCOUNT_AUTHENTICATOR` | `signature` |
| `com.xiaomi.permission.AUTH_SERVICE` | `normal` |
| `com.xiaomi.account.permission.MIPUSH_RECEIVE` | `signature` |
| `com.xiaomi.account.permission.SEND_ACCOUNT_POST_CHANGE_BROADCAST` | `signature|privileged` |
| `com.xiaomi.account.permission.GUARD_LOGIN` | `signature|privileged` |
| `com.xiaomi.account.permission.MI_MOVER` | `signature|privileged` |
| `com.xiaomi.account.permission.RECEIVE_FIND_DEVICE_STATUS` | `signature|privileged` |
| `com.xiaomi.account.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECEIVE_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.SEND_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.android.extensions.appfunctions`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.account
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.account
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~D_6mg17JmBl3t0aW_MlIUw==/com.xiaomi.account-SiFgkxmpMU07MbJCx30GOw==/base.apk .` and decompile using `jadx -d out com.xiaomi.account.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.account` or shared UID `10189`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s account:V`
