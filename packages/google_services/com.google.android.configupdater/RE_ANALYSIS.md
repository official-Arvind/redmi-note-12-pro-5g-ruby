# Deep Reverse Engineering Analysis: `com.google.android.configupdater`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.configupdater` |
| **Label** | `ConfigUpdater` |
| **APK Path** | `/product/priv-app/ConfigUpdater/ConfigUpdater.apk` |
| **APK Size** | `1.09 MB` (`1,141,983` bytes) |
| **SHA-256** | `d70893b44e116f6d7208ed413876af0299ceff265c0f06889d56120433201ae6` |
| **Version** | `14-11896256` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,009` | **Methods**: `5,726` | **Fields**: `2,405` | **Strings**: `7,964`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `272` |
| `androidx.fragment.app` | `119` |
| `com.google.android.configupdater` | `74` |
| `androidx.lifecycle` | `73` |
| `android.support.v4.media` | `47` |
| `kotlin.collections` | `38` |
| `androidx.core.app` | `36` |
| `androidx.activity` | `35` |
| `androidx.core.view` | `33` |
| `androidx.profileinstaller` | `30` |
| `kotlin.jvm.functions` | `23` |
| `kotlin.text` | `15` |
| `androidx.collection` | `14` |
| `androidx.fragment.app.strictmode` | `13` |
| `androidx.savedstate` | `13` |
| `androidx.concurrent.futures` | `12` |
| `androidx.activity.result` | `10` |
| `androidx.core.os` | `10` |
| `kotlin` | `10` |
| `kotlin.jvm.internal` | `10` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.arch.core.internal` | `8` |
| `androidx.core.content` | `8` |
| `androidx.lifecycle.viewmodel` | `8` |
| `kotlin.ranges` | `8` |
| `androidx.arch.core.executor` | `7` |
| `androidx.versionedparcelable` | `7` |
| `androidx.core.graphics.drawable` | `6` |
| `androidx.activity.result.contract` | `5` |
| `androidx.loader.app` | `5` |
| `androidx.startup` | `5` |
| `androidx.core.util` | `4` |
| `com.google.android.gsf` | `4` |
| `kotlinx.coroutines` | `4` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `2` | **Receivers**: `16` | **Providers**: `2`
- **Uses Permissions**: `7` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.configupdater.MainJobService` | `true` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |

### Broadcast Receivers (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.configupdater.MainReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.configupdater.CertPin.CertPinUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.IntentFirewall.IntentFirewallUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.SmsShortCodes.SmsShortCodesUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.NetworkWatchlist.NetworkWatchlistUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.ApnDb.ApnDbUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.CarrierProvisioningUrls.CarrierProvisioningUrlsUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.CTLogs.CTLogsUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.LangId.LangIdUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.SmartSelection.SmartSelectionUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.ConversationActions.ConversationActionsUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.CarrierId.CarrierIdUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.EmergencyNumberDb.EmergencyNumberDbUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.TelephonyConfigUpdate.TelephonyConfigUpdateRequestReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.google.android.configupdater.PhenotypeBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `androidx.legacy.v4.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.UPDATE_CARRIER_PROVISIONING_URLS`
- `android.intent.action.UPDATE_CONVERSATION_ACTIONS`
- `android.intent.action.UPDATE_CT_LOGS`
- `android.intent.action.UPDATE_INTENT_FIREWALL`
- `android.intent.action.UPDATE_LANG_ID`
- `android.intent.action.UPDATE_NETWORK_WATCHLIST`
- `android.intent.action.UPDATE_PINS`
- `android.intent.action.UPDATE_SMART_SELECTION`
- `android.intent.action.UPDATE_SMS_SHORT_CODES`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/com_google_android_configupdater_phenotype.xml` (`500` B)
- `res/xml/filepaths.xml` (`288` B)

