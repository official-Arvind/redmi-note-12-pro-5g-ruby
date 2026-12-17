# Deep Reverse Engineering Analysis: `com.miui.core`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.core` |
| **Label** | `System SDK` |
| **APK Path** | `/product/app/XmsCore/XmsCore.apk` |
| **APK Size** | `4.41 MB` (`4,627,089` bytes) |
| **SHA-256** | `b75d847e2cbab4e2b679acd2a2bd75d903d8c0a9819a040b99430cdee80af627` |
| **Version** | `1.20.2.5-6` (code `1202506`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,434` | **Methods**: `10,047` | **Fields**: `4,324` | **Strings**: `7,898`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `110` |
| `androidx.fragment.app` | `109` |
| `androidx.annotation` | `66` |
| `miuix.appcompat.internal.app` | `57` |
| `i` | `56` |
| `androidx.lifecycle` | `40` |
| `androidx.appcompat.app` | `38` |
| `miuix.appcompat.app` | `36` |
| `miuix.pickerwidget.widget` | `34` |
| `androidx.appcompat.view.menu` | `32` |
| `miuix.appcompat.internal.view` | `31` |
| `x` | `28` |
| `kotlin` | `25` |
| `org.intellij.lang.annotations` | `23` |
| `a1` | `21` |
| `kotlin.jvm` | `21` |
| `androidx.core.view` | `20` |
| `androidx.viewpager.widget` | `20` |
| `androidx.core.app` | `19` |
| `u` | `18` |
| `androidx.activity` | `16` |
| `androidx.appcompat.graphics.drawable` | `16` |
| `d` | `15` |
| `kotlin.internal` | `15` |
| `miui.autoinstall.config.service` | `15` |
| `miuix.appcompat.widget` | `15` |
| `y` | `15` |
| `l` | `14` |
| `p0` | `14` |
| `androidx.vectordrawable.graphics.drawable` | `13` |
| `g` | `13` |
| `h` | `13` |
| `z0` | `13` |
| `m0` | `12` |
| `miuix.miuixbasewidget.widget` | `12` |

### AIDL / Binder IPC Stubs

- `com.market.pm.IMarketInstallerService$Stub`
- `com.market.pm.IMarketInstallerService$Stub$Proxy`
- `miui.process.IForegroundInfoListener$Stub`
- `miui.process.IForegroundInfoListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `3` | **Receivers**: `4` | **Providers**: `4`
- **Uses Permissions**: `17` | **Custom Permissions**: `3` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.autoinstall.config.activity.PromptRestoreDialogActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `miui.autoinstall.config.activity.RestoreFailedDialogActivity` | `false` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.autoinstall.config.service.AutoInstallService` | `true` | `miui.autoinstall.config.action.AUTOINSTALL` |
| `miui.autoinstall.config.service.SingleAppInstallService` | `true` | — |
| `com.miui.telocation.server.TelocationUpdateService` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.autoinstall.config.receiver.SystemBootBroadCastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.provision.action.PROVISION_COMPLETE`, `android.intent.category.HOME` |
| `com.miui.telocation.server.DownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.miui.telocation.server.IdfAssetsExtractReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.miui.telocation.server.ContactsTelocationUpdateReceiver` | `true` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.autoinstall.config.AutoInstallsProvider` | `true` | — |
| `miui.autoinstall.config.RestoreAppProvider` | `true` | — |
| `miui.autoinstall.config.pm.AutoInstallFileProvider` | `false` | — |
| `com.miui.telocation.TelocationProvider` | `true` | — |

### Custom Permissions Declared

- `com.xiaomi.permission.DATA_UPDATE`
- `miui.autoinstall.config.permission.AUTOINSTALL`
- `miui.permission.READ_LOGS`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.miui.pcmode`
- `ro.miui.has_cust_partition`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/auto-install.json`

### ContentProvider URIs

- `content://com.miui.core.miuitelocation`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.xiaomi.market.action.INSTALL`
- `miui.autoinstall.config.action.AUTOINSTALL`
- `miui.autoinstall.config.action.DOWNLOADBYPASS`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmiuitelocationpatcher.so` | `252.1 KB` |

### Bundled Assets (`4` total, top 40 shown)

- `assets/operators.dat` (`1.3 KB`)
- `assets/tel_uniqid_len8.dat` (`0.1 KB`)
- `assets/telocation.idf` (`4.08 MB`)
- `assets/xiaomi_mobile.dat` (`21.7 KB`)

