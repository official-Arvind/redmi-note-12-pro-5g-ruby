# Deep Reverse Engineering Analysis: `com.google.android.apps.messaging`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.messaging` |
| **Label** | `Messages` |
| **APK Path** | `/data/app/~~cNTVxrWQYXhbDacMhbdtNg==/com.google.android.apps.messaging-BY442cEFX4slXBJoIICvnw==/base.apk` |
| **APK Size** | `91.83 MB` (`96,287,138` bytes) |
| **SHA-256** | `991805aabc7d047730d91f53ce79040f2c0b0ec64ccaae481748d145bdc347c6` |
| **Version** | `messages.android_20261203_04_RC03.phone.openbeta_dynamic` (code `330909100`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `12`
- **Total Classes**: `166,724` | **Methods**: `699,528` | **Fields**: `481,482` | **Strings**: `520,326`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `155277` |
| `com.google.genai.types` | `2568` |
| `com.google.android.gms` | `2455` |
| `com.google.android.apps` | `1001` |
| `com.fasterxml.jackson.databind` | `706` |
| `com.google.android.libraries` | `320` |
| `j$.util.stream` | `303` |
| `com.google.genai` | `281` |
| `com.google.android.ims` | `190` |
| `org.bouncycastle.asn1` | `155` |
| `org.webrtc` | `136` |
| `androidx.car.app.model` | `133` |
| `com.fasterxml.jackson.core` | `131` |
| `com.google.android.rcs` | `122` |
| `com.fasterxml.jackson.datatype` | `115` |
| `org.bouncycastle.asn1.x509` | `110` |
| `com.sun.jna` | `108` |
| `j$.util` | `108` |
| `org.chromium.support_lib_boundary` | `82` |
| `org.chromium.net` | `66` |
| `com.fasterxml.jackson.annotation` | `66` |
| `androidx.camera.camera2.compat` | `60` |
| `org.bouncycastle.asn1.cms` | `59` |
| `com.google.android.material` | `59` |
| `j$.nio.file` | `56` |
| `org.whispersystems.curve25519.java` | `54` |
| `com.google.communication.synapse` | `51` |
| `org.bouncycastle.asn1.cmp` | `50` |
| `j$.nio.file.attribute` | `48` |
| `com.android.vcard` | `46` |
| `com.android.onboarding.tasks` | `43` |
| `androidx.car.app` | `42` |
| `org.bouncycastle.asn1.x9` | `41` |
| `com.google.android.setupdesign` | `41` |
| `org.bouncycastle.asn1.cmc` | `40` |

### AIDL / Binder IPC Stubs

- `com.android.onboarding.tasks.IOnboardingTaskManagerService$Stub`
- `com.google.android.auth.IAuthManagerService$Stub`
- `com.google.android.auth.IAuthManagerService$Stub$Proxy`
- `com.google.android.gms.auth.aang.internal.IGoogleAuthAangService$Stub`
- `com.google.android.gms.auth.aang.internal.IGoogleAuthAangService$Stub$Proxy`
- `com.google.android.gms.auth.account.data.IAccountDataService$Stub`
- `com.google.android.gms.auth.account.data.IAccountDataService$Stub$Proxy`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks$Stub`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks$Stub$Proxy`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerService$Stub`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerService$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICertData$Stub`
- `com.google.android.gms.common.internal.ICertData$Stub$Proxy`
- `com.google.android.gms.common.internal.IGmsCallbacks$Stub`
- `com.google.android.gms.common.internal.IGmsCallbacks$Stub$Proxy`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.common.internal.IGoogleCertificatesApi$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.google.android.gms.mobstore.IMobStoreFileService$Stub`
- `com.google.android.gms.mobstore.IMobStoreFileService$Stub$Proxy`
- `com.google.android.gms.phenotype.internal.IFlagUpdateListener$Stub`
- `com.google.android.gms.phenotype.internal.IGetPhenotypeDbStateCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeCallbacks$Stub$Proxy`
- `com.google.android.gms.phenotype.internal.IPhenotypeService$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeService$Stub$Proxy`
- `com.google.android.gms.pseudonymous.internal.IPseudonymousIdService$Stub`
- `com.google.android.gms.pseudonymous.internal.IPseudonymousIdService$Stub$Proxy`
- `com.google.android.gms.signin.internal.ISignInCallbacks$Stub`
- `com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback$Stub`
- `com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback$Stub$Proxy`
- `com.google.android.gms.time.trustedtime.internal.IOnRetrieveGlobalStateCallback$Stub`
- `com.google.android.gms.time.trustedtime.internal.IOnRetrieveGlobalStateCallback$Stub$Proxy`
- `com.google.android.gms.time.trustedtime.internal.ITrustedTimeService$Stub`
- `com.google.android.gms.time.trustedtime.internal.ITrustedTimeService$Stub$Proxy`
- `com.google.android.gms.usagereporting.internal.IUsageReportingCallbacks$Stub`
- `com.google.android.gms.usagereporting.internal.IUsageReportingCallbacks$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `124` | **Services**: `55` | **Receivers**: `78` | **Providers**: `26`
- **Uses Permissions**: `137` | **Custom Permissions**: `8` | **Shared Libraries**: `23`

### Activities (`124`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.apps.tiktok.account.ui.onegoogle.expresssignin.selector.ExpressSignInActivity` | `false` | — |
| `com.google.android.apps.messaging.shared.util.spam.spatula.safetycoremissing.SafetycoreInstallRedirectActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.PermissionCheckActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.conversation.LaunchConversationActivity` | `true` | `android.intent.action.VIEW`, `android.intent.action.SENDTO`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.home.ArchivedActivity` | `false` | — |
| `com.google.android.apps.messaging.home.SpamFolderActivity` | `false` | — |
| `com.google.android.apps.messaging.home.TrashFolderActivity` | `false` | — |
| `com.google.android.apps.messaging.main.MainActivity` | `true` | — |
| `com.google.android.apps.messaging.ui.ConversationListActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.home.rbm.agentconsent.RbmAgentConsentNotificationActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.conversationlist.ShareIntentActivity` | `true` | `android.intent.action.SEND`, `android.intent.category.DEFAULT`, `android.intent.action.SEND_MULTIPLE` |
| `com.google.android.apps.messaging.ui.conversationlist.VideoShareIntentActivity` | `true` | `android.intent.action.SEND`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.ui.conversationlist.ForwardMessageActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.vcard.VCardDetailActivity` | `false` | — |
| `com.google.android.apps.messaging.diagnostics.ui.DiagnosticsActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.conversation.LaunchConversationShimActivity` | `false` | — |
| `com.google.android.apps.messaging.voiceactions.BugleSearchActionVerificationClientActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.ui.ClassZeroActivity` | `false` | — |
| `com.google.android.apps.messaging.wearable.WearableSetDefaultSmsAppActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.messaging.ui.rcs.setup.manual.PhoneNumberInputV2Activity` | `false` | — |
| `com.google.android.apps.messaging.ui.rcs.setup.manual.CountryCodePickerActivity` | `false` | — |
| `com.google.android.apps.messaging.ui.search.ZeroStateSearchActivity` | `true` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.apps.adm.locationsharing.messagingextension.permission.LocationRuntimePermissionRequestActivity` | `false` | — |
| `com.google.android.apps.adm.locationsharingkit.permission.LocationRuntimePermissionRequestActivity` | `false` | — |
| `com.google.android.gms.gmscompliance.ui.UncertifiedDeviceActivity` | `false` | — |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.gms.duokit.DuoKitContainerActivity` | `false` | — |
| `com.google.android.libraries.compose.cameragallery.ui.camera.inapp.CameraActivity` | `false` | — |
| `com.google.android.libraries.families.FamilyActivity` | `false` | — |
| `com.google.android.libraries.mdi.download.debug.sting.MddDebugActivity` | `false` | — |
| `com.google.android.libraries.messaging.extensions.ExtensionInstallationCompleteActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.libraries.messaging.extensions.ExtensionNoDisplayActivity` | `true` | — |
| `com.google.android.libraries.messaging.extensions.ExtensionWakeUpActivity` | `false` | — |
| `com.google.android.libraries.onegoogle.accountmanagement.AddAccountActivity` | `false` | — |
| `com.google.android.libraries.places.widget.BasicPlaceAutocompleteActivity` | `false` | — |
| `com.google.android.libraries.places.widget.PlaceAutocompleteActivity` | `false` | — |
| `com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.stickers.gallery.StickerGalleryActivity` | `true` | — |
| `com.google.android.libraries.stickers.packdetails.PackDetailsActivity` | `implicit` | — |

*...and 79 additional activities omitted for brevity.*

### Services (`55`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.messaging.shared.net.DittoForegroundService` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.BugleChooserTargetService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.shared.datamodel.action.execution.ActionJobService` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.action.execution.ActionExecutorImpl$EmptyService` | `false` | — |
| `com.google.android.apps.messaging.shared.NoConfirmationSmsSendService` | `true` | `android.intent.action.RESPOND_VIA_MESSAGE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.messaging.voiceactions.BugleSearchActionVerificationClientService` | `false` | — |
| `android.support.v7.mms.MmsService` | `false` | — |
| `com.google.android.apps.messaging.wearable.WearableBindService` | `true` | — |
| `com.google.android.ims.service.JibeService` | `false` | — |
| `com.google.android.ims.binding.SystemBindingService` | `false` | `android.telephony.action.CARRIER_MESSAGING_CLIENT_SERVICE` |
| `com.google.android.apps.messaging.rcsmigration.RcsMigrationService` | `true` | — |
| `com.google.android.apps.messaging.shared.fcm.impl.BugleFirebaseMessagingService` | `false` | — |
| `com.google.android.apps.messaging.backup.g1.GoogleOneRestoreService` | `true` | `com.android.Bugle.intent.action.RESTORE_ACTION` |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.adm.locationsharing.messagingextension.LocationSharingMessagingExtensionService` | `true` | — |
| `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.android.libraries.mediaprovenance.service.MediaProvenanceService` | `false` | `com.google.android.libraries.mediaprovenance.action.BIND_MEDIA_PROVENANCE_SERVICE` |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.pixel.retaildemo.apptailor.tiktok.AppTailorEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `com.google.frameworks.client.data.android.server.tiktok.bugle.PdfPreviewGeneratorProcessEndpointService` | `false` | — |
| `com.google.frameworks.client.data.android.server.tiktok.MainProcessEndpointService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `androidx.core.telecom.internal.JetpackConnectionService` | `true` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.apps.messaging.auto.MessagingTemplateScreenServiceModule` | `true` | — |
| `com.google.android.apps.messaging.backup.CustomD2DSourceEndpointService` | `true` | — |
| `com.google.android.apps.messaging.backup.service.osmigration.SourceEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.messaging.backup.unified.MessagesBackupAndRestoreService` | `true` | — |
| `com.google.android.apps.messaging.cleardata.ClearDataDiagnosticsService` | `false` | — |
| `com.google.android.apps.messaging.diagnostics.DiagnosticsService` | `false` | — |
| `com.google.android.apps.messaging.dittosatellite.backgroundhandler.SatelliteBackgroundHandlerService` | `false` | — |
| `com.google.android.apps.messaging.extensions.host.service.MessagesExtensionEndpointService` | `true` | — |
| `com.google.android.apps.messaging.extensions.locationsharing.StopConversationLocationSharesForegroundService` | `false` | — |
| `com.google.android.apps.messaging.extensions.midnight.MidnightMessagingExtensionService` | `false` | — |
| `com.google.android.apps.messaging.external.p2p.impl.ExternalRcsEndpointService` | `true` | — |
| `com.google.android.apps.messaging.externalapi.service.ExternalMessagingApiService` | `true` | — |
| `com.google.android.apps.messaging.fastswitch.FastSwitchSetupEndpointService` | `true` | `com.google.android.gms.esim.action.MULTI_DEVICE_APP_DATA_TRANSFER` |

*...and 10 additional services omitted for brevity.*

### Broadcast Receivers (`78`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.messaging.shared.receiver.search.IcingIndexingUpdateReceiver` | `true` | — |
| `com.google.android.apps.messaging.shared.datamodel.action.execution.PendingActionReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.receiver.SmsReceiver` | `true` | — |
| `com.google.android.apps.messaging.shared.receiver.link.CustomTabsBroadcastReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.receiver.IncomingRcsEventReceiver` | `false` | `rcs.intent.action.incomingChatMessage`, `rcs.intent.action.incomingGroupChat`, `rcs.intent.action.incomingFileTransfer` |
| `com.google.android.apps.messaging.shared.receiver.RcsProvisioningEventReceiver` | `true` | — |
| `com.google.android.apps.messaging.spam.safetycenter.receiver.SpamProtectionSafetyCenterReceiver` | `true` | `android.safetycenter.action.REFRESH_SAFETY_SOURCES` |
| `com.google.android.apps.messaging.shared.fastswitch.multidevice.MultiDeviceStateChangedReceiver` | `true` | `android.telephony.multidevice.action.MULTI_DEVICE_STATE_CHANGED` |
| `com.google.android.apps.messaging.shared.receiver.RestoreReceiver` | `true` | `com.lge.bnr.intent.action.REQUEST_MESSAGE`, `android.telephony.action.CARRIER_CONFIG_CHANGED`, `com.hicloud.android.clone.action.SMS_RESTORE_COMPLETE` |
| `com.google.android.apps.messaging.shared.receiver.SmsRejectedReceiver` | `true` | — |
| `com.google.android.apps.messaging.shared.receiver.MmsWapPushDeliverReceiver` | `true` | — |
| `com.google.android.apps.messaging.shared.receiver.SmsDeliverReceiver` | `true` | — |
| `com.google.android.apps.messaging.shared.receiver.TelephonyChangeReceiver` | `true` | `android.provider.action.EXTERNAL_PROVIDER_CHANGE` |
| `com.google.android.apps.messaging.shared.receiver.DefaultSmsPackageChangedReceiver` | `true` | `android.provider.action.DEFAULT_SMS_PACKAGE_CHANGED` |
| `com.google.android.apps.messaging.shared.analytics.recurringmetrics.AnalyticsAlarmReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.receiver.CopyOtpReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.receiver.NotificationReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.notification2o.NotificationsReceiver` | `false` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.messaging.shared.reportissue.ReportIssueReceiver` | `false` | — |
| `com.google.android.apps.messaging.shared.receiver.WapPushSiExpiringEventReceiver` | `implicit` | — |
| `com.google.android.apps.messaging.shared.experiments.receiver.BuglePhenotypeBroadcastReceiver` | `true` | — |
| `com.google.android.apps.adm.locationsharing.messagingextension.account.cleanup.AccountRemovedReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.apps.adm.locationsharing.messagingextension.locationsharingapi.ShareStateChangeBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.appfunctions.internal.AppFunctionCallerVerificationReceiver` | `false` | — |
| `androidx.car.app.notification.CarAppNotificationBroadcastReceiver` | `false` | — |
| `androidx.core.telecom.internal.MuteStateReceiver` | `true` | `android.media.action.MICROPHONE_MUTE_CHANGED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.apps.messaging.conversation2.messagelist.message.bubble.audio.BackgroundAudioPlaybackActionReceiver` | `false` | — |
| `com.google.android.apps.messaging.dittosatellite.notification.SatelliteNotificationActionsBroadcastReceiver_Receiver` | `false` | — |

*...and 33 additional broadcast receivers omitted for brevity.*

### Content Providers (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `com.google.android.apps.messaging.shared.datamodel.BugleContentProviderInternal` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.BugleContentProvider` | `true` | — |
| `com.google.android.ims.rcsservice.businessinfo.BusinessInfoContentProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.richcard.common.RichCardMediaFileProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.provider.MmsFileProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.MediaScratchFileProvider` | `true` | — |
| `com.google.android.apps.messaging.shared.datamodel.provider.InternalMediaScratchFileProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.provider.ProxyProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.diagnostics.DiagnosticsFileProvider` | `false` | — |
| `com.google.android.flib.pref.PreferenceFileProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.ui.avatar.AvatarContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.google.android.apps.adm.locationsharing.messagingextension.bubbles.BubblesFileProvider` | `false` | — |
| `com.google.android.libraries.compose.core.data.content.InternalFileProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.google.android.libraries.user.profile.common.fileprovider.PhotoPickerFileProvider` | `false` | — |
| `com.google.android.libraries.user.profile.photopicker.common.fileprovider.PhotoPickerFileProvider` | `false` | — |
| `com.google.android.apps.messaging.extensions.midnight.MidnightFileProvider` | `false` | — |
| `com.google.android.apps.messaging.settings.search.MessagesSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.messaging.shared.datamodel.provider.RbmBusinessInfoFileProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.provider.rcs.GroupIconContentProvider` | `false` | — |
| `com.google.android.apps.messaging.shared.datamodel.provider.sharedstorage.SharedStorageProvider` | `true` | — |
| `com.google.android.apps.messaging.shared.datamodel.rcs.provider.FileTransferProvider` | `false` | — |

### Custom Permissions Declared

- `android.app.backup.PROPERTY_USE_RESTRICTED_BACKUP_MODE`
- `com.google.android.apps.messaging.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.messaging.EXTERNAL_MESSAGING_API`
- `com.google.android.apps.messaging.emergency.permission.START_ESOS_CONVERSATION`
- `com.google.android.apps.messaging.openbeta.BugleOpenBeta_Application`
- `com.google.android.apps.messaging.shared.satelliteapi.endpointservice.ACCESS_ENDPOINT_SERVICE`
- `com.google.android.ims.messaging.ACCESS_MESSAGING_ENGINE_SERVICE`
- `com.google.android.messages.rcs.PROVISIONING_EVENT`

### Shared & Native Library Dependencies

- `RemoteSharedPreferencesVersions`
- `android.app.appfunctions.schema`
- `android.content.APP_RESTRICTIONS`
- `android.telephony.PROPERTY_SATELLITE_DATA_OPTIMIZED`
- `android.telephony.satellite`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.appfunctions`
- `com.android.gms.advanced_protection.feature_ids`
- `com.google.android.backup.api_key`
- `com.google.android.geo.API_KEY`
- `com.google.android.gms.car.application`
- `com.google.android.gms.phenotype.registration.xml:com.google.android.apps.messaging`
- `com.google.android.gms.supervision.supported_schemes`
- `com.google.android.gms.version`
- `com.google.android.gms.wallet.api.enabled`
- `com.google.android.partnersetup.RLZ_BOUNTY_ACCESS_POINT`
- `com.google.android.wearable.beta.app`
- `com.google.wear.ENABLE_GLOBAL_STATUS_BAR`
- `firebase_analytics_collection_deactivated`
- `gsma.joyn.client`
- `org.apache.http.legacy`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/dmi/id/product_name`

### ContentProvider URIs

- `content://buglesmssend`
- `content://com.android.badge/badge`
- `content://com.android.contacts/data`
- `content://com.android.launcher3.cornermark.unreadbadge`
- `content://com.android.people`
- `content://com.cequint.ecid/external/lookup/sms`
- `content://com.google.android.apps.messaging`
- `content://com.google.android.apps.messaging.shared.datamodel.BugleContentProvider`
- `content://com.google.android.apps.messaging.shared.datamodel.provider.sharedstorage.SharedStorageProvider`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.people.gal.provider/people_photo`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.ims.rcs.client.businessinfo/businessinfo`
- `content://com.google.android.ims.rcs.client.businessinfo/businessinfoproperties`
- `content://com.google.android.rcs.client.businessinfo/businessinfo`
- `content://com.google.android.rcs.client.businessinfo/businessinfoproperties`
- `content://com.google.android.rcs.service.preferences`
- `content://com.google.android.safetycore/phone/`
- `content://com.google.android.setupwizard.deviceorigin`
- `content://com.google.settings/partner`
- `content://com.huawei.android.launcher.settings/badge/`
- `content://com.samsung.android.messaging.osmigrationtransformer`
- `content://com.sonymobile.home.resourceprovider/badge`
- `content://com.teslacoilsw.notifier/unread_count`
- `content://im`
- `content://im/chat`
- `content://im/ft`
- `content://mms`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.BADGE_COUNT_UPDATE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DATA_SMS_RECEIVED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOOK_UP_TEXT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`614` total, top 40 shown)

- `assets/AltFormats_255` (`0.1 KB`)
- `assets/AltFormats_27` (`0.0 KB`)
- `assets/AltFormats_30` (`0.0 KB`)
- `assets/AltFormats_31` (`0.2 KB`)
- `assets/AltFormats_34` (`0.1 KB`)
- `assets/AltFormats_350` (`0.0 KB`)
- `assets/AltFormats_351` (`0.1 KB`)
- `assets/AltFormats_352` (`0.0 KB`)
- `assets/AltFormats_358` (`0.2 KB`)
- `assets/AltFormats_359` (`0.1 KB`)
- `assets/AltFormats_36` (`0.1 KB`)
- `assets/AltFormats_372` (`0.1 KB`)
- `assets/AltFormats_373` (`0.1 KB`)
- `assets/AltFormats_380` (`0.3 KB`)
- `assets/AltFormats_381` (`0.2 KB`)
- `assets/AltFormats_385` (`0.2 KB`)
- `assets/AltFormats_39` (`0.1 KB`)
- `assets/AltFormats_43` (`0.8 KB`)
- `assets/AltFormats_44` (`0.3 KB`)
- `assets/AltFormats_49` (`11.6 KB`)
- `assets/AltFormats_505` (`0.0 KB`)
- `assets/AltFormats_506` (`0.0 KB`)
- `assets/AltFormats_52` (`0.2 KB`)
- `assets/AltFormats_54` (`0.4 KB`)
- `assets/AltFormats_55` (`0.1 KB`)
- `assets/AltFormats_58` (`0.0 KB`)
- `assets/AltFormats_595` (`0.2 KB`)
- `assets/AltFormats_61` (`0.1 KB`)
- `assets/AltFormats_62` (`0.3 KB`)
- `assets/AltFormats_64` (`0.1 KB`)
- `assets/AltFormats_66` (`0.0 KB`)
- `assets/AltFormats_675` (`0.0 KB`)
- `assets/AltFormats_676` (`0.0 KB`)
- `assets/AltFormats_679` (`0.0 KB`)
- `assets/AltFormats_7` (`0.6 KB`)
- `assets/AltFormats_81` (`0.2 KB`)
- `assets/AltFormats_84` (`0.1 KB`)
- `assets/AltFormats_855` (`0.1 KB`)
- `assets/AltFormats_856` (`0.1 KB`)
- `assets/AltFormats_90` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`10344` B)

