# Deep Reverse Engineering Analysis: `com.android.provision`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.provision` |
| **Label** | `Provision` |
| **APK Path** | `/system_ext/priv-app/Provision/Provision.apk` |
| **APK Size** | `19.49 MB` (`20,432,766` bytes) |
| **SHA-256** | `1086f54d13cbd7be583b0357d5ad9da6a0d678ff1ec33682d7b92b10eba9990b` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5,079` | **Methods**: `52,676` | **Fields**: `63,631` | **Strings**: `52,527`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.protobuf` | `635` |
| `com.android.provision.fragment` | `204` |
| `androidx.appcompat.widget` | `158` |
| `com.android.provision.utils` | `154` |
| `androidx.fragment.app` | `130` |
| `androidx.recyclerview.widget` | `126` |
| `com.google.gson.internal` | `111` |
| `miuix.appcompat.internal.app` | `98` |
| `androidx.preference` | `88` |
| `com.xiaomi.idm.api` | `88` |
| `miuix.preference` | `86` |
| `com.android.provision.activities` | `84` |
| `androidx.core.view` | `82` |
| `com.android.provision` | `81` |
| `miuix.mgl` | `79` |
| `miuix.appcompat.internal.view` | `77` |
| `androidx.transition` | `69` |
| `com.xiaomi.idm.compat` | `69` |
| `androidx.appcompat.app` | `65` |
| `miuix.appcompat.app` | `65` |
| `androidx.window.layout` | `64` |
| `miuix.animation` | `63` |
| `androidx.lifecycle` | `60` |
| `miuix.appcompat.app.floatingactivity` | `54` |
| `miuix.animation.controller` | `51` |
| `androidx.constraintlayout.motion.utils` | `48` |
| `miuix.animation.internal` | `48` |
| `androidx.constraintlayout.motion.widget` | `47` |
| `com.android.provision.global` | `45` |
| `androidx.constraintlayout.core.widgets` | `44` |
| `androidx.appcompat.view.menu` | `43` |
| `miuix.mgl.physics` | `40` |
| `com.google.gson` | `38` |
| `miuix.animation.property` | `37` |
| `miuix.pickerwidget.widget` | `36` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.android.provision.IAnimCallback$Stub`
- `com.android.provision.IAnimCallback$Stub$Proxy`
- `com.android.provision.IProvisionAnim$Stub`
- `com.android.provision.IProvisionAnim$Stub$Proxy`
- `com.android.provision.miconnect.MiMoverService$Stub`
- `com.xiaomi.mi_connect_service.IApStateCallback$Stub`
- `com.xiaomi.mi_connect_service.IApStateCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IConnectionCallback$Stub`
- `com.xiaomi.mi_connect_service.IConnectionCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IDeviceScannerCallback$Stub`
- `com.xiaomi.mi_connect_service.IDeviceScannerCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IDpsMessageListener$Stub`
- `com.xiaomi.mi_connect_service.IDpsMessageListener$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IIDMClientCallback$Stub`
- `com.xiaomi.mi_connect_service.IIDMClientCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IIDMServiceProcCallback$Stub`
- `com.xiaomi.mi_connect_service.IIDMServiceProcCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IIPCDataCallback$Stub`
- `com.xiaomi.mi_connect_service.IIPCDataCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IMiConnect$Stub`
- `com.xiaomi.mi_connect_service.IMiConnect$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IMiConnectCallback$Stub`
- `com.xiaomi.mi_connect_service.IMiConnectCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.ISoundBoxWhiteNameCallBack$Stub`
- `com.xiaomi.mi_connect_service.ISoundBoxWhiteNameCallBack$Stub$Proxy`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `29` | **Services**: `3` | **Receivers**: `3` | **Providers**: `1`
- **Uses Permissions**: `29` | **Custom Permissions**: `5` | **Shared Libraries**: `9`

### Activities (`29`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.provision.activities.DefaultActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.activities.LanguagePickerActivity` | `implicit` | — |
| `com.android.provision.activities.InputMethodActivity` | `implicit` | — |
| `com.android.provision.activities.SimCardDetectionActivity` | `true` | — |
| `com.android.provision.activities.MultiSimSettingsActivity` | `implicit` | — |
| `com.android.provision.activities.OtherSettingsActivity` | `implicit` | — |
| `com.android.provision.activities.NavigationModePickerActivity` | `implicit` | — |
| `com.android.provision.activities.CarouselSettingActivity` | `implicit` | — |
| `com.android.provision.activities.LocationInformationActivity` | `implicit` | — |
| `com.android.provision.activities.CMTermsActivity` | `implicit` | — |
| `com.android.provision.activities.CongratulationActivity` | `implicit` | — |
| `com.android.provision.activities.InputMethodLicenseActivity` | `implicit` | — |
| `com.android.provision.activities.TermsActivity` | `implicit` | — |
| `com.android.provision.activities.VersionCheckActivity` | `implicit` | — |
| `com.android.provision.activities.AccountCheckActivity` | `implicit` | — |
| `com.android.provision.activities.LocalePickerActivity` | `implicit` | — |
| `com.android.provision.activities.GoogleAccountActivity` | `implicit` | — |
| `com.android.provision.activities.FingerprintActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.activities.CUTermsActivity` | `implicit` | — |
| `com.android.provision.activities.HomeSettingsActivity` | `implicit` | — |
| `com.android.provision.activities.BootVideoActivity` | `implicit` | — |
| `com.android.provision.activities.FontStyleActivity` | `implicit` | — |
| `com.android.provision.activities.SendUsageAndDiagnosticDataActvity` | `implicit` | — |
| `com.android.provision.global.CheckWifiActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.global.NoPairingActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.global.HavePairingActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.global.OemPostActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.global.GlobalDefaultActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.provision.global.SplitAndReorganizedFlow` | `true` | `android.intent.category.DEFAULT` |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.provision.ProvisionAnimService` | `true` | `miui.intent.action.OOBSERVICE`, `android.intent.category.DEFAULT` |
| `com.android.provision.global.ProvisionBackIconService` | `true` | `miui.intent.action.SHOW_BACKSERVICE`, `android.intent.category.DEFAULT` |
| `com.android.provision.StatusBarControllerService` | `true` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.provision.TimeReceiver` | `true` | — |
| `com.android.provision.global.EnableDataReceiver` | `implicit` | — |
| `com.android.provision.global.PartnerReceiver` | `true` | `com.android.setupwizard.action.PARTNER_CUSTOMIZATION` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.provision.provider.ProvisionProvider` | `true` | — |

### Custom Permissions Declared

- `android.provision.action.PROVISION_COMPLETE`
- `android.provision.action.PROVISION_START`
- `android.provision.permission.SEND_PROVISION_COMPLETE_BROADCAST`
- `com.android.provision.provider.READ_PROVIDER`
- `com.android.provision.provider.WRITE_PROVIDER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `flexible`
- `pinyin`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `spring`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.carrier.name`
- `persist.sys.carrier.subnetwork`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.facebook.partnerid`
- `persist.sys.language`
- `persist.sys.lockzone.channel`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.timezone`
- `persist.vendor.region.charger`
- `ro.miui.build.region`
- `ro.miui.carrier.cota`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.has_cust_partition`
- `ro.miui.has_gmscore`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.singlesim`
- `ro.miui.support.system.app.uninstall.v2`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.cert`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`

### ContentProvider URIs

- `content://com.android.provision.provider/`
- `content://com.android.provision.provider/appdata`
- `content://com.android.provision.provider/dotinfo`
- `content://com.android.thememanager.theme_provider`
- `content://com.miui.cotaservice.provisioned_settings`
- `content://com.miui.home.app.hide`
- `content://com.miui.home.launcher.settings`
- `content://com.miui.home.launcher.settings/settings`
- `content://com.miui.micloud`
- `content://com.miui.permcenter.privacycenter`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.miui.voiceassist.xiaoai.manager.provider/mode/voicetrigger`
- `content://com.xiaomi.finddevice.provider`
- `content://com.xiaomi.mipicks.dbcache`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_LICENSE`
- `com.miui.action.SIM_DETECTION`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.account.action.XIAOMI_ACCOUNT_WELCOME`
- `com.xiaomi.finddevice.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `miui.action.PROVISION_ANIM_END`
- `miui.intent.action.ACTION_DEFAULT_DATA_SLOT_CHANGED`
- `miui.intent.action.ACTION_DOWNLOAD_OOBE_THEMES`
- `miui.intent.action.OOBSERVICE`
- `miui.intent.action.SHOW_BACKSERVICE`
- `miui.intent.action.START_TALKBACK`
- `miui.intent.action.STOP_BACKSERVICE`
- `miui.intent.action.VIEW_LICENSE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libmglnative.so (external)` | `1021.9 KB` |
| `lib/arm64/libnative-jni.so (external)` | `5.8 KB` |

### Bundled Assets (`1` total, top 40 shown)

- `assets/pinyinindex.idf` (`52.9 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/multisim_settings.xml` (`700` B)
- `res/xml/other_settings.xml` (`3384` B)
- `res/xml/timezones.xml` (`9168` B)

