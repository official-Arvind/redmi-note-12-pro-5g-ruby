# Deep Reverse Engineering Analysis: `com.android.carrierdefaultapp`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.carrierdefaultapp` |
| **Label** | `Carrier Communications` |
| **APK Path** | `/system/app/CarrierDefaultApp/CarrierDefaultApp.apk` |
| **APK Size** | `177.0 KB` (`181,218` bytes) |
| **SHA-256** | `d6876b454c2c878923025bc9e0fd076278810290d65ad4352af938ee86bb3b3c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `16` | **Methods**: `379` | **Fields**: `41` | **Strings**: `681`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.carrierdefaultapp` | `16` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `1` | **Receivers**: `2` | **Providers**: `0`
- **Uses Permissions**: `10` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.carrierdefaultapp.CaptivePortalLoginActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.carrierdefaultapp.URLHandlerActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.carrierdefaultapp.SlicePurchaseActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.carrierdefaultapp.ProvisionObserver` | `implicit` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.carrierdefaultapp.CarrierDefaultBroadcastReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.android.carrierdefaultapp.SlicePurchaseBroadcastReceiver` | `true` | `android.intent.action.LOCALE_CHANGED`, `com.android.phone.slice.action.START_SLICE_PURCHASE_APP`, `com.android.phone.slice.action.SLICE_PURCHASE_APP_RESPONSE_TIMEOUT` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.locale`

### Framework / Broadcast Actions

- `android.intent.action.DIAL`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.PROXY_CHANGE`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`3` total, top 40 shown)

- `assets/quantum_ic_warning_amber_96.png` (`0.7 KB`)
- `assets/slice_purchase_test.html` (`3.4 KB`)
- `assets/slice_purchase_test.js` (`1.4 KB`)

