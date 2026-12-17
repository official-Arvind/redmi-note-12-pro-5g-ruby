# Deep Reverse Engineering Analysis: `com.miui.face`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.face` |
| **Label** | `Biometric` |
| **APK Path** | `/product/app/Biometric/Biometric.apk` |
| **APK Size** | `102.30 MB` (`107,269,490` bytes) |
| **SHA-256** | `aa9421192249a83cc12f9d9249a55b2b2dcb116b404dd9de734d4cc471a89fa7` |
| **Version** | `1.37.3-A140027` (code `1370300`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `141` | **Methods**: `1,024` | **Fields**: `716` | **Strings**: `2,222`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `org.intellij.lang.annotations` | `25` |
| `com.miui.face` | `17` |
| `com.android.keyguard.faceunlock` | `16` |
| `com.android.keyguard` | `14` |
| `com.miui.face.util` | `14` |
| `com.ts.faceauth.data` | `10` |
| `org.jetbrains.annotations` | `8` |
| `com.miui.image` | `6` |
| `com.ts.faceauth` | `6` |
| `miuix.device` | `4` |
| `com.ts.faceauth.bean` | `3` |
| `miuix.animation.utils` | `3` |
| `com.miui.misight` | `2` |
| `com.miui.misight.mievent` | `2` |
| `com.ts.faceauth.util` | `2` |
| `miuix.devicebaseinfo` | `2` |
| `com.miui.core` | `1` |
| `com.miui.face.base` | `1` |
| `com.miui.misight.utils` | `1` |
| `com.ts.faceapi.model` | `1` |
| `com.ts.faceauthapi` | `1` |
| `hidden` | `1` |
| `hidden.compat` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `13`

### Shared & Native Library Dependencies

- `devicebaseinfo`
- `ld-android.so`
- `libOpenCL.so`
- `libbase.so`
- `libc++.so`
- `libcgrouprc.so`
- `libcutils.so`
- `libdl_android.so`
- `libhardware.so`
- `libhidlbase.so`
- `libprocessgroup.so`
- `libutils.so`
- `libvndksupport.so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.muiltdisplay_type`
- `ro.product.device`
- `ro.vendor.display.type`

### Framework / Broadcast Actions

- `android.intent.action.USER_PRESENT`
- `miui.intent.action.MIUI_REGION_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`5`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libOpenCL.so` | `112.4 KB` |
| `lib/arm64-v8a/libjni_faceunlock.so` | `5.6 KB` |
| `lib/arm64-v8a/libjni_stfaceunlock_api.so` | `127.7 KB` |
| `lib/arm64-v8a/libmievent.so` | `4.3 KB` |
| `lib/arm64-v8a/libstfaceunlockocl.so` | `101.80 MB` |

