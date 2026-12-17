# Deep Reverse Engineering Analysis: `com.google.android.gms`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.gms` |
| **Label** | `Google Play services` |
| **APK Path** | `/data/app/~~pW5xWf_AOjXe_LFOPdoavQ==/com.google.android.gms--ggvAy1R9roRFzr0X1l3DA==/base.apk` |
| **APK Size** | `196.92 MB` (`206,483,677` bytes) |
| **SHA-256** | `ff03b8e98e011500a7ba98ebba16b345f621631369a2cc2a18142e2d0db71d88` |
| **Version** | `26.49.65 (190400-1044527986)` (code `264965029`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `com.google.uid.shared` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `17`
- **Total Classes**: `225,738` | **Methods**: `982,894` | **Fields**: `695,756` | **Strings**: `755,451`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `207755` |
| `com.google.android.gms` | `11382` |
| `org.bouncycastle.jcajce.provider` | `1898` |
| `com.google.api.services` | `321` |
| `j$.util.stream` | `312` |
| `com.google.android.libraries` | `291` |
| `com.google.android.location` | `181` |
| `com.google.android.wallet` | `143` |
| `org.webrtc` | `140` |
| `dagger.hilt.android.internal` | `127` |
| `com.android.settingslib.bluetooth` | `118` |
| `com.google.autofill.detection` | `116` |
| `j$.util` | `115` |
| `com.sun.jna` | `108` |
| `com.google.android.chimera` | `104` |
| `com.google.android.material` | `93` |
| `dagger.internal` | `87` |
| `org.chromium.support_lib_boundary` | `82` |
| `com.google.android.apps` | `77` |
| `com.google.android.nearby` | `71` |
| `com.google.firebase.auth` | `69` |
| `com.google.android.ambient` | `68` |
| `org.chromium.net` | `66` |
| `dagger.hilt.processor.internal` | `60` |
| `android.support.wearable.watchface` | `60` |
| `androidx.camera.camera2.compat` | `60` |
| `dagger.producers.internal` | `58` |
| `j$.nio.file` | `52` |
| `j$.nio.file.attribute` | `49` |
| `com.google.android.setupdesign` | `48` |
| `com.google.mlkit.vision` | `48` |
| `com.android.volley` | `44` |
| `java.util.function` | `40` |
| `j$.time` | `40` |
| `androidx.appsearch.builtintypes` | `40` |

### AIDL / Binder IPC Stubs

- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService$Stub`
- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsConfigProviderService$Stub$Proxy`
- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener$Stub`
- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsListener$Stub$Proxy`
- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService$Stub`
- `com.android.settingslib.bluetooth.devicesettings.IDeviceSettingsProviderService$Stub$Proxy`
- `com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback$Stub`
- `com.android.settingslib.bluetooth.devicesettings.IGetDeviceSettingsConfigCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `731` | **Services**: `410` | **Receivers**: `86` | **Providers**: `48`
- **Uses Permissions**: `436` | **Custom Permissions**: `93` | **Shared Libraries**: `15`

### Activities (`731`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.gms.accountsettings.ui.MyAccountNotAvailableAlertActivity` | `false` | — |
| `com.google.android.gms.accountsettings.ui.ZeroPartyEntryPointActivity` | `false` | `com.google.android.gms.accountsettings.action.SAFETY_CENTER_SECURITY_CHECKUP`, `com.android.settings.action.VIEW_ACCOUNT`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.accountsettings.ui.PrivacyHubActivityControlsActivity` | `false` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.accountsettings.ui.SafetyCenterActivityControlsActivity` | `false` | `com.google.android.gms.accountsettings.action.ACTIVITY_CONTROLS`, `android.intent.category.DEFAULT`, `com.android.settings.action.IA_SETTINGS` |
| `com.google.android.gms.accountsettings.ui.AccountDetailsActivity` | `false` | `com.android.settings.intent.action`, `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.accountsettings.ui.AccountPreferencesActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.accountsettings.mg.ui.main.MainActivity` | `false` | — |
| `com.google.android.gms.accountsettings.ui.SettingsLoaderActivity` | `true` | `com.google.android.gms.accountsettings.action.VIEW_SETTINGS`, `android.intent.category.DEFAULT`, `com.google.android.gms.accountsettings.action.BROWSE_SETTINGS` |
| `com.google.android.gms.accountsettings.ui.SearchEntryPointActivity` | `true` | `com.google.android.gms.accountsettings.action.VIEW_SETTINGS_SEARCH_RESULT`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.accountsettings.ui.SurveyActivity` | `false` | — |
| `com.google.android.gms.adsidentity.settings.AdsIdentitySettingsActivity` | `true` | `android.intent.category.DEFAULT`, `com.android.settings.action.IA_SETTINGS`, `android.intent.action.VIEW` |
| `com.google.android.gms.adsidentity.settings.AdsIdentityIaSettingsActivity` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `true` | — |
| `com.google.android.gms.adsidentity.settings.AdsIdentityCollapseSettingsActivity` | `false` | — |
| `com.google.android.gms.adsidentity.settings.AdsIdentityCollapseSettingsDeleteAdIdActivity` | `false` | — |
| `com.google.android.gms.adsidentity.enrollment.ux.containers.AdServicesEnrollmentActivity` | `true` | `android.adservices.common.action.VIEW_ADSERVICES_CONSENT_PAGE`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.auth.proximity.multidevice.SettingsActivity` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.auth.proximity.multidevice.SettingsMaterialNextActivity` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.auth.proximity.phonehub.NotificationOptInActivity` | `false` | — |
| `com.google.android.gms.auth.proximity.phonehub.PhoneHubFeatureSetupActivity` | `false` | — |
| `com.google.android.gms.auth.proximity.phonehub.CdmAssociationActivity` | `false` | `com.google.android.gms.auth.proximity.phonehub.action.ASSOCIATE_WITH_CDM`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.chimera.test.EmptyCellophaneActivity` | `false` | — |
| `com.google.android.gms.chimera.test.EmptyActivity` | `false` | — |
| `com.google.android.gms.common.account.SimpleDialogAccountPickerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.common.account.AccountPickerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.common.account.AccountTypePickerActivity` | `false` | — |
| `com.google.android.gms.core.tos.SettingsTosActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.GoogleSettingsActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.GoogleSettingsLink` | `true` | `com.android.settings.action.EXTRA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.GoogleSettingsIALink` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.BasicGoogleSettingsActivity` | `false` | — |
| `com.google.android.gms.app.settings.SettingsSubPageActivity` | `false` | — |
| `com.google.android.gms.app.settings.licenses.LicensesActivity` | `true` | `android.intent.category.DEFAULT` |
| `co.g.Space` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.RecoverPermissionActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.RecoverPermissionComposeActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.app.settings.TileServiceTrampolineActivity` | `false` | `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.google.android.gms.dck.main.DckActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.dck.entrypoint.EntryPointDckActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.gms.dck.entrypoint.ExternalRelayEntryPointDckActivityAlias` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.gms.dck.survey.GmsSurveyActivity` | `false` | — |
| `com.google.android.gms.fastpair.devices.DevicesListSilkActivity` | `false` | — |
| `com.google.android.gms.fastpair.fmd.FindDeviceToolbarActivity` | `false` | — |
| `com.google.android.gms.fido.fido2.ui.Fido2FullScreenActivity` | `false` | — |

*...and 686 additional activities omitted for brevity.*

### Services (`410`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.net.http.MetaDataHolder` | `false` | — |
| `android.webkit.MetaDataHolderService` | `false` | — |
| `com.google.android.gms.accountsettings.service.PurgeScreenDataService` | `false` | — |
| `com.google.android.gms.appset.service.AppSetIdProviderService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.auth.proximity.BlePeripheralService` | `false` | — |
| `com.google.android.gms.auth.proximity.exo.ExoService` | `false` | — |
| `com.google.android.gms.auth.proximity.phonehub.PhoneHubService` | `false` | — |
| `com.google.android.gms.auth.proximity.phonehub.PhoneHubNotificationListenerService` | `true` | — |
| `com.google.android.gms.auth.proximity.firstparty.FirstPartyDeviceRegistrationService` | `false` | — |
| `com.google.android.gms.auth.proximity.firstparty.SystemMemoryCacheService` | `false` | — |
| `com.google.android.gms.auth.proximity.firstparty.CryptauthDeviceSyncService` | `false` | — |
| `com.google.android.gms.chimera.test.EmptyService` | `true` | — |
| `com.google.android.gms.common.stats.GmsCoreStatsService` | `true` | — |
| `com.google.android.gms.common.stats.StatsUploadService` | `false` | — |
| `com.google.android.gms.common.config.PhenotypeCheckinService` | `false` | — |
| `com.google.android.gms.dck.service.DckNfcApduService` | `true` | `android.nfc.cardemulation.action.HOST_APDU_SERVICE` |
| `com.google.android.gms.dck.service.DckOffHostApduService` | `true` | `android.nfc.cardemulation.action.OFF_HOST_APDU_SERVICE` |
| `com.google.android.gms.dck.notifications.GcmReceiverService` | `false` | — |
| `com.google.android.gms.dck.service.DckWearableListenerService` | `false` | — |
| `com.google.android.gms.dck.service.DckPersistentService` | `false` | — |
| `com.google.android.gms.dck.service.UserAuthMonitorService` | `false` | — |
| `com.google.android.gms.dck.DckRkeTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.android.gms.fido.authenticator.service.cablev2.GcmReceiverService` | `false` | — |
| `com.google.android.gms.fido.hybrid.NfcEmulationService` | `true` | `android.nfc.cardemulation.action.HOST_APDU_SERVICE` |
| `com.google.android.gms.fido.authenticator.service.AuthenticatorService` | `false` | — |
| `com.google.android.gms.fido.u2f.U2fService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.fitness.service.proxy.FitProxyBroker` | `true` | — |
| `com.google.android.gms.fitness.service.recording.FitRecordingBroker` | `true` | — |
| `com.google.android.gms.fitness.service.sessions.FitSessionsBroker` | `true` | — |
| `com.google.android.gms.fitness.service.history.FitHistoryBroker` | `true` | — |
| `com.google.android.gms.fitness.service.goals.FitGoalsBroker` | `true` | — |
| `com.google.android.gms.fitness.cache.DataUpdateListenerCacheService` | `true` | — |
| `com.google.android.gms.fitness.service.sensors.FitSensorsBroker` | `true` | — |
| `com.google.android.gms.fitness.service.ble.FitBleBroker` | `true` | — |
| `com.google.android.gms.fitness.service.config.FitConfigBroker` | `true` | — |
| `com.google.android.gms.fitness.service.internal.FitInternalBroker` | `true` | — |
| `com.google.android.gms.fitness.sensors.sample.CollectSensorService` | `false` | — |
| `com.google.android.gms.fitness.sync.FitnessSyncAdapterService` | `true` | — |
| `com.google.android.gms.fitness.wearables.WearableSyncService` | `true` | — |
| `com.google.android.gms.fitness.sync.SyncGcmTaskService` | `false` | — |
| `com.google.android.gms.fitness.service.wearable.WearableSyncMessageService` | `true` | — |
| `com.google.android.gms.fitness.service.wearable.WearableSyncAccountService` | `true` | — |
| `com.google.android.gms.fitness.service.wearable.WearableSyncConnectionService` | `true` | — |
| `com.google.android.gms.fitness.service.wearable.WearableSyncConfigService` | `true` | — |
| `com.google.android.gms.home.interaction.InteractionApiPersistentService` | `false` | — |

*...and 365 additional services omitted for brevity.*

### Broadcast Receivers (`86`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.auth.proximity.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.chimera.test.EmptyReceiver` | `false` | — |
| `com.google.android.gms.app.receiver.GetRestrictionsReceiver` | `true` | `android.intent.action.GET_RESTRICTION_ENTRIES` |
| `com.google.android.gms.dck.service.SeNotificationReceiver` | `true` | `android.nfc.action.TRANSACTION_DETECTED`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.dck.service.SeAppletNotificationReceiver` | `true` | `com.google.android.gms.dck.action.SE_APPLET_NOTIFICATION` |
| `com.google.android.gms.dck.service.BlePairingRequestReceiver` | `true` | `android.bluetooth.device.action.PAIRING_REQUEST` |
| `com.google.android.gms.fitness.notifications.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.kids.account.receiver.ProfileOwnerReceiver` | `true` | `android.app.action.DEVICE_ADMIN_ENABLED` |
| `com.google.android.gms.location.reporting.service.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.location.reporting.service.GcmRegistrationReceiver` | `false` | — |
| `com.google.android.gms.location.settings.NlpConsentFooterGla2024Receiver` | `false` | — |
| `com.google.android.gms.location.settings.NlpConsentFooterCsupoReceiver` | `false` | — |
| `com.google.android.gms.tapandpay.factoryreset.TapAndPayFactoryResetReceiver` | `false` | `android.intent.action.MASTER_CLEAR_NOTIFICATION` |
| `com.google.android.gms.tapandpay.secureelement.notification.TransactionNotificationReceiver` | `true` | `android.nfc.action.TRANSACTION_DETECTED`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.ads.config.FlagsReceiver` | `true` | — |
| `com.google.android.gms.auth.account.authenticator.WorkAccountAuthenticatorInitializerReceiver` | `true` | `android.app.action.DEVICE_OWNER_CHANGED`, `android.intent.action.USER_INITIALIZE` |
| `com.google.android.gms.auth.account.data.WorkAccountStoreReceiver` | `true` | — |
| `com.google.android.gms.auth.account.device.DeviceAccountDeletionReceiver` | `false` | `android.intent.action.USER_REMOVED`, `android.intent.action.MASTER_CLEAR_NOTIFICATION` |
| `com.google.android.gms.auth.account.be.accountstate.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.auth.account.be.accountstate.LoginAccountsChangedWakefulBroadcastReceiver` | `true` | — |
| `com.google.android.gms.auth.aang.impl.frp.FrpExternalReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.auth.setup.devicesignals.LockScreenReceiver` | `true` | `android.intent.action.USER_PRESENT` |
| `com.google.android.gms.auth.uiflows.addaccount.setupwizard.SetupWizardPreferencesClearingReceiver` | `true` | — |
| `com.google.android.gms.auth.authzen.cryptauth.DialerSecretCodeReceiver` | `true` | — |
| `com.google.android.gms.auth.easyunlock.userpresence.PeriodicCheckReceiver` | `false` | — |
| `com.google.android.gms.auth.managed.admin.DeviceAdminReceiver` | `true` | `android.app.action.DEVICE_ADMIN_ENABLED`, `android.app.action.DEVICE_ADMIN_DISABLED` |
| `com.google.android.gms.backup.g1.notifications.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.backup.GmsBackupStatusChangeReceiver` | `true` | `com.google.gservices.intent.action.GSERVICES_CHANGED` |
| `com.google.android.gms.checkin.CheckinServiceTriggerReceiver` | `true` | `android.app.action.DEVICE_OWNER_CHANGED`, `android.intent.action.SIM_STATE_CHANGED` |
| `com.google.android.gms.checkin.CheckinServiceSecretCodeReceiver` | `true` | — |
| `com.google.android.gms.checkin.CheckinServiceImposeReceiver` | `true` | — |
| `com.google.android.gms.checkin.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.chromesync.sync.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.clearcut.appdoctor.TestQosOverrideReceiver` | `false` | — |
| `com.google.android.gms.constellation.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.common.appdoctor.LocalAppDoctorReceiver` | `false` | — |
| `com.google.android.gms.common.appdoctor.AppDoctorCrossUserBroadcastReceiver` | `false` | — |
| `com.google.android.gms.contextmanager.gcm.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.gass.chimera.PackageChangeBroadcastReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REPLACED` |
| `com.google.android.gms.gcm.GcmSenderProxy` | `true` | `com.google.android.gcm.intent.SEND` |
| `com.google.android.gms.gcm.ServiceAutoStarter` | `true` | `com.google.gservices.intent.action.GSERVICES_CHANGED` |
| `com.google.android.gms.googlehelp.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.growth.notifications.GcmBroadcastReceiver` | `false` | — |
| `com.google.android.gms.gservices.provider.GservicesOverrideReceiver` | `false` | `com.google.gservices.intent.action.GSERVICES_OVERRIDE` |
| `com.google.android.gms.inappreach.receiver.GcmBroadcastReceiver` | `false` | — |

*...and 41 additional broadcast receivers omitted for brevity.*

### Content Providers (`48`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.accountsettings.content.SettingsSearchContentProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.gms.auth.proximity.multidevice.SettingsContentProvider` | `false` | — |
| `com.google.android.gms.chimera.test.EmptyProvider` | `false` | — |
| `com.google.android.gms.app.search.GmsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.gms.core.providersettings.GoogleSettingsProvider` | `false` | — |
| `com.google.android.gms.fitness.sync.FitnessContentProvider` | `false` | — |
| `com.google.android.location.reporting.service.utils.ReportingContentProvider` | `false` | — |
| `com.google.android.gms.drivingmode.DrivingModeProvider` | `false` | — |
| `com.google.android.gms.location.settings.LocationSESettingContentProvider` | `false` | — |
| `com.google.android.gms.auth.account.be.accountstate.AccountStateContentProvider` | `false` | — |
| `com.google.android.gms.auth.account.be.accountstate.CredentialStateContentProvider` | `false` | — |
| `com.google.android.gms.auth.account.be.legacy.AccountContentProvider` | `true` | — |
| `com.google.android.gms.chromesync.sync.SyncContentProvider` | `false` | — |
| `com.google.android.gms.common.app.GmsFileProvider` | `false` | — |
| `com.google.android.gms.common.appdoctor.AppDoctorProvider` | `true` | — |
| `com.google.android.gms.findmydevice.spot.localstorage.DebugStateProvider` | `false` | — |
| `com.google.android.gms.fonts.provider.FontsProvider` | `true` | `androidx.content.action.LOAD_EMOJI_FONT` |
| `com.google.android.gms.gservices.provider.GservicesProvider` | `false` | — |
| `com.google.android.gms.icing.indexapi.IndexApiContentProvider` | `false` | — |
| `com.google.android.gms.icing.proxy.AppsContentProvider` | `false` | — |
| `com.google.android.gms.icing.proxy.InternalIcingCorporaProvider` | `false` | — |
| `com.google.android.gms.instantapps.routing.InstantAppsContentProvider` | `true` | — |
| `com.google.android.gms.nearby.discovery.fastpair.slice.FastPairSliceProvider` | `true` | — |
| `com.google.android.gms.nearby.discovery.fastpair.slice.FastPairContextualCardProvider` | `true` | `android.content.action.SETTINGS_HOMEPAGE_DATA` |
| `com.google.android.gms.nearby.sharing.SharingSliceProvider` | `true` | — |
| `com.google.android.gms.update.OtaSuggestionSummaryProvider` | `true` | — |
| `com.google.android.gms.chimera.container.GmsModuleProvider` | `true` | — |
| `com.google.android.gms.chimera.container.router.GmsComponentRouterProvider` | `false` | — |
| `com.google.android.gms.chimera.container.router.PersistentComponentRouterProvider` | `false` | — |
| `com.google.android.gms.chimera.container.router.SingletonComponentRouterProvider` | `false` | — |
| `com.google.android.gms.chimera.container.router.RemappingComponentRouterProvider` | `false` | — |
| `com.google.android.gms.chimera.PersistentBrokerContentProvider` | `true` | — |
| `com.google.android.gms.chimera.GmsBrokerContentProvider` | `true` | — |
| `com.google.android.gms.chimera.UiBrokerContentProvider` | `true` | — |
| `com.google.android.gms.people.service.PeopleContentProvider` | `false` | — |
| `com.google.android.gms.people.service.galprovider.PeopleGalProvider` | `true` | — |
| `com.google.android.gms.phenotype.provider.ConfigurationProvider` | `true` | — |
| `com.google.android.gms.security.provider.SecurityProvider` | `true` | — |
| `com.google.android.gms.subscribedfeeds.GmsSubscribedFeedsProvider` | `false` | — |
| `com.google.android.gms.thunderbird.config.EmergencyConfigContentProvider` | `true` | — |
| `com.google.android.gms.thunderbird.settings.ThunderbirdSettingsContentProvider` | `false` | — |
| `com.google.android.gms.trustagent.activeunlock.primary.settings.ActiveUnlockSettingsTileContentProvider` | `false` | — |
| `com.google.android.gms.wallet.setupwizard.PaymentsSetupWizardSuggestionStateProvider` | `true` | — |
| `com.google.android.gms.games.chimera.GamesContentProviderProxy` | `false` | — |
| `com.google.android.gms.games.provider.NotificationStubContentProvider` | `false` | — |

*...and 3 additional content providers omitted for brevity.*

### Custom Permissions Declared

- `com.android.vending.APP_ERRORS_SERVICE`
- `com.android.vending.INTENT_VENDING_ONLY`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.google.android.c2dm.permission.SEND`
- `com.google.android.gms.DRIVE`
- `com.google.android.gms.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.gms.appevents.permission.SEND_APP_IMPORTANCE_UPDATES`
- `com.google.android.gms.auth.api.phone.permission.SEND`
- `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION`
- `com.google.android.gms.auth.authzen.permission.DEVICE_SYNC_FINISHED`
- `com.google.android.gms.auth.authzen.permission.GCM_DEVICE_PROXIMITY`
- `com.google.android.gms.auth.authzen.permission.KEY_REGISTRATION_FINISHED`
- `com.google.android.gms.auth.cryptauth.permission.CABLEV2_SERVER_LINK`
- `com.google.android.gms.auth.cryptauth.permission.KEY_CHANGE`
- `com.google.android.gms.auth.permission.FACE_UNLOCK`
- `com.google.android.gms.auth.permission.GOOGLE_ACCOUNT_CHANGE`
- `com.google.android.gms.auth.permission.POST_SIGN_IN_ACCOUNT`
- `com.google.android.gms.auth.proximity.permission.SMS_CONNECT_SETUP_REQUESTED`
- `com.google.android.gms.carsetup.DRIVING_MODE_MANAGER`
- `com.google.android.gms.chimera.permission.CONFIG_CHANGE`
- `com.google.android.gms.chimera.permission.QUERY_MODULES`
- `com.google.android.gms.chromesync.permission.CONTENT_PROVIDER_ACCESS`
- `com.google.android.gms.chromesync.permission.METADATA_UPDATED`
- `com.google.android.gms.common.internal.SHARED_PREFERENCES_PERMISSION`
- `com.google.android.gms.contextmanager.CONTEXT_MANAGER_RESTARTED_BROADCAST`
- `com.google.android.gms.dck.permission.DIGITAL_KEY_IN_USE`
- `com.google.android.gms.dck.permission.DIGITAL_KEY_PRIVILEGED`
- `com.google.android.gms.dck.permission.DIGITAL_KEY_READ`
- `com.google.android.gms.dck.permission.DIGITAL_KEY_WRITE`
- `com.google.android.gms.dck.permission.SE_APPLET_NOTIFICATION`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.location.provider`
- `com.android.media.remotedisplay`
- `com.google.android.geo.API_KEY`
- `com.google.android.gms.version`
- `com.google.android.wearable`
- `intelligent_camera_manager`
- `org.apache.http.legacy`
- `org.carconnectivity.android.digitalkey.rangingintent`
- `org.carconnectivity.android.digitalkey.secureelement`
- `org.carconnectivity.android.digitalkey.timesync`
- `samsung.uwb`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.enable_debug_companion`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.first_api_level`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.model`
- `ro.product.system.manufacturer`
- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`
- `ro.vendor.build.security_patch`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/felica/common.cfg`
- `/product/etc/security/supplemental_security_patches.xml`
- `/product/etc/static_wear_capabilities.xml`
- `/vendor/etc/felica/common.cfg`
- `/vendor/etc/security/supplemental_security_patches.xml`
- `/vendor/etc/static_wear_capabilities.xml`

### ContentProvider URIs

- `content://androidx.car.app.connection`
- `content://androidx.test.services.storage.runfiles/google3/`
- `content://call_log/calls`
- `content://com.android.chrome.beta.icing`
- `content://com.android.chrome.dev.icing`
- `content://com.android.chrome.icing`
- `content://com.android.contacts/aggregation_exceptions`
- `content://com.android.contacts/contacts`
- `content://com.android.contacts/data`
- `content://com.android.contacts/data/emails`
- `content://com.android.contacts/data/phones`
- `content://com.android.contacts/deleted_contacts`
- `content://com.android.contacts/groups`
- `content://com.android.contacts/raw_contact_entities`
- `content://com.android.contacts/raw_contacts`
- `content://com.android.people`
- `content://com.android.people/directories`
- `content://com.android.people/persons`
- `content://com.google.android.apps.books/appdatasearch/books`
- `content://com.google.android.apps.messaging.shared.datamodel.BugleContentProvider/appdatasearch/messagesCorpus`
- `content://com.google.android.apps.messaging.shared.datamodel.BugleContentProvider/appdatasearch/participantsCorpus`
- `content://com.google.android.apps.messaging.shared.datamodel.BugleContentProvider/appdatasearch/partsCorpus`
- `content://com.google.android.apps.messaging/conversations/`
- `content://com.google.android.apps.messaging/participants/`
- `content://com.google.android.apps.nbu.files.googleguide.GoogleGuideContentProvider/accept_tos`
- `content://com.google.android.apps.nbu.files.googleguide.GoogleGuideContentProvider/initialize`
- `content://com.google.android.apps.nbu.files.googleguide.GoogleGuideContentProvider/is_initialized`
- `content://com.google.android.flipendo.api/get_flipendo_state`
- `content://com.google.android.gms.chimera/api/`
- `content://com.google.android.gms.chromesync.sync.ChimeraSyncReceiverService`

### Framework / Broadcast Actions

- `android.intent.action.`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CAMERA_BUTTON`
- `android.intent.action.CARRIER_SETUP`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLEARCUT_BOOT_COMPLETED`
- `android.intent.action.CLEARCUT_LOCKED_BOOT_COMPLETED`
- `android.intent.action.CLEARCUT_MODULE_UPDATE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOCK_ACTIVE`
- `android.intent.action.DOCK_EVENT`
- `android.intent.action.DOCK_IDLE`
- `android.intent.action.DOMAINS_NEED_VERIFICATION`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DREAMING_STARTED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`44`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libAppDataSearch.so` | `1.71 MB` |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.0 KB` |
| `lib/arm64-v8a/libashmem_utils_jni.so` | `34.9 KB` |
| `lib/arm64-v8a/libbarhopper_qr_only_jni.so` | `180.1 KB` |
| `lib/arm64-v8a/libbetocore.so` | `6.02 MB` |
| `lib/arm64-v8a/libbluestar_jni_android.so` | `444.4 KB` |
| `lib/arm64-v8a/libbrotli_native.so` | `1.03 MB` |
| `lib/arm64-v8a/libchre_jni.so` | `316.3 KB` |
| `lib/arm64-v8a/libchreap_ar_airplane_napp.so` | `34.7 KB` |
| `lib/arm64-v8a/libconscrypt_gmscore_jni.so` | `1.06 MB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `9.4 KB` |
| `lib/arm64-v8a/libframesequence.so` | `277.4 KB` |
| `lib/arm64-v8a/libgeller_jni_lite_lib.so` | `895.5 KB` |
| `lib/arm64-v8a/libgmscore.so` | `267.9 KB` |
| `lib/arm64-v8a/libgoogle-ocrclient-v3.so` | `132.2 KB` |
| `lib/arm64-v8a/libgraphics-core.so` | `71.7 KB` |
| `lib/arm64-v8a/libinertial-anchor-jni.so` | `679.8 KB` |
| `lib/arm64-v8a/libink.so` | `1.29 MB` |
| `lib/arm64-v8a/libisolation_mgr_jni.so` | `117.0 KB` |
| `lib/arm64-v8a/libjingle_peerconnection_so.so` | `4.42 MB` |
| `lib/arm64-v8a/libjnidispatch.so` | `83.5 KB` |
| `lib/arm64-v8a/libjpeg2k_converter.so` | `197.4 KB` |
| `lib/arm64-v8a/libldt_np_jni.so` | `526.6 KB` |
| `lib/arm64-v8a/libleveldbjni.so` | `626.8 KB` |
| `lib/arm64-v8a/libmedia3EffectJNI.so` | `18.6 KB` |
| `lib/arm64-v8a/libodlh_jni_wasm.so` | `1.86 MB` |
| `lib/arm64-v8a/libodlh_proxy_jni.so` | `267.8 KB` |
| `lib/arm64-v8a/libodlh_stub_jni.so` | `18.2 KB` |
| `lib/arm64-v8a/libopenscreen_jni.so` | `1.57 MB` |
| `lib/arm64-v8a/libpqrnn_jni_gms_client.so` | `611.3 KB` |
| `lib/arm64-v8a/libsemanticlocation_inference_jni.so` | `1.81 MB` |
| `lib/arm64-v8a/libtensorflowlite_jni.so` | `863.4 KB` |
| `lib/arm64-v8a/libtensorflowlite_jni_gms_client.so` | `514.2 KB` |
| `lib/arm64-v8a/libukey2_jni.so` | `424.5 KB` |
| `lib/arm64-v8a/libvcdiffjni.so` | `367.4 KB` |
| `lib/arm64-v8a/libwearable-selector.so` | `51.6 KB` |
| `lib/arm64-v8a/libzk.so` | `262.7 KB` |
| `lib/arm64-v8a/libzwrapper.so` | `50.5 KB` |
| `lib/armeabi-v7a/libandroidx.graphics.path.so` | `8.1 KB` |
| `lib/armeabi-v7a/libconscrypt_gmscore_jni.so` | `715.7 KB` |
| `lib/armeabi-v7a/libdatastore_shared_counter.so` | `5.6 KB` |
| `lib/armeabi-v7a/libgraphics-core.so` | `44.9 KB` |
| `lib/armeabi-v7a/libjnidispatch.so` | `58.2 KB` |
| `lib/armeabi-v7a/libzwrapper.so` | `29.7 KB` |

### Bundled Assets (`797` total, top 40 shown)

- `assets/Activities.pb` (`81.8 KB`)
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

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

