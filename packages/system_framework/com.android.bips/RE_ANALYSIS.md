# Deep Reverse Engineering Analysis: `com.android.bips`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.bips` |
| **Label** | `System printing service` |
| **APK Path** | `/system/priv-app/BuiltInPrintService/BuiltInPrintService.apk` |
| **APK Size** | `565.7 KB` (`579,251` bytes) |
| **SHA-256** | `bbcd7eb946dbd4664ddab04080521bc853809d51d58550e8bb38b8c90bd645f4` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `147` | **Methods**: `1,504` | **Fields**: `669` | **Strings**: `2,185`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.bips` | `34` |
| `com.android.bips.discovery` | `32` |
| `com.android.bips.ui` | `28` |
| `com.android.bips.ipp` | `18` |
| `com.android.bips.p2p` | `13` |
| `com.android.bips.jni` | `10` |
| `com.android.bips.render` | `6` |
| `com.android.bips.util` | `6` |

### AIDL / Binder IPC Stubs

- `com.android.bips.render.IPdfRender$Stub`
- `com.android.bips.render.IPdfRender$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `2` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `12` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bips.ui.MoreOptionsActivity` | `true` | — |
| `com.android.bips.ui.AddPrintersActivity` | `true` | — |
| `com.android.bips.ImagePrintActivity` | `true` | `android.intent.action.SEND`, `android.intent.category.DEFAULT` |
| `com.android.bips.PdfPrintActivity` | `true` | `android.intent.action.SEND`, `android.intent.category.DEFAULT` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bips.BuiltInPrintService` | `true` | — |
| `com.android.bips.render.PdfRenderService` | `false` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.SEND`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libcups.so (external)` | `357.9 KB` |
| `lib/arm64/libwfds.so (external)` | `467.8 KB` |

### `res/xml/` Configuration Files (`4`)

- `res/xml/add_printers_prefs.xml` (`1120` B)
- `res/xml/find_p2p_prefs.xml` (`448` B)
- `res/xml/more_options_prefs.xml` (`916` B)
- `res/xml/printservice.xml` (`436` B)

