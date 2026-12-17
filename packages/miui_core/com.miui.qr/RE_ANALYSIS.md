# Deep Reverse Engineering Analysis: `com.miui.qr`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.qr` |
| **APK Path** | `/product/app/DeviceInfoQR/DeviceInfoQR.apk` |
| **APK Size** | `1.98 MB` (`2,074,802` bytes) |
| **SHA-256** | `e912d650d03c54b8532b563e780ac11c13bfd0d45b29b27b4ff9c3206b4ec9a6` |
| **Version** | `2024_12_25_16_22` (code `20241225`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,199` | **Methods**: `14,897` | **Fields**: `6,901` | **Strings**: `11,428`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.fasterxml.jackson.core` | `136` |
| `androidx.compose.ui.platform` | `98` |
| `v` | `82` |
| `M0` | `77` |
| `S1` | `73` |
| `F0` | `59` |
| `W` | `54` |
| `androidx.lifecycle` | `49` |
| `X0` | `48` |
| `P0` | `43` |
| `U` | `38` |
| `j` | `38` |
| `L0` | `37` |
| `V1` | `35` |
| `H0` | `34` |
| `Z0` | `32` |
| `v0` | `31` |
| `t` | `29` |
| `S` | `28` |
| `W1` | `28` |
| `K0` | `27` |
| `U0` | `27` |
| `androidx.activity` | `26` |
| `X1` | `25` |
| `m` | `25` |
| `b0` | `24` |
| `k` | `24` |
| `K` | `23` |
| `D` | `23` |
| `i` | `22` |
| `I` | `21` |
| `W0` | `21` |
| `A1` | `20` |
| `com.miui.qr.utils` | `20` |
| `U1` | `19` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `8` | **Custom Permissions**: `1` | **Shared Libraries**: `6`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.qr.HomeActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.xm.factory.unitool.error.ErrorPage` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.qr.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `com.qti.extphone.extphonelib`
- `com.qualcomm.qcrilhook`
- `vendor.xiaomi.hardware.idmanager`
- `vendor.xiaomi.hardware.misys.V3_0`
- `vendor.xiaomi.hardware.mtdservice`
- `vendor.xiaomi.hardware.mtdservice-V1.3-java`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.radio.s_version`
- `persist.vendor.sys.devauth`
- `ro.product.device`
- `ro.vendor.build.version.sdk`
- `ro.vendor.miui.support_esim`
- `ro.vendor.miui.use_google_lpa`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/mi_memory/mi_memory_device/ufshcd0/dump_string_desc_serial`
- `/sys/devices/system/cpu/cpu`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`2.5 KB`)
- `assets/dexopt/baseline.profm` (`0.4 KB`)

