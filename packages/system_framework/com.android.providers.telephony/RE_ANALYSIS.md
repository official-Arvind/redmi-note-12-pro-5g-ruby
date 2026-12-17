# Deep Reverse Engineering Analysis: `com.android.providers.telephony`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.telephony` |
| **Label** | `Phone and Messaging Storage` |
| **APK Path** | `/system/priv-app/MtkTelephonyProvider/MtkTelephonyProvider.apk` |
| **APK Size** | `649.2 KB` (`664,787` bytes) |
| **SHA-256** | `9765c64af3bf357524cc99a3d140d051181cdf32b4a248e31df362e37d019806` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `109` | **Methods**: `1,944` | **Fields**: `436` | **Strings**: `4,591`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.telephony` | `109` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `2` | **Receivers**: `0` | **Providers**: `18`
- **Uses Permissions**: `22` | **Custom Permissions**: `6` | **Shared Libraries**: `2`

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.telephony.TelephonyBackupAgent$DeferredSmsMmsRestoreService` | `false` | — |
| `com.android.providers.telephony.MakeMmsPreviewService` | `true` | — |

### Content Providers (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.telephony.TelephonyProvider` | `true` | — |
| `com.android.providers.telephony.CbProvider` | `true` | — |
| `com.android.providers.telephony.SmsProvider` | `true` | — |
| `com.android.providers.telephony.WapPushProvider` | `true` | — |
| `com.android.providers.telephony.MwiProvider` | `true` | — |
| `com.android.providers.telephony.SmsChangesProvider` | `true` | — |
| `com.android.providers.telephony.MmsProvider` | `true` | — |
| `com.android.providers.telephony.MmsSmsProvider` | `true` | — |
| `com.android.providers.telephony.CarrierProvider` | `true` | — |
| `com.android.providers.telephony.HbpcdLookupProvider` | `true` | — |
| `com.android.providers.telephony.CarrierIdProvider` | `true` | — |
| `com.android.providers.telephony.SatelliteProvider` | `false` | — |
| `com.android.providers.telephony.HeDuoHaoProvider` | `true` | — |
| `com.android.providers.telephony.RmsProvider` | `true` | — |
| `com.android.providers.telephony.HmsProvider` | `true` | — |
| `com.android.providers.telephony.B2cAddressProvider` | `true` | — |
| `com.android.providers.telephony.YellowpageAddressProvider` | `true` | — |
| `com.android.providers.telephony.SetDefaultProvider` | `true` | — |

### Custom Permissions Declared

- `android.permission.ACCESS_TELEPHONY_SIMINFO_DB`
- `com.miui.mipub.permission.READ_HEDUOHAO`
- `com.miui.mipub.permission.READ_HMS`
- `com.miui.mipub.permission.WRITE_HEDUOHAO`
- `com.miui.mipub.permission.WRITE_HMS`
- `com.miui.sms.permission.SET_SMS_DEFAULT`

### Shared & Native Library Dependencies

- `com.miui.system`
- `micloud-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.ims_support`
- `persist.vendor.volte_support`
- `ro.miui.build.region`
- `ro.miui.customized.region`
- `ro.miui.google.csp`

### ContentProvider URIs

- `content://addresses/`
- `content://carrier_information/carrier`
- `content://cb/thread_id`
- `content://cbraw/`
- `content://channel/`
- `content://hms/`
- `content://messages/`
- `content://miui.yellowpage/phone_lookup`
- `content://miui.yellowpage/phone_lookup_cloud`
- `content://mms-sms/canonical-address`
- `content://mms-sms/getCdmaMsgId/`
- `content://mms-sms/threadID`
- `content://mwimsg`
- `content://rms`
- `content://rms/rms_log`
- `content://rms/rms_log_group_notification`
- `content://sms`
- `content://sms/icc`
- `content://sms/icc2`
- `content://threads/`
- `content://wappush`

### Framework / Broadcast Actions

- `android.intent.action.CONTENT_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.USER_REMOVED`
- `com.xiaomi.action.MICLOUD_PRIVACY_DENIED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`5` total, top 40 shown)

- `assets/carrier_list.pb` (`56.0 KB`)
- `assets/carrier_list.textpb` (`212.7 KB`)
- `assets/rakuten-apns-conf.xml` (`2.0 KB`)
- `assets/softbank-apns-conf.xml` (`3.4 KB`)
- `assets/vodafone-test-apns-conf.xml` (`1.6 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/hbpcd_lookup_tables.xml` (`512532` B)

