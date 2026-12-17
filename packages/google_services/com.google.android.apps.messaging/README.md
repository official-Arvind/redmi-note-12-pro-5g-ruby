> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`166,724` classes, `699,528` methods, `0` native libs)

# `com.google.android.apps.messaging`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Messaging integration on Android 14.

- **Package Identifier**: `com.google.android.apps.messaging`
- **Application UID / AppID**: `10168`
- **Installation Path**: `/data/app/~~cNTVxrWQYXhbDacMhbdtNg==/com.google.android.apps.messaging-BY442cEFX4slXBJoIICvnw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `messages.android_20261203_04_RC03.phone.openbeta_dynamic` (`330909100`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.adm, com.google.android.apps.messaging, com.google.android.gms, com.google.android.apps.safetyhub, com.google.android.apps.tachyon, com.google.android.apps.maps, com.google.android.safetycore, com.android.documentsui...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `17` | `Exported/Internal UI` |
| **Services** | `26` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `66` | `System Event Listeners` |
| **Content Providers** | `26` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .conversation.deeplink.ConversationDeeplink
- .deeplinks.InstallDeepLink
- .emergency.DemoEmergencySosConversation
- .emergency.EmergencySosConversation
- .extensions.host.ExtensionsGatewayHandler
- .search.deeplink.SearchGatewayHandler
- .ui.ConversationListActivity
- .ui.appsettings.ApplicationSettingsActivity
- .ui.appsettings.RcsSettingsActivity
- .ui.conversation.LaunchConversationActivity
- .ui.conversation.rbm.RbmDeepLink
- .ui.conversationlist.ShareIntentActivity
- .ui.conversationlist.VideoShareIntentActivity
- .voiceactions.BugleSearchActionVerificationClientActivity
- .wearable.WearableSetDefaultSmsAppActivity
... and 2 more activities.
```

### Background & IPC Services
```
- .auto.MessagingTemplateScreenServiceModule
- .backup.g1.GoogleOneRestoreService
- .backup.service.osmigration.SourceEndpointService
- .backup.unified.MessagesBackupAndRestoreService
- .dittosatellite.backgroundhandler.SatelliteBackgroundHandlerService
- .extensions.host.service.MessagesExtensionEndpointService
- .extensions.midnight.MidnightMessagingExtensionService
- .fastswitch.FastSwitchSetupEndpointService
- .rcsmigration.RcsMigrationService
- .restore.service.osmigration.TargetEndpointService
- .shared.NoConfirmationSmsSendService
- .shared.datamodel.BugleChooserTargetService
- .shared.fcm.impl.BugleFirebaseMessagingService
- .shared.keytransparency.BugleKeyTransparencyProxyEndpointService
- .shared.rcsprovisioning.setupwizard.BugleOnboardingTaskService
... and 11 more services.
```

### Broadcast Receivers
```
- .rcsprovisioning.RcsProvisioningBroadcastReceiver
- .receiver.PhoneBootAndPackageReplacedReceiver
- .samsung.retail.RetailModeReceiver_Receiver
- .scheduledsend.scheduling.ScheduledSendAlarmReceiver
- .shared.experiments.receiver.BuglePhenotypeBroadcastReceiver
- .shared.fastswitch.multidevice.MultiDeviceStateChangedReceiver
- .shared.mobileconfiguration.receiver.BugleMobileConfigurationBroadcastReceiver
- .shared.notification2o.NotificationsReceiver
- .shared.rcs.messaging.MessagingServiceResponseReceiver
- .shared.rcsprovisioning.setupwizard.SetupWizardRcsProvisioningReceiver_Receiver
- .shared.receiver.ConfigSmsReceiver
- .shared.receiver.ContactKeysUpdatedBroadcastReceiver
- .shared.receiver.CopyOtpReceiver
- .shared.receiver.DefaultSmsPackageChangedReceiver
- .shared.receiver.IncomingRcsEventReceiver
... and 51 more receivers.
```

### Content Providers
```
- .extensions.midnight.MidnightFileProvider
- .settings.search.MessagesSearchIndexablesProvider
- .shared.datamodel.BugleContentProvider
- .shared.datamodel.BugleContentProviderInternal
- .shared.datamodel.MediaScratchFileProvider
- .shared.datamodel.provider.InternalMediaScratchFileProvider
- .shared.datamodel.provider.MmsFileProvider
- .shared.datamodel.provider.ProxyProvider
- .shared.datamodel.provider.RbmBusinessInfoFileProvider
- .shared.datamodel.provider.rcs.GroupIconContentProvider
- .shared.datamodel.provider.sharedstorage.SharedStorageProvider
- .shared.datamodel.rcs.provider.FileTransferProvider
- .shared.datamodel.richcard.common.RichCardMediaFileProvider
- .shared.diagnostics.DiagnosticsFileProvider
- .shared.ui.avatar.AvatarContentProvider
- .ui.conversation.LaunchConversationActivity
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.android.apps.adm.locationsharing.messagingextension.bubbles.BubblesFileProvider
- com.google.android.flib.pref.PreferenceFileProvider
- com.google.android.ims.rcsservice.businessinfo.BusinessInfoContentProvider
- com.google.android.libraries.compose.core.data.content.InternalFileProvider
- com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider
- com.google.android.libraries.user.profile.common.fileprovider.PhotoPickerFileProvider
- com.google.android.libraries.user.profile.photopicker.common.fileprovider.PhotoPickerFileProvider
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.messages.rcs.PROVISIONING_EVENT` | `normal` |
| `com.google.android.apps.messaging.emergency.permission.START_ESOS_CONVERSATION` | `signature|privileged` |
| `com.google.android.apps.messaging.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.google.android.apps.messaging.EXTERNAL_MESSAGING_API` | `dangerous` |
| `com.google.android.apps.messaging.shared.satelliteapi.endpointservice.ACCESS_ENDPOINT_SERVICE` | `normal` |
| `com.google.android.ims.messaging.ACCESS_MESSAGING_ENGINE_SERVICE` | `normal` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECEIVE_WAP_PUSH: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_NUMBERS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECEIVE_MMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECEIVE_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.SEND_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CALL_PHONE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
... and 22 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `android.telephony.satellite`, `com.android.extensions.appfunctions`, `wear-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.messaging
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.messaging
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~cNTVxrWQYXhbDacMhbdtNg==/com.google.android.apps.messaging-BY442cEFX4slXBJoIICvnw==/base.apk .` and decompile using `jadx -d out com.google.android.apps.messaging.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.messaging` or shared UID `10168`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s messaging:V`
