# Deep Reverse Engineering Analysis: `com.android.wallpapercropper`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wallpapercropper` |
| **APK Path** | `/system_ext/priv-app/WallpaperCropper/WallpaperCropper.apk` |
| **APK Size** | `124.8 KB` (`127,842` bytes) |
| **SHA-256** | `2b299c8b9b2492ed7aa3f3443c8829d1758a8a4ea4b44a574b66849c74a3b129` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `60` | **Methods**: `770` | **Fields**: `428` | **Strings**: `1,313`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.gallery3d.glrenderer` | `14` |
| `com.android.gallery3d.exif` | `13` |
| `com.android.photos.views` | `13` |
| `com.android.wallpapercropper` | `10` |
| `com.android.photos` | `7` |
| `com.android.gallery3d.common` | `2` |
| `com.android.gallery3d.util` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `WallpaperCropActivity` | `true` | `android.intent.category.DEFAULT` |

