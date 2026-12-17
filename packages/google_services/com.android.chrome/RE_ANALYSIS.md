# Deep Reverse Engineering Analysis: `com.android.chrome`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.chrome` |
| **Label** | `Chrome Beta` |
| **APK Path** | `/data/app/~~nBFoRMMkp7wL18-zfkS4mQ==/com.android.chrome-PS1zdvliK94R5wXyIRM2XQ==/base.apk` |
| **APK Size** | `219.69 MB` (`230,365,320` bytes) |
| **SHA-256** | `338974eaf1b0b2a99bdfaace702656ca2f4c65755df939a5dbea733ae1251fbb` |
| **Version** | `160.0.8195.35` (code `819503514`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,152` | **Methods**: `27,496` | **Fields**: `16,289` | **Strings**: `22,141`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `5394` |
| `com.google.android.gms` | `156` |
| `com.google.android.play` | `61` |
| `org.chromium.chrome.browser` | `46` |
| `org.chromium.base` | `44` |
| `com.google.android.material` | `41` |
| `androidx.appcompat.widget` | `23` |
| `org.chromium.media` | `23` |
| `org.chromium.content.app` | `18` |
| `org.chromium.ui.base` | `12` |
| `org.chromium.net` | `12` |
| `com.google.protobuf` | `10` |
| `androidx.fragment.app` | `10` |
| `org.chromium.components.offline_items_collection` | `10` |
| `org.chromium.ui.widget` | `10` |
| `androidx.fragment.app.strictmode` | `9` |
| `org.jni_zero` | `9` |
| `androidx.recyclerview.widget` | `8` |
| `org.chromium.ui` | `8` |
| `com.google.android.apps` | `7` |
| `android.media` | `6` |
| `com.google.firebase.components` | `6` |
| `org.chromium.components.policy` | `6` |
| `org.chromium.components.background_task_scheduler` | `6` |
| `org.chromium.components.crash` | `6` |
| `org.chromium.mojo.bindings` | `6` |
| `com.google.android.datatransport` | `5` |
| `com.google.android.libraries` | `5` |
| `com.google.firebase.messaging` | `5` |
| `kotlinx.coroutines` | `5` |
| `org.chromium.url` | `5` |
| `android.view` | `4` |
| `com.google.apps.tiktok` | `4` |
| `org.chromium.base.process_launcher` | `4` |
| `kotlin` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `22` | **Receivers**: `3` | **Providers**: `9`
- **Uses Permissions**: `77` | **Custom Permissions**: `6` | **Shared Libraries**: `10`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.chromium.content.app.SandboxedProcessService0` | `false` | — |
| `org.chromium.content.app.SandboxedProcessService1` | `false` | — |
| `org.chromium.content.app.NativeOnlySandboxedProcessService0` | `false` | — |
| `org.chromium.content.app.NativeOnlySandboxedProcessService1` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService0` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService1` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService2` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService3` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService4` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService5` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService6` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService7` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService8` | `false` | — |
| `org.chromium.content.app.PrivilegedProcessService9` | `false` | — |
| `org.chromium.content.app.SandboxedGpuProcessService0` | `false` | — |
| `org.chromium.content.app.SandboxedGpuProcessService1` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `org.chromium.components.background_task_scheduler.internal.BackgroundTaskJobService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `org.chromium.components.background_task_scheduler.internal.BackgroundTaskBroadcastReceiver` | `false` | — |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `org.chromium.chrome.browser.util.ChromeFileProvider` | `false` | — |
| `org.chromium.chrome.browser.download.DownloadFileProvider` | `false` | — |
| `org.chromium.ui.dragdrop.DropDataContentProvider` | `false` | — |
| `org.chromium.ui.base.ClipboardTextDataProvider` | `false` | — |
| `org.chromium.chrome.browser.pdf.PdfContentProvider` | `false` | — |
| `org.chromium.chrome.browser.provider.ChromeBrowserProvider` | `true` | — |
| `org.chromium.chrome.browser.provider.PageContentProvider` | `false` | — |
| `org.chromium.chrome.browser.screenshotprovider.ScreenshotContentProvider` | `false` | — |
| `org.chromium.chrome.browser.autofill.AutofillThirdPartyModeContentProvider` | `true` | — |

### Custom Permissions Declared

- `com.android.chrome.TOS_ACKED`
- `com.android.chrome.permission.C2D_MESSAGE`
- `com.android.chrome.permission.CHILD_SERVICE`
- `com.android.chrome.permission.DEBUG`
- `com.android.chrome.permission.READ_WRITE_BOOKMARK_FOLDERS`
- `com.android.chrome.permission.SHOW_COMPLIANCE_SCREEN`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.stamp.source`
- `com.android.stamp.type`
- `com.android.vending.derived.apk.id`
- `com.android.vending.splits`
- `com.android.vending.splits.required`
- `com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME`
- `com.google.ar.core.min_apk_version`
- `libopenxr.google.so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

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
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PROXY_CHANGE`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libarcore_sdk_c.so` | `66.5 KB` |
| `lib/arm64-v8a/libchrome.so` | `197.57 MB` |
| `lib/arm64-v8a/libchromium_android_linker.so` | `15.8 KB` |
| `lib/arm64-v8a/libcrashpad_handler_trampoline.so` | `6.0 KB` |
| `lib/arm64-v8a/libelements.so` | `2.59 MB` |
| `lib/arm64-v8a/liboptimization_guide_internal.so` | `237.1 KB` |

### Bundled Assets (`10` total, top 40 shown)

- `assets/chrome_100_percent.pak+40064988+` (`169.2 KB`)
- `assets/chrome_200_percent.pak+40064988+` (`290.5 KB`)
- `assets/fallback-locales/en-US.pak` (`131.0 KB`)
- `assets/icudtl.dat+40064988+` (`8.70 MB`)
- `assets/readaloud_voices.pb` (`2.2 KB`)
- `assets/resources.pak+40064988+` (`1.97 MB`)
- `assets/snapshot_blob_64.bin+40064988+` (`77.0 KB`)
- `assets/v8_context_snapshot_64.bin+40064988+` (`214.9 KB`)
- `assets/webapk8.dex` (`12.4 KB`)
- `assets/webapk_dex_version.txt` (`0.0 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

