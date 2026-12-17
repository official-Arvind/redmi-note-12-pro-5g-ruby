# Deep Reverse Engineering Analysis: `com.google.android.apps.wellbeing`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.wellbeing` |
| **Label** | `Digital Wellbeing` |
| **APK Path** | `/data/app/~~qhTM-6cg8I3YRB_u4cIQHQ==/com.google.android.apps.wellbeing-jmtQrZ5zxoHy9ddGobe9vA==/base.apk` |
| **APK Size** | `25.21 MB` (`26,436,487` bytes) |
| **SHA-256** | `b83e8f953589ace377a30cfe69e7ea4b6a75a5e6b0b2afedfd3eee46f9a925da` |
| **Version** | `1.51.1038751742 (899817)` (code `899817`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a armeabi-v7a x86 x86_64` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `17,215` | **Methods**: `111,829` | **Fields**: `65,205` | **Strings**: `64,701`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `15804` |
| `com.google.android.apps` | `252` |
| `j$.util.stream` | `155` |
| `com.google.android.gms` | `79` |
| `j$.util` | `79` |
| `org.chromium.net` | `66` |
| `com.android.appfunctions.schema` | `54` |
| `j$.nio.file` | `52` |
| `j$.nio.file.attribute` | `51` |
| `com.google.android.material` | `46` |
| `com.google.android.setupdesign` | `39` |
| `j$.time.chrono` | `37` |
| `j$.time` | `36` |
| `j$.time.format` | `28` |
| `j$.util.concurrent` | `28` |
| `com.android.settingslib.widget` | `26` |
| `com.google.android.libraries` | `25` |
| `j$.time.temporal` | `24` |
| `java.util.function` | `21` |
| `android.support.v7.widget` | `20` |
| `androidx.appfunctions.metadata` | `18` |
| `j$.desugar.sun.nio` | `17` |
| `j$.util.function` | `17` |
| `androidx.preference` | `15` |
| `androidx.appsearch.usagereporting` | `10` |
| `androidx.media` | `9` |
| `androidx.slice` | `8` |
| `com.google.apps.tiktok` | `8` |
| `java.nio.file` | `8` |
| `j$.time.zone` | `8` |
| `j$.nio.channels` | `7` |
| `androidx.appfunctions.internal.serializableproxies` | `6` |
| `com.google.android.setupcompat` | `6` |
| `kotlin.coroutines` | `6` |
| `android.view` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `98` | **Services**: `18` | **Receivers**: `76` | **Providers**: `4`
- **Uses Permissions**: `61` | **Custom Permissions**: `4` | **Shared Libraries**: `4`

### Activities (`98`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.wellbeing.flagtrivia.FlagTriviaActivity` | `false` | — |
| `com.google.android.apps.wellbeing.appdetails.components.ComponentDetailsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.appdetails.components.ui.preferences.ComponentDetailsPreferencesActivity` | `false` | — |
| `com.google.android.apps.wellbeing.appdetails.ui.preferences.AppDetailsPreferencesActivity` | `false` | — |
| `com.google.android.apps.wellbeing.appdetails.AppDetailsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.appdetails.AppDetailsMultiPaneActivity` | `true` | — |
| `com.google.android.apps.wellbeing.applimits.ui.preferences.apppicker.AppLimitsAppPickerActivity` | `false` | — |
| `com.google.android.apps.wellbeing.applimits.ui.preferences.editapplimit.EditAppLimitActivity` | `false` | — |
| `com.google.android.apps.wellbeing.applimits.ui.preferences.AppLimitsPreferencesActivity` | `false` | — |
| `com.google.android.apps.wellbeing.applimits.ui.AppLimitsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.autodnd.ui.AutoDndActivity` | `false` | `com.google.android.apps.wellbeing.autodnd.action.VIEW_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.autodnd.ui.AutoDndGesturesSettingsActivity` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT`, `com.google.android.apps.wellbeing.action.AUTO_DND` |
| `com.google.android.apps.wellbeing.common.ui.dialog.DialogActivity` | `false` | — |
| `com.google.android.apps.wellbeing.coughandsnore.consent.ui.CoughAndSnoreConsentActivity` | `false` | — |
| `com.google.android.apps.wellbeing.dashboard.ui.preferences.DashboardPreferencesActivity` | `false` | — |
| `com.google.android.apps.wellbeing.dashboard.DashboardActivity` | `false` | — |
| `com.google.android.apps.wellbeing.datamanagement.accessrequest.AccessRequestActivity` | `false` | — |
| `com.google.android.apps.wellbeing.datamanagement.optin.ui.SleepInsightOptInActivity` | `false` | — |
| `com.google.android.apps.wellbeing.datamanagement.ui.DataManagementActivity` | `false` | — |
| `com.google.android.apps.wellbeing.datamanagement.ui.ExportedDataAccessSettingsActivity` | `true` | `com.google.android.apps.wellbeing.action.VIEW_DATA_ACCESS_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.focusmode.quicksettings.ui.FocusModeQuickSettingsOnboardingActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.focusmode.schedule.FocusModeScheduleActivity` | `false` | — |
| `com.google.android.apps.wellbeing.focusmode.ui.FocusModeActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.focusmode.ui.FocusModeConfigActivity` | `true` | `com.google.android.apps.wellbeing.action.FOCUS_MODE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.focusmode.ui.FocusModeSettingsActivity` | `true` | `com.google.android.apps.wellbeing.focusmode.action.SEARCH_RESULT` |
| `com.google.android.apps.wellbeing.freshstart.FreshStartActivity` | `false` | — |
| `com.google.android.apps.wellbeing.kidsmanagement.supervision.auth.ui.AuthToggleSettingsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.kidsmanagement.supervision.ui.SupervisionLandingPageActivity` | `false` | — |
| `com.google.android.apps.wellbeing.kidsmanagement.supervision.ui.SuwSupervisionLandingPageActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.kidsmanagement.SupervisedMemberActivity` | `false` | — |
| `com.google.android.apps.wellbeing.mindfulnudge.ui.preferences.MindfulNudgePreferenceActivity` | `false` | — |
| `com.google.android.apps.wellbeing.mindfulnudge.ui.preferences.apppicker.MindfulNudgeAppPickerActivity` | `false` | — |
| `com.google.android.apps.wellbeing.mindfulnudge.ui.preferences.onboarding.MindfulNudgeOnboardingActivity` | `false` | — |
| `com.google.android.apps.wellbeing.mindfulnudge.ui.MindfulNudgeActivity` | `false` | — |
| `com.google.android.apps.wellbeing.multipane.MultiPaneTrampolineActivity` | `true` | `com.google.android.apps.wellbeing.action.LAUNCH_IN_MULTI_PANE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.settings.preferences.SettingsPreferenceActivity` | `false` | — |
| `com.google.android.apps.wellbeing.settings.SettingsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.sleepinsights.ui.dailyinsights.SleepInsightsDailyCardsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.sleepinsights.ui.SleepInsightsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.smartwrap.ui.SmartWrapActivity` | `false` | — |
| `com.google.android.apps.wellbeing.speedbumps.confirmapplaunch.ConfirmAppLaunchSpeedbumpsActivity` | `false` | — |
| `com.google.android.apps.wellbeing.speedbumps.confirmapplaunch.ConfirmAppLaunchSpeedbumpsListenerActivity` | `false` | — |
| `com.google.android.apps.wellbeing.speedbumps.confirmapplaunch.ConfirmAppLaunchSpeedbumpsDeepLink` | `false` | `android.intent.action.WELLBEING_CONFIRM_WITH_SPEEDBUMP`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.wellbeing.speedbumps.confirmapplaunch.overlay.SpeedbumpOverlayActivity` | `false` | — |
| `com.google.android.apps.wellbeing.speedbumps.ui.apppicker.AppPickerActivity` | `false` | — |

*...and 53 additional activities omitted for brevity.*

### Services (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.wellbeing.appfunctions.WellbeingAppFunctionService` | `true` | — |
| `com.google.android.apps.wellbeing.autodnd.impl.AutoDndJobService` | `false` | — |
| `com.google.android.apps.wellbeing.azr.impl.AzrConditionProviderService` | `true` | — |
| `com.google.android.apps.wellbeing.focusmode.manager.impl.FocusModeForegroundService` | `false` | — |
| `com.google.android.apps.wellbeing.focusmode.quicksettings.FocusModeTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.android.apps.wellbeing.screen.ui.GrayscaleTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.android.apps.wellbeing.task.TaskManagerForegroundService` | `false` | — |
| `com.google.android.apps.wellbeing.walkingdetection.WalkCounterService` | `false` | — |
| `com.google.android.apps.wellbeing.web.wellbeing.impl.WellbeingService` | `true` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`76`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.wellbeing.alarm.NextAlarmClockChangedReceiver_Receiver` | `false` | `android.app.action.NEXT_ALARM_CLOCK_CHANGED` |
| `com.google.android.apps.wellbeing.ambientcontext.AmbientContextEventDetectedReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.ambientcontext.action.AMBIENT_CONTEXT_EVENTS_DETECTED` |
| `com.google.android.apps.wellbeing.api.launcher.impl.LauncherActionBroadcastReceiver_Receiver` | `false` | — |
| `com.google.android.apps.wellbeing.appconfig.limit.impl.MidnightAlarmBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.appconfig.limit.action.MIDNIGHT_ALARM_TRIGGERED` |
| `com.google.android.apps.wellbeing.appconfig.limit.impl.AppUsageObserverBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.appconfig.limit.action.APP_USAGE_OBSERVER_TRIGGERED` |
| `com.google.android.apps.wellbeing.appconfig.limit.impl.AppUsageLimitObserverBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.appconfig.limit.action.APP_USAGE_LIMIT_OBSERVER_TRIGGERED` |
| `com.google.android.apps.wellbeing.appconfig.service.impl.UsageLimitServicePackageReplacedBroadcastReceiver_Receiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.wellbeing.appconfig.sessiontimer.impl.SessionEndedBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.appconfig.sessiontimer.action.SESSION_ENDED_TRIGGERED` |
| `com.google.android.apps.wellbeing.appconfig.sessiontimer.impl.SessionStepBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.appconfig.sessiontimer.action.SESSION_STEP_TRIGGERED` |
| `com.google.android.apps.wellbeing.appconfig.suspend.impl.PackageUnsuspendedManuallyBroadcastReceiver_Receiver` | `false` | `android.intent.action.PACKAGE_UNSUSPENDED_MANUALLY` |
| `com.google.android.apps.wellbeing.appindexing.impl.WellbeingAppIndexingUpdateReceiver_Receiver` | `true` | — |
| `com.google.android.apps.wellbeing.autodnd.discovery.AutoDndDiscoveryNotificationDismissedReceiver_Receiver` | `false` | — |
| `com.google.android.apps.wellbeing.autodnd.impl.AutoDndFeedbackReceiver_Receiver` | `false` | — |
| `com.google.android.apps.wellbeing.autodnd.impl.AutoDndFenceBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.autodnd.action.SHUSH_FENCE_TRIGGERED` |
| `com.google.android.apps.wellbeing.autodnd.impl.AutoDndModuleTriggerReceiver_Receiver` | `true` | `com.google.android.apps.wellbeing.autodnd.action.MODULE_SHUSH_TRIGGER` |
| `com.google.android.apps.wellbeing.bedtime.manager.SyncBedtimeBroadcastReceiver_Receiver` | `true` | `com.google.android.deskclock.action.BEDTIME_CHANGED` |
| `com.google.android.apps.wellbeing.common.notification.channelstate.NotificationChannelStateChangeReceiver_Receiver` | `false` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.LocaleChangedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.TimezoneChangedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.BootCompletedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.LockedBootCompletedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.MyPackageReplacedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.PackageFullyRemovedCoalescedBroadcast_Receiver` | `false` | `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.ScheduleExactAlarmPermissionChangedCoalescedBroadcast_Receiver` | `false` | `android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED` |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.ContextManagerRestartedCoalescedBroadcast_Receiver` | `true` | — |
| `com.google.android.apps.wellbeing.common.receiver.coalescedreceivers.AzrStatusChangedCoalescedBroadcast_Receiver` | `false` | `android.app.action.AUTOMATIC_ZEN_RULE_STATUS_CHANGED` |
| `com.google.android.apps.wellbeing.experiments.listener.impl.PhenotypeConfigurationChangedBroadcastReceiver_Receiver` | `true` | — |
| `com.google.android.apps.wellbeing.fences.power.PowerFenceReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.action.POWER_CHARGING_FENCE` |
| `com.google.android.apps.wellbeing.fences.power.WirelessPowerFenceReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.action.WIRELESS_POWER_CHARGING_FENCE` |
| `com.google.android.apps.wellbeing.fences.power.PowerModuleTriggerReceiver_Receiver` | `true` | `com.google.android.apps.wellbeing.action.MODULE_POWER_TRIGGER` |
| `com.google.android.apps.wellbeing.fences.screen.ScreenOnOffReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.action.SCREEN_ON_OFF` |
| `com.google.android.apps.wellbeing.fences.screen.ScreenTurningOffReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.action.SCREEN_TURNING_OFF` |
| `com.google.android.apps.wellbeing.fences.shush.ShushStateChangeReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.action.SHUSH_STATE_CHANGE_ACTION` |
| `com.google.android.apps.wellbeing.fences.shush.ShushModuleTriggerReceiver_Receiver` | `true` | `com.google.android.apps.wellbeing.action.MODULE_SHUSH_TRIGGER` |
| `com.google.android.apps.wellbeing.focusmode.growth.OnBroadGrowthNotificationDismissedReceiver_Receiver` | `false` | — |
| `com.google.android.apps.wellbeing.focusmode.growth.OnScheduledNotificationAlarm_Receiver` | `false` | — |
| `com.google.android.apps.wellbeing.focusmode.manager.impl.FocusModeNotificationActionBroadcast_Receiver` | `false` | `com.google.android.apps.wellbeing.focusmode.action.TURN_OFF_NOW`, `com.google.android.apps.wellbeing.focusmode.action.RESUME`, `com.google.android.apps.wellbeing.focusmode.action.PAUSE` |
| `com.google.android.apps.wellbeing.focusmode.manager.impl.FocusModeRefreshStateBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.focusmode.action.ALARM_TRIGGERED` |
| `com.google.android.apps.wellbeing.powerstate.impl.PowerStateFenceBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.powerstate.action.POWER_STATE_FENCE_TRIGGERED` |
| `com.google.android.apps.wellbeing.powerstate.impl.PowerStateNestDockSignalsReceiver_Receiver` | `true` | — |
| `com.google.android.apps.wellbeing.schedule.impl.ScheduleAlarmBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.schedule.impl.action.SCHEDULE_ALARM_TRIGGERED` |
| `com.google.android.apps.wellbeing.sleepdetection.SleepDetectionResultBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.sleepdetection.action.SLEEP_SEGMENT_DETECTED` |
| `com.google.android.apps.wellbeing.sleepdetection.RefreshSleepDetectionRegistrationBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.sleepdetection.action.REFRESH_SLEEP_REGISTRATION` |
| `com.google.android.apps.wellbeing.smartwrap.SmartWrapOptOutReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.smartwrap.action.OPT_OUT` |
| `com.google.android.apps.wellbeing.smartwrap.SmartWrapNotificationDismissedReceiver_Receiver` | `false` | `com.google.android.apps.wellbeing.smartwrap.action.NOTIFICATION_DISMISSED` |

*...and 31 additional broadcast receivers omitted for brevity.*

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.wellbeing.api.impl.WellbeingSettingsProvider` | `true` | — |
| `com.google.android.apps.wellbeing.autodnd.ui.SettingsContentProvider` | `true` | — |
| `com.google.android.apps.wellbeing.searchindexables.impl.WellbeingSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.wellbeing.slices.impl.WellbeingSliceProvider` | `true` | `android.intent.action.VIEW` |

### Custom Permissions Declared

- `android.app.cross_profile_summary`
- `com.google.android.apps.wellbeing.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.wellbeing.Wellbeing_Application`
- `com.google.android.awareness.API_KEY`

### Shared & Native Library Dependencies

- `android.app.appfunctions.schema`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.appfunctions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.android.people`
- `content://com.google.android.apps.wellbeing.api`
- `content://com.google.android.apps.wellbeing.api/actions`
- `content://com.google.android.deskclock.provider`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://media/external/audio/media/50`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOCK_EVENT`
- `android.intent.action.INSTALL_PACKAGE`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_NEEDS_VERIFICATION`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.UNINSTALL_PACKAGE`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.1 KB` |
| `lib/armeabi-v7a/libandroidx.graphics.path.so` | `8.3 KB` |
| `lib/x86/libandroidx.graphics.path.so` | `8.2 KB` |
| `lib/x86_64/libandroidx.graphics.path.so` | `10.1 KB` |

### Bundled Assets (`18` total, top 40 shown)

- `assets/app_functions_schema.xsd` (`7.1 KB`)
- `assets/decision_rules.bin` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/images/goldie.webp` (`61.7 KB`)
- `assets/images/sunset.webp` (`35.3 KB`)
- `assets/phenotype/com_google_android_apps_wellbeing_device_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_kids_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_mdi_sync_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_surveys_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/tiktok_device_package_metadata.binarypb` (`4.2 KB`)
- `assets/phenotype/tiktok_directboot_package_metadata.binarypb` (`4.2 KB`)
- `assets/top_apps.binarypb` (`23.0 KB`)
- `assets/wellbeing_app_function_service.xml` (`42.5 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8404` B)

