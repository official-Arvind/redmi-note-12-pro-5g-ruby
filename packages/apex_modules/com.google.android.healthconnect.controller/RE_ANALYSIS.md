# Deep Reverse Engineering Analysis: `com.google.android.healthconnect.controller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.healthconnect.controller` |
| **Label** | `Health Connect` |
| **APK Path** | `/apex/com.android.healthfitness/priv-app/HealthConnectControllerGoogle@351511060/HealthConnectControllerGoogle.apk` |
| **APK Size** | `13.35 MB` (`13,999,579` bytes) |
| **SHA-256** | `c92910a1c0e191cb681f306f51d144d8ae5ed9bea0b6d2058c65fdaef570efa8` |
| **Version** | `15` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,754` | **Methods**: `32,451` | **Fields**: `21,802` | **Strings**: `33,265`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.healthconnect.controller` | `2135` |
| `com.google.android.material` | `360` |
| `androidx.compose.ui.text` | `244` |
| `androidx.compose.ui.platform` | `223` |
| `androidx.wear.compose.foundation` | `198` |
| `androidx.compose.runtime` | `178` |
| `androidx.compose.foundation.lazy` | `167` |
| `androidx.compose.foundation.gestures` | `162` |
| `androidx.compose.animation.core` | `160` |
| `androidx.compose.ui.graphics` | `159` |
| `androidx.compose.ui.node` | `139` |
| `androidx.compose.foundation` | `128` |
| `androidx.appcompat.widget` | `122` |
| `androidx.wear.compose.material` | `121` |
| `androidx.window.embedding` | `111` |
| `androidx.recyclerview.widget` | `104` |
| `androidx.navigation` | `100` |
| `kotlinx.coroutines` | `99` |
| `androidx.compose.ui.layout` | `94` |
| `androidx.compose.foundation.layout` | `94` |
| `androidx.fragment.app` | `94` |
| `androidx.compose.animation` | `86` |
| `androidx.wear.compose.material3` | `85` |
| `androidx.lifecycle` | `79` |
| `androidx.compose.ui.input` | `78` |
| `androidx.core.view` | `72` |
| `androidx.compose.foundation.text` | `70` |
| `androidx.preference` | `67` |
| `androidx.collection` | `65` |
| `com.google.android.setupdesign` | `65` |
| `androidx.navigation.compose` | `61` |
| `com.google.android.setupcompat` | `59` |
| `kotlinx.coroutines.flow` | `56` |
| `androidx.compose.runtime.external` | `53` |
| `androidx.compose.runtime.snapshots` | `48` |

### AIDL / Binder IPC Stubs

- `com.google.android.setupcompat.ISetupCompatService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `15` | **Services**: `0` | **Receivers**: `2` | **Providers**: `2`
- **Uses Permissions**: `19` | **Custom Permissions**: `102` | **Shared Libraries**: `4`

### Activities (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.healthconnect.controller.navigation.TrampolineActivity` | `true` | `android.health.connect.action.HEALTH_HOME_SETTINGS`, `android.health.connect.action.MANAGE_HEALTH_DATA`, `android.intent.action.MAIN` |
| `com.android.healthconnect.controller.LegacySettingsEntryPoint` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.PermissionControllerEntryPoint` | `true` | `android.health.connect.action.MANAGE_HEALTH_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.MainActivity` | `false` | — |
| `com.android.healthconnect.controller.migration.MigrationActivity` | `true` | `android.health.connect.action.MIGRATION`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.data.DataManagementActivity` | `false` | — |
| `com.android.healthconnect.controller.permissions.shared.SettingsActivity` | `false` | — |
| `com.android.healthconnect.controller.permissions.app.wear.WearViewAppInfoPermissionsActivity` | `false` | — |
| `com.android.healthconnect.controller.permissions.connectedapps.wear.WearSettingsPermissionActivity` | `false` | — |
| `com.android.healthconnect.controller.permissions.request.PermissionsActivity` | `true` | `android.health.connect.action.REQUEST_HEALTH_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.permissions.request.wear.WearGrantPermissionsActivity` | `false` | — |
| `com.android.healthconnect.controller.route.RouteRequestActivity` | `true` | `android.health.connect.action.REQUEST_EXERCISE_ROUTE`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.onboarding.OnboardingActivity` | `false` | — |
| `com.android.healthconnect.controller.exportimport.ExportSetupActivity` | `false` | `android.health.connect.action.START_EXPORT_SETUP`, `android.intent.category.DEFAULT` |
| `com.android.healthconnect.controller.exportimport.ImportFlowActivity` | `false` | `android.health.connect.action.START_IMPORT_FLOW`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.healthconnect.controller.safetycenter.SafetySourceBroadcastReceiver` | `true` | `android.safetycenter.action.REFRESH_SAFETY_SOURCES`, `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.healthconnect.controller.searchindexables.HealthConnectSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `android.health.connect.action.HEALTH_CONNECT_MIGRATION_READY`
- `android.permission-group.HEALTH`
- `android.permission.MANAGE_HEALTH_DATA`
- `android.permission.MANAGE_HEALTH_PERMISSIONS`
- `android.permission.health.READ_ACTIVE_CALORIES_BURNED`
- `android.permission.health.READ_ACTIVITY_INTENSITY`
- `android.permission.health.READ_BASAL_BODY_TEMPERATURE`
- `android.permission.health.READ_BASAL_METABOLIC_RATE`
- `android.permission.health.READ_BLOOD_GLUCOSE`
- `android.permission.health.READ_BLOOD_PRESSURE`
- `android.permission.health.READ_BODY_FAT`
- `android.permission.health.READ_BODY_TEMPERATURE`
- `android.permission.health.READ_BODY_WATER_MASS`
- `android.permission.health.READ_BONE_MASS`
- `android.permission.health.READ_CERVICAL_MUCUS`
- `android.permission.health.READ_DISTANCE`
- `android.permission.health.READ_ELEVATION_GAINED`
- `android.permission.health.READ_EXERCISE`
- `android.permission.health.READ_EXERCISE_ROUTE`
- `android.permission.health.READ_EXERCISE_ROUTES`
- `android.permission.health.READ_FLOORS_CLIMBED`
- `android.permission.health.READ_HEALTH_DATA_HISTORY`
- `android.permission.health.READ_HEALTH_DATA_IN_BACKGROUND`
- `android.permission.health.READ_HEART_RATE`
- `android.permission.health.READ_HEART_RATE_VARIABILITY`
- `android.permission.health.READ_HEIGHT`
- `android.permission.health.READ_HYDRATION`
- `android.permission.health.READ_INTERMENSTRUAL_BLEEDING`
- `android.permission.health.READ_LEAN_BODY_MASS`
- `android.permission.health.READ_MEDICAL_DATA_ALLERGIES_INTOLERANCES`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.BUG_REPORT`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.SHOW_APP_INFO`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_PERMISSION_USAGE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`78.7 KB`)

### `res/xml/` Configuration Files (`31`)

- `res/xml/access_screen.xml` (`932` B)
- `res/xml/add_an_app_screen.xml` (`240` B)
- `res/xml/additional_access_screen.xml` (`1648` B)
- `res/xml/additional_permissions_screen.xml` (`948` B)
- `res/xml/all_data_screen.xml` (`1212` B)
- `res/xml/app_data_screen.xml` (`1344` B)
- `res/xml/auto_delete_screen.xml` (`656` B)
- `res/xml/backup_and_restore_settings_screen.xml` (`1088` B)
- `res/xml/combined_permissions_screen.xml` (`868` B)
- `res/xml/connected_app_screen.xml` (`1224` B)
- `res/xml/connected_apps_screen.xml` (`1740` B)
- `res/xml/data_sources_and_priority_screen.xml` (`1124` B)
- `res/xml/empty_preference_screen.xml` (`240` B)
- `res/xml/health_data_access_screen.xml` (`1488` B)
- `res/xml/health_data_all_categories_screen.xml` (`420` B)
- `res/xml/health_data_categories_screen.xml` (`1084` B)
- `res/xml/health_permission_types_screen.xml` (`1360` B)
- `res/xml/help_and_feedback_screen.xml` (`1216` B)
- `res/xml/home_preference_screen.xml` (`1504` B)
- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/new_manage_data_screen.xml` (`1168` B)
- `res/xml/permissions_screen.xml` (`1116` B)
- `res/xml/permissions_screen_medical_write.xml` (`1008` B)
- `res/xml/recent_access_preference_screen.xml` (`928` B)
- `res/xml/scheduled_export_screen.xml` (`916` B)
- `res/xml/search_apps_screen.xml` (`1060` B)
- `res/xml/settings_combined_permissions_screen.xml` (`876` B)
- `res/xml/settings_manage_app_permission_screen.xml` (`1432` B)
- `res/xml/settings_manage_permission_screen.xml` (`832` B)
- `res/xml/settingslib_button_shape_state_list.xml` (`748` B)

