# Deep Reverse Engineering Analysis: `com.miui.misightservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.misightservice` |
| **Label** | `System quality monitoring` |
| **APK Path** | `/system_ext/app/MiSightService/MiSightService.apk` |
| **APK Size** | `10.12 MB` (`10,613,576` bytes) |
| **SHA-256** | `ecfa2ce7f9b5d8c68f06544af965fe11abbc62ad0d1d860f64bc14afb73072bd` |
| **Version** | `0.9.5` (code `20220706`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `4,581` | **Methods**: `44,035` | **Fields**: `143,267` | **Strings**: `56,643`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.fasterxml.jackson.databind` | `657` |
| `androidx.appcompat.widget` | `161` |
| `androidx.fragment.app` | `131` |
| `com.google.gson.internal` | `130` |
| `com.fasterxml.jackson.core` | `117` |
| `androidx.transition` | `106` |
| `com.xiaomi.onetrack.util` | `88` |
| `miuix.appcompat.internal.app` | `84` |
| `okhttp3` | `76` |
| `miuix.appcompat.app` | `73` |
| `com.fasterxml.jackson.annotation` | `68` |
| `miuix.appcompat.internal.view` | `65` |
| `miuix.transition` | `60` |
| `androidx.appcompat.app` | `59` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `com.xiaomi.onetrack.api` | `54` |
| `miuix.animation` | `54` |
| `androidx.lifecycle` | `52` |
| `q` | `48` |
| `androidx.core.view` | `47` |
| `com.google.gson` | `46` |
| `androidx.constraintlayout.motion.widget` | `43` |
| `miuix.core.util` | `43` |
| `androidx.constraintlayout.core.widgets` | `40` |
| `com.miui.misightservice.misightserviceability` | `40` |
| `miuix.pickerwidget.widget` | `40` |
| `okhttp3.internal.http2` | `39` |
| `androidx.viewpager.widget` | `37` |
| `miuix.animation.controller` | `37` |
| `miuix.overscroller.internal.dynamicanimation` | `37` |
| `miuix.smooth` | `36` |
| `androidx.constraintlayout.widget` | `35` |
| `com.miui.misightservice.utils` | `35` |
| `miuix.animation.internal` | `33` |
| `miuix.animation.property` | `33` |

### AIDL / Binder IPC Stubs

- `android.MiSight.IMiSightNativeService$Stub`
- `android.MiSight.IMiSightNativeService$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.analytics.ITrackBinder$Stub`
- `com.miui.analytics.ITrackBinder$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `5` | **Receivers**: `4` | **Providers**: `0`
- **Uses Permissions**: `9` | **Custom Permissions**: `3` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misightservice.remotediagnosis.RemoteDiagnosisActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misightservice.remotediagnosis.RemoteDiagnosisDialogActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misightservice.MiSightManagerService` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.miui.misightservice.jobs.service.EventUploadJobService` | `implicit` | — |
| `com.miui.misightservice.jobs.service.EventUploadIntentService` | `implicit` | — |
| `com.miui.misightservice.misightserviceability.DetectionService` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.miui.misightservice.misightserviceability.IntelligenceDetectionJobService` | `implicit` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misightservice.MiSightReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.misight.intent.action.updateEvent`, `com.misightserviceability.intent.action.detection` |
| `com.miui.misightservice.DiagnosisReceiver` | `true` | `com.misightserviceability.intent.action.remotemessage` |
| `com.miui.misightservice.jobs.EventUploadReceiver` | `false` | — |
| `com.miui.misightservice.misightserviceability.IntelligenceNotificationReceiver` | `false` | — |

### Custom Permissions Declared

- `com.miui.misight.permission.BIND_SERVICE`
- `com.miui.misight.permission.diagnosis`
- `com.miui.misightservice.MiSightApplication`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.internal_trial_user`
- `persist.sys.misight.cfg`
- `persist.sys.misight.testmode`
- `persist.sys.miui.sno`
- `persist.sys.muiltdisplay_type`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.xiaomi.DFS.intent.action.ACTION_DFS_IMS_RECOVERY`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`6` total, top 40 shown)

- `assets/cloud_config.json` (`1.4 KB`)
- `assets/detection_analysis_config.json` (`41.8 KB`)
- `assets/detection_mode_config.json` (`4.5 KB`)
- `assets/detection_recovery_notificationStrategy.json` (`49.1 KB`)
- `assets/detection_recovery_strategys.json` (`51.5 KB`)
- `assets/detection_recovery_strategys_config.json` (`60.4 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/network_security_config.xml` (`860` B)

