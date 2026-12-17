# Deep Reverse Engineering Analysis: `com.google.android.gsf`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.gsf` |
| **Label** | `Google Services Framework` |
| **APK Path** | `/system_ext/priv-app/GoogleServicesFramework/GoogleServicesFramework.apk` |
| **APK Size** | `5.44 MB` (`5,699,883` bytes) |
| **SHA-256** | `e12c09b9af8e97397b68a464ea5613033c0404471d5c8259906f24c4aaed8783` |
| **Version** | `14-10347885` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `com.google.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,757` | **Methods**: `20,354` | **Fields**: `9,401` | **Strings**: `21,798`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.car.ui` | `368` |
| `com.google.android.gms` | `303` |
| `androidx.appcompat.widget` | `170` |
| `androidx.fragment.app` | `119` |
| `com.google.common.collect` | `113` |
| `androidx.recyclerview.widget` | `109` |
| `androidx.core.view` | `81` |
| `android.car` | `78` |
| `androidx.lifecycle` | `78` |
| `com.google.android.pano` | `74` |
| `androidx.appcompat.app` | `67` |
| `androidx.emoji2.text` | `56` |
| `androidx.preference` | `53` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.core.app` | `44` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `android.car.media` | `32` |
| `androidx.core.widget` | `31` |
| `androidx.profileinstaller` | `30` |
| `android.car.hardware.property` | `29` |
| `androidx.constraintlayout.widget` | `28` |
| `android.car.occupantconnection` | `24` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `22` |
| `android.car.drivingstate` | `21` |
| `android.car.occupantawareness` | `20` |
| `android.car.watchdog` | `20` |
| `androidx.core.view.accessibility` | `20` |
| `com.android.car.internal` | `20` |
| `android.car.cluster` | `19` |
| `android.car.input` | `18` |
| `androidx.appcompat.view` | `18` |

### AIDL / Binder IPC Stubs

- `android.car.IAppFocus$Stub`
- `android.car.IAppFocus$Stub$Proxy`
- `android.car.ICar$Stub`
- `android.car.ICar$Stub$Proxy`
- `android.car.ICarBugreportCallback$Stub`
- `android.car.ICarBugreportService$Stub`
- `android.car.ICarBugreportService$Stub$Proxy`
- `android.car.ICarOccupantZone$Stub`
- `android.car.ICarOccupantZone$Stub$Proxy`
- `android.car.ICarOccupantZoneCallback$Stub`
- `android.car.ICarProjection$Stub`
- `android.car.ICarProjection$Stub$Proxy`
- `android.car.ICarProjectionKeyEventHandler$Stub`
- `android.car.ICarResultReceiver$Stub`
- `android.car.ICarUserService$Stub`
- `android.car.ICarUserService$Stub$Proxy`
- `android.car.IExperimentalCarUserService$Stub`
- `android.car.IExperimentalCarUserService$Stub$Proxy`
- `android.car.admin.ICarDevicePolicyService$Stub`
- `android.car.admin.ICarDevicePolicyService$Stub$Proxy`
- `android.car.app.ICarActivityService$Stub`
- `android.car.app.ICarActivityService$Stub$Proxy`
- `android.car.cluster.IClusterHomeService$Stub`
- `android.car.cluster.IClusterHomeService$Stub$Proxy`
- `android.car.cluster.IClusterNavigationStateListener$Stub`
- `android.car.cluster.IClusterStateListener$Stub`
- `android.car.cluster.renderer.IInstrumentClusterNavigation$Stub`
- `android.car.cluster.renderer.IInstrumentClusterNavigation$Stub$Proxy`
- `android.car.content.pm.ICarPackageManager$Stub`
- `android.car.content.pm.ICarPackageManager$Stub$Proxy`
- `android.car.diagnostic.ICarDiagnostic$Stub`
- `android.car.diagnostic.ICarDiagnostic$Stub$Proxy`
- `android.car.diagnostic.ICarDiagnosticEventListener$Stub`
- `android.car.drivingstate.ICarDrivingState$Stub`
- `android.car.drivingstate.ICarDrivingState$Stub$Proxy`
- `android.car.drivingstate.ICarUxRestrictionsChangeListener$Stub`
- `android.car.drivingstate.ICarUxRestrictionsManager$Stub`
- `android.car.drivingstate.ICarUxRestrictionsManager$Stub$Proxy`
- `android.car.evs.ICarEvsService$Stub`
- `android.car.evs.ICarEvsService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `1` | **Providers**: `6`
- **Uses Permissions**: `76` | **Custom Permissions**: `70` | **Shared Libraries**: `1`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.car.ui.plugin.PluginNameProvider` | `implicit` | — |
| `com.google.android.gsf.gservices.GservicesProvider` | `true` | — |
| `com.google.android.gsf.settings.GoogleSettingsProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.android.car.ui.core.CarUiInstaller` | `false` | — |
| `com.android.car.ui.core.SearchResultsProvider` | `true` | — |

### Custom Permissions Declared

- `android.server.checkin.CHECKIN.permission.C2D_MESSAGE`
- `androidx.core.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.fragment.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.legacy.coreui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `androidx.legacy.coreutils.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.vending.INTENT_VENDING_ONLY`
- `com.google.android.c2dm.permission.RECEIVE`
- `com.google.android.c2dm.permission.SEND`
- `com.google.android.googleapps.permission.GOOGLE_AUTH`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.ALL_SERVICES`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.OTHER_SERVICES`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.YouTubeUser`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.adsense`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.adwords`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.ah`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.android`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.androidsecure`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.blogger`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.cl`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.cp`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.dodgeball`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.doraemon`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.finance`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.gbase`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.geowiki`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.goanna_mobile`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.grandcentral`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.groups2`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.health`
- `com.google.android.googleapps.permission.GOOGLE_AUTH.ig`

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/main`
- `content://com.google.android.gsf.gservices/main_diff`
- `content://com.google.android.gsf.gservices/override`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.gsf.gservices/settings_default`
- `content://com.google.settings/partner`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`

