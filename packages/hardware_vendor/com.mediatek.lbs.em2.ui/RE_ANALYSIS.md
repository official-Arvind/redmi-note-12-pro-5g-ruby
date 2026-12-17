# Deep Reverse Engineering Analysis: `com.mediatek.lbs.em2.ui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.lbs.em2.ui` |
| **Label** | `LocationEM2` |
| **APK Path** | `/system_ext/app/LocationEM2/LocationEM2.apk` |
| **APK Size** | `4.22 MB` (`4,424,434` bytes) |
| **SHA-256** | `07fcb0cdd85235fc3f80a2ce707418158c307db94d89e05cc91094b45c22d281` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,347` | **Methods**: `19,371` | **Fields**: `10,016` | **Strings**: `21,825`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `407` |
| `com.mediatek.lbs.em2` | `285` |
| `androidx.appcompat.widget` | `170` |
| `androidx.fragment.app` | `122` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.core.view` | `92` |
| `androidx.lifecycle` | `78` |
| `androidx.transition` | `75` |
| `androidx.appcompat.app` | `67` |
| `androidx.emoji2.text` | `56` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `androidx.preference` | `33` |
| `androidx.core.widget` | `32` |
| `androidx.profileinstaller` | `30` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.viewpager2.widget` | `26` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `22` |
| `androidx.core.app` | `19` |
| `androidx.appcompat.view` | `18` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.constraintlayout.core` | `16` |
| `androidx.viewpager2.adapter` | `16` |
| `androidx.core.os` | `15` |
| `kotlin` | `15` |
| `kotlin.text` | `15` |
| `androidx.core.graphics` | `14` |
| `androidx.core.text` | `14` |
| `androidx.coordinatorlayout.widget` | `13` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.gnss.IMtkGnss$Stub`
- `vendor.mediatek.hardware.gnss.IMtkGnss$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbs$Stub`
- `vendor.mediatek.hardware.lbs.ILbs$Stub$Proxy`
- `vendor.mediatek.hardware.lbs.ILbsCallback$Stub`
- `vendor.mediatek.hardware.lbs.V1_0.ILbsCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `17` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.lbs.em2.ui.MyTabActivity` | `true` | `android.intent.action.MAIN` |
| `com.mediatek.lbs.em2.ui.AtForAgps` | `false` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.lbs.em2.ui.LocationEMService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.mediatek.em.permission.LAUNCH_APP`
- `com.mediatek.lbs.em2.ui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced Sysfs / Vendor / Proc Paths

- `/vendor/etc/gnss/agps_profiles_conf2.xml`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `com.mediatek.lbs.em2.action.ni_message`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/demo.html` (`15.4 KB`)

