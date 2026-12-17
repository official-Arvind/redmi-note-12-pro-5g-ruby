# Deep Reverse Engineering Analysis: `com.android.htmlviewer`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.htmlviewer` |
| **Label** | `HTML Viewer` |
| **APK Path** | `/system/priv-app/HTMLViewer/HTMLViewer.apk` |
| **APK Size** | `27.35 MB` (`28,681,151` bytes) |
| **SHA-256** | `c5a2421d669d46a6e6e7aeeab766289090f7d3aba43903cbfccf9466c04c3e00` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `7`
- **Total Classes**: `7,503` | **Methods**: `69,137` | **Fields**: `412,862` | **Strings**: `138,608`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines.flow` | `290` |
| `androidx.core.app` | `226` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `201` |
| `kotlinx.coroutines` | `179` |
| `androidx.fragment.app` | `159` |
| `kotlinx.coroutines.channels` | `136` |
| `android.support.v4.media` | `132` |
| `kotlin.collections` | `132` |
| `miuix.appcompat.internal.app` | `117` |
| `kotlin` | `112` |
| `androidx.media` | `103` |
| `androidx.lifecycle` | `100` |
| `miuix.appcompat.app` | `97` |
| `kotlin.jvm.internal` | `92` |
| `androidx.appcompat.app` | `90` |
| `kotlin.sequences` | `84` |
| `miuix.appcompat.internal.view` | `82` |
| `androidx.constraintlayout.core.motion` | `79` |
| `kotlinx.coroutines.internal` | `79` |
| `androidx.annotation` | `77` |
| `androidx.core.content` | `75` |
| `kotlin.text` | `69` |
| `androidx.emoji2.text` | `68` |
| `androidx.activity` | `63` |
| `miuix.animation` | `63` |
| `androidx.core.widget` | `62` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `androidx.core.os` | `60` |
| `androidx.core.graphics` | `58` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `androidx.core.location` | `57` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `androidx.constraintlayout.widget` | `56` |
| `androidx.profileinstaller` | `55` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.settings.aidl.IRemoteGetDeviceInfoService$Stub`
- `com.android.settings.aidl.IRemoteGetDeviceInfoService$Stub$Proxy`
- `com.android.settings.aidl.IRemoteRequest$Stub`
- `com.android.settings.aidl.IRemoteRequest$Stub$Proxy`
- `com.android.settings.aidl.IRequestCallback$Stub`
- `com.android.settings.aidl.IRequestCallback$Stub$Proxy`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub`
- `com.android.settings.services.IMemoryOptimizationInterface$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `10` | **Services**: `6` | **Receivers**: `7` | **Providers**: `3`
- **Uses Permissions**: `15` | **Custom Permissions**: `6` | **Shared Libraries**: `1`

### Activities (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.htmlviewer.HTMLViewerActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.system.LicenseActivity` | `true` | `miui.intent.action.VIEW_LICENSE`, `android.intent.category.DEFAULT` |
| `com.android.htmlviewer.PreInstalledApplicationViewer` | `true` | `miui.intent.action.VIEW_PRE_INSTALLED_APPLICATION`, `android.intent.category.DEFAULT` |
| `com.miui.system.PolicyActivity` | `true` | `miui.intent.action.VIEW_POLICY`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.openwifi.OpenWifiLogin` | `true` | `com.miui.action.OPEN_WIFI_LOGIN`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.passpointwifi.PasspointWifiLogin` | `true` | `com.miui.action.PASSPOINT_WIFI_LOGIN`, `android.intent.category.DEFAULT` |
| `com.android.settings.SettingsLicenseActivity` | `implicit` | — |
| `com.android.settings.ad.AdInstructionsActivity` | `implicit` | — |
| `com.android.settings.SettingsSafetyLegalActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.services.TransparentStubActivity` | `true` | — |

### Services (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.services.MiuiDeviceInfoService` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.services.RemoteRequestService` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.search.services.SettingsGlobalSearchService` | `false` | — |
| `com.android.settings.services.MemoryOptimizationService` | `true` | `miui.intent.action.MEMORY_OPTIMIZATION`, `miui.intent.action.MEMORY_OPTIMIZATION_INIT`, `android.intent.category.DEFAULT` |
| `com.android.settings.cloud.CloudJobService2` | `implicit` | — |
| `com.android.settings.cloud.CloudJobMobileDataService` | `implicit` | — |

### Broadcast Receivers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.wifi.openwifi.OpenWifiReceiver` | `true` | — |
| `com.android.settings.wifi.openwifi.CaptivePortalReceiver` | `true` | `com.miui.action.OPEN_WIFI_LOGIN` |
| `com.android.settings.wifi.passpointwifi.PasspointRegisterReceiver` | `true` | `com.miui.action.PASSPOINT_WIFI_LOGIN` |
| `com.android.settings.cloud.released.UpdateReleaseDataReceive` | `true` | `com.miui.action.UPDATE_RESTRICT_APP_DATA` |
| `com.android.settings.cloud.CloudControlBootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.provision.action.PROVISION_COMPLETE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `miui.settings.commonlib.ApplicationReceiverStub` | `true` | `miui.intent.action.RESTART_APP_STUB`, `android.intent.category.DEFAULT` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.search.provider.SettingsGlobalSearchProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.android.settings.cloud.CloudSettingsProvider` | `true` | — |

### Custom Permissions Declared

- `androidx.core.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.emoji2.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.legacy.v4.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.setting.permission.GLOBAL_SEARCH`
- `com.android.settings.MIUI_ACCESSIBILITY_RESTART`
- `com.android.settings.permission.CLOUD_SETTINGS_PROVIDER`

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.cid`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.released`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/update_cache`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.SHOW_MAGNIFIER`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1131` total, top 40 shown)

- `assets/aaid_global_en_US.html` (`2.2 KB`)
- `assets/aaid_global_es_US.html` (`2.5 KB`)
- `assets/aaid_global_zh_CN.html` (`2.1 KB`)
- `assets/aaid_global_zh_HK.html` (`2.1 KB`)
- `assets/aaid_global_zh_TW.html` (`2.1 KB`)
- `assets/ad_services.html` (`4.0 KB`)
- `assets/cn/pre_installed_application.html` (`68.7 KB`)
- `assets/cn_chinamobile/pre_installed_application.html` (`72.7 KB`)
- `assets/css/index.css` (`2.0 KB`)
- `assets/css/layout.css` (`11.6 KB`)
- `assets/image/default/privacy_truste.svg` (`13.9 KB`)
- `assets/image/zh_CN/privacy_truste.svg` (`11.7 KB`)
- `assets/image/zh_HK/privacy_truste.svg` (`13.0 KB`)
- `assets/image/zh_TW/privacy_truste.svg` (`13.0 KB`)
- `assets/js/jquery.min.js` (`103.8 KB`)
- `assets/license/br/pt_BR/copyright.html` (`2.7 KB`)
- `assets/license/br/pt_BR/eula.html` (`27.4 KB`)
- `assets/license/br/pt_BR/privacy.html` (`83.5 KB`)
- `assets/license/br/pt_BR/seal.webp` (`6.8 KB`)
- `assets/license/br/pt_BR/seal_cp_pt-br_l.webp` (`2.5 KB`)
- `assets/license/cn/bo_CN/ad_services.html` (`10.5 KB`)
- `assets/license/cn/bo_CN/contentcenter_privacy.html` (`62.5 KB`)
- `assets/license/cn/bo_CN/direct_app_privacy.html` (`68.4 KB`)
- `assets/license/cn/bo_CN/game_privacy.html` (`15.9 KB`)
- `assets/license/cn/bo_CN/instruction.html` (`34.9 KB`)
- `assets/license/cn/bo_CN/location_privacy.html` (`45.7 KB`)
- `assets/license/cn/bo_CN/lock_screen_privacy.html` (`67.2 KB`)
- `assets/license/cn/bo_CN/mi_fast_pair_privacy.html` (`46.5 KB`)
- `assets/license/cn/bo_CN/security_pad_privacy.html` (`96.6 KB`)
- `assets/license/cn/bo_CN/security_privacy.html` (`121.9 KB`)
- `assets/license/cn/bo_CN/xunlei_company_privacy.html` (`138.0 KB`)
- `assets/license/cn/bo_CN/xunlei_download_privacy.html` (`100.7 KB`)
- `assets/license/cn/en_US/ad_services.html` (`3.7 KB`)
- `assets/license/cn/en_US/contentcenter_privacy.html` (`22.0 KB`)
- `assets/license/cn/en_US/direct_app_privacy.html` (`35.7 KB`)
- `assets/license/cn/en_US/game_privacy.html` (`5.0 KB`)
- `assets/license/cn/en_US/instruction.html` (`13.4 KB`)
- `assets/license/cn/en_US/location_privacy.html` (`28.1 KB`)
- `assets/license/cn/en_US/lock_screen_privacy.html` (`25.8 KB`)
- `assets/license/cn/en_US/mi_fast_pair_privacy.html` (`16.3 KB`)

