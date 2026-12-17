# Deep Reverse Engineering Analysis: `com.android.wallpaperpicker`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wallpaperpicker` |
| **APK Path** | `/product/app/MtkWallpaperPicker/MtkWallpaperPicker.apk` |
| **APK Size** | `316.9 KB` (`324,540` bytes) |
| **SHA-256** | `75f49748f2a21ef367f4ef17ae11dbf16299eec940b40acd1986a8ec64a6d8c7` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `28` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `201` | **Methods**: `1,573` | **Fields**: `448` | **Strings**: `2,043`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `64` |
| `com.android.wallpaperpicker` | `29` |
| `com.android.wallpaperpicker.tileinfo` | `21` |
| `android.support.v4.util` | `14` |
| `com.android.photos.views` | `13` |
| `com.android.wallpaperpicker.common` | `13` |
| `com.android.gallery3d.glrenderer` | `12` |
| `android.arch.lifecycle` | `11` |
| `com.android.photos` | `9` |
| `android.support.v4.os` | `7` |
| `android.support.v4.app` | `5` |
| `com.android.gallery3d.common` | `2` |
| `android.support.annotation` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `1` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.wallpaperpicker.WallpaperPickerActivity` | `implicit` | `android.intent.action.SET_WALLPAPER`, `android.intent.category.DEFAULT` |
| `com.android.wallpaperpicker.WallpaperCropActivity` | `implicit` | `android.intent.category.DEFAULT` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.GET_CONTENT`
- `android.intent.action.SET_WALLPAPER`

