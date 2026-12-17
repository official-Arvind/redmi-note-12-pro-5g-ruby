# Deep Reverse Engineering Analysis: `com.android.se`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.se` |
| **Label** | `SecureElementApplication` |
| **APK Path** | `/system/app/SecureElement/SecureElement.apk` |
| **APK Size** | `224.4 KB` (`229,790` bytes) |
| **SHA-256** | `ced1b136f617ee45b75d368d6876f9e96369435b70ad8c5d70da76cb8ff4ee62` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.se` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `119` | **Methods**: `1,451` | **Fields**: `455` | **Strings**: `2,325`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.se.security` | `43` |
| `com.android.se` | `27` |
| `android.hardware.secure_element.V1_0` | `12` |
| `android.hardware.secure_element` | `10` |
| `android.hardware.secure_element.V1_1` | `8` |
| `com.tms.se` | `7` |
| `android.hidl.base.V1_0` | `5` |
| `android.hardware.secure_element.V1_2` | `5` |
| `com.android.se.internal` | `2` |

### AIDL / Binder IPC Stubs

- `android.hardware.secure_element.ISecureElement$Stub`
- `android.hardware.secure_element.ISecureElement$Stub$Proxy`
- `android.hardware.secure_element.ISecureElementCallback$Stub`
- `android.hardware.secure_element.ISecureElementCallback$Stub$Proxy`
- `android.hardware.secure_element.V1_0.ISecureElement$Stub`
- `android.hardware.secure_element.V1_0.ISecureElement$Stub$1`
- `android.hardware.secure_element.V1_0.ISecureElement$Stub$2`
- `android.hardware.secure_element.V1_0.ISecureElementHalCallback$Stub`
- `android.hardware.secure_element.V1_1.ISecureElement$Stub`
- `android.hardware.secure_element.V1_1.ISecureElement$Stub$1`
- `android.hardware.secure_element.V1_1.ISecureElement$Stub$2`
- `android.hardware.secure_element.V1_1.ISecureElementHalCallback$Stub`
- `android.hardware.secure_element.V1_2.ISecureElement$Stub`
- `android.hardware.secure_element.V1_2.ISecureElement$Stub$1`
- `android.hardware.secure_element.V1_2.ISecureElement$Stub$2`
- `android.hidl.base.V1_0.IBase$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.SecureElementService` | `true` | — |

### Custom Permissions Declared

- `com.miui.permission.ACCESS_ESE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.nfc.disable.i2c`
- `ro.vendor.se.chip.model`

### Referenced Sysfs / Vendor / Proc Paths

- `/vendor/etc/`

