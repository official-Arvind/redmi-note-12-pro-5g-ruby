# Deep Reverse Engineering Analysis: `com.google.android.permissioncontroller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.permissioncontroller` |
| **Label** | `Permission controller` |
| **APK Path** | `/apex/com.android.permission/priv-app/GooglePermissionController@351512100/GooglePermissionController.apk` |
| **APK Size** | `22.87 MB` (`23,985,526` bytes) |
| **SHA-256** | `fe8c05047945212be15d9f51ad351a9fc8680ca7af7ea983fb5e5a646b1927fd` |
| **Version** | `aml_per_351512100` (code `351512100`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `10,815` | **Methods**: `74,969` | **Fields**: `37,221` | **Strings**: `72,326`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.permissioncontroller.permission` | `1539` |
| `com.android.car.ui` | `552` |
| `com.google.android.material` | `402` |
| `androidx.compose.ui.text` | `386` |
| `androidx.compose.ui.graphics` | `272` |
| `androidx.compose.ui.platform` | `269` |
| `androidx.wear.compose.foundation` | `234` |
| `androidx.wear.compose.material3` | `228` |
| `com.android.permissioncontroller.safetycenter` | `224` |
| `androidx.compose.runtime` | `202` |
| `androidx.compose.foundation.lazy` | `191` |
| `com.android.permissioncontroller.role` | `182` |
| `androidx.compose.ui.node` | `177` |
| `androidx.compose.foundation.gestures` | `170` |
| `androidx.wear.compose.material` | `166` |
| `androidx.appcompat.widget` | `165` |
| `androidx.compose.animation.core` | `153` |
| `androidx.fragment.app` | `139` |
| `androidx.compose.foundation` | `137` |
| `androidx.window.embedding` | `132` |
| `androidx.core.view` | `129` |
| `com.google.protobuf` | `129` |
| `kotlinx.coroutines` | `129` |
| `androidx.recyclerview.widget` | `127` |
| `androidx.compose.foundation.layout` | `121` |
| `androidx.navigation` | `120` |
| `androidx.lifecycle` | `114` |
| `androidx.preference` | `112` |
| `androidx.compose.ui.layout` | `108` |
| `androidx.compose.ui.input` | `99` |
| `androidx.leanback.widget` | `87` |
| `androidx.collection` | `84` |
| `androidx.compose.foundation.text` | `77` |
| `androidx.transition` | `71` |
| `com.android.settingslib.widget` | `71` |

### AIDL / Binder IPC Stubs

- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `23` | **Services**: `12` | **Receivers**: `30` | **Providers**: `7`
- **Uses Permissions**: `56` | **Custom Permissions**: `2` | **Shared Libraries**: `4`

### Activities (`23`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.permissioncontroller.permission.ui.GrantPermissionsActivity` | `true` | `android.content.pm.action.REQUEST_PERMISSIONS`, `android.intent.category.DEFAULT`, `android.content.pm.action.REQUEST_PERMISSIONS_FOR_OTHER` |
| `com.android.permissioncontroller.permission.ui.PermissionDialogStreamingBlockedActivity` | `false` | — |
| `com.android.permissioncontroller.ecm.EnhancedConfirmationDialogActivity` | `true` | `android.app.ecm.action.SHOW_ECM_RESTRICTED_SETTING_DIALOG`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.permission.ui.v34.PermissionRationaleActivity` | `false` | — |
| `com.android.permissioncontroller.permission.ui.ManagePermissionsActivity` | `true` | `android.intent.action.MANAGE_APP_PERMISSIONS`, `android.intent.action.MANAGE_APP_PERMISSION`, `android.intent.action.MANAGE_PERMISSION_APPS` |
| `com.android.permissioncontroller.permission.ui.ManagePermissionsActivityAlias` | `true` | `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.permission.ui.ManagePermissionsActivityTrampoline` | `true` | `com.android.permissioncontroller.settingssearch.action.MANAGE_PERMISSION_APPS`, `com.android.permissioncontroller.settingssearch.action.REVIEW_PERMISSION_USAGE`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.permission.ui.legacy.AppPermissionActivity` | `false` | — |
| `com.android.permissioncontroller.permission.ui.ReviewPermissionsActivity` | `true` | `android.intent.action.REVIEW_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.safetycenter.ui.SafetyCenterQsActivity` | `true` | `android.intent.action.VIEW_SAFETY_CENTER_QS`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.permission.ui.LocationProviderInterceptDialog` | `false` | — |
| `com.android.permissioncontroller.permission.ui.ReviewOngoingUsageActivity` | `true` | `android.intent.action.REVIEW_ONGOING_PERMISSION_USAGE`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.permission.ui.ReviewAccessibilityServicesActivity` | `true` | `android.intent.action.REVIEW_ACCESSIBILITY_SERVICES`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.RequestRoleActivity` | `true` | `android.app.role.action.REQUEST_ROLE`, `android.intent.category.DEFAULT`, `android.telecom.action.CHANGE_DEFAULT_DIALER` |
| `com.android.permissioncontroller.role.ui.DefaultAppListActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.DefaultAppActivity` | `true` | `android.intent.action.MANAGE_DEFAULT_APP`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.HomeSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.SpecialAppAccessListActivity` | `true` | `android.intent.action.MANAGE_SPECIAL_APP_ACCESSES`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.SpecialAppAccessActivity` | `implicit` | — |
| `com.android.permissioncontroller.role.ui.RoleSearchTrampolineActivity` | `true` | `com.android.permissioncontroller.settingssearch.action.MANAGE_DEFAULT_APP`, `com.android.permissioncontroller.settingssearch.action.MANAGE_SPECIAL_APP_ACCESS`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.role.ui.v35.ChangeDefaultCardEmulationActivity` | `true` | `android.nfc.cardemulation.action.ACTION_CHANGE_DEFAULT`, `android.intent.category.DEFAULT` |
| `com.android.permissioncontroller.incident.ConfirmationActivity` | `false` | — |
| `com.android.permissioncontroller.safetycenter.ui.SafetyCenterActivity` | `true` | `android.intent.action.SAFETY_CENTER`, `android.service.quicksettings.action.QS_TILE_PREFERENCES`, `android.intent.category.DEFAULT` |

### Services (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$LocationAccessCheckJobService` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.NotificationListenerCheckJobService` | `implicit` | — |
| `com.android.permissioncontroller.hibernation.HibernationJobService` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.PermissionEventCleanupJobService` | `implicit` | — |
| `com.android.permissioncontroller.safetycenter.service.SafetyCenterBackgroundRefreshJobService` | `false` | — |
| `com.android.permissioncontroller.permission.service.v34.SafetyLabelChangesJobService` | `false` | — |
| `com.android.permissioncontroller.privacysources.AccessibilityJobService` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.PermissionControllerServiceImpl` | `true` | — |
| `com.android.permissioncontroller.permission.service.RuntimePermissionPresenterServiceLegacyImpl` | `true` | — |
| `com.android.role.controller.service.RoleControllerServiceImpl` | `true` | — |
| `com.android.permissioncontroller.permission.service.v33.SafetyCenterQsTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.permissioncontroller.auto.DrivingDecisionReminderService` | `implicit` | — |

### Broadcast Receivers (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$SetupPeriodicBackgroundLocationAccessCheck` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.permissioncontroller.action.SET_UP_LOCATION_ACCESS_CHECK` |
| `com.android.permissioncontroller.privacysources.SetupPeriodicNotificationListenerCheck` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.permissioncontroller.action.SET_UP_NOTIFICATION_LISTENER_CHECK` |
| `com.android.permissioncontroller.hibernation.HibernationBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.permissioncontroller.action.SET_UP_HIBERNATION`, `android.intent.action.TIME_SET` |
| `com.android.permissioncontroller.hibernation.DismissHandler` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$NotificationDeleteHandler` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$NotificationClickHandler` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$SafetyCenterPrimaryActionHandler` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$WarningCardDismissalHandler` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.LocationAccessCheck$PackageResetHandler` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.android.permissioncontroller.privacysources.NotificationListenerCheckNotificationDeleteHandler` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.DisableNotificationListenerComponentHandler` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.NotificationListenerActionCardDismissalReceiver` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.NotificationListenerPackageResetHandler` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.android.permissioncontroller.privacysources.SafetyCenterReceiver` | `true` | `android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED`, `android.safetycenter.action.REFRESH_SAFETY_SOURCES`, `android.intent.action.BOOT_COMPLETED` |
| `com.android.permissioncontroller.safetycenter.service.SafetyCenterBackgroundRefreshJobService$SetupSafetyCenterBackgroundRefreshReceiver` | `false` | `android.safetycenter.action.SAFETY_CENTER_ENABLED_CHANGED`, `android.intent.action.BOOT_COMPLETED` |
| `com.android.permissioncontroller.permission.service.v34.SafetyLabelChangesJobService$Receiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.permissioncontroller.action.SET_UP_SAFETY_LABEL_CHANGES_JOB` |
| `com.android.permissioncontroller.permission.service.v34.SafetyLabelChangesJobService$NotificationDeleteHandler` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.AccessibilityOnBootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.permissioncontroller.action.SET_UP_ACCESSIBILITY_CHECK` |
| `com.android.permissioncontroller.privacysources.AccessibilityWarningCardDismissalReceiver` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.AccessibilityRemoveAccessHandler` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.AccessibilityNotificationDeleteHandler` | `implicit` | — |
| `com.android.permissioncontroller.privacysources.AccessibilityPackageResetHandler` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.android.permissioncontroller.safetylabel.SafetyLabelChangedBroadcastReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `com.android.permissioncontroller.action.PACKAGE_ADDED_PERMISSIONCONTROLLER_FORWARDED` |
| `com.android.permissioncontroller.role.service.ClearUserDeniedReceiver` | `true` | `android.intent.action.PACKAGE_DATA_CLEARED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.android.permissioncontroller.permission.service.PersistedStoragePackageUninstalledReceiver` | `true` | `android.intent.action.PACKAGE_DATA_CLEARED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.android.permissioncontroller.permission.service.PermissionStorageTimeChangeReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET` |
| `com.android.permissioncontroller.incident.ConfirmationReceiver` | `true` | `android.intent.action.PENDING_INCIDENT_REPORTS_CHANGED` |
| `com.android.permissioncontroller.incident.ApprovalReceiver` | `false` | — |
| `com.android.permissioncontroller.permission.service.ExemptRestrictedPermission` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.car.ui.plugin.PluginNameProvider` | `implicit` | — |
| `com.android.permissioncontroller.permission.service.PermissionSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.android.permissioncontroller.role.service.RoleSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.android.permissioncontroller.safetycenter.service.SafetyCenterSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.android.car.ui.core.CarUiInstaller` | `false` | — |
| `com.android.car.ui.core.SearchResultsProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.permissioncontroller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.permissioncontroller.permission.MANAGE_ROLES_FROM_CONTROLLER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGE_APP_PERMISSION`
- `android.intent.action.MANAGE_APP_PERMISSIONS`
- `android.intent.action.MANAGE_PERMISSIONS`
- `android.intent.action.MANAGE_PERMISSION_APPS`
- `android.intent.action.MANAGE_PERMISSION_USAGE`
- `android.intent.action.MANAGE_UNUSED_APPS`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.REVIEW_APP_DATA_SHARING_UPDATES`
- `android.intent.action.REVIEW_PERMISSION_HISTORY`
- `android.intent.action.REVIEW_PERMISSION_USAGE`
- `android.intent.action.SAFETY_CENTER`
- `android.intent.action.SHOW_APP_INFO`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.UNINSTALL_PACKAGE`
- `android.intent.action.USER_ADDED`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`78.5 KB`)

### `res/xml/` Configuration Files (`12`)

- `res/xml/adjust_user_sensitive.xml` (`728` B)
- `res/xml/all_permissions.xml` (`500` B)
- `res/xml/allowed_denied.xml` (`932` B)
- `res/xml/allowed_denied_storage.xml` (`964` B)
- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/privacy_controls.xml` (`1308` B)
- `res/xml/roles.xml` (`90968` B)
- `res/xml/safety_center_dashboard.xml` (`1528` B)
- `res/xml/settingslib_button_shape_state_list.xml` (`748` B)
- `res/xml/settingslib_inner_corner_size_state_list.xml` (`740` B)
- `res/xml/uninstall_button_preference_widget.xml` (`1016` B)
- `res/xml/unused_app_categories.xml` (`384` B)

