# Deep Reverse Engineering Analysis: `com.android.nfc`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.nfc` |
| **Label** | `Nfc Service` |
| **APK Path** | `/system/app/Nfc_st/Nfc_st.apk` |
| **APK Size** | `26.16 MB` (`27,428,075` bytes) |
| **SHA-256** | `8c0eff3cba9238cfdd05eef9bc4d692299a3bebbb14d9d599a728407cdcd0f2d` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.nfc` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `6,584` | **Methods**: `58,661` | **Fields**: `236,437` | **Strings**: `94,315`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines.flow` | `290` |
| `androidx.appcompat.widget` | `269` |
| `androidx.core.app` | `224` |
| `androidx.core.view` | `202` |
| `kotlinx.coroutines` | `179` |
| `androidx.fragment.app` | `159` |
| `com.android.nfc` | `155` |
| `kotlinx.coroutines.channels` | `136` |
| `kotlin.collections` | `132` |
| `kotlin` | `112` |
| `androidx.appcompat.app` | `105` |
| `androidx.lifecycle` | `100` |
| `kotlin.jvm.internal` | `92` |
| `miuix.appcompat.internal.app` | `89` |
| `kotlin.sequences` | `84` |
| `kotlinx.coroutines.internal` | `79` |
| `androidx.annotation` | `77` |
| `androidx.core.content` | `76` |
| `kotlin.text` | `69` |
| `androidx.emoji2.text` | `68` |
| `miuix.appcompat.internal.view` | `65` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `miuix.appcompat.app` | `62` |
| `androidx.activity` | `61` |
| `androidx.core.os` | `60` |
| `androidx.core.widget` | `60` |
| `androidx.core.graphics` | `58` |
| `com.android.nfc.cardemulation` | `57` |
| `androidx.profileinstaller` | `55` |
| `miuix.appcompat.app.floatingactivity` | `54` |
| `androidx.core.location` | `53` |
| `androidx.core.provider` | `52` |
| `androidx.core.util` | `52` |
| `com.android.vcard` | `52` |
| `kotlin.reflect` | `51` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.mediatek.nfcsettingsadapter.INfcSettingsAdapter$Stub`
- `com.mediatek.nfcsettingsadapter.INfcSettingsAdapter$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `8` | **Services**: `5` | **Receivers**: `4` | **Providers**: `2`
- **Uses Permissions**: `55` | **Custom Permissions**: `3` | **Shared Libraries**: `20`

### Activities (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.nfc.TechListChooserActivity` | `implicit` | — |
| `com.android.nfc.cardemulation.AppChooserActivity` | `implicit` | — |
| `com.android.nfc.cardemulation.TapAgainDialog` | `implicit` | — |
| `com.android.nfc.NfcRootActivity` | `implicit` | — |
| `com.android.nfc.handover.ConfirmConnectActivity` | `implicit` | — |
| `com.android.nfc.BeamShareActivity` | `false` | `android.intent.action.SEND`, `android.intent.category.DEFAULT`, `android.intent.action.SEND_MULTIPLE` |
| `com.android.nfc.ConfirmConnectToWifiNetworkActivity` | `implicit` | — |
| `com.android.nfc.st.MtkSecureElementConfirmActivity` | `implicit` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.nfc.beam.BeamSendService` | `implicit` | — |
| `com.android.nfc.beam.BeamReceiveService` | `implicit` | — |
| `com.android.nfc.handover.PeripheralHandoverService` | `implicit` | — |
| `com.android.nfc.cardemulation.ESEWalletDummyService` | `true` | `android.nfc.cardemulation.action.OFF_HOST_APDU_SERVICE`, `android.intent.category.DEFAULT` |
| `com.android.nfc.cardemulation.SIMWalletDummyService` | `true` | `android.nfc.cardemulation.action.OFF_HOST_APDU_SERVICE`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.nfc.NfcBootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.nfc.st.NfcSimStateObserver` | `true` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.android.nfc.NfcService$NotificationBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.nfc.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.nfc.permission.HCI_EVENT`
- `com.miui.nfc.permission.SEND_HCI_EVENT`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `animation`
- `appcompat`
- `blurdrawable`
- `com.st.android.nfc_extensions`
- `com.xiaomi.nfc`
- `core`
- `devicebaseinfo`
- `dynamicoverscroller`
- `folme`
- `graphics`
- `haptic`
- `miuixbasewidget`
- `nest`
- `pickerwidget`
- `popupwidget`
- `slidingwidget`
- `smooth`
- `springback`
- `viewpager`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.muiltdisplay_type`
- `persist.vendor.st_nfc_defaut_se`
- `persist.vendor.st_nfc_ignore_modem`
- `persist.vendor.st_nfc_modem_airplane`
- `ro.miui.customized.region`
- `ro.miui.notch`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.vendor.display.type`
- `ro.vendor.nfc.debounce_field_on`
- `ro.vendor.nfc.dispatch_optim`
- `ro.vendor.nfc.field_on_debounce`
- `ro.vendor.nfc.secure_display_optim`
- `ro.vendor.nfc.wallet_fusion`
- `ro.vendor.se.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/nfcee_access.xml`
- `/sys/devices/system/cpu/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`22`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/android.hardware.nfc@1.0.so` | `156.4 KB` |
| `lib/arm64-v8a/android.hardware.nfc@1.1.so` | `170.5 KB` |
| `lib/arm64-v8a/android.hardware.nfc@1.2.so` | `117.0 KB` |
| `lib/arm64-v8a/ld-android.so` | `9.2 KB` |
| `lib/arm64-v8a/libandroidicu.so` | `27.3 KB` |
| `lib/arm64-v8a/libbase.so` | `269.5 KB` |
| `lib/arm64-v8a/libc++.so` | `736.7 KB` |
| `lib/arm64-v8a/libchrome.so` | `1.26 MB` |
| `lib/arm64-v8a/libcutils.so` | `97.8 KB` |
| `lib/arm64-v8a/libdl_android.so` | `9.7 KB` |
| `lib/arm64-v8a/libevent.so` | `333.0 KB` |
| `lib/arm64-v8a/libhardware.so` | `10.5 KB` |
| `lib/arm64-v8a/libhidlbase.so` | `692.4 KB` |
| `lib/arm64-v8a/libicui18n.so` | `2.81 MB` |
| `lib/arm64-v8a/libicuuc.so` | `1.96 MB` |
| `lib/arm64-v8a/libstatslog.so` | `226.5 KB` |
| `lib/arm64-v8a/libstatspull.so` | `13.2 KB` |
| `lib/arm64-v8a/libstatssocket.so` | `13.4 KB` |
| `lib/arm64-v8a/libstnfc-nci.so` | `1.07 MB` |
| `lib/arm64-v8a/libstnfc_nci_jni.so` | `949.0 KB` |
| `lib/arm64-v8a/libutils.so` | `122.1 KB` |
| `lib/arm64-v8a/libvndksupport.so` | `10.5 KB` |

### Bundled Assets (`1` total, top 40 shown)

- `assets/star.png` (`3.8 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/file_paths.xml` (`392` B)
- `res/xml/mipay_aid_list.xml` (`644` B)
- `res/xml/uicc_aid_list.xml` (`644` B)

