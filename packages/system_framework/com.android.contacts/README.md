> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`16,206` classes, `100,536` methods, `0` native libs)

# `com.android.contacts`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Contacts support services.

- **Package Identifier**: `com.android.contacts`
- **Application UID / AppID**: `10159`
- **Installation Path**: `/product/priv-app/MIUIContactsTGlobal/MIUIContactsTGlobal.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `16.6.5.15` (`6515`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE DIRECT_BOOT_AWARE HAS_DOMAIN_URLS PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `25` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `9` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ContactShortcut
- .MyAiActionActivity
- .activities.AttachPhotoActivity
- .activities.ContactDetailActivity
- .activities.ContactEditorAccountsChangedActivity
- .activities.ContactEditorActivity
- .activities.ContactPhonePickerActivity
- .activities.ImportContactCardActivity
- .activities.ImportContactCardAggregationSuggestionPickerActivity
- .activities.NickNameEditActivity
- .activities.NonPhoneActivity
- .activities.PeopleActivity
- .activities.ShowOrCreateActivity
- .activities.TwelveKeyDialer
- .activities.UnknownContactActivity
... and 10 more activities.
```

### Background & IPC Services
```
- .ViewNotificationService
- .cloudbackup.ContactsCloudBackupService
- .telephony.FakeInCallServiceImp
```

### Broadcast Receivers
```
- .cloud.MiCloudPrivacyReceiver
- .group.LocaleReceiver
- .preference.AccountBroadcastReceiver
- .push.ContactsPushReceiver
- com.miui.contacts.common.AddShortCutBroadcastReceiver
- com.miui.contacts.common.ElderlyModeBroadcastReceiver
- com.miui.contacts.common.ProvisionCompleteReceiver
- com.miui.receiver.MiCloudSyncDeleteContactsReceiver
- com.miui.receiver.ThemeUpgradeReceiver
```

### Content Providers
```
- .ContactsAiActionProvider
- .ContactsSettingsSearchProvider
- .activities.ContactPhonePickerActivity
- .activities.NonPhoneActivity
- .activities.TwelveKeyDialer
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.contacts.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CALL_LOG: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT]
- android.permission.CALL_PHONE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CALL_LOG: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.contacts
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.contacts
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MIUIContactsTGlobal/MIUIContactsTGlobal.apk .` and decompile using `jadx -d out com.android.contacts.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.contacts` or shared UID `10159`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s contacts:V`
