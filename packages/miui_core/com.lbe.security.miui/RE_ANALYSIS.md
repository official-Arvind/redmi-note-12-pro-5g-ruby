# Deep Reverse Engineering Analysis: `com.lbe.security.miui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.lbe.security.miui` |
| **Label** | `Permissions` |
| **APK Path** | `/system_ext/priv-app/AuthManager/AuthManager.apk` |
| **APK Size** | `8.35 MB` (`8,753,047` bytes) |
| **SHA-256** | `3d7534d344942e135af54f4c3f5173cd79f99a4ee09cb7b73b85913d3cab8f52` |
| **Version** | `1.8.4` (code `184`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,095` | **Methods**: `28,399` | **Fields**: `62,707` | **Strings**: `28,323`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.lbe.security.service` | `150` |
| `androidx.appcompat.widget` | `149` |
| `androidx.fragment.app` | `112` |
| `androidx.recyclerview.widget` | `108` |
| `miuix.appcompat.internal.app` | `88` |
| `E` | `81` |
| `com.lbe.protocol` | `68` |
| `miuix.appcompat.app` | `65` |
| `miuix.animation` | `63` |
| `androidx.lifecycle` | `62` |
| `androidx.transition` | `61` |
| `androidx.appcompat.app` | `59` |
| `com.google.protobuf` | `54` |
| `miuix.animation.controller` | `51` |
| `com.lbe.security.utility` | `49` |
| `miuix.animation.internal` | `48` |
| `miuix.animation.property` | `37` |
| `miuix.appcompat.internal.view` | `37` |
| `i` | `35` |
| `P0` | `34` |
| `miuix.preference` | `34` |
| `com.miui.permission` | `33` |
| `miuix.animation.utils` | `33` |
| `miuix.animation.physics` | `32` |
| `miuix.pickerwidget.widget` | `31` |
| `miuix.animation.easing` | `31` |
| `miuix.animation.function` | `28` |
| `miuix.animation.motion` | `28` |
| `H` | `24` |
| `s1` | `24` |
| `B` | `23` |
| `F` | `23` |
| `androidx.preference` | `23` |
| `com.lbe.security.ui` | `23` |
| `com.miui.support.cardview` | `23` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `com.android.internal.app.ILocationBlurry$Stub`
- `com.android.internal.app.ILocationBlurry$Stub$Proxy`
- `com.android.internal.app.IMessenger$Stub`
- `com.android.internal.app.IMessenger$Stub$Proxy`
- `com.android.internal.app.IOpsCallback$Stub`
- `com.android.internal.app.IOpsCallback$Stub$Proxy`
- `com.android.internal.app.IWakePathCallback$Stub`
- `com.android.internal.app.IWakePathCallback$Stub$Proxy`
- `miui.process.IForegroundInfoListener$Stub`
- `miui.process.IForegroundInfoListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `3` | **Receivers**: `3` | **Providers**: `5`
- **Uses Permissions**: `53` | **Custom Permissions**: `3` | **Shared Libraries**: `11`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.lbe.security.ui.RequestPermissionActivity` | `true` | `com.miui.intent.action.REQUEST_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.lbe.security.modelocation.ModemLocationManagerActivity` | `false` | `miui.intent.action.MANAGER_MODEM_LOCATION`, `android.intent.category.DEFAULT` |
| `com.lbe.security.ui.CountdownDialogActivity` | `implicit` | — |
| `com.lbe.security.ui.NormalAlertActivity` | `false` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.lbe.security.service.SecurityService` | `false` | — |
| `com.lbe.security.service.provider.internal.CloudSyncJobService` | `implicit` | — |
| `com.lbe.security.service.provider.internal.DataUploaderJobService` | `implicit` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.lbe.security.service.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.updater.action.UPDATE_SUCCESSED`, `android.intent.action.PACKAGE_ADDED` |
| `com.lbe.security.service.PermissionChangeRecevier` | `true` | `miui.intent.action.PERMISSION_CHANGE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.lbe.security.service.provider.PermissionManagerProvider` | `true` | — |
| `com.lbe.security.service.su.SuContentProvider` | `true` | — |
| `com.lbe.security.service.provider.AutoStartManagerProvider` | `true` | — |
| `com.miui.storagepolicy.StoragePolicyProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `androidx.fragment.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.securitycenter.permission.modem_location`
- `miui.permission.READ_AND_WIRTE_PERMISSION_MANAGER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `flexible`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `spring`
- `textutilities`
- `transition`
- `visualcheck`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.bt_local_name`
- `persist.sys.fuse`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.p2p1_local_name`
- `persist.sys.p2p_local_name`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.carrier.cota`
- `ro.miui.cts`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.mtbftest`
- `ro.miui.opcust.version`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.first_api_level`
- `ro.product.locale.language`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://com.android.settings.cloud.CloudSettings/cloud_all_data`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/single`
- `content://com.lbe.security.miui.permmgr`
- `content://com.lbe.security.miui.permmgr/miui_permission_description_info`
- `content://com.lbe.security.miui.permmgr/miui_permission_record_info`
- `content://com.lbe.security.miui.permmgr/update/wakepath/whitelist`
- `content://com.lbe.security.miui.storagepolicy`
- `content://com.lbe.security.miui.storagepolicy/storagePolicy`
- `content://com.miui.monthreport/report_json`
- `content://com.miui.sec.THIRD_DESKTOP`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGE_APP_PERMISSION`
- `android.intent.action.MANAGE_APP_PERMISSIONS`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_INITIALIZE`
- `android.intent.action.USER_REMOVED`
- `com.miui.intent.action.CLIPBOARD_TIP`
- `miui.intent.aciton.ACTION_USING_PERMISSION_CHANGE`
- `miui.intent.aciton.ACTION_USING_STATUS_BAR_PERMISSION`
- `miui.intent.action.APP_PERM_EDITOR`
- `miui.intent.action.APP_PERM_EDITOR_PRIVATE`
- `miui.intent.action.APP_PRIVACY_DETAIL`
- `miui.intent.action.DELAY_UPDATE_WAKEPATH`
- `miui.intent.action.LICENSE_MANAGER`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`4` total, top 40 shown)

- `assets/preset_wakepath_ruleinfo.csv` (`5.7 KB`)
- `assets/readme.md` (`0.1 KB`)
- `assets/static_cache.db` (`10.0 KB`)
- `assets/static_satellites.json` (`4.1 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/custom_permissions.xml` (`5040` B)
- `res/xml/custom_permissions_cota.xml` (`1288` B)
- `res/xml/international_operator_custom_permissions.xml` (`128` B)

