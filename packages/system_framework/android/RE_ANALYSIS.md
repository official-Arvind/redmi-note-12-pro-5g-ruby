# Deep Reverse Engineering Analysis: `android`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `android` |
| **Label** | `Android System` |
| **APK Path** | `/system/framework/framework-res.apk` |
| **APK Size** | `49.37 MB` (`51,766,193` bytes) |
| **SHA-256** | `e71a59d3fbe7587c2754bb5f0175f5d47a0aca078afc22084d9e1ddeff003de0` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Odex/Vdex-stripped system APK (compiled bytecode resides in companion `oat/` `.odex`/`.vdex` alongside the APK; `AndroidManifest.xml` & resources remain inside the APK).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `29` | **Services**: `43` | **Receivers**: `15` | **Providers**: `1`
- **Uses Permissions**: `29` | **Custom Permissions**: `926` | **Shared Libraries**: `0`

### Activities (`29`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.internal.app.MiuiChooserActivity` | `true` | `miui.intent.action.MIUI_CHOOSER`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.android.internal.app.MiuiResolverActivity` | `true` | `miui.intent.action.MIUI_RESOLVER`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.android.internal.accessibility.dialog.AccessibilityShortcutChooserActivity` | `false` | `com.android.internal.intent.action.CHOOSE_ACCESSIBILITY_BUTTON`, `android.intent.category.DEFAULT` |
| `com.android.internal.accessibility.dialog.AccessibilityButtonChooserActivity` | `false` | `com.android.internal.intent.action.CHOOSE_ACCESSIBILITY_BUTTON`, `android.intent.category.DEFAULT` |
| `com.android.internal.app.IntentForwarderActivity` | `true` | — |
| `com.android.internal.app.ForwardIntentToParent` | `true` | — |
| `com.android.internal.app.ForwardIntentToManagedProfile` | `true` | — |
| `com.android.internal.app.HeavyWeightSwitcherActivity` | `implicit` | — |
| `com.android.internal.app.PlatLogoActivity` | `implicit` | — |
| `com.android.internal.app.DisableCarModeActivity` | `implicit` | — |
| `android.accounts.ChooseAccountActivity` | `true` | — |
| `android.accounts.ChooseTypeAndAccountActivity` | `true` | — |
| `android.accounts.ChooseAccountTypeActivity` | `implicit` | — |
| `android.accounts.CantAddAccountActivity` | `true` | — |
| `android.accounts.GrantCredentialsPermissionActivity` | `true` | — |
| `android.content.SyncActivityTooManyDeletes` | `implicit` | — |
| `com.android.internal.app.ShutdownActivity` | `true` | `com.android.internal.intent.action.REQUEST_SHUTDOWN`, `android.intent.category.DEFAULT`, `android.intent.action.REBOOT` |
| `com.android.internal.app.NetInitiatedActivity` | `implicit` | — |
| `com.android.internal.app.SystemUserHomeActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.HOME` |
| `com.android.internal.app.ConfirmUserCreationActivity` | `true` | `android.os.action.CREATE_USER`, `android.intent.category.DEFAULT` |
| `com.android.internal.app.SuspendedAppActivity` | `implicit` | — |
| `com.android.internal.app.UnlaunchableAppActivity` | `implicit` | — |
| `com.android.internal.app.BlockedAppActivity` | `implicit` | — |
| `com.android.internal.app.BlockedAppStreamingActivity` | `implicit` | — |
| `com.android.internal.app.LaunchAfterAuthenticationActivity` | `implicit` | — |
| `com.android.settings.notification.NotificationAccessConfirmationActivity` | `implicit` | — |
| `com.android.internal.app.HarmfulAppWarningActivity` | `false` | — |
| `com.android.server.notification.NASLearnMoreActivity` | `false` | — |
| `android.service.games.GameSessionTrampolineActivity` | `true` | — |

### Services (`43`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.hardware.location.GeofenceHardwareService` | `false` | — |
| `com.android.server.MountServiceIdler` | `true` | — |
| `com.android.server.SmartStorageMaintIdler` | `true` | — |
| `com.android.server.ZramWriteback` | `false` | — |
| `com.android.server.ExtendMImpl` | `true` | — |
| `com.android.server.backup.FullBackupJob` | `true` | — |
| `com.android.server.backup.KeyValueBackupJob` | `implicit` | — |
| `com.android.server.content.SyncJobService` | `implicit` | — |
| `com.android.server.pm.BackgroundDexOptJobService` | `true` | — |
| `android.sizecompat.SizeCompatChangeService` | `implicit` | — |
| `com.android.server.wm.MiuiSizeCompatJob` | `implicit` | — |
| `com.android.server.wm.RestartAppService` | `false` | — |
| `com.android.server.display.aiautobrt.UserBrightnessStatsJob` | `implicit` | — |
| `com.android.server.am.ProcessProphetJobService` | `implicit` | — |
| `com.android.server.pm.DynamicCodeLoggingService` | `implicit` | — |
| `com.android.server.compos.IsolatedCompilationJobService` | `implicit` | — |
| `com.android.server.PruneInstantAppsJobService` | `implicit` | — |
| `com.android.server.storage.DiskStatsLoggingService` | `implicit` | — |
| `com.android.server.PreloadsFileCacheExpirationJobService` | `implicit` | — |
| `com.android.server.camera.CameraStatsJobService` | `implicit` | — |
| `com.android.server.usage.UsageStatsIdleService` | `implicit` | — |
| `com.android.server.net.watchlist.ReportWatchlistJobService` | `implicit` | — |
| `com.android.server.display.BrightnessIdleJob` | `implicit` | — |
| `com.android.server.people.data.DataMaintenanceService` | `implicit` | — |
| `com.android.server.profcollect.ProfcollectForwardingService$ProfcollectBGJobService` | `implicit` | — |
| `com.android.server.pm.GentleUpdateHelper$Service` | `implicit` | — |
| `com.android.server.autofill.AutofillCompatAccessibilityService` | `true` | — |
| `com.android.server.blob.BlobStoreIdleJobService` | `implicit` | — |
| `com.android.server.companion.InactiveAssociationsRemovalService` | `implicit` | — |
| `com.android.server.appsearch.contactsindexer.ContactsIndexerMaintenanceService` | `implicit` | — |
| `com.android.server.BinaryTransparencyService$UpdateMeasurementsJobService` | `implicit` | — |
| `com.android.server.notification.ReviewNotificationPermissionsJobService` | `implicit` | — |
| `com.android.server.notification.NotificationHistoryJobService` | `implicit` | — |
| `com.android.server.healthconnect.HealthConnectDailyService` | `implicit` | — |
| `com.android.server.healthconnect.migration.MigrationBroadcastJobService` | `implicit` | — |
| `com.android.server.healthconnect.backuprestore.BackupRestore$BackupRestoreJobService` | `implicit` | — |
| `com.android.server.pm.PackageManagerShellCommandDataLoader` | `false` | `android.intent.action.LOAD_DATA` |
| `android.service.selectiontoolbar.DefaultSelectionToolbarRenderService` | `false` | — |
| `com.android.server.art.BackgroundDexoptJobService` | `implicit` | — |
| `com.android.server.companion.datatransfer.contextsync.CallMetadataSyncInCallService` | `true` | — |
| `com.android.server.companion.datatransfer.contextsync.CallMetadataSyncConnectionService` | `true` | — |
| `com.android.server.am.MemoryControlJobService` | `implicit` | — |
| `com.android.server.pm.BackgroundPreinstalloptService` | `implicit` | — |

### Broadcast Receivers (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.server.updates.CertPinInstallReceiver` | `true` | `android.intent.action.UPDATE_PINS` |
| `com.android.server.updates.IntentFirewallInstallReceiver` | `true` | `android.intent.action.UPDATE_INTENT_FIREWALL` |
| `com.android.server.updates.SmsShortCodesInstallReceiver` | `true` | `android.intent.action.UPDATE_SMS_SHORT_CODES` |
| `com.android.server.updates.NetworkWatchlistInstallReceiver` | `true` | `android.intent.action.UPDATE_NETWORK_WATCHLIST` |
| `com.android.server.updates.ApnDbInstallReceiver` | `true` | `com.android.internal.intent.action.UPDATE_APN_DB` |
| `com.android.server.updates.CarrierProvisioningUrlsInstallReceiver` | `true` | `android.intent.action.UPDATE_CARRIER_PROVISIONING_URLS` |
| `com.android.server.updates.CertificateTransparencyLogInstallReceiver` | `true` | `android.intent.action.UPDATE_CT_LOGS` |
| `com.android.server.updates.LangIdInstallReceiver` | `true` | `android.intent.action.UPDATE_LANG_ID` |
| `com.android.server.updates.SmartSelectionInstallReceiver` | `true` | `android.intent.action.UPDATE_SMART_SELECTION` |
| `com.android.server.updates.ConversationActionsInstallReceiver` | `true` | `android.intent.action.UPDATE_CONVERSATION_ACTIONS` |
| `com.android.server.updates.CarrierIdInstallReceiver` | `true` | `android.os.action.UPDATE_CARRIER_ID_DB` |
| `com.android.server.updates.EmergencyNumberDbInstallReceiver` | `true` | `android.os.action.UPDATE_EMERGENCY_NUMBER_DB` |
| `com.android.server.MasterClearReceiver` | `true` | `android.intent.action.FACTORY_RESET`, `android.intent.action.MASTER_CLEAR`, `com.google.android.c2dm.intent.RECEIVE` |
| `com.android.server.WallpaperUpdateReceiver` | `true` | `android.intent.action.DEVICE_CUSTOMIZATION_READY` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.textclassifier.IconsContentProvider` | `true` | — |

### Custom Permissions Declared

- `android.intent.category.MASTER_CLEAR.permission.C2D_MESSAGE`
- `android.permission-group.ACTIVITY_RECOGNITION`
- `android.permission-group.CALENDAR`
- `android.permission-group.CALL_LOG`
- `android.permission-group.CAMERA`
- `android.permission-group.LOCATION`
- `android.permission-group.MICROPHONE`
- `android.permission-group.NEARBY_DEVICES`
- `android.permission-group.NOTIFICATIONS`
- `android.permission-group.PHONE`
- `android.permission-group.READ_MEDIA_AURAL`
- `android.permission-group.READ_MEDIA_VISUAL`
- `android.permission-group.SENSORS`
- `android.permission-group.SMS`
- `android.permission-group.STORAGE`
- `android.permission.ACCEPT_HANDOVER`
- `android.permission.ACCESS_AMBIENT_CONTEXT_EVENT`
- `android.permission.ACCESS_AMBIENT_LIGHT_STATS`
- `android.permission.ACCESS_BACKGROUND_LOCATION`
- `android.permission.ACCESS_BLOBS_ACROSS_USERS`
- `android.permission.ACCESS_BROADCAST_RADIO`
- `android.permission.ACCESS_BROADCAST_RESPONSE_STATS`
- `android.permission.ACCESS_CACHE_FILESYSTEM`
- `android.permission.ACCESS_CHECKIN_PROPERTIES`
- `android.permission.ACCESS_COARSE_LOCATION`
- `android.permission.ACCESS_CONTENT_PROVIDERS_EXTERNALLY`
- `android.permission.ACCESS_CONTEXT_HUB`
- `android.permission.ACCESS_DRM_CERTIFICATES`
- `android.permission.ACCESS_FINE_LOCATION`
- `android.permission.ACCESS_FM_RADIO`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`13` total, top 40 shown)

- `assets/geoid_height_map/README.md` (`0.1 KB`)
- `assets/geoid_height_map/map-params.pb` (`0.0 KB`)
- `assets/geoid_height_map/tile-1.pb` (`12.0 KB`)
- `assets/geoid_height_map/tile-3.pb` (`15.1 KB`)
- `assets/geoid_height_map/tile-5.pb` (`13.7 KB`)
- `assets/geoid_height_map/tile-7.pb` (`12.7 KB`)
- `assets/geoid_height_map/tile-9.pb` (`11.6 KB`)
- `assets/geoid_height_map/tile-b.pb` (`11.1 KB`)
- `assets/images/android-logo-mask.png` (`11.8 KB`)
- `assets/images/android-logo-shine.png` (`86.6 KB`)
- `assets/images/clock_font.png` (`11.9 KB`)
- `assets/images/progress_font.png` (`17.1 KB`)
- `assets/webkit/android-weberror.png` (`1.1 KB`)

### `res/xml/` Configuration Files (`24`)

- `res/xml/apns.xml` (`152` B)
- `res/xml/audio_assets.xml` (`1728` B)
- `res/xml/autofill_compat_accessibility_service.xml` (`404` B)
- `res/xml/autotext.xml` (`116` B)
- `res/xml/bookmarks.xml` (`1368` B)
- `res/xml/color_extraction.xml` (`16788` B)
- `res/xml/config_user_types.xml` (`124` B)
- `res/xml/config_webview_packages.xml` (`380` B)
- `res/xml/default_zen_mode_config.xml` (`356` B)
- `res/xml/global_keys.xml` (`156` B)
- `res/xml/irq_device_map.xml` (`368` B)
- `res/xml/kg_password_kbd_numeric.xml` (`2076` B)
- `res/xml/password_kbd_extension.xml` (`2480` B)
- `res/xml/password_kbd_numeric.xml` (`2056` B)
- `res/xml/password_kbd_popup_template.xml` (`396` B)
- `res/xml/password_kbd_qwerty.xml` (`5484` B)
- `res/xml/password_kbd_qwerty_shifted.xml` (`5456` B)
- `res/xml/password_kbd_symbols.xml` (`4504` B)
- `res/xml/password_kbd_symbols_shift.xml` (`4376` B)
- `res/xml/power_profile.xml` (`6804` B)
- `res/xml/power_profile_test.xml` (`5016` B)
- `res/xml/sms_7bit_translation_table.xml` (`25184` B)
- `res/xml/sms_short_codes.xml` (`19528` B)
- `res/xml/storage_list.xml` (`460` B)

