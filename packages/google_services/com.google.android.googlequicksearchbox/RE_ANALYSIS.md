# Deep Reverse Engineering Analysis: `com.google.android.googlequicksearchbox`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.googlequicksearchbox` |
| **Label** | `Google` |
| **APK Path** | `/data/app/~~Ap1WRahFX1HsmyIyjkOHIw==/com.google.android.googlequicksearchbox-ePafiXUWnVIMwM6oln5txg==/base.apk` |
| **APK Size** | `268.96 MB` (`282,024,053` bytes) |
| **SHA-256** | `d712d943275fbb7b03e26dade54e4e894e8687c9583a930da8fc2318fb98b514` |
| **Version** | `17.83.19.ve.arm64` (code `301849816`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `16`
- **Total Classes**: `172,196` | **Methods**: `913,058` | **Fields**: `807,062` | **Strings**: `680,063`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `164620` |
| `com.google.android.libraries` | `1724` |
| `com.google.android.apps` | `1366` |
| `com.google.android.gms` | `785` |
| `j$.util.stream` | `316` |
| `com.google.android.appfunctions` | `300` |
| `com.google.ar.core` | `290` |
| `com.google.android.glasses` | `201` |
| `androidx.car.app.model` | `133` |
| `com.google.ar.imp` | `116` |
| `j$.util` | `113` |
| `com.google.communication.g3rtc` | `83` |
| `org.chromium.support_lib_boundary` | `82` |
| `com.google.android.material` | `77` |
| `com.google.android.ambient` | `68` |
| `org.chromium.net` | `66` |
| `androidx.camera.camera2.compat` | `60` |
| `j$.nio.file` | `57` |
| `com.android.appfunctions.schema` | `54` |
| `j$.nio.file.attribute` | `49` |
| `androidx.car.app` | `42` |
| `com.google.android.setupdesign` | `41` |
| `androidx.appsearch.builtintypes` | `40` |
| `java.util.function` | `39` |
| `androidx.xr.arcore.openxr` | `39` |
| `j$.time.chrono` | `38` |
| `com.google.protos.youtube` | `37` |
| `j$.time.format` | `37` |
| `j$.time` | `36` |
| `android.support.v7.widget` | `34` |
| `j$.util.concurrent` | `32` |
| `androidx.car.app.navigation` | `32` |
| `j$.util.function` | `30` |
| `com.google.knowledge.cerebra` | `26` |
| `com.google.apps.tiktok` | `25` |

### AIDL / Binder IPC Stubs

- `androidx.car.app.IAppHost$Stub`
- `androidx.car.app.IAppHost$Stub$Proxy`
- `androidx.car.app.IAppManager$Stub`
- `androidx.car.app.IAppManager$Stub$Proxy`
- `androidx.car.app.ICarApp$Stub`
- `androidx.car.app.ICarApp$Stub$Proxy`
- `androidx.car.app.ICarHost$Stub`
- `androidx.car.app.ICarHost$Stub$Proxy`
- `androidx.car.app.IOnDoneCallback$Stub`
- `androidx.car.app.IOnDoneCallback$Stub$Proxy`
- `androidx.car.app.IOnRequestPermissionsListener$Stub`
- `androidx.car.app.IOnRequestPermissionsListener$Stub$Proxy`
- `androidx.car.app.IStartCarApp$Stub`
- `androidx.car.app.IStartCarApp$Stub$Proxy`
- `androidx.car.app.ISurfaceCallback$Stub`
- `androidx.car.app.ISurfaceCallback$Stub$Proxy`
- `androidx.car.app.constraints.IConstraintHost$Stub`
- `androidx.car.app.constraints.IConstraintHost$Stub$Proxy`
- `androidx.car.app.media.ICarAudioCallback$Stub`
- `androidx.car.app.media.ICarAudioCallback$Stub$Proxy`
- `androidx.car.app.media.IMediaPlaybackHost$Stub`
- `androidx.car.app.media.IMediaPlaybackHost$Stub$Proxy`
- `androidx.car.app.messaging.model.IConversationCallback$Stub`
- `androidx.car.app.messaging.model.IConversationCallback$Stub$Proxy`
- `androidx.car.app.model.IAlertCallback$Stub`
- `androidx.car.app.model.IAlertCallback$Stub$Proxy`
- `androidx.car.app.model.IInputCallback$Stub`
- `androidx.car.app.model.IInputCallback$Stub$Proxy`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub$Proxy`
- `androidx.car.app.model.IOnClickListener$Stub`
- `androidx.car.app.model.IOnClickListener$Stub$Proxy`
- `androidx.car.app.model.IOnContentRefreshListener$Stub`
- `androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy`
- `androidx.car.app.model.IOnSelectedListener$Stub`
- `androidx.car.app.model.IOnSelectedListener$Stub$Proxy`
- `androidx.car.app.model.ISearchCallback$Stub`
- `androidx.car.app.model.ISearchCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `253` | **Services**: `104` | **Receivers**: `88` | **Providers**: `26`
- **Uses Permissions**: `162` | **Custom Permissions**: `17` | **Shared Libraries**: `43`

### Activities (`253`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.gsa.assistant.handoff.BrowserReturnActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.gsa.assistant.handoff.AssistantHandoffActivity` | `true` | `com.google.android.googlequicksearchbox.action.ASSISTANT_HANDOFF_ACTIVITY`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.google.android.apps.gsa.assistant.handoff.BrowserControlActivity` | `false` | — |
| `com.google.android.apps.gsa.assistant.settings.AssistantSettingsActivity` | `true` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `false` | — |
| `androidx.car.app.CarAppPermissionActivity` | `false` | — |
| `com.google.android.libraries.families.FamilyActivity` | `false` | — |
| `com.google.apps.tiktok.nav.gateway.AnimatedGatewayActivity` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.deeplinks.handlers.gateway.impl.MainAssistantDeeplinkAnimated` | `true` | `com.google.android.googlequicksearchbox.action.ANDROID_SETTINGS_GEMINI`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.libraries.places.widget.BasicPlaceAutocompleteActivity` | `false` | — |
| `com.google.android.libraries.places.widget.PlaceAutocompleteActivity` | `false` | — |
| `com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity` | `false` | — |
| `com.google.android.libraries.abuse.reporting.ReportAbuseActivity` | `false` | — |
| `com.google.android.libraries.abuse.reportingwidget.ReportingWidgetActivity` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `androidx.xr.projected.TrampolineRequestPermissionsOnHostActivity` | `false` | — |
| `com.google.android.libraries.onegoogle.accountmanagement.AddAccountActivity` | `false` | — |
| `com.google.android.apps.gsa.gdi.GdiControlActivity` | `false` | — |
| `com.google.android.voicesearch.handsfree.HandsFreeActivity` | `true` | `android.speech.action.WEB_SEARCH`, `android.intent.category.DEFAULT`, `android.intent.action.VOICE_COMMAND` |
| `com.google.android.apps.auto.client.activity.ghost.GhostActivity` | `true` | — |
| `com.google.android.search.calypso.AppIndexingActivity` | `false` | — |
| `com.google.android.apps.gsa.shared.util.permissions.ProxyActivity` | `false` | — |
| `com.google.android.apps.gsa.staticplugins.bisto.util.IntentLauncherActivity` | `false` | — |
| `com.google.android.apps.gsa.staticplugins.deeplink.activity.DeeplinkActivity` | `false` | — |
| `com.google.android.apps.gsa.deeplink.DeeplinkActivityEntrypoint` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.gsa.velour.dynamichosts.VelvetDynamicHostActivity` | `false` | — |
| `com.google.android.apps.gsa.velour.dynamichosts.TransparentVelvetDynamicHostActivity` | `false` | — |
| `com.google.android.apps.gsa.velour.dynamichosts.NoOrientationConfigVelvetDynamicHostActivity` | `false` | — |
| `com.google.android.apps.search.assistant.platform.pcp.featuredata.mediarecommendations.PlayMediaActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.agentunderstander.magicactions.GeminiAppFunctionFallbackActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.search.assistant.surfaces.bisto.ui.oobe.notifaccess.NotificationAccessActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.ui.oobe.OobeActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.ui.personalresults.PersonalResultsNotificationActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.notification.NotificationTapActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SuwActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SetupWizardActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SuwTUiActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SetupWizardTUiActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.search.assistant.surfaces.settings.root.SettingsActivity` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.assistantintentstarter.aistrampolineactivity.AisTrampolineActivity` | `false` | — |

*...and 208 additional activities omitted for brevity.*

### Services (`104`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.gms.learning.internal.training.InAppTrainingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.agentunderstander.understander.AgentUnderstanderDelegationService` | `false` | — |
| `android.webkit.MetaDataHolderService` | `false` | — |
| `com.google.android.apps.gsa.hotword.hotworddetectionservice.GsaHotwordDetectionService` | `false` | — |
| `com.google.android.apps.gsa.nga.engine.viss.NgaVoiceInteractionSessionService` | `false` | — |
| `com.google.android.apps.gsa.publicsearch.classicless.ClassicLessPublicSearchService` | `true` | — |
| `com.google.android.hotword.service.HotwordService` | `false` | — |
| `com.google.android.ssb.service.SsbService` | `true` | `com.google.android.ssb.action.SSB_SERVICE` |
| `com.google.android.voiceinteraction.GsaVoiceInteractionService` | `true` | — |
| `com.google.android.apps.gsa.staticplugins.feedback.service.FeedbackService` | `false` | — |
| `com.google.android.libraries.mdi.download.foreground.sting.ForegroundDownloadService` | `false` | — |
| `com.google.android.apps.search.assistant.platform.pcp.crossprofile.PcpCrossProfileConnector_Service` | `false` | — |
| `com.google.android.apps.search.assistant.platform.pcp.ondeviceserver.PcpDataServerEndpointService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.grpc.arservice.ArEndpointService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.grpc.gacsservice.BistoGacsEndpointService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.grpc.wearassistantinitservice.WearAssistantEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.BistoRealService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.testing.assistantreadinesstest.ArtModelService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.ui.oobe.phoneswitch.AssistantWearableListenerService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.SuwBackgroundTaskService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.onboarding.setupwizard.tasks.SuwOnboardingTaskManagerService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.car.ui.dashboard.DashboardService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.car.ui.voiceplate.VoicePlateService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.foregroundservice.CopresenceForegroundService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ivy.agsa.crossprocess.IvyBridgeService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.robinkit.appfunctions.RobinKitAppFunctionService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.robinkit.service.RobinKitGrpcService` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.settings.dataservice.voiceselection.grpc.GeminiVoiceSettingsEndpointService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.bonobo.BonoboSessionForegroundService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.conversationmode.service.ConversationService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.conversationmode.service.LiveService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.conversationmode.screenshare.impl.ScreenShareService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.floaty.ui.common.input.livetranslation.LiveTranslationService` | `false` | — |
| `com.google.android.gms.metadata.ModuleDependencies` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.immersive.RobinOpExecutionForegroundService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.spokennotifications.service.SpokenNotificationAnnouncementService` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.wear.WdlTriggerListener` | `true` | — |
| `com.google.android.apps.search.assistant.verticals.ambient.crossprofile.SmartspaceCrossProfileConnector_Service` | `false` | — |
| `com.google.android.apps.search.assistant.verticals.ambient.grpc.impl.SmartspaceServiceGrpcEndpointService` | `true` | `grpc.io.action.BIND` |
| `androidx.core.widget.RemoteViewsCompatService` | `false` | — |
| `androidx.glance.appwidget.GlanceRemoteViewsService` | `true` | — |
| `com.google.android.apps.search.assistant.verticals.newsplayer.media.MediaForegroundService` | `false` | — |

*...and 59 additional services omitted for brevity.*

### Broadcast Receivers (`88`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.assistant.contexttrigger.impl.ContextTriggerBroadcastReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `androidx.remotecallback.ProviderRelayReceiver` | `false` | — |
| `androidx.appfunctions.internal.AppFunctionCallerVerificationReceiver` | `false` | — |
| `androidx.glance.appwidget.UnmanagedSessionReceiver` | `false` | — |
| `androidx.car.app.notification.CarAppNotificationBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.subscriptions.clients.StorageChangeReceiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `com.google.android.apps.gsa.startup.StartUpReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.USER_INITIALIZE` |
| `com.google.android.apps.search.assistant.platform.pcp.api.DebugListener_Receiver` | `true` | — |
| `com.google.android.apps.search.assistant.platform.pcp.validity.ValidityController_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoSystemBroadcastReceiver_Receiver` | `true` | `android.bluetooth.device.action.ACL_CONNECTED`, `android.bluetooth.device.action.ACL_DISCONNECTED`, `android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED` |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoInternalIntentReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.bisto.interactor.broadcasts.BistoGrpcDeviceBroadcastReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.notification.NotificationBroadcastReceiver_Receiver` | `false` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ar.notification.ArSessionFeedbackReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.execution.features.deviceactions.ScreenshotActionReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.push.SyncNotificationDismissReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.common.actions.WhatsAppShareRefinementReceiver` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.settings.ace.AceSettingsGmsReceiver_Receiver` | `false` | `com.google.android.gms.udc.action.FACS_CACHE_UPDATED_EXPLICIT`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.utilityupsell.UtilityUpsellNotificationDismissReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.verticals.ambient.settings.SmartspaceSettingsChangeReceiver_Receiver` | `false` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.gsa.staticplugins.smartspace.widget.SmartspaceWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver` | `false` | — |
| `androidx.glance.appwidget.MyPackageReplacedReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.search.assistant.verticals.ambient.startup.BootCompletedReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.search.assistant.verticals.ambient.trigger.appsearch.AppSearchDataUpdateReceiver_Receiver` | `true` | `com.google.android.ambient.intent.action.AMBIENT_DATA_CHANGED` |
| `com.google.android.apps.search.assistant.verticals.ambient.trigger.location.LocationUpdateReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.assistant.verticals.newsplayer.media.NewsPlayerNotificationBroadcastReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.googleapp.compliance.receiver.RestrictedProfileBroadcastReceiver_Receiver` | `true` | `android.intent.action.GET_RESTRICTION_ENTRIES` |
| `com.google.android.apps.search.googleapp.customtabs.features.host.CustomTabsCallbackReceiver_Receiver` | `false` | — |
| `com.google.android.apps.search.googleapp.discover.expeditions.beacon.broadcastreceiver.SearchEngineUpdateListener_Receiver` | `true` | `com.google.android.finsky.intent.action.UPDATE_DSE`, `com.google.android.finsky.intent.action.UPDATE_DSE_APP_STATE` |
| `com.google.android.apps.search.googleapp.discover.expeditions.beacon.broadcastreceiver.BeaconDocumentBroadcastReceiver_Receiver` | `true` | `com.google.android.ambient.intent.action.AMBIENT_DATA_SETTINGS_CHANGED`, `com.google.android.ambient.intent.action.AMBIENT_DOCUMENT_DISMISSED` |
| `com.google.android.apps.search.googleapp.notifications.accountsettings.NotificationsLocationUpdateReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.apps.search.googleapp.notifications.settings.receiver.NotificationStateChangedReceiver_Receiver` | `false` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.apps.search.googleapp.search.settings.languages.receiver.LocaleChangeReceiver_Receiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.googlequicksearchbox.SearchWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE_OPTIONS`, `com.google.android.finsky.intent.action.UPDATE_DSE` |
| `com.google.android.apps.gsa.staticplugins.searchwidget.GoogleSearchWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE_OPTIONS`, `com.google.android.apps.search.googleapp.searchwidget.action.WIDGET_ADDED` |
| `com.google.android.apps.gsa.staticplugins.searchwidget.PremiumSearchWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_UPDATE_OPTIONS`, `com.google.android.finsky.intent.action.UPDATE_DSE` |

*...and 43 additional broadcast receivers omitted for brevity.*

### Content Providers (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.gsa.assistant.settings.search.AssistantSettingsProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |
| `com.google.android.apps.gsa.staticplugins.publiccontent.GsaPublicContentProvider` | `true` | — |
| `com.google.android.apps.gsa.voiceinteraction.dump.StateDumpProvider` | `false` | — |
| `com.google.android.apps.gsa.voiceinteraction.hotword.HotwordAudioProvider` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.settings.search.AssistantSettingsProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.fileprovider.RobinFileProvider` | `false` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.extensions.imagegen.stickers.GeminiStickerContentProvider` | `true` | — |
| `com.google.android.apps.search.assistant.surfaces.voice.robin.ui.settings.search.SettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.search.assistant.verticals.ambient.smartspace.tips.configuration.SmartspaceTipsGateway` | `true` | `android.intent.action.TIPS_CONFIG_PROVIDER` |
| `com.google.android.apps.search.googleapp.contextmenu.items.ShareImageUtils$GoogleAppCacheImageFileProvider` | `false` | — |
| `androidx.webkit.DropDataContentProvider` | `false` | — |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |
| `com.google.android.apps.search.googleapp.search.suggest.plugins.onesearch.provider.images.OneSearchImageProvider$OneSearchFileProvider` | `false` | — |
| `com.google.android.libraries.lens.view.filecache.LensFileProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.google.android.libraries.search.assistant.performer.communication.impl.AudioFileProvider` | `false` | — |
| `com.google.android.libraries.search.assistant.performer.communication.MmsContentProvider` | `false` | — |
| `com.google.android.libraries.search.designsystem.xgads.components.contrib.contextmenu.items.utilities.ImageDownloader$ContextMenuImageFileProvider` | `false` | — |
| `com.google.android.libraries.search.feedback.bugreport.GoogleAppBugReportContentProvider` | `false` | — |
| `com.google.android.libraries.search.feedback.bugreport.InteractorBugReportContentProvider` | `false` | — |
| `com.google.android.libraries.search.feedback.bugreport.BugReportContentProvider` | `false` | — |
| `com.google.android.libraries.search.silk.impl.share.file.FileWorkerProvider` | `false` | — |
| `com.google.android.libraries.search.silk.impl.share.file.GoogleAppFileWorkerProvider` | `false` | — |
| `com.google.android.libraries.speech.transcription.recording.AudioRecordingProvider$AudioRecordingFileProvider` | `false` | — |
| `com.google.android.libraries.web.webview.contrib.filechooser.imagecapture.ImageCaptureFileProvider` | `false` | — |

### Custom Permissions Declared

- `android.hardware.npu`
- `com.google.android.apps.gsa.binaries.velvet.app.VelvetMultiprocessRoot_Application`
- `com.google.android.apps.gsa.nga.permissions.EDIT_PREFERENCES`
- `com.google.android.apps.now.OPT_IN_WIZARD`
- `com.google.android.apps.search.assistant.SEMANTIC_LOCATION_ONBOARDING_PERMISSION`
- `com.google.android.apps.search.assistant.surfaces.agentunderstander.magicactions.permission.LAUNCH_APP_FUNCTION_FALLBACK`
- `com.google.android.apps.search.omnient.permission.LAUNCH_FROM_EXTERNAL_APP`
- `com.google.android.googlequicksearchbox.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.googlequicksearchbox.LAUNCH_WITH_RECORDED_AUDIO`
- `com.google.android.googlequicksearchbox.account.ACCOUNT_SWITCH_PERMISSION`
- `com.google.android.googlequicksearchbox.permission.C2D_MESSAGE`
- `com.google.android.googlequicksearchbox.permission.FINISH_GEL_ACTIVITY`
- `com.google.android.googlequicksearchbox.permission.LAUNCH_FROM_GMM`
- `com.google.android.googlequicksearchbox.permission.LENS_SERVICE`
- `com.google.android.googlequicksearchbox.permission.PAUSE_HOTWORD`
- `com.google.android.googlequicksearchbox.permission.REGISTER_SMARTSPACE`
- `com.google.android.voicesearch.AUDIO_FILE_ACCESS`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.appfunctions`
- `com.android.extensions.computercontrol`
- `com.android.extensions.xr`
- `com.google.android.glasses.core.min_apk_version`
- `com.google.ar.core.min_apk_version`
- `libOpenCL-car.so`
- `libOpenCL-pixel.so`
- `libOpenCL.so`
- `libapuwareapusys_v2.mtk.so`
- `libapuwareutils.mtk.so`
- `libapuwareutils_v2.mtk.so`
- `libcdsprpc.so`
- `libedgetpu_litert.so`
- `libedgetpu_util.so`
- `libmvpu_config.mtk.so`
- `libmvpu_engine_25_pub.mtk.so`
- `libmvpu_engine_30.mtk.so`
- `libmvpu_engine_pub.mtk.so`
- `libmvpu_pattern_25_pub.mtk.so`
- `libmvpu_pattern_30.mtk.so`
- `libmvpu_pattern_pub.mtk.so`
- `libmvpu_runtime_25_pub.mtk.so`
- `libmvpu_runtime_30.mtk.so`
- `libmvpu_runtime_pub.mtk.so`
- `libmvpuop25_mtk_cv.mtk.so`
- `libmvpuop25_mtk_nn.mtk.so`
- `libmvpuop30_mtk_nn.mtk.so`
- `libmvpuop_mtk_cv.mtk.so`
- `libmvpuop_mtk_nn.mtk.so`
- `libmvpup30_mtk_cv.mtk.so`
- `libmvpup30_mtk_nn.mtk.so`
- `libneuron_adapter_mgvi.so`
- `libneuron_sys_util.mtk.so`
- `libneuronusdk_adapter.9.mtk.so`
- `libneuronusdk_adapter.mtk.so`
- `libopenxr.google.so`
- `libvndksupport.so`
- `org.apache.http.legacy`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.assistant_suw_sync_timeout_ms`
- `ro.product.first_api_level`
- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu`
- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://android.settings.slices/action/airplane_mode`
- `content://android.settings.slices/action/battery_saver`
- `content://android.settings.slices/action/bluetooth`
- `content://android.settings.slices/action/wifi`
- `content://androidx.car.app.connection`
- `content://com.android.contacts/data/`
- `content://com.android.people`
- `content://com.android.settings.slices/action/alarm_volume`
- `content://com.android.settings.slices/action/auto_rotate`
- `content://com.android.settings.slices/action/bluetooth`
- `content://com.android.settings.slices/action/call_volume`
- `content://com.android.settings.slices/action/com.google.android.marvin.talkback/com.google.android.marvin.talkback.TalkBackService`
- `content://com.android.settings.slices/action/flashlight`
- `content://com.android.settings.slices/action/media_volume`
- `content://com.android.settings.slices/action/mobile_data`
- `content://com.android.settings.slices/action/night_display_activated`
- `content://com.android.settings.slices/action/notification_volume`
- `content://com.android.settings.slices/action/ring_volume`
- `content://com.android.settings.slices/action/separate_ring_volume`
- `content://com.android.settings.slices/action/toggle_nfc`
- `content://com.android.settings.slices/action/zen_mode_toggle`
- `content://com.google.android.apps.gsa.binaries.clockwork.migration.provider/edoras`
- `content://com.google.android.apps.gsa.testing.ui.audio.recorded/emulated_mic_audio`
- `content://com.google.android.apps.gsa.voiceinteraction.dump.StateDumpProvider`
- `content://com.google.android.apps.nexuslauncher.appssearch/`
- `content://com.google.android.assistant.CarNewsAssetsProvider`
- `content://com.google.android.carassistant.audio.provider/audio/1`
- `content://com.google.android.deskclock.provider/AlarmData`
- `content://com.google.android.deskclock.provider/TimerData`
- `content://com.google.android.flipendo.api/get_flipendo_state`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED`
- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.ASSIST`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_EMERGENCY`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DEFINE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DISMISS_ALARM`
- `android.intent.action.DISMISS_TIMER`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOOK_UP_TEXT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`42`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libagsa_renderer_jni.so` | `18.5 KB` |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.0 KB` |
| `lib/arm64-v8a/libarcore_sdk_c.so` | `18.5 KB` |
| `lib/arm64-v8a/libarcore_sdk_jni.so` | `18.5 KB` |
| `lib/arm64-v8a/libbarhopper_qr_only_jni.so` | `180.7 KB` |
| `lib/arm64-v8a/libbistosbcdecoder_jni.so` | `18.6 KB` |
| `lib/arm64-v8a/libcamerax_image_processing_util_jni.so` | `37.3 KB` |
| `lib/arm64-v8a/libcpu_affinity_jni_lib.so` | `51.6 KB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `9.4 KB` |
| `lib/arm64-v8a/libelements.so` | `4.46 MB` |
| `lib/arm64-v8a/libframesequence.so` | `18.6 KB` |
| `lib/arm64-v8a/libg3rtc_minimal_jni.so` | `5.92 MB` |
| `lib/arm64-v8a/libgeller_jni_lib.so` | `832.0 KB` |
| `lib/arm64-v8a/libgmutlsjni.so` | `18.5 KB` |
| `lib/arm64-v8a/libgoogle3.so` | `12.40 MB` |
| `lib/arm64-v8a/libgoogle_speech_jni.so` | `16.30 MB` |
| `lib/arm64-v8a/libgoogle_speech_micro_jni.so` | `1.64 MB` |
| `lib/arm64-v8a/libgooglesbcstereodecoder_jni.so` | `18.6 KB` |
| `lib/arm64-v8a/libgraphics-core.so` | `71.7 KB` |
| `lib/arm64-v8a/liblc3decoder_jni.so` | `67.8 KB` |
| `lib/arm64-v8a/liblens_ondevice_engine_base.so` | `268.4 KB` |
| `lib/arm64-v8a/liblens_vision.so` | `18.5 KB` |
| `lib/arm64-v8a/liblitert_jni.so` | `198.6 KB` |
| `lib/arm64-v8a/libmappedcountercacheversionjni.so` | `18.8 KB` |
| `lib/arm64-v8a/libmedia3EffectJNI.so` | `19.1 KB` |
| `lib/arm64-v8a/libmemorymappedbufferjni.so` | `51.7 KB` |
| `lib/arm64-v8a/libnative_crash_handler_jni.so` | `52.3 KB` |
| `lib/arm64-v8a/libnative_gc_jni.so` | `18.6 KB` |
| `lib/arm64-v8a/libogg_opus_encoder.so` | `18.5 KB` |
| `lib/arm64-v8a/libopusV2JNI.so` | `181.8 KB` |
| `lib/arm64-v8a/libopus_decoder_jni.so` | `481.1 KB` |
| `lib/arm64-v8a/libopuscodec.so` | `18.5 KB` |
| `lib/arm64-v8a/libpffft_jni.so` | `68.1 KB` |
| `lib/arm64-v8a/libplatypus.so` | `2.38 MB` |
| `lib/arm64-v8a/librigid_template_tracker_jni.so` | `18.5 KB` |
| `lib/arm64-v8a/librnn_vad_speech_gate_jni.so` | `100.4 KB` |
| `lib/arm64-v8a/libsbcdecoder_jni.so` | `18.5 KB` |
| `lib/arm64-v8a/libsoda_jni_no_terse.so` | `2.63 MB` |
| `lib/arm64-v8a/libvcdiffjni.so` | `18.5 KB` |
| `lib/arm64-v8a/libvpx.so` | `341.1 KB` |
| `lib/arm64-v8a/libvpxV2JNI.so` | `52.6 KB` |
| `lib/armeabi-v7a/libmultiarch_dummy.so` | `20.3 KB` |

### Bundled Assets (`792` total, top 40 shown)

- `assets/4_device_looking_fail_360.json` (`42.2 KB`)
- `assets/4_device_looking_in_360.json` (`74.0 KB`)
- `assets/4_device_looking_loop_360.json` (`176.5 KB`)
- `assets/AltFormats_255` (`0.1 KB`)
- `assets/AltFormats_27` (`0.0 KB`)
- `assets/AltFormats_30` (`0.0 KB`)
- `assets/AltFormats_31` (`0.2 KB`)
- `assets/AltFormats_34` (`0.1 KB`)
- `assets/AltFormats_350` (`0.0 KB`)
- `assets/AltFormats_351` (`0.1 KB`)
- `assets/AltFormats_352` (`0.0 KB`)
- `assets/AltFormats_358` (`0.2 KB`)
- `assets/AltFormats_359` (`0.1 KB`)
- `assets/AltFormats_36` (`0.1 KB`)
- `assets/AltFormats_372` (`0.1 KB`)
- `assets/AltFormats_373` (`0.1 KB`)
- `assets/AltFormats_380` (`0.3 KB`)
- `assets/AltFormats_381` (`0.2 KB`)
- `assets/AltFormats_385` (`0.2 KB`)
- `assets/AltFormats_39` (`0.1 KB`)
- `assets/AltFormats_43` (`0.8 KB`)
- `assets/AltFormats_44` (`0.3 KB`)
- `assets/AltFormats_49` (`11.6 KB`)
- `assets/AltFormats_505` (`0.0 KB`)
- `assets/AltFormats_506` (`0.0 KB`)
- `assets/AltFormats_52` (`0.2 KB`)
- `assets/AltFormats_54` (`0.4 KB`)
- `assets/AltFormats_55` (`0.1 KB`)
- `assets/AltFormats_58` (`0.0 KB`)
- `assets/AltFormats_595` (`0.2 KB`)
- `assets/AltFormats_61` (`0.1 KB`)
- `assets/AltFormats_62` (`0.3 KB`)
- `assets/AltFormats_64` (`0.1 KB`)
- `assets/AltFormats_66` (`0.0 KB`)
- `assets/AltFormats_675` (`0.0 KB`)
- `assets/AltFormats_676` (`0.0 KB`)
- `assets/AltFormats_679` (`0.0 KB`)
- `assets/AltFormats_7` (`0.6 KB`)
- `assets/AltFormats_81` (`0.2 KB`)
- `assets/AltFormats_84` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8952` B)

