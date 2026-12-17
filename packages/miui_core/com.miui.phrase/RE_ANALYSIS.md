# Deep Reverse Engineering Analysis: `com.miui.phrase`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.phrase` |
| **Label** | `Clipboard and frequent phrases` |
| **APK Path** | `/product/app/MIUIFrequentPhrase/MIUIFrequentPhrase.apk` |
| **APK Size** | `6.05 MB` (`6,348,868` bytes) |
| **SHA-256** | `6f5d79f6de3ce5f126e15c82c4d36900c81f8a3af95abbeda0bbb5f2c78acba4` |
| **Version** | `4.0.9` (code `10109`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,001` | **Methods**: `20,575` | **Fields**: `10,253` | **Strings**: `17,382`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.recyclerview.widget` | `122` |
| `com.miui.inputmethod` | `111` |
| `i1` | `79` |
| `i` | `77` |
| `androidx.appcompat.widget` | `73` |
| `g0` | `73` |
| `miuix.appcompat.internal.app` | `73` |
| `miuix.appcompat.app` | `64` |
| `androidx.fragment.app` | `63` |
| `e1` | `54` |
| `miuix.animation.controller` | `54` |
| `l1` | `49` |
| `e6` | `48` |
| `miuix.animation.internal` | `47` |
| `androidx.lifecycle` | `46` |
| `miuix.animation` | `44` |
| `miuix.appcompat.internal.view` | `44` |
| `d` | `42` |
| `l6` | `40` |
| `miuix.animation.property` | `37` |
| `miuix.animation.utils` | `34` |
| `miuix.pickerwidget.widget` | `34` |
| `q6` | `33` |
| `miuix.animation.physics` | `32` |
| `androidx.appcompat.view.menu` | `31` |
| `miuix.animation.easing` | `31` |
| `com.bumptech.glide.load` | `30` |
| `com.miui.phrase` | `30` |
| `com.bumptech.glide.manager` | `28` |
| `miuix.animation.function` | `28` |
| `miuix.animation.motion` | `27` |
| `com.bumptech.glide` | `25` |
| `j4` | `22` |
| `a5` | `21` |
| `g1` | `21` |

### AIDL / Binder IPC Stubs

- `android.os.IRemoteCallback$Stub`
- `android.os.IRemoteCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `2` | **Receivers**: `3` | **Providers**: `4`
- **Uses Permissions**: `21` | **Custom Permissions**: `2` | **Shared Libraries**: `4`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.AddClipboardAlertDialogActivity` | `true` | — |
| `com.miui.phrase.AddPhraseActivity` | `true` | — |
| `com.miui.phrase.PhraseEditActivity` | `true` | — |
| `com.miui.phrase.CtaActivity` | `true` | `miui.intent.action.PHRASE_NET_ALLOW`, `android.intent.category.DEFAULT` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudsync.PhraseSyncService` | `true` | — |
| `com.miui.phrase.PhraseService` | `true` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudsync.AccountChangedReceiver` | `true` | — |
| `com.miui.cloudsync.PushReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.provider.PhraseProvider` | `true` | — |
| `com.miui.provider.InputProvider` | `true` | — |
| `com.miui.provider.FileExplorerFileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.phrase.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `miui.permission.PHRASE`

### Shared & Native Library Dependencies

- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `micloud-sdk`
- `org.apache.http.legacy`
- `unsupport_xiaoai_voice_input`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.support_miui_ime_bottom`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.input.provider`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.phrase.input.provider`
- `content://com.miui.phrase.input.provider/across`
- `content://com.miui.phrase.input.provider/get/across`
- `content://miui.phrase/phrase`
- `content://miui.phrase/phrase/synced`
- `content://miui.phrase/phrase/unsynced`
- `content://miui.phrase/phrase/words`
- `content://miui.phrase/sync_info`

### Framework / Broadcast Actions

- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.intent.action.PHRASE_ADD`
- `com.miui.intent.action.PHRASE_EDIT`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.action.DATA_IN_TRANSFER`
- `com.xiaomi.action.PRIVACY_DENIED`
- `miui.intent.action.MICLOUD_NETWORK_AVAILABILITY_CHANGED`
- `miui.intent.action.MIUI_MECHANICAL_KEYBOARD_DISABLE`
- `miui.intent.action.MIUI_MECHANICAL_KEYBOARD_ENABLE`
- `miui.intent.action.START_IME_VOICE_INPUT`
- `miui.intent.action.SWITCH_KEYBOARD_LANGUAGE`
- `miui.intent.action.SWITCH_KEYBOARD_TYPE`
- `miui.intent.action.SYSTEM_PERMISSION_DECLARE_NEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.2 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)

