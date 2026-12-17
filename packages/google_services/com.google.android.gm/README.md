> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`76,083` classes, `575,009` methods, `0` native libs)

# `com.google.android.gm`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Gm integration on Android 14.

- **Package Identifier**: `com.google.android.gm`
- **Application UID / AppID**: `10186`
- **Installation Path**: `/data/app/~~eoAfaXmV4qu-eo_74dlogA==/com.google.android.gm-qGgfmiV8Yu7WlMTLbar1Ug==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2026.11.30.1039695588.Release` (`66239184`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.corplogin.android, com.google.android.apps.meetings, com.google.android.apps.mobileutilities, com.android.settings, com.google.android.apps.tasks, com.google.android.apps.maps, com.google.android.calendar, com.samsung.android.aremoji.renderingservice...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `43` | `Exported/Internal UI` |
| **Services** | `23` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `35` | `System Event Listeners` |
| **Content Providers** | `21` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .AutoSendActivity
- .ComposeActivityGmail
- .ComposeActivityGmailExternal
- .ConversationListActivityGmail
- .ConversationListActivityGoogleMail
- .CreateShortcutActivityGmail
- .CreateShortcutActivityGoogleMail
- .Gmail2PreferenceActivity
- .GmailActivity
- .InterceptedAppLinkAlias
- .PublicGmailActivity
- .browse.PublicLabelDeepLinkV2
- .browse.SearchDeepLinkTrampolineActivity
- .setup.AccountSetupFinalGmailSuggestions
- .ui.MailboxSelectionActivityGmail
... and 28 more activities.
```

### Background & IPC Services
```
- .provider.GmailImapSyncAdapterService
- .provider.GmailPop3SyncAdapterService
- .provider.MailSyncAdapterService
- androidx.core.telecom.internal.JetpackConnectionService
- com.android.email.service.AccountService
- com.android.email.service.EasAuthenticatorService
- com.android.email.service.ImapService
- com.android.email.service.LegacyImapAuthenticatorService
- com.android.email.service.PolicyService
- com.android.email.service.Pop3AuthenticatorService
- com.android.email.service.Pop3Service
- com.android.exchange.service.CalendarSyncAdapterService
- com.android.exchange.service.ContactsSyncAdapterService
- com.android.exchange.service.EmailSyncAdapterService
- com.android.exchange.service.TasksSyncAdapterService
... and 8 more services.
```

### Broadcast Receivers
```
- .AccountsChangedReceiver
- .GoogleMailDeviceStartupReceiver
- .GoogleMailPackageReplaceReceiver
- .MailIntentReceiver
- .widget.GmailWidgetProvider
- .widget.GoogleMailWidgetProvider
- androidx.core.telecom.internal.MuteStateReceiver
- androidx.glance.appwidget.MyPackageReplacedReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.android.email.SecurityPolicy$PolicyAdmin
- com.android.email.service.AuthNotificationReceiver
- com.android.email.service.EmailBroadcastReceiver
- com.android.email.service.EmailUpgradeBroadcastReceiver
- com.android.email.service.MigrateDaBroadcastReceiver
... and 20 more receivers.
```

### Content Providers
```
- .ComposeActivityGmailExternal
- .provider.CombinedAccountsProvider
- .provider.MailProvider
- .provider.PublicContentProvider
- .provider.StubProvider
- .sapi.SapiUiProvider
- androidx.core.content.FileProvider
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- androidx.startup.InitializationProvider
- com.android.email.provider.AttachmentProvider
- com.android.email.provider.EmailProvider
- com.android.exchange.provider.ExchangeDirectoryProvider
- com.android.mail.browse.common.item.ConversationProvider
- com.android.mail.providers.EmlAttachmentProvider
- com.android.mail.providers.GmailAccountCacheProvider
- com.google.android.apps.gmail.libraries.compose.service.ComposeImageFileProvider
- com.google.android.apps.gmail.libraries.hub.contentprovider.HubFeatureStatusContentProvider
- com.google.android.libraries.appselements.generativeai.render.image.GenerativeAiFileProvider
- com.google.android.libraries.hub.media.viewer.data.storage.filesystem.fileprovider.FileProvider
- com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.gm.email.permission.READ_ATTACHMENT` | `signature` |
| `com.google.android.gm.email.permission.ACCESS_PROVIDER` | `signature` |
| `com.google.android.gm.email.permission.UPDATE_AUTH_NOTIFICATION` | `signature` |
| `com.google.android.gm.email.permission.GET_WIDGET_UPDATE` | `signature` |
| `com.google.android.gm.permission.READ_GMAIL` | `signature` |
| `com.google.android.gm.permission.WRITE_GMAIL` | `signature` |
| `com.google.android.gm.permission.AUTO_SEND` | `signature` |
| `com.google.android.gm.permission.READ_CONTENT_PROVIDER` | `dangerous` |
| `com.google.android.gm.permission.BROADCAST_INTERNAL` | `signature` |
| `com.google.android.gm.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.google.android.gm.permission.READ_HUB_FEATURE_STATUS` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ANSWER_PHONE_CALLS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CALL_PHONE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CALENDAR: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.GET_ACCOUNTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
... and 35 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `libOpenCL.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.gm
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.gm
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~eoAfaXmV4qu-eo_74dlogA==/com.google.android.gm-qGgfmiV8Yu7WlMTLbar1Ug==/base.apk .` and decompile using `jadx -d out com.google.android.gm.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.gm` or shared UID `10186`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s gm:V`
