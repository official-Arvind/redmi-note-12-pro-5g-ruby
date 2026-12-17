> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`172,196` classes, `913,058` methods, `42` native libs)

# `com.google.android.googlequicksearchbox`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Googlequicksearchbox integration on Android 14.

- **Package Identifier**: `com.google.android.googlequicksearchbox`
- **Application UID / AppID**: `10164`
- **Installation Path**: `/data/app/~~Ap1WRahFX1HsmyIyjkOHIw==/com.google.android.googlequicksearchbox-ePafiXUWnVIMwM6oln5txg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `17.83.19.ve.arm64` (`301849816`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `82` | `Exported/Internal UI` |
| **Services** | `38` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `67` | `System Event Listeners` |
| **Content Providers** | `27` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .FuseboxIncomingShareActivity
- .GoogleAppGlobalSearchImplicitGatewayInternal
- .GoogleAppImplicitActionAssistGatewayInternal
- .GoogleAppTextAssistEntrypointExternal
- .GoogleAppVoiceAssistEntrypoint
- .ImplicitDefineSearchEntrypointInternal
- .ImplicitGoogleSearchEntrypointInternal
- .ImplicitGsaVoiceSearchEntrypointInternal
- .ImplicitSearchGestureEntrypointInternal
- .ImplicitSearchLongPressEntrypointInternal
- .ImplicitTranslateSearchEntrypointInternal
- .MusicSearchGatewayInternal
- .OneSearchActivity
- .SearchActivity
- .ViewerLauncher
... and 67 more activities.
```

### Background & IPC Services
```
- com.google.android.apps.gsa.notificationlistener.GsaNotificationListenerService
- com.google.android.apps.gsa.nowoverlayservice.DrawerOverlayService
- com.google.android.apps.gsa.publicsearch.classicless.ClassicLessPublicSearchService
- com.google.android.apps.search.assistant.surfaces.agentunderstander.understander.AgentUnderstanderDelegationService
- com.google.android.apps.search.assistant.surfaces.bisto.interactor.grpc.wearassistantinitservice.WearAssistantEndpointService
- com.google.android.apps.search.assistant.surfaces.bisto.ui.oobe.phoneswitch.AssistantWearableListenerService
- com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SuwBackgroundTaskService
- com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.tasks.SuwOnboardingTaskManagerService
- com.google.android.apps.search.assistant.surfaces.voice.robin.car.ui.dashboard.DashboardService
- com.google.android.apps.search.assistant.surfaces.voice.robin.car.ui.voiceplate.VoicePlateService
- com.google.android.apps.search.assistant.surfaces.voice.robin.ivy.agsa.crossprocess.IvyBridgeService
- com.google.android.apps.search.assistant.surfaces.voice.robin.robinkit.appfunctions.RobinKitAppFunctionService
- com.google.android.apps.search.assistant.surfaces.voice.robin.settings.dataservice.voiceselection.grpc.GeminiVoiceSettingsEndpointService
- com.google.android.apps.search.assistant.surfaces.voice.robin.wear.WdlTriggerListener
- com.google.android.apps.search.assistant.verticals.ambient.grpc.impl.SmartspaceServiceGrpcEndpointService
... and 23 more services.
```

### Broadcast Receivers
```
- .SearchWidgetProvider
- androidx.glance.appwidget.MyPackageReplacedReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.apps.gsa.languagepack.LanguagePackDetailsReceiver_Receiver
- com.google.android.apps.gsa.startup.StartUpReceiver
- com.google.android.apps.gsa.staticplugins.searchwidget.GoogleSearchWidgetProvider
- com.google.android.apps.gsa.staticplugins.searchwidget.PremiumSearchWidgetProvider
- com.google.android.apps.gsa.staticplugins.smartspace.widget.SmartspaceWidgetProvider
- com.google.android.apps.search.assistant.platform.pcp.api.DebugListener_Receiver
- com.google.android.apps.search.assistant.platform.pcp.validity.ValidityController_Receiver
- com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoGrpcDeviceBroadcastReceiver_Receiver
- com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoInternalIntentReceiver_Receiver
- com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoSystemBroadcastReceiver_Receiver
- com.google.android.apps.search.assistant.surfaces.notification.NotificationBroadcastReceiver_Receiver
... and 52 more receivers.
```

### Content Providers
```
- .GoogleAppImplicitActionAssistGatewayInternal
- androidx.lifecycle.ProcessLifecycleOwnerInitializer
- androidx.webkit.DropDataContentProvider
- com.google.android.apps.gsa.assistant.settings.search.AssistantSettingsProvider
- com.google.android.apps.gsa.staticplugins.publiccontent.GsaPublicContentProvider
- com.google.android.apps.gsa.voiceinteraction.dump.StateDumpProvider
- com.google.android.apps.gsa.voiceinteraction.hotword.HotwordAudioProvider
- com.google.android.apps.search.assistant.surfaces.settings.search.AssistantSettingsProvider
- com.google.android.apps.search.assistant.surfaces.voice.robin.fileprovider.RobinFileProvider
- com.google.android.apps.search.assistant.surfaces.voice.robin.ui.extensions.imagegen.stickers.GeminiStickerContentProvider
- com.google.android.apps.search.assistant.surfaces.voice.robin.ui.settings.search.SettingsSearchIndexablesProvider
- com.google.android.apps.search.assistant.verticals.ambient.smartspace.tips.configuration.SmartspaceTipsGateway
- com.google.android.apps.search.googleapp.contextmenu.items.ShareImageUtils$GoogleAppCacheImageFileProvider
- com.google.android.apps.search.googleapp.search.suggest.plugins.onesearch.provider.images.OneSearchImageProvider$OneSearchFileProvider
- com.google.android.libraries.lens.view.filecache.LensFileProvider
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
- com.google.android.libraries.search.assistant.performer.communication.MmsContentProvider
- com.google.android.libraries.search.assistant.performer.communication.impl.AudioFileProvider
- com.google.android.libraries.search.designsystem.xgads.components.contrib.contextmenu.items.utilities.ImageDownloader$ContextMenuImageFileProvider
- com.google.android.libraries.search.feedback.bugreport.BugReportContentProvider
- com.google.android.libraries.search.feedback.bugreport.GoogleAppBugReportContentProvider
- com.google.android.libraries.search.feedback.bugreport.InteractorBugReportContentProvider
- com.google.android.libraries.search.silk.impl.share.file.FileWorkerProvider
- com.google.android.libraries.search.silk.impl.share.file.GoogleAppFileWorkerProvider
- com.google.android.libraries.speech.transcription.recording.AudioRecordingProvider$AudioRecordingFileProvider
- com.google.android.libraries.web.webview.contrib.filechooser.imagecapture.ImageCaptureFileProvider
- com.google.mlkit.common.internal.MlKitInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.gsa.nga.permissions.EDIT_PREFERENCES` | `signature` |
| `com.google.android.voicesearch.AUDIO_FILE_ACCESS` | `signature` |
| `com.google.android.googlequicksearchbox.permission.FINISH_GEL_ACTIVITY` | `signature` |
| `com.google.android.googlequicksearchbox.account.ACCOUNT_SWITCH_PERMISSION` | `signature` |
| `com.google.android.googlequicksearchbox.LAUNCH_WITH_RECORDED_AUDIO` | `signature|privileged` |
| `com.google.android.googlequicksearchbox.permission.LAUNCH_FROM_GMM` | `signature` |
| `com.google.android.apps.now.OPT_IN_WIZARD` | `signature|privileged` |
| `com.google.android.googlequicksearchbox.permission.PAUSE_HOTWORD` | `signature|privileged` |
| `com.google.android.googlequicksearchbox.permission.REGISTER_SMARTSPACE` | `signature|privileged` |
| `com.google.android.googlequicksearchbox.permission.C2D_MESSAGE` | `signature` |
| `com.google.android.googlequicksearchbox.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `com.google.android.googlequicksearchbox.permission.LENS_SERVICE` | `normal` |
| `com.google.android.apps.search.assistant.surfaces.agentunderstander.magicactions.permission.LAUNCH_APP_FUNCTION_FALLBACK` | `signature|knownSigner` |
| `com.google.android.apps.search.assistant.SEMANTIC_LOCATION_ONBOARDING_PERMISSION` | `signature|knownSigner` |
| `com.google.android.apps.search.omnient.permission.LAUNCH_FROM_EXTERNAL_APP` | `signature|knownSigner` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CALENDAR: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CALL_LOG: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.ANSWER_PHONE_CALLS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.NEARBY_WIFI_DEVICES: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.BLUETOOTH_CONNECT: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_PHONE_STATE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.SEND_SMS: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CALL_PHONE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
... and 40 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `wear-sdk`, `com.android.extensions.computercontrol`, `com.android.extensions.appfunctions`, `com.android.extensions.xr`, `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `libOpenCL.so`, `libneuronusdk_adapter.mtk.so`, `libapuwareutils_v2.mtk.so`, `libapuwareutils.mtk.so`, `libapuwareapusys_v2.mtk.so`, `libmvpuop_mtk_nn.mtk.so`, `libmvpuop_mtk_cv.mtk.so`, `libmvpu_runtime_pub.mtk.so`, `libmvpu_engine_pub.mtk.so`, `libmvpu_pattern_pub.mtk.so`, `libmvpuop25_mtk_nn.mtk.so`, `libmvpuop25_mtk_cv.mtk.so`, `libmvpu_runtime_25_pub.mtk.so`, `libmvpu_engine_25_pub.mtk.so`, `libmvpu_pattern_25_pub.mtk.so`, `libmvpu_config.mtk.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.googlequicksearchbox
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.googlequicksearchbox
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Ap1WRahFX1HsmyIyjkOHIw==/com.google.android.googlequicksearchbox-ePafiXUWnVIMwM6oln5txg==/base.apk .` and decompile using `jadx -d out com.google.android.googlequicksearchbox.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.googlequicksearchbox` or shared UID `10164`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s googlequicksearchbox:V`
