# Deep Reverse Engineering Analysis: `com.android.providers.contacts`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.contacts` |
| **Label** | `Contacts Storage` |
| **APK Path** | `/system/priv-app/ContactsProvider/ContactsProvider.apk` |
| **APK Size** | `1.31 MB` (`1,371,354` bytes) |
| **SHA-256** | `2a0e97a90f8b9910622a2e7cd0c5cc3bbf6471e1363ef0ba38414bda513f4d6c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `510` | **Methods**: `5,092` | **Fields**: `1,617` | **Strings**: `9,480`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.contacts` | `228` |
| `com.miui.providers.contacts` | `119` |
| `com.google.common.collect` | `73` |
| `miuix.core.util` | `31` |
| `miuix.pinyin.utilities` | `10` |
| `com.android.vcard` | `9` |
| `com.google.common.base` | `8` |
| `com.android.miuicontacts.simcontacts` | `5` |
| `miuix.io` | `4` |
| `com.android.common.content` | `3` |
| `com.google.common.primitives` | `3` |
| `com.xiaomi.accountsdk.account` | `3` |
| `miuix.core.util.concurrent` | `3` |
| `com.xiaomi.accountsdk.utils` | `2` |
| `androidx.annotation` | `1` |
| `com.android.common.io` | `1` |
| `com.android.miuicontacts.i18n` | `1` |
| `com.android.miuicontacts.log` | `1` |
| `com.android.miuicontacts.msim` | `1` |
| `miui.os` | `1` |
| `miui.telephony` | `1` |
| `miui.telephony.phonenumber` | `1` |
| `miuix.graphics` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `2` | **Receivers**: `3` | **Providers**: `8`
- **Uses Permissions**: `27` | **Custom Permissions**: `3` | **Shared Libraries**: `7`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.contacts.debug.ContactsDumpActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.providers.contacts.sim.SimStateChangedService` | `false` | — |
| `com.miui.providers.contacts.service.KeepAliveService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.contacts.ContactsUpgradeReceiver` | `true` | `android.intent.action.PRE_BOOT_COMPLETED` |
| `com.android.providers.contacts.LocaleChangeReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.miui.providers.contacts.sim.SimContactInitReceiver` | `true` | `android.intent.action.SIM_STATE_CHANGED`, `com.android.contacts.intent.clear_sim_contacts`, `com.android.contacts.intent.sync_sim_contacts` |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.contacts.ContactsProvider2` | `true` | — |
| `com.android.providers.contacts.CallLogProvider` | `true` | — |
| `com.android.providers.contacts.CallComposerLocationProvider` | `true` | — |
| `com.android.providers.contacts.ShadowCallLogProvider` | `true` | — |
| `com.android.providers.contacts.VoicemailContentProvider` | `true` | — |
| `com.android.providers.contacts.debug.DumpFileProvider` | `true` | — |
| `com.miui.providers.contacts.volte.ExtraCallsProvider` | `true` | — |
| `com.miui.providers.contacts.T9Provider` | `true` | — |

### Custom Permissions Declared

- `android.contacts.permission.MANAGE_SIM_ACCOUNTS`
- `android.permission.SEND_CALL_LOG_CHANGE`
- `com.miui.providers.contacts.ContactsApp`

### Shared & Native Library Dependencies

- `com.miui.system`
- `core`
- `graphics`
- `javax.obex`
- `micloud-sdk`
- `org.apache.http.legacy`
- `pinyin`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.customized.region`
- `ro.vendor.miui.esim_mode`

### ContentProvider URIs

- `content://com.android.contacts.dumpfile`
- `content://com.miui.contacts`
- `content://icc/adn`
- `content://icc/isphonebookready`
- `content://icc/isusimphonebook`
- `content://icc/sdn`
- `content://mms-sms/recent-recipients`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.NEW_VOICEMAIL`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROVIDER_CHANGED`
- `android.intent.action.SEND`
- `android.intent.action.SIM_STATE_CHANGED`
- `miui.action.yellowpage.ACCOUNT_ACTION`
- `miui.intent.action.ACTION_ICC_REFRESH`
- `miui.intent.action.MI_CLOUD_SYNC_DELETE_NOTIFICATION`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`5` total, top 40 shown)

- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/yellowpage/CN/VERSION` (`0.0 KB`)
- `assets/yellowpage/CN/yellowpage.dat` (`12.4 KB`)
- `assets/yellowpage/IN/VERSION` (`0.0 KB`)
- `assets/yellowpage/IN/yellowpage.dat` (`13.1 KB`)

