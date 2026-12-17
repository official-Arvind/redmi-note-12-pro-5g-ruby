> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`67,751` classes, `406,005` methods, `0` native libs)

# `com.android.vending`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

Google Play Store client handling digital rights management, app distribution, and in-app billing.

- **Package Identifier**: `com.android.vending`
- **Application UID / AppID**: `10156`
- **Installation Path**: `/data/app/~~UaPRXCzCLu0d5Myy15OBqQ==/com.android.vending-jUeOdPYpWlzlszwp5DCaZA==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `54.9.12-34 [0] [PR] 1037628243` (`85491240`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.vending, com.google.android.apps.maps`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `36` | `Exported/Internal UI` |
| **Services** | `59` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `54` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .AssetBrowserActivity
- com.google.android.finsky.activities.InlineAppDetailsDialog
- com.google.android.finsky.activities.MainActivity
- com.google.android.finsky.activities.MarketDeepLinkHandlerActivity
- com.google.android.finsky.activities.ShowAppInfoActivity
- com.google.android.finsky.applaunch.LaunchAppDeepLinkActivity
- com.google.android.finsky.billing.acquire.LockToPortraitUiBuilderHostActivity
- com.google.android.finsky.billing.acquire.SheetUiBuilderHostActivity
- com.google.android.finsky.billing.billingaccount.redirect.BillingAccountRedirectActivity
- com.google.android.finsky.billing.biometricsconsentactivity.BiometricsConsentActivity
- com.google.android.finsky.billing.lightpurchase.LightPurchaseFlowActivity
- com.google.android.finsky.contentfilterui.ContentFiltersActivity3
- com.google.android.finsky.family.management.FamilyMemberSettingsActivity
- com.google.android.finsky.family.setup.FamilySetupActivity
- com.google.android.finsky.hibernation.impl.UnhibernateActivity
... and 21 more activities.
```

### Background & IPC Services
```
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.finsky.ageverification.service.AgeSignalsService
- com.google.android.finsky.appcontentservice.engage.AppEngageService
- com.google.android.finsky.appcontentservice.engage.AppEngageServiceV2
- com.google.android.finsky.appdiscoveryservice.AppDiscoveryService
- com.google.android.finsky.apperrors.PlayAppErrorsService
- com.google.android.finsky.assetmoduleservice.AssetModuleService
- com.google.android.finsky.billing.iab.InAppBillingService
- com.google.android.finsky.billing.legacyservice.BillingAccountService
- com.google.android.finsky.billing.service.BillingService
- com.google.android.finsky.contentfilterui.ContentFiltersService
- com.google.android.finsky.crossdevicepromptservice.CrossDevicePromptService
- com.google.android.finsky.dataloader.PhoneskyDataLoaderService
- com.google.android.finsky.dataloader.ProductionDataLoaderService
- com.google.android.finsky.dataprojectionapiservice.DataProjectionApiService
... and 44 more services.
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.finsky.accounts.impl.AccountsChangedReceiver
- com.google.android.finsky.appcontentservice.engage.broadcastreceiver.EngagePackageActionReceiver
- com.google.android.finsky.appdoctor.PhoneskyAppDoctorReceiver
- com.google.android.finsky.appswidgetmanager.impl.AppWidgetPinnedReceiver
- com.google.android.finsky.billing.common.ShareSheetResultReceiver
- com.google.android.finsky.boothandler.BootCompletedReceiver
- com.google.android.finsky.devicemanagement.backgroundreceiver.DeviceManagementReceiver
- com.google.android.finsky.devicemanagement.quicklaunchreceiver.DeviceManagementReceiver
- com.google.android.finsky.devicemanagement.receiver.DeviceManagementReceiver
- com.google.android.finsky.downloadservice.DownloadNotificationActionReceiver
- com.google.android.finsky.downloadservice.DownloadRetryActionReceiver
- com.google.android.finsky.downloadserviceclient.DownloadServiceBackgroundReceiver
... and 39 more receivers.
```

### Content Providers
```
- com.google.android.finsky.activities.MarketDeepLinkHandlerActivity
- com.google.android.finsky.addtohomescreen.AddToHomeScreenSettingProvider
- com.google.android.finsky.developersettingsscreen.settings.playdebugtrace.provider.PlayDebugTraceContentProvider
- com.google.android.finsky.dumpsys.backgroundimpl.BackgroundDumpsysContentProvider
- com.google.android.finsky.dumpsys.mainimpl.MainDumpsysContentProvider
- com.google.android.finsky.fileprovider.FinskyFileProvider
- com.google.android.finsky.searchsuggestions.RecentSuggestionsProvider
- com.google.android.finsky.securityhub.SecurityHubContentProvider
- com.google.android.finsky.setup.p2p.CachedPackageContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.vending.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.android.vending.appdiscoveryservice.permission.ACCESS_APP_DISCOVERY_SERVICE` | `normal` |
| `com.android.vending.CHECK_LICENSE` | `normal|instant` |
| `com.android.vending.BILLING` | `normal|instant` |
| `com.android.vending.permission.C2D_MESSAGE` | `signature` |
| `com.android.vending.billing.IN_APP_NOTIFY.permission.C2D_MESSAGE` | `signature` |
| `com.android.vending.billing.BILLING_ACCOUNT_SERVICE` | `signature|privileged` |
| `com.android.vending.billing.ADD_CREDIT_CARD` | `signature|privileged` |
| `com.android.vending.BIOAUTH_CONSENT` | `signature|privileged` |
| `com.android.vending.TOS_ACKED` | `signature|privileged` |
| `com.google.android.finsky.permission.DSE` | `normal` |
| `com.android.vending.setup.PLAY_SETUP_SERVICE` | `normal` |
| `com.google.android.finsky.permission.GEARHEAD_SERVICE` | `signature|privileged` |
| `com.google.android.vending.verifier.ACCESS_VERIFIER` | `signature` |
| `com.google.android.finsky.permission.INSTANT_APP_STATE` | `signature` |
| `com.google.android.finsky.permission.ACCESS_INSTANT_APP_NOTIFICATION_ENFORCEMENT` | `signature` |
| `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE` | `normal` |
| `com.google.android.finsky.permission.INTERNAL_BROADCAST` | `signature` |
| `com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST` | `signature` |
| `com.google.android.finsky.permission.DCK_BROADCAST` | `signature` |
| *... and 3 more* | *...* |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.NEARBY_WIFI_DEVICES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.RECEIVE_SMS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.SEND_SMS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.BLUETOOTH_ADVERTISE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
... and 27 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `vendor.google.libraries.desktop.serviceability`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: Google Mobile Services framework. Removing breaks Play Store and push notifications.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.vending
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.vending
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~UaPRXCzCLu0d5Myy15OBqQ==/com.android.vending-jUeOdPYpWlzlszwp5DCaZA==/base.apk .` and decompile using `jadx -d out com.android.vending.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.vending` or shared UID `10156`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s vending:V`
