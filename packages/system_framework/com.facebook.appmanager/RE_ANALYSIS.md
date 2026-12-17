# Deep Reverse Engineering Analysis: `com.facebook.appmanager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.facebook.appmanager` |
| **Label** | `Meta App Manager` |
| **APK Path** | `/data/app/~~oh2Y74jS53lJpXs9fJfGtw==/com.facebook.appmanager-GnOnY10xbeTtLEGtIqAxSQ==/base.apk` |
| **APK Size** | `7.34 MB` (`7,697,943` bytes) |
| **SHA-256** | `932f94f5681fbabca08a92e49ee7ccb6279c0170a1a5d98490a6715b124cb7dd` |
| **Version** | `141.0.76` (code `1115698548`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/IMPORTED.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `9,061` | **Methods**: `62,932` | **Fields**: `31,192` | **Strings**: `47,906`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.facebook.oxygen.appmanager` | `2512` |
| `com.facebook.oxygen.common` | `508` |
| `com.facebook.analytics.structuredlogger` | `406` |
| `com.google.android.material` | `374` |
| `com.google.common.collect` | `294` |
| `com.facebook.analytics2.logger` | `231` |
| `com.facebook.preloads.platform` | `231` |
| `androidx.appcompat.widget` | `195` |
| `com.google.protobuf` | `168` |
| `androidx.core.view` | `137` |
| `androidx.fragment.app` | `134` |
| `kotlinx.coroutines` | `129` |
| `androidx.recyclerview.widget` | `114` |
| `androidx.lifecycle` | `97` |
| `a` | `96` |
| `com.facebook.oxygen.sdk` | `87` |
| `androidx.n` | `77` |
| `androidx.appcompat.app` | `71` |
| `androidx.core.app` | `69` |
| `kotlinx.coroutines.internal` | `63` |
| `okhttp3` | `62` |
| `com.facebook.soloader` | `61` |
| `kotlinx.serialization.c` | `61` |
| `androidx.emoji2.text` | `60` |
| `com.facebook.inject` | `59` |
| `kotlin.collections` | `58` |
| `com.google.common.util` | `55` |
| `com.facebook.acra` | `50` |
| `androidx.a` | `49` |
| `com.google.common.base` | `49` |
| `com.facebook.oxygen.preloads` | `49` |
| `com.facebook.secure.trustedapp` | `46` |
| `kotlin` | `44` |
| `com.facebook.acra.anr` | `43` |
| `okio` | `43` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$a`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$a`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$a`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `112` | **Services**: `25` | **Receivers**: `42` | **Providers**: `18`
- **Uses Permissions**: `22` | **Custom Permissions**: `4` | **Shared Libraries**: `0`

### Activities (`112`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.appmanager.crashmanager.ActionCompletedActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.crashmanager.CrashReportManagerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.appmanager.devex.ui.about.AboutActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.deviceinfo.DeviceInfoActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.devex.ui.common.FragmentHostActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.thirdpartygateway.ThirdPartyGatewayActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.thirdpartygateway.GatewayLinkActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.ui.about.AboutActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.ui.appupdates.ManagedFirstPartyAppsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.ui.appupdates.SingleAppUpdateSettingsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.ui.appinfo.AppInfoActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.appmanager.ui.appinfo.TrustedCallerAppInfoRedirectActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.appinfo.AppInfoRedirectActivity` | `true` | — |
| `com.facebook.oxygen.appmanager.ui.firstpartydisclaimer.FirstPartyDisclaimerActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.FirstPartyDisclaimerActivity` | `true` | — |
| `com.facebook.oxygen.appmanager.ui.postinstall.PostInstallRedirectActivity` | `true` | `com.facebook.oxygen.appmanager.action.POST_INSTALL_REDIRECT`, `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallActivityV2` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkActivityV2` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallActivityV3` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.InstagramWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkInstagramActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.InstagramLoggedOutWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkInstagramLoggedOutActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.InstagramRestrictedWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkInstagramRestrictedActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteLoggedOutWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteLoggedOutActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteRestrictedWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteRestrictedActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteZeroRatedWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteZeroRatedActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteZeroRatedLoggedOutWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteZeroRatedLoggedOutActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.IgliteZeroRatedRestrictedWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkIgliteZeroRatedRestrictedActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.ThreadsWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkThreadsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.ThreadsLoggedOutWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkThreadsLoggedOutActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.ThreadsRestrictedWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkThreadsRestrictedActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.facebook.oxygen.appmanager.webinstall.MetaAIWebInstallActivity` | `false` | — |
| `com.facebook.oxygen.appmanager.webinstall.WebInstallAppLinkMetaAIActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |

*...and 67 additional activities omitted for brevity.*

### Services (`25`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.appmanager.helium.trampoline.HeliumSandboxedService` | `true` | — |
| `com.facebook.oxygen.appmanager.helium.trampoline.HeliumSandboxedService0` | `true` | — |
| `com.facebook.oxygen.appmanager.helium.trampoline.HeliumSandboxedService1` | `true` | — |
| `com.facebook.oxygen.appmanager.installapi.keepalive.InstallKeepAliveService` | `true` | — |
| `com.facebook.oxygen.appmanager.scheduler.RescheduleService` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.offline.OfflineInstallJobSchedulerService` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.schedulers.jobscheduler.JobSchedulerBackUpService` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.schedulers.jobscheduler.JobSchedulerService` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.schedulers.alarmmanager.AlarmManagerService` | `false` | — |
| `com.facebook.oxygen.appmanager.common.jobqueue.JobQueueService` | `false` | — |
| `com.facebook.secure.packagefinder.PackageFinderService` | `true` | `com.facebook.secure.packagefinder.intent.ACTION_QUERY_PACKAGES`, `android.intent.category.DEFAULT` |
| `com.facebook.oxygen.appmanager.zero.AppManagerZeroBalanceDetectionJobService` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.notification.PostInstallNotificationService` | `false` | — |
| `com.facebook.oxygen.appmanager.update.core.UpdateService` | `false` | — |
| `com.facebook.oxygen.appmanager.phoenix.core.PhoenixService` | `false` | — |
| `com.facebook.oxygen.common.downloadmanager.impl.DownloadJobService` | `false` | — |
| `com.facebook.oxygen.common.downloadmanager.impl.DownloadIdleService` | `false` | — |
| `com.facebook.oxygen.appmanager.installer.tritium.token.update.TritiumTokenJobService` | `false` | — |
| `com.facebook.oxygen.appmanager.connectivity.ConnectivityCheckJobSchedulerService` | `false` | — |
| `com.facebook.analytics2.logger.service.LollipopUploadSafeService` | `false` | — |
| `com.facebook.analytics2.logger.legacy.uploader.LollipopUploadService` | `false` | — |
| `com.facebook.analytics2.logger.legacy.uploader.Analytics2UploadService` | `false` | — |
| `com.facebook.analytics2.logger.legacy.uploader.AlarmBasedUploadService` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkJobService` | `false` | — |
| `com.facebook.oxygen.common.jobqueue.JobQueueService` | `false` | — |

### Broadcast Receivers (`42`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.preloads.sdk.firstparty.settings.wa.ITA` | `false` | — |
| `com.facebook.oxygen.appmanager.installapi.keepalive.InstallKeepAliveHoldAlarmReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.installapi.qeconfig.OxInstallApiQeFlag` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.reinstall.ReinstallBroadcastReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.RescheduleReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.restrictedmode.audit.DidRevertFlag` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.background.SchedulerReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.schedulers.jobscheduler.JobSchedulerReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.scheduler.schedulers.alarmmanager.AlarmManagerReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.common.jobqueue.JobQueueReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowTos` | `false` | — |
| `com.facebook.oxygen.appmanager.firstparty.tos.ShouldAcceptTos` | `false` | — |
| `com.facebook.oxygen.appmanager.firstparty.tos.ShouldShowExplicitTos` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.notification.UpdateNotificationActionBroadcastReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.ui.notification.PostInstallNotificationReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.update.core.InstallerCallbackReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.update.installqueue.InstallQueueResumeReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.update.core.stage.QueueStageRetryReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.update.core.TritiumCallbackReceiver` | `true` | — |
| `com.facebook.oxygen.appmanager.phoenix.core.PhoenixInstallCompleteReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.phoenix.core.PhoenixTritiumInstallCompleteReceiver` | `true` | — |
| `com.facebook.oxygen.appmanager.download.api.android.AndroidDownloadCompleteReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETE` |
| `com.facebook.oxygen.appmanager.download.api.catalyst.CatalystDownloadCompleteReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf0` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf1` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf2` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf3` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf4` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.persistentstorage.flag.Conf5` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.preloadstate.SnapshotLoggedFlag` | `false` | — |
| `com.facebook.oxygen.appmanager.installer.InstallerCrashReceiver` | `true` | — |
| `com.facebook.oxygen.appmanager.sso.FirstPartyAuthEventReceiver` | `true` | — |
| `com.facebook.oxygen.common.packages.event.manifest.ManifestPackageEventReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REPLACED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.facebook.oxygen.preloads.sdk.firstparty.settings.TosAcceptedFlag` | `false` | — |
| `com.facebook.analytics2.logger.legacy.uploader.HighPriUploadRetryReceiver` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkAlarmReceiver` | `false` | — |
| `com.facebook.preloads.platform.common.periodicwork.PeriodicWorkGuardReceiver` | `false` | — |
| `com.facebook.oxygen.common.boot.OnBootCompleteReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.facebook.oxygen.common.packages.selfupdate.MyPackageUpdatedReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.facebook.oxygen.common.jobqueue.JobQueueReceiver` | `false` | — |
| `com.facebook.oxygen.appmanager.configuration.restrictedmode.soft.flag.SoftRestrictedMode` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.oxygen.appmanager.configuration.attribution.AttributionProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.firstparty.crashreporter.FirstPartyCrashReporterProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.devex.ui.about.provider.StubRedirectingProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.deviceinfo.DeviceInfoRedirectingProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.installapi.OxInstallApiProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.modules.api.ModulesApiProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.dynamicappsupport.DynamicAppSupportApiProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.experimentation.AppManagerExperimentProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.fdid.OxPhoneIdProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.firstparty.settings.FirstPartySettingsProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.facebook.oxygen.appmanager.thirdparty.settings.ThirdPartySettingsProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.nekodirect.NekoDirectProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.updateownership.UpdateOwnershipProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.updatesovercellular.UpdatesOverCellularProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.zero.zbd.ZeroBalanceStateProvider` | `true` | — |
| `com.facebook.oxygen.appmanager.appupdate.AppUpdateAvailabilityCheckProvider` | `true` | — |
| `com.facebook.oxygen.common.downloadmanager.impl.DownloadProvider` | `false` | — |

### Custom Permissions Declared

- `com.facebook.appmanager.ACCESS`
- `com.facebook.appmanager.API_ACCESS`
- `com.facebook.appmanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.facebook.appmanager.KNOWN_SIGNED_API_ACCESS`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.miui.virtualpartition.cust.uncrypt`
- `persist.sys.omc_etcpath`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/kernel/debug/tracing/trace`
- `/sys/kernel/debug/tracing/trace_marker`

### ContentProvider URIs

- `content://downloads/my_downloads`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`9`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libandroid_aware_dlopen.so` | `4.6 KB` |
| `lib/arm64-v8a/libbreakpad.so` | `128.3 KB` |
| `lib/arm64-v8a/libbreakpad_cpp_helper.so` | `8.0 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `338.2 KB` |
| `lib/arm64-v8a/libforce_dlopen.so` | `6.7 KB` |
| `lib/arm64-v8a/liblinkerutils.so` | `4.0 KB` |
| `lib/arm64-v8a/libsigmux.so` | `9.1 KB` |
| `lib/arm64-v8a/libsuperapk-v3-jni.so` | `591.2 KB` |
| `lib/arm64-v8a/libzstd-jni.so` | `62.1 KB` |

### Bundled Assets (`15` total, top 40 shown)

- `assets/com/facebook/logginginfra/falco/ae5b43542463ab59731fa0f8af55ae2e.meta` (`4.3 KB`)
- `assets/com/facebook/logginginfra/falco/f97f16f70fbcddb5725ef18a5aee3f6c.meta` (`1.8 KB`)
- `assets/fbt/default/strings.bin` (`0.2 KB`)
- `assets/mc_lite_config_names.txt` (`13.6 KB`)
- `assets/mc_lite_configs_and_params_list.bin` (`0.3 KB`)
- `assets/mc_lite_default_values.json` (`7.1 KB`)
- `assets/mc_query_hash.bin` (`0.0 KB`)
- `assets/one_query_hash.txt` (`0.1 KB`)
- `assets/oxygen-android_client_persist_ids.json` (`0.3 KB`)
- `assets/params_map.txt` (`0.0 KB`)
- `assets/params_map_v4_u0.txt` (`0.1 KB`)
- `assets/params_names_v4_u0.txt` (`0.0 KB`)
- `assets/qe_lookup.bin` (`1.9 KB`)
- `assets/sessioned_index.bin` (`0.0 KB`)
- `assets/sessionless_index.bin` (`12.1 KB`)

### `res/xml/` Configuration Files (`6`)

- `res/xml/fb_network_security_config.xml` (`6220` B)
- `res/xml/standalone_badge.xml` (`268` B)
- `res/xml/standalone_badge_gravity_bottom_end.xml` (`312` B)
- `res/xml/standalone_badge_gravity_bottom_start.xml` (`312` B)
- `res/xml/standalone_badge_gravity_top_start.xml` (`312` B)
- `res/xml/standalone_badge_offset.xml` (`360` B)

