# Deep Reverse Engineering Analysis: `com.mediatek.telephony`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.telephony` |
| **Label** | `Telephony Assist` |
| **APK Path** | `/system_ext/priv-app/MtkTelephonyAssist/MtkTelephonyAssist.apk` |
| **APK Size** | `64.4 KB` (`65,950` bytes) |
| **SHA-256** | `4032adba5801973df54b09e37431d2bd61081a5decfac6ec7eb81605c097c358` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `36` | **Methods**: `449` | **Fields**: `90` | **Strings**: `817`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.telephony` | `22` |
| `vendor.mediatek.hardware.mtkradioex` | `9` |
| `android.hardware.radio.V1_0` | `3` |
| `android.hidl.base.V1_0` | `2` |

### AIDL / Binder IPC Stubs

- `vendor.mediatek.hardware.mtkradioex.V3_0.IAssistRadioResponse$Stub`
- `vendor.mediatek.hardware.mtkradioex.assist.IAssistRadioResponse$Stub`
- `vendor.mediatek.hardware.mtkradioex.data.IMtkRadioExData$Stub`
- `vendor.mediatek.hardware.mtkradioex.data.IMtkRadioExData$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MtkTelephonyAssistService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MtkPhoneAssistBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED`, `android.telephony.action.SIM_CARD_STATE_CHANGED` |

### Custom Permissions Declared

- `com.mediatek.telephony.ASSIST`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.VIEW`

