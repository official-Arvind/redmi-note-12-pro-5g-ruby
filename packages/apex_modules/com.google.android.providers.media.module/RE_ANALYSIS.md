# Deep Reverse Engineering Analysis: `com.google.android.providers.media.module`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.providers.media.module` |
| **Label** | `Media picker` |
| **APK Path** | `/apex/com.android.mediaprovider/priv-app/MediaProviderGoogle@351512220/MediaProviderGoogle.apk` |
| **APK Size** | `12.67 MB` (`13,289,062` bytes) |
| **SHA-256** | `616c5a81947c272b9aa1b0b14e52144ec01d0b50a233c45739a0f65b46ed6b49` |
| **Version** | `15` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,283` | **Methods**: `52,915` | **Fields**: `23,931` | **Strings**: `54,775`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.exoplayer2` | `904` |
| `com.android.providers.media` | `692` |
| `com.google.android.material` | `470` |
| `com.bumptech.glide.load` | `368` |
| `androidx.appcompat.widget` | `167` |
| `androidx.media3.transformer` | `164` |
| `com.google.common.collect` | `152` |
| `androidx.media3.effect` | `136` |
| `androidx.media3.exoplayer` | `136` |
| `androidx.fragment.app` | `131` |
| `androidx.core.view` | `127` |
| `kotlinx.coroutines` | `119` |
| `androidx.media3.exoplayer.source` | `114` |
| `androidx.recyclerview.widget` | `111` |
| `androidx.room` | `105` |
| `androidx.media3.common` | `98` |
| `androidx.work` | `91` |
| `androidx.lifecycle` | `88` |
| `androidx.work.impl` | `83` |
| `androidx.preference` | `81` |
| `androidx.media3.extractor` | `73` |
| `androidx.appcompat.app` | `71` |
| `androidx.transition` | `71` |
| `androidx.work.impl.model` | `63` |
| `androidx.media3.exoplayer.drm` | `62` |
| `androidx.media3.extractor.text` | `61` |
| `androidx.media3.extractor.ts` | `60` |
| `androidx.activity` | `57` |
| `androidx.emoji2.text` | `57` |
| `androidx.media3.common.util` | `51` |
| `com.google.common.util` | `50` |
| `androidx.media3.exoplayer.analytics` | `50` |
| `androidx.work.impl.constraints` | `49` |
| `kotlinx.coroutines.internal` | `48` |
| `kotlinx.coroutines.flow` | `47` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `8` | **Receivers**: `11` | **Providers**: `5`
- **Uses Permissions**: `31` | **Custom Permissions**: `6` | **Shared Libraries**: `2`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.media.PermissionActivity` | `false` | — |
| `com.android.providers.media.CacheClearingActivity` | `true` | `android.os.storage.action.CLEAR_APP_CACHE`, `android.intent.category.DEFAULT` |
| `com.android.providers.media.photopicker.PhotoPickerActivity` | `true` | `android.provider.action.PICK_IMAGES`, `android.intent.category.DEFAULT` |
| `com.android.providers.media.photopicker.PhotoPickerGetContentActivity` | `true` | `android.intent.action.GET_CONTENT`, `android.intent.category.OPENABLE`, `android.intent.category.DEFAULT` |
| `com.android.providers.media.photopicker.PhotoPickerUserSelectActivity` | `true` | `android.provider.action.USER_SELECT_IMAGES_FOR_APP`, `android.intent.category.DEFAULT` |
| `com.android.providers.media.photopicker.PhotoPickerSettingsActivity` | `true` | `android.provider.action.PICK_IMAGES_SETTINGS`, `android.intent.category.DEFAULT`, `com.android.settings.action.IA_SETTINGS` |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.media.IdleService` | `true` | — |
| `com.android.providers.media.MediaService` | `true` | — |
| `com.android.providers.media.stableuris.job.StableUriIdleMaintenanceService` | `true` | — |
| `com.android.providers.media.fuse.ExternalStorageServiceImpl` | `true` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.media.MediaUpgradeReceiver` | `true` | `android.intent.action.PRE_BOOT_COMPLETED` |
| `com.android.providers.media.MediaReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCALE_CHANGED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.media.MediaProvider` | `true` | — |
| `com.android.providers.media.MediaDocumentsProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `com.android.providers.media.photopicker.PhotoPickerProvider` | `true` | — |
| `com.android.providers.media.photopicker.RemoteVideoPreviewProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.providers.media.module.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.providers.media.permission.ACCESS_MEDIA_OWNER_PACKAGE_NAME`
- `com.android.providers.media.permission.ACCESS_OEM_METADATA`
- `com.android.providers.media.permission.BIND_MEDIA_COGNITION_SERVICE`
- `com.android.providers.media.permission.BIND_OEM_METADATA_SERVICE`
- `com.android.providers.media.permission.MANAGE_CLOUD_MEDIA_PROVIDERS`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.fuse.backup.internal_db_backup`
- `persist.sys.fuse.backup.nextrowid_backup_frequency`
- `persist.sys.fuse.backup.nextrowid_enabled`
- `persist.sys.fuse.backup.public_db_backup`
- `persist.sys.fuse.disable_transcode_cache`
- `persist.sys.fuse.log`
- `persist.sys.fuse.shell.redaction-needed`
- `persist.sys.fuse.transcode_default`
- `persist.sys.fuse.transcode_enabled`
- `persist.sys.fuse.transcode_max_file_duration_ms`
- `persist.sys.fuse.transcode_notification`
- `persist.sys.fuse.transcode_user_control`

### ContentProvider URIs

- `content://media/`
- `content://media/media_grants`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_SCANNER_FINISHED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MEDIA_SCANNER_STARTED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PROFILE_ADDED`
- `android.intent.action.PROFILE_AVAILABLE`
- `android.intent.action.PROFILE_REMOVED`
- `android.intent.action.PROFILE_UNAVAILABLE`
- `android.intent.action.TIMEZONE_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/leveldb.so` | `1.11 MB` |
| `lib/arm64-v8a/libfuse.so` | `277.0 KB` |
| `lib/arm64-v8a/libfuse_jni.so` | `1.08 MB` |
| `lib/arm64-v8a/libleveldb_jni.so` | `249.3 KB` |

### Bundled Assets (`19` total, top 40 shown)

- `assets/NOTICE.html.gz` (`79.8 KB`)
- `assets/shaders/fragment_shader_alpha_scale_es2.glsl` (`1.0 KB`)
- `assets/shaders/fragment_shader_copy_es2.glsl` (`0.9 KB`)
- `assets/shaders/fragment_shader_hsl_es2.glsl` (`2.6 KB`)
- `assets/shaders/fragment_shader_lut_es2.glsl` (`4.7 KB`)
- `assets/shaders/fragment_shader_oetf_es3.glsl` (`4.2 KB`)
- `assets/shaders/fragment_shader_separable_convolution_es2.glsl` (`4.8 KB`)
- `assets/shaders/fragment_shader_transformation_es2.glsl` (`1.1 KB`)
- `assets/shaders/fragment_shader_transformation_external_yuv_es3.glsl` (`12.9 KB`)
- `assets/shaders/fragment_shader_transformation_hdr_internal_es3.glsl` (`12.3 KB`)
- `assets/shaders/fragment_shader_transformation_sdr_external_es2.glsl` (`5.0 KB`)
- `assets/shaders/fragment_shader_transformation_sdr_internal_es2.glsl` (`6.3 KB`)
- `assets/shaders/fragment_shader_transformation_sdr_oetf_es2.glsl` (`3.1 KB`)
- `assets/shaders/fragment_shader_transformation_ultra_hdr_es3.glsl` (`9.3 KB`)
- `assets/shaders/insert_overlay_fragment_shader_methods.glsl` (`0.9 KB`)
- `assets/shaders/insert_ultra_hdr.glsl` (`2.8 KB`)
- `assets/shaders/vertex_shader_thumbnail_strip_es2.glsl` (`1.2 KB`)
- `assets/shaders/vertex_shader_transformation_es2.glsl` (`1.1 KB`)
- `assets/shaders/vertex_shader_transformation_es3.glsl` (`1.1 KB`)

### `res/xml/` Configuration Files (`2`)

- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/pref_screen_picker_settings.xml` (`128` B)

