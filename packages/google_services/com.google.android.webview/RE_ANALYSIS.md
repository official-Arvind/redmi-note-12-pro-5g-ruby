# Deep Reverse Engineering Analysis: `com.google.android.webview`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.webview` |
| **Label** | `Android System WebView` |
| **APK Path** | `/data/app/~~Q68q9YYUyzMdk6xDyuAyzw==/com.google.android.webview-lF8hs0hFllZTl07phmvoCQ==/base.apk` |
| **APK Size** | `252.15 MB` (`264,398,298` bytes) |
| **SHA-256** | `ee95af96fe5af5c703840525675547592a3c0ca370058aeeffb99f4b3301e88d` |
| **Version** | `159.0.8154.60` (code `815406003`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,724` | **Methods**: `19,127` | **Fields**: `11,483` | **Strings**: `21,580`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `WV` | `3880` |
| `com.google.android.gms` | `150` |
| `org.chromium.support_lib_boundary` | `75` |
| `com.android.webview.chromium` | `57` |
| `org.chromium.content.browser` | `56` |
| `org.chromium.android_webview` | `44` |
| `org.chromium.base` | `42` |
| `org.chromium.components.autofill` | `37` |
| `org.chromium.content_public.browser` | `22` |
| `org.chromium.media` | `22` |
| `org.chromium.components.payments` | `17` |
| `org.chromium.device.bluetooth` | `15` |
| `org.chromium.android_webview.services` | `13` |
| `org.chromium.net` | `12` |
| `org.chromium.ui.base` | `11` |
| `org.jni_zero` | `9` |
| `org.chromium.components.embedder_support` | `8` |
| `androidx.fragment.app` | `7` |
| `com.google.android.apps` | `7` |
| `com.google.protobuf` | `7` |
| `org.chromium.components.webauthn` | `7` |
| `org.chromium.components.policy` | `6` |
| `com.google.android.libraries` | `6` |
| `org.chromium.components.crash` | `6` |
| `org.chromium.device.usb` | `6` |
| `org.chromium.mojo.bindings` | `6` |
| `org.chromium.support_lib_boundary.web` | `5` |
| `androidx.fragment.app.strictmode` | `5` |
| `org.chromium.android_webview.common` | `5` |
| `org.chromium.android_webview.js_sandbox` | `5` |
| `org.chromium.content.app` | `5` |
| `org.chromium.ui` | `5` |
| `org.chromium.base.process_launcher` | `4` |
| `com.google.apps.tiktok` | `4` |
| `org.chromium.midi` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `15` | **Receivers**: `1` | **Providers**: `5`
- **Uses Permissions**: `8` | **Custom Permissions**: `0` | **Shared Libraries**: `8`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.chromium.android_webview.devui.MainActivity` | `true` | `android.intent.category.DEFAULT` |
| `org.chromium.android_webview.SafeModeState` | `implicit` | — |
| `org.chromium.android_webview.devui.DeveloperModeState` | `implicit` | — |
| `org.chromium.android_webview.nonembedded.LicenseActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.chromium.android_webview.services.StartupFeatureMetadataHolder` | `true` | — |
| `org.chromium.android_webview.services.VariationsSeedServer` | `true` | — |
| `org.chromium.android_webview.services.AwVariationsSeedFetcher` | `false` | — |
| `org.chromium.android_webview.services.CrashReceiverService` | `true` | — |
| `org.chromium.android_webview.services.AwMinidumpUploadJobService` | `true` | — |
| `org.chromium.android_webview.services.DeveloperUiService` | `true` | — |
| `org.chromium.android_webview.services.SafeModeService` | `true` | — |
| `org.chromium.android_webview.services.AwNetLogService` | `true` | — |
| `org.chromium.android_webview.services.MetricsBridgeService` | `true` | — |
| `org.chromium.android_webview.services.MetricsUploadService` | `true` | — |
| `org.chromium.android_webview.js_sandbox.service.JsSandboxService0` | `true` | — |
| `org.chromium.content.app.SandboxedProcessService0` | `true` | — |
| `org.chromium.content.app.SandboxedProcessService1` | `true` | — |
| `org.chromium.content.app.NativeOnlySandboxedProcessService0` | `true` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.webview.chromium.SafeModeAppDoctorReceiver` | `true` | — |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.chromium.android_webview.nonembedded.LicenseContentProvider` | `true` | — |
| `org.chromium.android_webview.services.DeveloperModeContentProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `org.chromium.android_webview.services.SafeModeVariationsSeedContentProvider` | `true` | — |
| `org.chromium.android_webview.services.SafeModeContentProvider` | `true` | — |

### Shared & Native Library Dependencies

- `PIN_SHARED_LIBS_FIRST`
- `android.ext.adservices`
- `android.test.base`
- `androidx.window.extensions`
- `com.android.stamp.source`
- `com.android.stamp.type`
- `com.android.vending.derived.apk.id`
- `com.android.vending.splits`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.CHOOSER`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.OPEN_EYE_DROPPER`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.PROXY_CHANGE`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.WEB_SEARCH`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libcrashpad_handler_trampoline.so` | `6.0 KB` |
| `lib/arm64-v8a/libwebviewchromium.so` | `157.50 MB` |
| `lib/armeabi-v7a/libcrashpad_handler_trampoline.so` | `2.8 KB` |
| `lib/armeabi-v7a/libwebviewchromium.so` | `80.24 MB` |

### Bundled Assets (`331` total, top 40 shown)

- `assets/chrome_100_percent.pak+com.google.android.webview+` (`27.9 KB`)
- `assets/chrome_200_percent.pak+com.google.android.webview+` (`29.5 KB`)
- `assets/icudtl.dat+com.google.android.webview+` (`8.70 MB`)
- `assets/resources.pak+com.google.android.webview+` (`416.1 KB`)
- `assets/snapshot_blob_32.bin+com.google.android.webview+` (`76.7 KB`)
- `assets/snapshot_blob_64.bin+com.google.android.webview+` (`74.6 KB`)
- `assets/stored-locales/af.pak+com.google.android.webview+` (`11.8 KB`)
- `assets/stored-locales/af_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/af_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/af_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/am.pak+com.google.android.webview+` (`19.0 KB`)
- `assets/stored-locales/am_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/am_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/am_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/ar.pak+com.google.android.webview+` (`18.3 KB`)
- `assets/stored-locales/ar_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/ar_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/ar_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/as.pak+com.google.android.webview+` (`27.3 KB`)
- `assets/stored-locales/as_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/as_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/as_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/az.pak+com.google.android.webview+` (`13.0 KB`)
- `assets/stored-locales/az_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/az_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/az_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/be.pak+com.google.android.webview+` (`21.4 KB`)
- `assets/stored-locales/be_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/be_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/be_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bg.pak+com.google.android.webview+` (`22.4 KB`)
- `assets/stored-locales/bg_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bg_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bg_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bn.pak+com.google.android.webview+` (`27.5 KB`)
- `assets/stored-locales/bn_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bn_MASCULINE.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bn_NEUTER.pak+com.google.android.webview+` (`0.0 KB`)
- `assets/stored-locales/bs.pak+com.google.android.webview+` (`13.0 KB`)
- `assets/stored-locales/bs_FEMININE.pak+com.google.android.webview+` (`0.0 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8404` B)

