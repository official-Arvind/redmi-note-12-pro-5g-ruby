> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,088` classes, `49,138` methods, `0` native libs)

# `com.miui.cloudservice`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Xiaomi Cloud synchronization client for gallery, notes, contacts, messages, and device backup.

- **Package Identifier**: `com.miui.cloudservice`
- **Application UID / AppID**: `10178`
- **Shared User Setting**: `SharedUserSetting{88bb239 com.miui.cloudservice/10178}`
- **Installation Path**: `/product/app/MIUICloudServiceGlobal/MIUICloudServiceGlobal.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.12.0.4.21` (`112000421`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.aicr`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `35` | `Exported/Internal UI` |
| **Services** | `9` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `22` | `System Event Listeners` |
| **Content Providers** | `21` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .alipay.provision.FingerprintListActivity
- .browser.BrowserSyncSettingsActivity
- .calllog.CallLogSyncSettingsActivity
- .contacts.ContactCloudSettings
- .creation.CreationSyncSettingsActivity
- .finddevice.FindDeviceGuideActivity
- .hybrid.ShareLocationHybridActivity
- .hybrid.SignDeductDialogHybridActivity
- .keybag.activate.ActivateKeyBagActivity
- .keybag.autofill.AutoFillSyncSettingsActivity
- .keybag.autofill.AutoFillSyncSettingsRouteActivity
- .keychain.ui.activity.E2EESettingActivity
- .keychain.ui.activity.ExitAccountActivity
- .mms.MmsSyncSettingsActivity
- .servicetermination.GalleryServiceTerminationAnnouncementActivity
... and 20 more activities.
```

### Background & IPC Services
```
- .alipay.provision.HighPrecisePositionService
- .alipay.provision.PasspointService
- .keybag.binder.MiCloudKeyBagService
- .push.FcmPushMessageService
- .state.MiCloudSyncStateService
- .upos.UPOService
- com.google.firebase.messaging.FirebaseMessagingService
- com.micloud.keychain.MiCloudKeyChainService
- com.miui.micloudlockscreen.service.LockScreenUpdateService
```

### Broadcast Receivers
```
- .ProvisionCompletedReceiver
- .alipay.provision.EventReceiver
- .dumplog.DumpCloudFileReceiver
- .finddevice.FindDeviceFactoryCheckReceiver
- .finddevice.FindDeviceGuideNotifcationProvisionCompleteReceiver
- .finddevice.FindDeviceGuideNotificationReceiver
- .keybag.receiver.KeyBagBootCompletedReceiver
- .keybag.receiver.KeyBagErrorReceiver
- .privacy.PrivacyDeniedReceiver
- .push.AlarmReceiver
- .push.PushReceiver
- .servicetermination.GalleryServiceTerminationReceiver
- .stat.StatBroadcastReceiver
- .stat.StatReceiver
- .state.userinfo.CloudSpaceFullCheckReceiver
... and 7 more receivers.
```

### Content Providers
```
- .hybrid.HybridTokenProvider
- .provider.AccountLoginPostStartPagesInfoProvider
- .provider.CTAStateCheckProvider
- .provider.FindDeviceLocateMarkProvider
- .provider.GalleryProxySecurityDeviceCredentialProvider
- .provider.LazyFileProvider
- .provider.LoginPageProvider
- .provider.LogoutPageProvider
- .provider.MasterAppKeyProvider
- .provider.MiCloudMemberInfoProvider
- .provider.MiCloudProvider
- .provider.SettingsSearchProvider
- .provider.SettingsSnackBarProvider
- .push.SyncTagCacheProvider
- .stat.StatProvider
- .sync.SyncLogProvider
- .sync.SyncSettingStatusProvider
- androidx.core.content.FileProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- miui.cloud.common.DumpFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.permission.TOGGLE_FIND_DEVICE` | `normal` |
| `com.xiaomi.permission.SYNC_TAG_DATA` | `signature|privileged` |
| `com.xiaomi.permission.MICLOUD_STATUS_INFO_CHANGED` | `signature|privileged` |
| `com.miui.cloudservice.permission.MICLOUD_STATUS_SERVICE` | `signature|privileged` |
| `miui.cloud.finddevice.AccessFindDevice` | `signature|privileged` |
| `miui.cloud.finddevice.ManageFindDevice` | `signature|privileged` |
| `com.miui.cloudservice.permission.PROVISION_ACCESS_SYNC_STATUS` | `signature|privileged` |
| `com.miui.cloudservice.permission.RECEIVING_STATS` | `signature|privileged` |
| `miui.cloud.cloudserive.permission.SECURITY_DEVICE_CREDENTIAL` | `signature|privileged` |
| `com.xiaomi.permission.USE_KEYBAG` | `signature|privileged` |
| `com.miui.cloudserive.permission.USE_KEYCHAIN` | `signature|privileged` |
| `com.miui.cloudservice.lockScreen.permission.LOCKSCREEN_UPDATE_SERVICE` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.cloudservice
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.cloudservice
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUICloudServiceGlobal/MIUICloudServiceGlobal.apk .` and decompile using `jadx -d out com.miui.cloudservice.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.cloudservice` or shared UID `10178`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s cloudservice:V`
