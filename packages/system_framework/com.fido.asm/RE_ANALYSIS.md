# Deep Reverse Engineering Analysis: `com.fido.asm`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.fido.asm` |
| **Label** | `FIDO UAF1.0 ASM` |
| **APK Path** | `/product/app/FidoAuthen/FidoAuthen.apk` |
| **APK Size** | `6.98 MB` (`7,322,702` bytes) |
| **SHA-256** | `30e1e6482ce4f2338bb732183fab7214656234209fbaf669479193bbad8eae92` |
| **Version** | `1.0.240930.1` (code `240930`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,423` | **Methods**: `41,122` | **Fields**: `31,343` | **Strings**: `43,554`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `872` |
| `androidx.appcompat.widget` | `232` |
| `androidx.recyclerview.widget` | `175` |
| `androidx.core.view` | `156` |
| `com.fido.fido2.client` | `147` |
| `androidx.transition` | `145` |
| `androidx.fragment.app` | `142` |
| `com.google.gson.internal` | `128` |
| `androidx.core.app` | `113` |
| `com.fido.android.framework` | `105` |
| `androidx.constraintlayout.motion.widget` | `95` |
| `com.noknok.android.fido` | `92` |
| `androidx.appcompat.app` | `91` |
| `androidx.lifecycle` | `76` |
| `com.fido.fido2.param` | `71` |
| `androidx.annotation` | `69` |
| `com.noknok.android.uaf` | `67` |
| `co.nstant.in.cbor` | `62` |
| `androidx.emoji2.text` | `55` |
| `androidx.emoji2.text.flatbuffer` | `50` |
| `androidx.core.location` | `46` |
| `androidx.appcompat.view.menu` | `45` |
| `androidx.constraintlayout.widget` | `44` |
| `androidx.constraintlayout.solver.widgets` | `41` |
| `androidx.core.widget` | `40` |
| `com.google.gson` | `40` |
| `androidx.core.provider` | `36` |
| `androidx.dynamicanimation.animation` | `36` |
| `androidx.core.content` | `34` |
| `androidx.viewpager2.widget` | `32` |
| `com.fido.android.utils` | `32` |
| `com.fido.uaf.ver0100` | `32` |
| `androidx.core.view.accessibility` | `30` |
| `androidx.activity` | `29` |
| `androidx.core.os` | `29` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.noknok.android.fido.asm.sdk.IUafAsmService$Stub`
- `com.noknok.android.fido.asm.sdk.IUafAsmService$Stub$Proxy`
- `org.fidoalliance.aidl.IFIDOOperation$Stub`
- `org.fidoalliance.aidl.IFIDOOperation$Stub$Proxy`
- `org.fidoalliance.aidl.IFIDOResponseListener$Stub`
- `org.fidoalliance.aidl.IFIDOResponseListener$Stub$Proxy`
- `org.fidoalliance.aidl.IUAFOperation$Stub`
- `org.fidoalliance.aidl.IUAFOperation$Stub$Proxy`
- `org.fidoalliance.aidl.IUAFResponseListener$Stub`
- `org.fidoalliance.aidl.IUAFResponseListener$Stub$Proxy`
- `vendor.xiaomi.hardware.mfidoca.IFidoService$Stub`
- `vendor.xiaomi.hardware.mfidoca.IFidoService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `2` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `15` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.fido.asm.custom.MyAsmActivity` | `true` | `org.fidoalliance.intent.FIDO_OPERATION`, `android.intent.category.DEFAULT` |
| `com.noknok.android.uaf.framework.service.UafActivity` | `true` | `org.fidoalliance.intent.FIDO_OPERATION`, `android.intent.category.DEFAULT` |
| `com.noknok.android.fido.asm.implementation.authenticatorcore.ui.TransactionActivity` | `true` | — |
| `com.noknok.android.fido.asm.implementation.authenticatorcore.ui.SelectFromDialogActivity` | `true` | — |
| `com.fido.asm.custom.matcher.FPTActivity` | `true` | — |
| `com.noknok.android.uaf.framework.service.SelectAuthenticatorActivity` | `implicit` | — |
| `com.fido.android.framework.tm.AsmIntentHelperActivity` | `implicit` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.noknok.android.fido.asm.implementation.asmcore.AsmService` | `true` | `android.intent.category.DEFAULT` |
| `com.noknok.android.uaf.framework.service.UafService` | `true` | `android.intent.category.DEFAULT` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.fp.fod.size.width_height`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_resolution`
- `persist.sys.pay.fido`
- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `persist.vendor.sys.pay.fido`

### Framework / Broadcast Actions

- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DisplaySettings`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`5` total, top 40 shown)

- `assets/fonts/Roboto-Black.ttf` (`114.8 KB`)
- `assets/fonts/Roboto-Bold.ttf` (`114.5 KB`)
- `assets/fonts/Roboto-Regular.ttf` (`112.3 KB`)
- `assets/styles/reset.css` (`3.4 KB`)
- `assets/styles/styles.css` (`0.8 KB`)

