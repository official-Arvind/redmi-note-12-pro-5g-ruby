# Deep Reverse Engineering Analysis: `com.miui.miservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.miservice` |
| **Label** | `Services & feedback` |
| **APK Path** | `/product/priv-app/MIServiceGlobal/MIServiceGlobal.apk` |
| **APK Size** | `5.19 MB` (`5,438,686` bytes) |
| **SHA-256** | `7358ceaf4786be3344ab985d8d1389dc1eb8048deb7f34a3ff49bc3497746e53` |
| **Version** | `15.0.0.6.gb` (code `15000006`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,110` | **Methods**: `19,545` | **Fields**: `41,758` | **Strings**: `17,860`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `199` |
| `androidx.fragment.app` | `141` |
| `androidx.core.app` | `99` |
| `androidx.appcompat.app` | `86` |
| `androidx.core.view` | `86` |
| `miuix.appcompat.internal.app` | `79` |
| `androidx.constraintlayout.core.motion` | `77` |
| `androidx.lifecycle` | `66` |
| `miuix.appcompat.app` | `64` |
| `miuix.appcompat.internal.view` | `64` |
| `androidx.annotation` | `61` |
| `androidx.constraintlayout.motion.widget` | `55` |
| `miuix.appcompat.app.floatingactivity` | `51` |
| `androidx.constraintlayout.widget` | `50` |
| `androidx.constraintlayout.motion.utils` | `48` |
| `androidx.appcompat.view.menu` | `45` |
| `androidx.constraintlayout.core.widgets` | `45` |
| `miuix.core.util` | `43` |
| `androidx.viewpager.widget` | `41` |
| `miuix.pickerwidget.widget` | `40` |
| `miuix.animation.controller` | `37` |
| `miuix.overscroller.internal.dynamicanimation` | `37` |
| `miuix.animation` | `35` |
| `miuix.animation.property` | `33` |
| `androidx.constraintlayout.core.state` | `32` |
| `miuix.animation.internal` | `32` |
| `miuix.springback.trigger` | `32` |
| `miuix.view.animation` | `31` |
| `miuix.popupwidget.widget` | `30` |
| `miuix.stretchablewidget` | `29` |
| `androidx.core.provider` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.activity` | `27` |
| `androidx.core.widget` | `27` |
| `miuix.animation.utils` | `27` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.miservice.main.MainActivity` | `true` | `android.intent.action.MAIN`, `miui.intent.action.miservice`, `android.intent.category.LAUNCHER` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.muiltdisplay_type`
- `ro.miui.notch`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `miui.intent.action.BUGREPORT`
- `miui.intent.action.BUGREPORT_HOME`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmiuiblursdk.so` | `930.4 KB` |

### `res/xml/` Configuration Files (`2`)

- `res/xml/file_paths.xml` (`364` B)
- `res/xml/network_config.xml` (`264` B)

