# Deep Reverse Engineering Analysis: `com.android.cts.priv.ctsshim`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.cts.priv.ctsshim` |
| **APK Path** | `/apex/com.android.apex.cts.shim/priv-app/CtsShimPriv@MASTER/CtsShimPriv.apk` |
| **APK Size** | `154.1 KB` (`157,818` bytes) |
| **SHA-256** | `06510bde86ac9e1bf8d40e317a10995d1fd98a91e9c09876bb475a0903803a51` |
| **Version** | `14-10093150` (code `34`) |
| **SDK** | min `N/A` / target `28` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `12` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.InstallPriority` | `true` | `android.intent.action.SEARCH`, `android.intent.category.INFO`, `android.intent.action.VIEW` |
| `.UpgradeMatch` | `true` | `com.android.cts.action.MATCH`, `android.intent.category.INFO` |
| `.UpgradeMatchMultiple` | `true` | `com.android.cts.action.MATCH_MULTIPLE`, `android.intent.category.INFO`, `android.intent.category.DEFAULT` |
| `.UpgradeLowerPriority` | `true` | `com.android.cts.action.LOWER_PRIORITY`, `android.intent.category.INFO` |
| `.UpgradeActionSubset` | `true` | `com.android.cts.action.ACTION_SUB`, `com.android.cts.action.ACTION_SUB_2`, `com.android.cts.action.ACTION_SUB_3` |
| `.UpgradeCategorySubset` | `true` | `com.android.cts.action.CATEGORY_SUB`, `android.intent.category.INFO`, `android.intent.category.DEFAULT` |
| `.UpgradeSchemeSubset` | `true` | `com.android.cts.action.SCHEME_SUB` |
| `.UpgradeAuthoritySubset` | `true` | `com.android.cts.action.AUTHORITY_SUB` |
| `.UpgradeNewAction` | `true` | `com.android.cts.action.NEW_ACTION`, `android.intent.category.DEFAULT` |
| `.UpgradeNewCategory` | `true` | `com.android.cts.action.NEW_CATEGORY`, `android.intent.category.DEFAULT` |
| `.UpgradeNewScheme` | `true` | `com.android.cts.action.NEW_SCHEME` |
| `.UpgradeNewAuthority` | `true` | `com.android.cts.action.NEW_AUTHORITY` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libshim_jni.so` | `130.2 KB` |
| `lib/armeabi-v7a/libshim_jni.so` | `2.4 KB` |

