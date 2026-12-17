> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`13,265` classes, `79,567` methods, `6` native libs)

# `com.android.mms`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Mms support services.

- **Package Identifier**: `com.android.mms`
- **Application UID / AppID**: `10167`
- **Installation Path**: `/data/app/~~xd_zal_YkONGLCWLbuuQuw==/com.android.mms-Ted6K1Id4cEnBhmM_cEXjw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15.0.1.0` (`15000100`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_TASK_REPARENTING ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `10` | `Exported/Internal UI` |
| **Services** | `15` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `31` | `System Event Listeners` |
| **Content Providers** | `10` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .hybrid.SmsHybridActivity
- .ui.ComposeMessageRouterActivity
- .ui.ConfirmRateLimitActivity
- .ui.ManageSimMessages
- .ui.MessagingPreferenceActivity
- .ui.MmsTabActivity
- .ui.SearchActivity
- .ui.TimePickActivity
- com.xiaomi.mipush.sdk.NotificationClickedActivity
- com.xiaomi.rcs.ui.RcsForwardRouterActivity
```

### Background & IPC Services
```
- .cloudbackup.SettingsCloudBackupService
- .fcm.FcmReceiverServer
- .transaction.DownloadFileService
- .transaction.DownloadMxV2FileService
- .transaction.MxStatusService
- .transaction.SendWebMessageService
- .ui.NoConfirmationSendService
- .ui.SendRspViaMsgService
- com.google.firebase.messaging.FirebaseMessagingService
- com.xiaomi.mms.transaction.MxActivateService
- com.xiaomi.mms.transaction.MxMessageService
- com.xiaomi.mms.transaction.MxMessageTrackService
- com.xiaomi.mms.transaction.MxTaskService
- com.xiaomi.rcs.ctrl.RcsManagerService
- com.xiaomi.rcs.im.RcsImSenderService
```

### Broadcast Receivers
```
- .AccountsChangedBroadcastReceiver
- .PrivacyStateReceiver
- .extra.TemplateUpdateReceiverWrapper
- .getnumber.UpSmsHandler$SmsSentReceiver
- .settingdefault.SmsDefaultSettingActivity$RegionChangedReceiver
- .settingdefault.SmsDockSettingActivity$RegionChangedReceiver
- .transaction.FakeCellReceiver
- .transaction.HighPrivilegedSmsReceiver
- .transaction.HighPushReceiver
- .transaction.MessageStatusReceiver
- .transaction.NotificationReceiver
- .transaction.SimFullReceiver
- .transaction.SmsReceiver
- .transaction.SmsRejectedReceiver
- .transaction.SmsStatReceiver
... and 16 more receivers.
```

### Content Providers
```
- .SuggestionsProvider
- .provider.MmsSettingsSearchProvider
- .provider.TemplateProvider
- .ui.ComposeMessageRouterActivity
- androidx.startup.InitializationProvider
- com.miui.smsextra.data.SmsExtraContentProvider
- com.miui.smsextra.provider.PreferencesProvider
- com.miui.smsextra.provider.TempFileProvider
- com.xiaomi.channel.commonutils.android.MIPushProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.mms.permission.MIPUSH_RECEIVE` | `signature|privileged` |
| `com.xiaomi.rcs.permission.SERVICE` | `signature|privileged` |
| `android.permission.ACCESS_TEMPLATE_DATA` | `signature|privileged` |
| `com.xiaomi.permission.QUERY_MX_STAUTS` | `signature|privileged` |
| `com.xiaomi.permission.ACCESS_MMS_NETWORK_STATE` | `signature|privileged` |
| `com.android.mms.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.READ_CALL_LOG: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.RECEIVE_WAP_PUSH: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.READ_PHONE_NUMBERS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.RECEIVE_MMS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.RECEIVE_SMS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.SEND_SMS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT|GRANTED_BY_ROLE]
- android.permission.CALL_PHONE: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.CAMERA: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
... and 11 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/framework/gson.jar`, `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.mms
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.mms
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~xd_zal_YkONGLCWLbuuQuw==/com.android.mms-Ted6K1Id4cEnBhmM_cEXjw==/base.apk .` and decompile using `jadx -d out com.android.mms.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.mms` or shared UID `10167`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mms:V`
