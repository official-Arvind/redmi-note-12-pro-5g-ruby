# Deep Reverse Engineering Analysis: `com.android.settings`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.settings` |
| **Label** | `Settings` |
| **APK Path** | `/system_ext/priv-app/Settings/Settings.apk` |
| **APK Size** | `168.52 MB` (`176,706,912` bytes) |
| **SHA-256** | `ec9a7e93d3d8c0d06252035d2371742b6bcb6d7394d0f238213d21fcb2d2212b` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `9`
- **Total Classes**: `24,972` | **Methods**: `186,849` | **Fields**: `421,964` | **Strings**: `517,646`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.settings` | `1440` |
| `com.android.settings.wifi` | `719` |
| `com.android.settings.bluetooth` | `639` |
| `com.android.settings.applications` | `624` |
| `com.android.settings.network` | `606` |
| `com.android.settings.notification` | `575` |
| `com.android.settings.spa` | `524` |
| `com.android.settings.accessibility` | `480` |
| `com.google.android.material` | `465` |
| `com.android.settingslib.spa` | `450` |
| `com.android.settings.development` | `418` |
| `com.android.settings.display` | `380` |
| `androidx.compose.ui.text` | `376` |
| `com.android.settings.fuelgauge` | `350` |
| `androidx.compose.foundation.text` | `280` |
| `com.android.settings.biometrics` | `270` |
| `androidx.compose.ui.graphics` | `263` |
| `com.android.settingslib.spaprivileged` | `253` |
| `androidx.compose.material3` | `236` |
| `com.google.protobuf` | `232` |
| `com.android.settings.deviceinfo` | `229` |
| `androidx.compose.ui.platform` | `226` |
| `com.android.settings.widget` | `219` |
| `com.miui.maml.elements` | `196` |
| `androidx.compose.runtime` | `189` |
| `com.iqiyi.android.qigsaw` | `189` |
| `androidx.appcompat.widget` | `185` |
| `com.android.wifitrackerlib` | `177` |
| `com.miui.maml` | `177` |
| `androidx.compose.foundation.layout` | `175` |
| `androidx.compose.foundation` | `162` |
| `com.android.settings.homepage` | `161` |
| `androidx.compose.ui.node` | `159` |
| `androidx.recyclerview.widget` | `159` |
| `com.android.settingslib.bluetooth` | `151` |

### AIDL / Binder IPC Stubs

- `android.hardware.dumpstate.IDumpstateDevice$Stub`
- `android.hardware.dumpstate.IDumpstateDevice$Stub$Proxy`
- `android.hardware.vibrator.IVibrator$Stub`
- `android.hardware.vibrator.IVibrator$Stub$Proxy`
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
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub$$ExternalSyntheticLambda0`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub$Proxy$$ExternalSyntheticLambda0`
- `com.android.bluetooth.ble.app.IMiuiBleOTAService$Stub`
- `com.android.bluetooth.ble.app.IMiuiBleOTAService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiCarSoftApCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiCarSoftApCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiHeadsetCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiHeadsetCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiHeadsetService$Stub`
- `com.android.bluetooth.ble.app.IMiuiHeadsetService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$$ExternalSyntheticLambda0`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy$$ExternalSyntheticLambda0`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IWifiInfoCallback$Stub`
- `com.android.bluetooth.ble.app.IWifiInfoCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IWifiInfoService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `533` | **Services**: `47` | **Receivers**: `49` | **Providers**: `15`
- **Uses Permissions**: `232` | **Custom Permissions**: `24` | **Shared Libraries**: `19`

### Activities (`533`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.Settings` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.android.settings.MiuiSettings` | `true` | `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.settings.MainSettings` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.settings.homepage.DeepLinkHomepageActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.homepage.DeepLinkHomepageActivityInternal` | `false` | — |
| `com.android.settings.MiuiPasswordGuardActivity` | `implicit` | — |
| `com.android.settings.SubSettings` | `true` | — |
| `com.android.settings.MiuiSubSettingsDisablePreview` | `true` | — |
| `com.android.settings.Settings$CreateShortcutActivity` | `true` | `android.intent.action.CREATE_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiConnectionDialog` | `true` | `miui.intent.action.SWITCH_TO_WIFI`, `miui.intent.action.SELECT_WIFI_AP`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiPrioritySettings` | `implicit` | — |
| `com.android.settings.Settings$WirelessSettingsActivity` | `true` | `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.android.settings.Settings$NetworkDashboardActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.VOICE_LAUNCH` |
| `com.android.settings.Settings$MobileNetworkActivity` | `true` | `android.intent.action.MAIN`, `android.telephony.ims.action.SHOW_CAPABILITY_DISCOVERY_OPT_IN`, `android.intent.category.BROWSABLE` |
| `com.android.settings.Settings$MobileNetworkListActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$ConnectedDeviceDashboardActivity` | `true` | — |
| `com.android.settings.AirplaneModeVoiceActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.android.settings.search.SearchResultTrampoline` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$MemtagPageActivity` | `true` | `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$WifiSettingsActivity` | `true` | `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiSettings` | `true` | — |
| `com.android.settings.Settings$WifiSettings2Activity` | `true` | — |
| `com.android.settings.Settings$AddNetworkActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$NetworkProviderSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$NetworkSelectActivity` | `implicit` | — |
| `com.android.settings.Settings$WifiDetailsSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$DualWifiSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.linkturbo.WifiLinkTurboSettings` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiPickerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$AdaptiveBrightnessActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$ConfigureWifiSettingsActivity` | `true` | `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.android.settings.Settings$SavedAccessPointsSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$WifiInfoActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiConfigInfo` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE`, `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$WifiAPITestActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiStatusTest` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEVELOPMENT_PREFERENCE`, `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiNoInternetDialog` | `true` | `android.net.action.PROMPT_UNVALIDATED`, `android.intent.category.DEFAULT`, `android.net.action.PROMPT_LOST_VALIDATION` |
| `com.android.settings.network.PrivateDnsSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.wifi.WifiAssistantDialog` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$ApnSettingsActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.VOICE_LAUNCH` |
| `com.android.settings.Settings$BluetoothSettingsActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.VOICE_LAUNCH` |
| `com.android.settings.bluetooth.BluetoothSettings` | `true` | — |
| `com.android.settings.Settings$AssistGestureSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$FaceSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.settings.Settings$FaceSettingsInternalActivity` | `false` | — |

*...and 488 additional activities omitted for brevity.*

### Services (`47`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.wifi.tether.TetherService` | `true` | — |
| `com.android.settings.aikey.AidaemonService` | `true` | — |
| `com.android.settings.wifi.OneTrackService` | `false` | — |
| `com.android.settings.credentials.CredentialsUpdateService` | `implicit` | — |
| `com.android.settings.connecteddevice.usb.PhoneAttachedService` | `implicit` | — |
| `com.android.settings.connecteddevice.usb.mihandle.MiHandleOTASaveService` | `implicit` | — |
| `com.android.settings.bluetooth.BluetoothPairingService` | `implicit` | — |
| `com.android.settings.keys.AutoDisableScreenButtonsCloudConfigService` | `implicit` | — |
| `com.android.settings.search.ReverseSearchService` | `implicit` | — |
| `com.android.settings.search.RemoteSearchService` | `true` | — |
| `com.android.settings.statistic.SettingsCollectorService` | `implicit` | — |
| `com.xiaomi.miui.pushads.sdk.MiPushRelayTraceService` | `true` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `false` | — |
| `com.android.settings.SettingsDumpService` | `true` | — |
| `com.android.settings.development.qstile.DevelopmentTiles$ShowLayout` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$GPUProfiling` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$ForceRTL` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$AnimationSpeed` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$WinscopeTrace` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$WirelessDebugging` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$ShowTaps` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.development.qstile.DevelopmentTiles$DesktopMode` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.settings.fuelgauge.batterytip.AnomalyCleanupJobService` | `implicit` | — |
| `com.android.settings.fuelgauge.batterytip.AnomalyConfigJobService` | `implicit` | — |
| `com.android.settings.fuelgauge.batterytip.AnomalyDetectionJobService` | `implicit` | — |
| `com.android.settings.sim.receivers.SimSlotChangeService` | `implicit` | — |
| `com.android.settings.sim.SimNotificationService` | `implicit` | — |
| `com.miui.backup.service.BRService` | `true` | `miui.intent.action.BACKUP_PROXY_SERVICE` |
| `com.miui.backup.auto.AutoBackupService` | `implicit` | — |
| `com.android.settings.display.PaperModeLocateService` | `implicit` | — |
| `com.android.settings.cloudbackup.SettingsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.android.settings.bootloader.HeartbeatJobService` | `implicit` | — |
| `com.android.settings.ai.AidaemonService` | `true` | — |
| `com.android.settings.stat.StatRecordJobService` | `implicit` | — |
| `com.android.settings.dangerousoptions.DangerousOptionsJobService` | `implicit` | — |
| `com.android.settings.dangerousoptions.DangerousOptionsWarningService` | `implicit` | — |
| `com.android.settings.display.PaperModeSunTimeService` | `implicit` | — |
| `com.android.settings.accessibility.accessibilitymenu.AccessibilityMenuService` | `true` | — |
| `com.android.settings.emergency.service.LocationService` | `implicit` | — |
| `com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallService` | `false` | — |
| `com.android.settings.bluetooth.WifiInfoService` | `true` | — |
| `com.iqiyi.android.qigsaw.core.splitinstall.SplitCleanService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitUpdateService` | `false` | — |
| `com.android.settings.bluetooth.MiHeadsetService` | `true` | — |

*...and 2 additional services omitted for brevity.*

### Broadcast Receivers (`49`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.MiuiSettingsReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED`, `miui.intent.action.MIUI_REGION_CHANGED` |
| `com.android.settings.SettingsInitialize` | `true` | `android.intent.action.USER_INITIALIZE`, `android.intent.action.PRE_BOOT_COMPLETED` |
| `com.android.settings.wifi.WifiConnectionReceiver` | `true` | `miui.intent.action.CONNECTIVITY_CHANGED`, `miui.intent.action.SWITCH_TO_WIFI`, `miui.intent.action.SELECT_WIFI_AP` |
| `com.android.settings.search.SearchStateReceiver` | `true` | — |
| `com.android.settings.wifi.passpoint.PasspointConfigureReceiver` | `true` | — |
| `com.android.settings.MiuiBluetoothDeviceActionReceiver` | `true` | — |
| `com.android.settings.bluetooth.plugin.MiuiUpdatePluginsReceiver` | `true` | `com.android.settings.action.UPDATE_NEW_BLUETOOTH_PLUGINS`, `com.android.settings.action.STOP_TO_UPDATE_BLUETOOTH_PLUGINS`, `com.xiaomi.bluetooth.action.GET_LAST_LOCATION` |
| `com.android.settings.bluetooth.QcomLeAudioReceiver` | `true` | `com.android.settings.action.QcomLeAudio` |
| `com.android.settings.deviceinfo.StorageUnmountReceiver` | `true` | — |
| `com.android.settings.connecteddevice.usb.UsbModeChooserReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.hardware.usb.action.USB_DEVICE_DETACHED`, `android.hardware.usb.action.USB_DEVICE_ATTACHED` |
| `com.android.settings.bluetooth.BluetoothPairingRequest` | `true` | `android.bluetooth.device.action.PAIRING_REQUEST`, `android.bluetooth.action.CSIS_SET_MEMBER_AVAILABLE` |
| `com.android.settings.bluetooth.AudioShareStateChangedReceiver` | `true` | `android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED` |
| `com.android.settings.bluetooth.BluetoothPermissionRequest` | `true` | `android.bluetooth.device.action.CONNECTION_ACCESS_REQUEST`, `android.bluetooth.device.action.CONNECTION_ACCESS_CANCEL` |
| `com.android.settings.TestingSettingsBroadcastReceiver` | `true` | `android.telephony.action.SECRET_CODE` |
| `com.android.settings.MiuiFactoryResetBroadcastReceiver` | `true` | — |
| `com.android.settings.QuickEnableDetailedWifiLogReceiver` | `true` | — |
| `com.android.settings.wifi.WifiStxLogEnableControlReceiver` | `true` | — |
| `com.android.settings.fuelgauge.batteryusage.BatteryUsageBroadcastReceiver` | `true` | `android.intent.action.BATTERY_LEVEL_CHANGED`, `com.android.settings.battery.action.CLEAR_BATTERY_CACHE_DATA`, `com.android.settings.battery.action.ACTION_BATTERY_PLUGGING` |
| `com.android.settings.fuelgauge.batteryusage.BootBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `com.android.settings.battery.action.PERIODIC_JOB_RECHECK` |
| `com.android.settings.fuelgauge.BatterySettingsMigrateChecker` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.settings.fuelgauge.batteryusage.PeriodicJobReceiver` | `false` | `com.android.settings.battery.action.PERIODIC_JOB_UPDATE` |
| `com.android.settingslib.bluetooth.BluetoothDiscoverableTimeoutReceiver` | `true` | `android.bluetooth.intent.DISCOVERABLE_TIMEOUT` |
| `com.android.settings.dndmode.DoNotDisturbModeReceiver` | `false` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED`, `miui.intent.action.FIREWALL_UPDATED` |
| `com.android.settings.users.ProfileUpdateReceiver` | `true` | — |
| `com.android.settings.sim.SimSelectNotification` | `true` | `android.telephony.action.PRIMARY_SUBSCRIPTION_LIST_CHANGED` |
| `com.android.settings.wifi.slice.ConnectToWifiHandler` | `false` | — |
| `com.android.settings.display.PaperModeTimeReceiver` | `false` | `miui.intent.action.PAPER_MODE_ON`, `miui.intent.action.PAPER_MODE_OFF`, `miui.intent.action.LOCATION_CHANGED` |
| `com.android.settings.HubReceiver` | `true` | `miui.intent.action.AIRPLANE_MODE` |
| `com.android.settings.search.provider.UpdateReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED`, `android.intent.action.PACKAGE_CHANGED` |
| `com.xiaomi.mipush.sdk.PushServiceReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.NetworkStatusReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `true` | — |
| `com.android.settings.DevModeReceiver` | `true` | `com.android.settings.action.DEV_CLOSE` |
| `com.android.settings.slices.SliceBroadcastReceiver` | `false` | — |
| `com.android.settings.slices.SliceRelayReceiver` | `true` | — |
| `com.android.settings.slices.VolumeSliceRelayReceiver` | `true` | — |
| `com.android.settings.fuelgauge.batterytip.AnomalyDetectionReceiver` | `false` | — |
| `com.android.settings.fuelgauge.batterytip.AnomalyConfigReceiver` | `true` | `android.app.action.STATSD_STARTED`, `android.intent.action.BOOT_COMPLETED` |
| `com.android.settings.media.BluetoothPairingReceiver` | `true` | `com.android.settings.action.LAUNCH_BLUETOOTH_PAIRING` |
| `com.android.settings.sim.receivers.SimSlotChangeReceiver` | `true` | `android.telephony.action.SIM_SLOT_STATUS_CHANGED` |
| `com.android.settings.sim.receivers.SimCompleteBootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.settings.safetycenter.SafetySourceBroadcastReceiver` | `true` | `android.safetycenter.action.REFRESH_SAFETY_SOURCES`, `android.intent.action.BOOT_COMPLETED` |
| `com.android.settings.fuelgauge.PowerModeChangeReceiver` | `true` | `miui.intent.action.POWER_MODE_CHANGE` |
| `com.android.settings.cloud.UpdateReleaseDataReceive` | `true` | — |
| `com.android.settings.cloud.UpdateReleaseDataTransferReceiver` | `true` | `com.miui.action.UPDATE_RESTRICT_APP_DATA` |

*...and 4 additional broadcast receivers omitted for brevity.*

### Content Providers (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.bluetooth.MiuiFastConnectResourceProvider` | `true` | — |
| `com.android.settings.fuelgauge.batteryusage.BatteryUsageContentProvider` | `true` | — |
| `com.android.settings.fuelgauge.batteryusage.bugreport.BugReportContentProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.settings.deviceinfo.legal.ModuleLicenseProvider` | `false` | — |
| `com.android.settings.emergency.EmergencyActionContentProvider` | `true` | — |
| `com.android.settings.search.provider.SettingsProvider` | `true` | — |
| `com.android.settings.search.SettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.android.settings.dashboard.suggestions.SuggestionStateProvider` | `true` | `com.android.settings.action.SUGGESTION_STATE_PROVIDER` |
| `com.android.settings.dashboard.SummaryProvider` | `implicit` | — |
| `com.android.settings.slices.SettingsSliceProvider` | `true` | — |
| `com.android.settings.homepage.contextualcards.CardContentProvider` | `true` | — |
| `com.android.settings.wifi.WifiProvider` | `true` | — |
| `com.android.settings.provider.MiuiSettingsDataProvider` | `true` | — |
| `com.android.settings.emergency.SosContactsProvider` | `true` | — |

### Custom Permissions Declared

- `android.btopp.intent.action.OPEN_RECEIVED_FILES`
- `android.intent.action.MASTER_CLEAR`
- `com.android.settings.BATTERY_DATA`
- `com.android.settings.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.settings.permission.MIPUSH_RECEIVE`
- `com.android.settings.permission.POWER_MODE_CHANGE`
- `com.android.settings.permission.PULL_CLOUD_DATA`
- `com.android.settings.permission.READ_FASTCONNECT_RESOURCE`
- `com.android.settings.permission.READ_SETTINGS`
- `com.android.settings.permission.SWITCH_DEV_MODE`
- `com.android.settings.permission.UPDATE_NEW_BLUETOOTH_PLUGINS`
- `com.anroid.settings.permission.FINGERPRINT_SETTING`
- `com.anroid.settings.permission.PRIVACY_AUTHORIZATION_DIALOG`
- `com.anroid.settings.permission.REMOTE_CONTROL`
- `com.anroid.settings.permission.UPDATE_INSTALL`
- `com.miui.backup.ACCOUNT_RESTORED`
- `com.miui.emergency.READ_SOS_CONTACTS`
- `com.miui.keyguard.bluetoothdeviceunlock`
- `com.miui.keyguard.bluetoothdeviceunlock.disable`
- `com.miui.powerkeeper_sleep_changed`
- `com.miui.securitycenter.action.TRACK_CLOUD_COUNT`
- `miui.intent.action.POWER_MODE_CHANGE`
- `miui.intent.action.TRACK_EVENT`
- `miui.permission.SETTINGS_CHANGED`

### Shared & Native Library Dependencies

- `MiuiSettingsSearchLib.jar`
- `android.max_aspect`
- `android.palm_rejection_mode`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.system`
- `com.xiaomi.nfc`
- `com.xiaomi.slalib`
- `gson.jar`
- `miSettings.supportNewAnimalRingtone`
- `micloud-sdk`
- `miui.blurChanged`
- `miui.focusNotificationVersion`
- `miui.support_safe_install_mode`
- `org.apache.http.legacy`
- `protobuf.jar`
- `unsupport_xiaoai_voice_input`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.ai_preload_cloud`
- `persist.sys.aries.power_profile`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.backtouch`
- `persist.sys.bootanim.play_sound`
- `persist.sys.bt_local_name`
- `persist.sys.call_vol_increased`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.cts_resolution`
- `persist.sys.debug.color_temp`
- `persist.sys.device_name`
- `persist.sys.display_ce`
- `persist.sys.display_prefer`
- `persist.sys.eyecare_cache`
- `persist.sys.fflag.override.`
- `persist.sys.fflag.override.settings_dynamic_system.list`
- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.frontcamera_type`
- `persist.sys.fuse.disable_transcode_cache`
- `persist.sys.fuse.transcode_default`
- `persist.sys.fuse.transcode_enabled`
- `persist.sys.fuse.transcode_notification`
- `persist.sys.fuse.transcode_user_control`
- `persist.sys.gamut_mode`
- `persist.sys.gpo.version`
- `persist.sys.handswap`
- `persist.sys.hdcp_checking`
- `persist.sys.line_breaking`
- `persist.sys.lpa.decode`
- `persist.sys.ltm_enable`
- `persist.sys.mi.ep.activated`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.pcmode`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_feature_config`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.mqs.gps.rtk`

### Referenced Sysfs / Vendor / Proc Paths

- `/proc/ppm/dump_cluster_2_dvfs_table`
- `/product/etc/NOTICE.xml.gz`
- `/sys/class/power_supply/usb/real_type`
- `/sys/class/qcom-battery/real_type`
- `/sys/devices/platform/comip-gpio-keys/keys_wakeup`
- `/sys/devices/platform/mtk-kpd/driver/kpd_as_wake`
- `/sys/devices/soc0/soc_id`
- `/sys/devices/system/cpu`
- `/sys/devices/system/cpu/cpu`
- `/vendor/etc/NOTICE.xml.gz`

### ContentProvider URIs

- `content://com.android.bluetooth.ble.app.headset.provider`
- `content://com.android.bluetooth.ble.app.headset.provider/headset_resource_update/`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceinfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/grayreleaseplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/targeted_bt_plugin`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.bluetooth.ble.settingsprovider/devices`
- `content://com.android.deskclock`
- `content://com.android.printspooler.mistat.MiPrintStatProvider`
- `content://com.android.settings.cloud.CloudSettings/device_released`
- `content://com.android.settings.emergency.SosContactsProvider`
- `content://com.android.thememanager.provider/`
- `content://com.android.thememanager.theme_provider`
- `content://com.microsoft.appmanager.quickSettingsProvider`
- `content://com.milink.service.circulate`
- `content://com.miui.aod.settings`
- `content://com.miui.browser.global`
- `content://com.miui.home.app.hide`
- `content://com.miui.idprovider/oaid`
- `content://com.miui.input.provider`
- `content://com.miui.luckymoney.provider/lmEnable`
- `content://com.miui.maml.provider`
- `content://com.miui.micloud/status_info`
- `content://com.miui.miwallpaper.wallpaper`
- `content://com.miui.notification.provider`
- `content://com.miui.notification.provider/pkgConfig`
- `content://com.miui.sec.THIRD_DESKTOP`
- `content://com.miui.securitycenter.provider`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.ANY_DATA_STATE`
- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.APP_ERROR`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LEVEL_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.BUG_REPORT`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CARRIER_SETUP`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_SHORTCUT`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOCK_EVENT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`48` total, top 40 shown)

- `assets/accessibility_magnification_banner_pad_horizontal.json` (`7.7 KB`)
- `assets/accessibility_magnification_banner_pad_vertical.json` (`7.6 KB`)
- `assets/accessibility_magnification_banner_phone.json` (`8.9 KB`)
- `assets/accessibility_switch_control_horizontal.json` (`22.7 KB`)
- `assets/accessibility_switch_control_phone.json` (`24.0 KB`)
- `assets/accessibility_switch_control_vertical.json` (`21.0 KB`)
- `assets/accessibility_waiting_time_horizontal.json` (`17.7 KB`)
- `assets/accessibility_waiting_time_phone.json` (`19.1 KB`)
- `assets/accessibility_waiting_time_vertical.json` (`17.7 KB`)
- `assets/dark-center.json` (`43.7 KB`)
- `assets/dark-left.json` (`43.4 KB`)
- `assets/dark-right.json` (`43.4 KB`)
- `assets/device_link.json` (`3.8 KB`)
- `assets/fonts/MIround02-Regular.ttf` (`5.4 KB`)
- `assets/fonts/Mitype2018-60.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-clock.ttf` (`4.9 KB`)
- `assets/fonts/Mitype2018-clock2.ttf` (`5.2 KB`)
- `assets/index.json` (`221.9 KB`)
- `assets/light_center.json` (`43.6 KB`)
- `assets/light_left.json` (`43.9 KB`)
- `assets/light_right.json` (`43.3 KB`)
- `assets/night/accessibility_magnification_banner_pad_horizontal.json` (`7.7 KB`)
- `assets/night/accessibility_magnification_banner_pad_vertical.json` (`7.6 KB`)
- `assets/night/accessibility_magnification_banner_phone.json` (`8.9 KB`)
- `assets/night/accessibility_switch_control_horizontal.json` (`22.3 KB`)
- `assets/night/accessibility_switch_control_phone.json` (`24.2 KB`)
- `assets/night/accessibility_switch_control_vertical.json` (`21.1 KB`)
- `assets/night/accessibility_waiting_time_horizontal.json` (`17.8 KB`)
- `assets/night/accessibility_waiting_time_phone.json` (`19.2 KB`)
- `assets/night/accessibility_waiting_time_vertical.json` (`17.8 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/protobuf/setting.proto` (`0.7 KB`)
- `assets/protobuf/syncroot.proto` (`0.2 KB`)
- `assets/qigsaw/OWNERS` (`0.1 KB`)
- `assets/qigsaw/java-arm64-v8a.zip` (`944.3 KB`)
- `assets/qigsaw/java-armeabi-v7a.zip` (`568.3 KB`)
- `assets/qigsaw/java-armeabi.zip` (`564.3 KB`)
- `assets/qigsaw/java-master.zip` (`10.98 MB`)
- `assets/qigsaw/qigsaw_1.2_1.62.json` (`0.3 KB`)
- `assets/recommend.json` (`6.3 KB`)

### `res/xml/` Configuration Files (`582`)

- `res/xml/about_header.xml` (`668` B)
- `res/xml/about_legal.xml` (`1968` B)
- `res/xml/accelerometer_header.xml` (`568` B)
- `res/xml/access_control.xml` (`1956` B)
- `res/xml/access_control_set_app.xml` (`240` B)
- `res/xml/accessibility_audio_adjustment.xml` (`1080` B)
- `res/xml/accessibility_audio_routing_fragment.xml` (`2144` B)
- `res/xml/accessibility_autoclick_settings.xml` (`2780` B)
- `res/xml/accessibility_button_settings.xml` (`3508` B)
- `res/xml/accessibility_color_and_motion.xml` (`2720` B)
- `res/xml/accessibility_color_inversion_settings.xml` (`872` B)
- `res/xml/accessibility_control_timeout_settings.xml` (`2828` B)
- `res/xml/accessibility_daltonizer_settings.xml` (`2072` B)
- `res/xml/accessibility_hearing_aids.xml` (`2940` B)
- `res/xml/accessibility_magnification_service_settings.xml` (`884` B)
- `res/xml/accessibility_magnification_settings.xml` (`1220` B)
- `res/xml/accessibility_settings.xml` (`8360` B)
- `res/xml/accessibility_settings_for_setup_wizard.xml` (`1864` B)
- `res/xml/accessibility_settings_general.xml` (`1948` B)
- `res/xml/accessibility_settings_hearing.xml` (`4092` B)
- `res/xml/accessibility_settings_physical.xml` (`4220` B)
- `res/xml/accessibility_settings_search.xml` (`1444` B)
- `res/xml/accessibility_settings_visual.xml` (`5188` B)
- `res/xml/accessibility_shortcuts_settings.xml` (`1324` B)
- `res/xml/accessibility_system_controls.xml` (`2360` B)
- `res/xml/accessibility_tap_assistance.xml` (`1876` B)
- `res/xml/accessibility_text_reading_options.xml` (`1952` B)
- `res/xml/accessibility_vibration_intensity_settings.xml` (`2928` B)
- `res/xml/accessibility_vibration_settings.xml` (`2860` B)
- `res/xml/accessibilitymenu_service.xml` (`484` B)

