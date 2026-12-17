> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`225,738` classes, `982,894` methods, `44` native libs)

# `com.google.android.gms`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

Google Play Services core framework providing Google account sync, Firebase push, Location Services, and Play Integrity APIs.

- **Package Identifier**: `com.google.android.gms`
- **Application UID / AppID**: `10144`
- **Shared User Setting**: `SharedUserSetting{8949b67 com.google.uid.shared/10144}`
- **Installation Path**: `/data/app/~~pW5xWf_AOjXe_LFOPdoavQ==/com.google.android.gms--ggvAy1R9roRFzr0X1l3DA==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `26.49.65 (190400-1044527986)` (`264965029`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS ISOLATED_SPLIT_LOADING PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.vending, com.google.android.apps.adm, com.google.android.apps.safetyhub, com.google.android.apps.maps, com.google.android.gms.tflite_dynamite, com.google.commerce.tapandpay.dev, com.google.android.apps.walletnfcrel, com.google.android.apps.nbu.paisa.user...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `444` | `Exported/Internal UI` |
| **Services** | `280` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `58` | `System Event Listeners` |
| **Content Providers** | `48` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .accessibility.deeplinks.ui.DeepLinkTrampolineActivity
- .accountsettings.ui.AccountDetailsActivity
- .accountsettings.ui.AccountPreferencesActivity
- .accountsettings.ui.PrivacyHubActivityControlsActivity
- .accountsettings.ui.SafetyCenterActivityControlsActivity
- .accountsettings.ui.SearchEntryPointActivity
- .accountsettings.ui.SettingsLoaderActivity
- .accountsettings.ui.ZeroPartyEntryPointActivity
- .actionlearner.debug.ui.LiaDebugActivity
- .actionlearner.settings.ui.LiaSettingsActivity
- .actionlearner.settings.ui.LiaTransparentActivity
- .adid.settings.AdsSettingsActivity
- .adsidentity.enrollment.ux.containers.AdServicesEnrollmentActivity
- .adsidentity.settings.AdsIdentityIaSettingsActivity
- .adsidentity.settings.AdsIdentitySettingsActivity
... and 429 more activities.
```

### Background & IPC Services
```
- .accountsettings.service.PurgeScreenDataService
- .adid.service.AdIdProviderService
- .ads.AdRequestBrokerService
- .ads.cache.CacheBrokerService
- .ads.identifier.service.AdvertisingIdNotificationService
- .ads.identifier.service.AdvertisingIdService
- .ads.jams.NegotiationService
- .ads.measurement.GmpConversionTrackingBrokerService
- .ads.social.GcmSchedulerWakeupService
- .appinvite.service.AppInviteService
- .appset.service.AppSetIdProviderService
- .audit.upload.AuditGcmTaskService
- .auth.account.authenticator.GoogleAccountAuthenticatorService
- .auth.account.authenticator.WorkAccountAuthenticatorService
- .auth.account.be.accountstate.GcmTaskService
... and 265 more services.
```

### Broadcast Receivers
```
- .ads.config.FlagsReceiver
- .app.receiver.GetRestrictionsReceiver
- .auth.aang.impl.frp.FrpExternalReceiver
- .auth.account.authenticator.WorkAccountAuthenticatorInitializerReceiver
- .auth.account.be.accountstate.LoginAccountsChangedWakefulBroadcastReceiver
- .auth.account.data.WorkAccountStoreReceiver
- .auth.account.device.DeviceAccountDeletionReceiver
- .auth.authzen.cryptauth.DialerSecretCodeReceiver
- .auth.managed.admin.DeviceAdminReceiver
- .auth.setup.devicesignals.LockScreenReceiver
- .auth.uiflows.addaccount.setupwizard.SetupWizardPreferencesClearingReceiver
- .backup.GmsBackupStatusChangeReceiver
- .checkin.CheckinServiceImposeReceiver
- .checkin.CheckinServiceSecretCodeReceiver
- .checkin.CheckinServiceTriggerReceiver
... and 43 more receivers.
```

### Content Providers
```
- .accountsettings.content.SettingsSearchContentProvider
- .app.search.GmsSearchIndexablesProvider
- .auth.account.be.accountstate.AccountStateContentProvider
- .auth.account.be.accountstate.CredentialStateContentProvider
- .auth.account.be.legacy.AccountContentProvider
- .auth.proximity.multidevice.SettingsContentProvider
- .chimera.GmsBrokerContentProvider
- .chimera.PersistentBrokerContentProvider
- .chimera.UiBrokerContentProvider
- .chimera.container.GmsModuleProvider
- .chimera.container.router.GmsComponentRouterProvider
- .chimera.container.router.PersistentComponentRouterProvider
- .chimera.container.router.RemappingComponentRouterProvider
- .chimera.container.router.SingletonComponentRouterProvider
- .chimera.test.EmptyProvider
- .chromesync.sync.SyncContentProvider
- .common.app.GmsFileProvider
- .common.appdoctor.AppDoctorProvider
- .core.providersettings.GoogleSettingsProvider
- .drivingmode.DrivingModeProvider
- .findmydevice.spot.localstorage.DebugStateProvider
- .fitness.sync.FitnessContentProvider
- .fonts.provider.FontsProvider
- .games.chimera.GamesContentProviderProxy
- .games.provider.NotificationStubContentProvider
- .gservices.provider.GservicesProvider
- .icing.indexapi.IndexApiContentProvider
- .icing.proxy.AppsContentProvider
- .icing.proxy.InternalIcingCorporaProvider
- .instantapps.routing.InstantAppsContentProvider
- .location.settings.LocationSESettingContentProvider
- .nearby.discovery.fastpair.slice.FastPairContextualCardProvider
- .nearby.discovery.fastpair.slice.FastPairSliceProvider
- .nearby.sharing.SharingSliceProvider
- .people.service.PeopleContentProvider
- .people.service.galprovider.PeopleGalProvider
- .phenotype.provider.ConfigurationProvider
- .security.provider.SecurityProvider
- .subscribedfeeds.GmsSubscribedFeedsProvider
- .thunderbird.config.EmergencyConfigContentProvider
- .thunderbird.settings.ThunderbirdSettingsContentProvider
- .trustagent.activeunlock.primary.settings.ActiveUnlockSettingsTileContentProvider
- .update.OtaSuggestionSummaryProvider
- .wallet.setupwizard.PaymentsSetupWizardSuggestionStateProvider
- androidx.credentials.providerevents.playservices.ImportExportFileProvider
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- androidx.startup.InitializationProvider
- com.google.android.location.reporting.service.utils.ReportingContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.gms.permission.INTERNAL_BROADCAST` | `signature` |
| `com.google.android.gms.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.google.android.gms.common.internal.SHARED_PREFERENCES_PERMISSION` | `signature` |
| `com.google.android.gms.permission.ACCESS_MULTIPACKAGE_COMPONENT` | `signature` |
| `com.google.android.gms.permission.CHECKIN_NOW` | `signature` |
| `com.google.android.gms.games.permission.NOTIFY_GAME_EVENT` | `signature` |
| `com.google.android.gms.permission.AD_ID_NOTIFICATION` | `normal` |
| `com.google.android.gms.permission.AD_ID` | `normal` |
| `com.google.android.gms.auth.permission.GOOGLE_ACCOUNT_CHANGE` | `signature` |
| `com.google.android.gms.auth.permission.POST_SIGN_IN_ACCOUNT` | `signature` |
| `com.google.android.gms.auth.permission.FACE_UNLOCK` | `signature` |
| `com.google.android.gms.permission.GRANT_WALLPAPER_PERMISSIONS` | `signature` |
| `com.google.android.gms.trustagent.permission.TRUSTAGENT_STATE` | `signature` |
| `com.google.android.gms.auth.cryptauth.permission.CABLEV2_SERVER_LINK` | `signature` |
| `com.google.android.gms.permission.REQUEST_SCREEN_LOCK_COMPLEXITY` | `normal` |
| `com.google.android.gms.chromesync.permission.CONTENT_PROVIDER_ACCESS` | `signature` |
| `com.google.android.gms.chromesync.permission.METADATA_UPDATED` | `signature` |
| `com.google.android.gms.trustagent.framework.model.DATA_ACCESS` | `signature` |
| `com.google.android.gms.trustagent.framework.model.DATA_CHANGE_NOTIFICATION` | `signature` |
| `com.google.android.gms.fraudprotect.permission.CALL_VALIDATION_SERVICE` | `signature` |
| *... and 72 more* | *...* |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `android.ext.adservices`, `org.carconnectivity.android.digitalkey.rangingintent`, `org.carconnectivity.android.digitalkey.secureelement`, `org.carconnectivity.android.digitalkey.timesync`, `com.android.location.provider`, `com.android.media.remotedisplay`, `samsung.uwb`, `intelligent_camera_manager`, `wear-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`, `com.google.android.wearable`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `/system/framework/com.android.location.provider.jar`, `/system/framework/com.android.media.remotedisplay.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: Google Mobile Services framework. Removing breaks Play Store and push notifications.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.gms
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.gms
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~pW5xWf_AOjXe_LFOPdoavQ==/com.google.android.gms--ggvAy1R9roRFzr0X1l3DA==/base.apk .` and decompile using `jadx -d out com.google.android.gms.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.gms` or shared UID `10144`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s gms:V`
