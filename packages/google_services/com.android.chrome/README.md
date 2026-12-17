> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`6,152` classes, `27,496` methods, `6` native libs)

# `com.android.chrome`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Chrome integration on Android 14.

- **Package Identifier**: `com.android.chrome`
- **Application UID / AppID**: `10176`
- **Installation Path**: `/data/app/~~nBFoRMMkp7wL18-zfkS4mQ==/com.android.chrome-PS1zdvliK94R5wXyIRM2XQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `160.0.8195.35` (`819503514`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE ISOLATED_SPLIT_LOADING PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.ar.core`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `23` | `Exported/Internal UI` |
| **Services** | `11` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- androidx.media3.session.BluetoothValidationActivity
- com.google.android.apps.chrome.IntentDispatcher
- com.google.android.apps.chrome.Main
- org.chromium.chrome.browser.AutofillOptionsLauncher
- org.chromium.chrome.browser.ChromeTabbedActivity
- org.chromium.chrome.browser.ChromeTabbedActivity2
- org.chromium.chrome.browser.browserservices.ManageTrustedWebActivityDataActivity
- org.chromium.chrome.browser.customtabs.CustomTabActivity
- org.chromium.chrome.browser.customtabs.TranslucentCustomTabActivity
- org.chromium.chrome.browser.devtools.DevToolsActivity
- org.chromium.chrome.browser.document.PdfLauncherActivityAlias
- org.chromium.chrome.browser.dragdrop.DragAndDropLauncherActivity
- org.chromium.chrome.browser.incognito.IncognitoTabLauncher
- org.chromium.chrome.browser.media.AudioLauncherActivity
- org.chromium.chrome.browser.media.MediaLauncherActivity
... and 8 more activities.
```

### Background & IPC Services
```
- com.google.android.apps.chrome.browser.media.ChromeAppContentProjectionService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
- com.google.firebase.messaging.FirebaseMessagingService
- org.chromium.chrome.browser.customtabs.CustomTabsConnectionService
- org.chromium.chrome.browser.media.ui.ChromeMediaNotificationControllerServices$CastListenerService
- org.chromium.chrome.browser.media.ui.ChromeMediaNotificationControllerServices$PlaybackListenerService
- org.chromium.chrome.browser.media.ui.ChromeMediaNotificationControllerServices$PresentationListenerService
- org.chromium.chrome.browser.services.gcm.ChromeGcmListenerService
- org.chromium.chrome.browser.usage_stats.UsageStatsBrowserServiceProvider
- org.chromium.components.payments.GooglePayDataCallbacksService
- org.chromium.components.payments.PaymentDetailsUpdateService
```

### Broadcast Receivers
```
- com.google.android.apps.chrome.appwidget.bookmarks.BookmarkThumbnailWidgetProvider
- com.google.android.apps.chrome.rlz.RevenueStatsConfigurationUpdateReceiver
- com.google.android.apps.chrome.search_engines.SearchEngineChoiceNotificationReceiver
- com.google.android.apps.chrome.webapps.WebApkInstallStatusReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.no.real.class.needed.receiver
- org.chromium.chrome.browser.actor.notifications.ActorBroadcastReceiver
- org.chromium.chrome.browser.browserservices.InstalledWebappBroadcastReceiver
- org.chromium.chrome.browser.notifications.NotificationServiceImpl$Receiver
- org.chromium.chrome.browser.notifications.channels.LocaleChangedBroadcastReceiver
- org.chromium.chrome.browser.notifications.permissions.NotificationPermissionChangeReceiver
- org.chromium.chrome.browser.quickactionsearchwidget.QuickActionSearchWidgetProvider$QuickActionSearchWidgetProviderDino
- org.chromium.chrome.browser.quickactionsearchwidget.QuickActionSearchWidgetProvider$QuickActionSearchWidgetProviderSearch
- org.chromium.chrome.browser.safe_browsing.PasswordProtectionBroadcastReceiver
- org.chromium.chrome.browser.searchwidget.SearchWidgetProvider
... and 1 more receivers.
```

### Content Providers
```
- com.google.android.apps.chrome.IntentDispatcher
- com.google.android.apps.chrome.Main
- org.chromium.chrome.browser.autofill.AutofillThirdPartyModeContentProvider
- org.chromium.chrome.browser.download.DownloadFileProvider
- org.chromium.chrome.browser.pdf.PdfContentProvider
- org.chromium.chrome.browser.provider.ChromeBrowserProvider
- org.chromium.chrome.browser.provider.PageContentProvider
- org.chromium.chrome.browser.screenshotprovider.ScreenshotContentProvider
- org.chromium.chrome.browser.util.ChromeFileProvider
- org.chromium.ui.base.ClipboardTextDataProvider
- org.chromium.ui.dragdrop.DropDataContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.chrome.permission.CHILD_SERVICE` | `signature` |
| `com.android.chrome.permission.READ_WRITE_BOOKMARK_FOLDERS` | `signature|privileged` |
| `com.android.chrome.TOS_ACKED` | `signature|privileged` |
| `com.android.chrome.permission.C2D_MESSAGE` | `signature` |
| `com.android.chrome.permission.DEBUG` | `signature` |
| `com.android.chrome.permission.SHOW_COMPLIANCE_SCREEN` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ACCESS_FINE_LOCATION: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.CAMERA: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_ADVERTISE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- org.chromium.chrome.browser.media.MediaLauncherActivity
- org.chromium.chrome.browser.media.AudioLauncherActivity
... and 5 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`, `android.car`, `androidx.window.extensions`, `android.ext.adservices`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.chrome
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.chrome
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~nBFoRMMkp7wL18-zfkS4mQ==/com.android.chrome-PS1zdvliK94R5wXyIRM2XQ==/base.apk .` and decompile using `jadx -d out com.android.chrome.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.chrome` or shared UID `10176`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s chrome:V`
