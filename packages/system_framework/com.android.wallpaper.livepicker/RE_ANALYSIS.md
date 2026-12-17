# Deep Reverse Engineering Analysis: `com.android.wallpaper.livepicker`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wallpaper.livepicker` |
| **Label** | `Live Wallpaper Picker` |
| **APK Path** | `/system/priv-app/LiveWallpapersPicker/LiveWallpapersPicker.apk` |
| **APK Size** | `4.69 MB` (`4,922,224` bytes) |
| **SHA-256** | `4d6e067a639b246eb1891c23c75db7037ca183b2e3fd907ceac57694b6e47898` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,626` | **Methods**: `23,087` | **Fields**: `12,500` | **Strings**: `24,630`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `579` |
| `androidx.appcompat.widget` | `196` |
| `androidx.fragment.app` | `123` |
| `androidx.transition` | `122` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.core.view` | `92` |
| `androidx.lifecycle` | `78` |
| `androidx.appcompat.app` | `67` |
| `androidx.slice.widget` | `58` |
| `androidx.emoji2.text` | `56` |
| `androidx.constraintlayout.motion.utils` | `48` |
| `androidx.constraintlayout.motion.widget` | `46` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.constraintlayout.core.widgets` | `44` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `androidx.constraintlayout.widget` | `35` |
| `androidx.core.widget` | `35` |
| `androidx.dynamicanimation.animation` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.slice` | `30` |
| `androidx.core.view.accessibility` | `29` |
| `androidx.viewpager2.widget` | `26` |
| `androidx.constraintlayout.core.motion` | `24` |
| `com.android.wallpaper.livepicker` | `24` |
| `androidx.core.provider` | `23` |
| `androidx.viewpager.widget` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `22` |
| `androidx.core.app` | `19` |
| `androidx.appcompat.view` | `18` |
| `androidx.swiperefreshlayout.widget` | `18` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.constraintlayout.core` | `16` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `5` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.wallpaper.livepicker.LiveWallpaperActivity` | `true` | `android.intent.action.SET_WALLPAPER`, `android.intent.category.DEFAULT` |
| `com.android.wallpaper.livepicker.LiveWallpaperChange` | `true` | `android.intent.category.DEFAULT` |
| `com.android.wallpaper.livepicker.LiveWallpaperPreview` | `implicit` | — |
| `androidx.slice.compat.SlicePermissionActivity` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.wallpaper.livepicker.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.customized.region`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/wallpaper_picker_preview.xml` (`292` B)

