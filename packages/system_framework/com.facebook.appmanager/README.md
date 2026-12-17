> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`9,061` classes, `62,932` methods, `9` native libs)

# `com.facebook.appmanager`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Appmanager support services.

- **Package Identifier**: `com.facebook.appmanager`
- **Application UID / AppID**: `10121`
- **Installation Path**: `/data/app/~~oh2Y74jS53lJpXs9fJfGtw==/com.facebook.appmanager-GnOnY10xbeTtLEGtIqAxSQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `141.0.76` (`1115698548`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.appmanager, com.facebook.system, com.facebook.services, com.LogiaGroup.LogiaDeck, com.meta.attribution, com.facebook.stub, com.facebook.katana.stub, com.facebook.lite.stub...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `52` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `12` | `System Event Listeners` |
| **Content Providers** | `18` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity
- com.facebook.oxygen.appmanager.crashmanager.CrashReportManagerActivity
- com.facebook.oxygen.appmanager.thirdpartygateway.GatewayLinkActivity
- com.facebook.oxygen.appmanager.ui.about.AboutActivity
- com.facebook.oxygen.appmanager.ui.appinfo.AppInfoActivity
- com.facebook.oxygen.appmanager.ui.appupdates.ManagedFirstPartyAppsActivity
- com.facebook.oxygen.appmanager.ui.appupdates.SingleAppUpdateSettingsActivity
- com.facebook.oxygen.appmanager.ui.postinstall.PostInstallRedirectActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkAMAActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkAMALoggedOutActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkAMARestrictedActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkActivityV2
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkEmberActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkEmberLoggedOutActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkEmberRestrictedActivity
... and 37 more activities.
```

### Background & IPC Services
```
- com.facebook.secure.packagefinder.PackageFinderService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.facebook.oxygen.appmanager.download.api.android.AndroidDownloadCompleteReceiver
- com.facebook.oxygen.appmanager.download.api.catalyst.CatalystDownloadCompleteReceiver
- com.facebook.oxygen.appmanager.installer.InstallerCrashReceiver
- com.facebook.oxygen.appmanager.phoenix.core.PhoenixTritiumInstallCompleteReceiver
- com.facebook.oxygen.appmanager.sso.FirstPartyAuthEventReceiver
- com.facebook.oxygen.appmanager.ui.notification.PostInstallNotificationReceiver
- com.facebook.oxygen.appmanager.ui.notification.UpdateNotificationActionBroadcastReceiver
- com.facebook.oxygen.appmanager.update.core.TritiumCallbackReceiver
- com.facebook.oxygen.common.boot.OnBootCompleteReceiver
- com.facebook.oxygen.common.packages.event.manifest.ManifestPackageEventReceiver
- com.facebook.oxygen.common.packages.selfupdate.MyPackageUpdatedReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.facebook.oxygen.appmanager.appupdate.AppUpdateAvailabilityCheckProvider
- com.facebook.oxygen.appmanager.configuration.attribution.AttributionProvider
- com.facebook.oxygen.appmanager.devex.ui.about.provider.StubRedirectingProvider
- com.facebook.oxygen.appmanager.deviceinfo.DeviceInfoRedirectingProvider
- com.facebook.oxygen.appmanager.dynamicappsupport.DynamicAppSupportApiProvider
- com.facebook.oxygen.appmanager.experimentation.AppManagerExperimentProvider
- com.facebook.oxygen.appmanager.fdid.OxPhoneIdProvider
- com.facebook.oxygen.appmanager.firstparty.crashreporter.FirstPartyCrashReporterProvider
- com.facebook.oxygen.appmanager.firstparty.settings.FirstPartySettingsProvider
- com.facebook.oxygen.appmanager.installapi.OxInstallApiProvider
- com.facebook.oxygen.appmanager.modules.api.ModulesApiProvider
- com.facebook.oxygen.appmanager.nekodirect.NekoDirectProvider
- com.facebook.oxygen.appmanager.thirdparty.settings.ThirdPartySettingsProvider
- com.facebook.oxygen.appmanager.updateownership.UpdateOwnershipProvider
- com.facebook.oxygen.appmanager.updatesovercellular.UpdatesOverCellularProvider
- com.facebook.oxygen.appmanager.zero.zbd.ZeroBalanceStateProvider
- com.facebook.oxygen.common.downloadmanager.impl.DownloadProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.facebook.appmanager.ACCESS` | `signature` |
| `com.facebook.appmanager.API_ACCESS` | `normal` |
| `com.facebook.appmanager.KNOWN_SIGNED_API_ACCESS` | `signature|knownSigner` |
| `com.facebook.appmanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- disabledComponents:
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkWhatsAppActivity
- com.facebook.oxygen.appmanager.ui.appupdates.SingleAppUpdateSettingsActivity
- com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowTos
- com.facebook.oxygen.appmanager.firstparty.tos.ShouldAcceptTos
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkFB4AActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkVibesRestrictedActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteZeroRatedActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallActivity
- com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowExplicitTos
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteZeroRatedLoggedOutActivity
- com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkWhatsAppRestrictedActivity
- com.facebook.oxygen.appmanager.ui.appupdates.ManagedFirstPartyAppsActivity
... and 64 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.facebook.appmanager
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.facebook.appmanager
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~oh2Y74jS53lJpXs9fJfGtw==/com.facebook.appmanager-GnOnY10xbeTtLEGtIqAxSQ==/base.apk .` and decompile using `jadx -d out com.facebook.appmanager.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.facebook.appmanager` or shared UID `10121`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s appmanager:V`
