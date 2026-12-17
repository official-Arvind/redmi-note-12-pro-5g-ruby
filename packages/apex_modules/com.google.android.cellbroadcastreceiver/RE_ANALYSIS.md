# Deep Reverse Engineering Analysis: `com.google.android.cellbroadcastreceiver`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.cellbroadcastreceiver` |
| **Label** | `Wireless emergency alerts` |
| **APK Path** | `/apex/com.android.cellbroadcast/priv-app/GoogleCellBroadcastApp@351511000/GoogleCellBroadcastApp.apk` |
| **APK Size** | `18.00 MB` (`18,876,687` bytes) |
| **SHA-256** | `c7e2cecf0da817a37ab60fa140ab0da76c6ff0c1d613698f99da78bd08db4932` |
| **Version** | `R-initial` (code `300000000`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,711` | **Methods**: `32,594` | **Fields**: `13,732` | **Strings**: `32,235`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `752` |
| `androidx.appcompat.widget` | `205` |
| `androidx.fragment.app` | `131` |
| `androidx.core.view` | `128` |
| `com.google.protobuf` | `124` |
| `androidx.transition` | `122` |
| `androidx.recyclerview.widget` | `113` |
| `com.android.cellbroadcastreceiver` | `109` |
| `kotlinx.coroutines` | `92` |
| `androidx.lifecycle` | `84` |
| `androidx.preference` | `80` |
| `androidx.activity` | `59` |
| `androidx.appcompat.app` | `57` |
| `androidx.emoji2.text` | `57` |
| `androidx.constraintlayout.motion.utils` | `48` |
| `androidx.constraintlayout.motion.widget` | `46` |
| `kotlinx.coroutines.internal` | `46` |
| `kotlin.collections` | `45` |
| `androidx.constraintlayout.core.widgets` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.graphics.shapes` | `39` |
| `androidx.dynamicanimation.animation` | `35` |
| `android.support.v4.media` | `34` |
| `androidx.core.widget` | `34` |
| `androidx.constraintlayout.widget` | `34` |
| `androidx.window.layout.adapter` | `33` |
| `kotlinx.coroutines.channels` | `33` |
| `androidx.window.layout` | `31` |
| `com.android.settingslib.widget` | `30` |
| `androidx.profileinstaller` | `29` |
| `androidx.collection` | `28` |
| `androidx.viewpager2.widget` | `27` |
| `androidx.core.provider` | `26` |
| `kotlinx.coroutines.flow` | `26` |
| `androidx.constraintlayout.core.motion` | `24` |

### AIDL / Binder IPC Stubs

- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `4` | **Receivers**: `3` | **Providers**: `3`
- **Uses Permissions**: `27` | **Custom Permissions**: `1` | **Shared Libraries**: `2`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastreceiver.CellBroadcastListActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.cellbroadcastreceiver.CellBroadcastListLauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `android.intent.category.DEFAULT` |
| `com.android.cellbroadcastreceiver.CellBroadcastSettings` | `true` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastAlertDialog` | `false` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastOptOutActivity` | `false` | — |

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastreceiver.CellBroadcastAlertAudio` | `false` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastAlertService` | `false` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastConfigService` | `false` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastAlertReminder` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastreceiver.CellBroadcastReceiver` | `true` | `android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED`, `android.telephony.action.CARRIER_CONFIG_CHANGED`, `android.provider.action.SMS_EMERGENCY_CB_RECEIVED` |
| `com.android.cellbroadcastreceiver.CellBroadcastInternalReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastreceiver.CellBroadcastContentProvider` | `true` | — |
| `com.android.cellbroadcastreceiver.CellBroadcastSearchIndexableProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.cellbroadcastreceiver.module.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://cellbroadcasts`
- `content://cellbroadcasts-app/`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.SERVICE_STATE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`78.5 KB`)

### `res/xml/` Configuration Files (`4`)

- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/preferences.xml` (`4576` B)
- `res/xml/settingslib_button_shape_state_list.xml` (`748` B)
- `res/xml/watch_preferences.xml` (`4000` B)

