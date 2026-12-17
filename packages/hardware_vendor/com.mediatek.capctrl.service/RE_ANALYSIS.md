# Deep Reverse Engineering Analysis: `com.mediatek.capctrl.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.capctrl.service` |
| **Label** | `RilCap` |
| **APK Path** | `/system_ext/priv-app/MtkCapCtrl/MtkCapCtrl.apk` |
| **APK Size** | `64.4 KB` (`65,950` bytes) |
| **SHA-256** | `2fea42b74653f748028bef5c7aae3bad5a2c6f3fa878f6ebf8012f7c723a19d0` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `52` | **Methods**: `465` | **Fields**: `96` | **Strings**: `700`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.capctrl.aidl` | `17` |
| `com.mediatek.capctrl.service` | `16` |
| `vendor.mediatek.hardware.mtkradioex` | `13` |
| `android.hardware.radio.V1_0` | `3` |
| `android.hidl.base.V1_0` | `3` |

### AIDL / Binder IPC Stubs

- `com.mediatek.capctrl.aidl.IMtkCapCtrl$Stub`
- `vendor.mediatek.hardware.mtkradioex.V2_0.ICapRadioResponse$Stub`
- `vendor.mediatek.hardware.mtkradioex.V3_0.ICapRadioResponse$Stub`
- `vendor.mediatek.hardware.mtkradioex.cap.IMtkRadioExCapRadioResponse$Stub`
- `vendor.mediatek.hardware.mtkradioex.modem.IMtkRadioExModem$Stub`
- `vendor.mediatek.hardware.mtkradioex.modem.IMtkRadioExModem$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MtkCapCtrlService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MtkCapCtrlReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |

### Custom Permissions Declared

- `com.mediatek.capctrl.service`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`

