# Deep Reverse Engineering Analysis: `com.android.contacts`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.contacts` |
| **Label** | `Contacts and dialer` |
| **APK Path** | `/product/priv-app/MIUIContactsTGlobal/MIUIContactsTGlobal.apk` |
| **APK Size** | `18.31 MB` (`19,194,427` bytes) |
| **SHA-256** | `f6c87c2ae6f5f3a3154bb8c5e3f9ccbe357b47e3ff8ac30a8366c95f624b01b4` |
| **Version** | `16.6.5.15` (code `6515`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `16,206` | **Methods**: `100,536` | **Fields**: `48,205` | **Strings**: `65,846`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.reactivex.internal.operators` | `1153` |
| `com.google.common.collect` | `834` |
| `com.android.contacts.list` | `335` |
| `kotlinx.coroutines.flow` | `290` |
| `com.google.common.util` | `270` |
| `androidx.appcompat.widget` | `246` |
| `com.google.protobuf` | `246` |
| `androidx.recyclerview.widget` | `213` |
| `com.android.contacts.detail` | `196` |
| `com.miui.maml.elements` | `195` |
| `androidx.core.view` | `192` |
| `kotlinx.coroutines` | `179` |
| `android.support.v4.media` | `167` |
| `com.miui.maml` | `165` |
| `com.android.contacts.util` | `164` |
| `androidx.lifecycle` | `163` |
| `com.google.common.base` | `160` |
| `com.android.contacts.activities` | `153` |
| `androidx.fragment.app` | `152` |
| `androidx.core.app` | `150` |
| `androidx.transition` | `149` |
| `kotlinx.coroutines.channels` | `136` |
| `kotlin.collections` | `134` |
| `com.android.contacts.editor` | `130` |
| `com.android.contacts.widget` | `127` |
| `com.android.contacts.dialer` | `120` |
| `com.google.common.cache` | `120` |
| `miuix.navigator` | `118` |
| `androidx.preference` | `115` |
| `com.android.contacts.backup` | `114` |
| `kotlin` | `113` |
| `miuix.appcompat.internal.app` | `111` |
| `com.google.common.graph` | `109` |
| `com.android.contacts` | `108` |
| `miuix.preference` | `108` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi26`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.xiaomi.micloudkeybag.IMiCloudKeyBagService$Stub`
- `com.xiaomi.micloudkeybag.IMiCloudKeyBagService$Stub$Proxy`
- `com.xiaomi.micloudkeybag.IOnKeyBagCallFinishedListener$Stub`
- `com.xiaomi.micloudkeybag.IOnKeyBagCallFinishedListener$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`
- `miui.cloud.sync.IRemoteFileSyncLogger$Stub`
- `miui.cloud.sync.IRemoteFileSyncLogger$Stub$Proxy`
- `miui.mms.IMxStatusService$Stub`
- `miui.mms.IMxStatusService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `54` | **Services**: `11` | **Receivers**: `10` | **Providers**: `5`
- **Uses Permissions**: `87` | **Custom Permissions**: `1` | **Shared Libraries**: `7`

### Activities (`54`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.contacts.activities.NonPhoneActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.contacts.activities.PeopleActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.contacts.MyAiActionActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.android.contacts.DialtactsContactsEntryActivity` | `true` | — |
| `com.android.contacts.activities.ContactsFrontDoor` | `true` | — |
| `com.android.contacts.ContactsListActivity` | `implicit` | — |
| `com.android.contacts.activities.TwelveKeyDialer` | `true` | `miui.intent.action.NOTIFICATION_PANEL`, `android.intent.action.DIAL`, `android.intent.category.DEFAULT` |
| `com.android.contacts.TwelveKeyDialer` | `true` | — |
| `com.android.contacts.activities.ContactPhonePickerActivity` | `true` | `com.android.contacts.action.GET_MULTIPLE_PHONES`, `android.intent.category.DEFAULT`, `android.intent.action.INSERT_OR_EDIT` |
| `com.android.contacts.ContactShortcut` | `true` | `android.intent.action.CREATE_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.android.contacts.preference.ContactsPreferenceActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `miui.intent.action.APP_SETTINGS` |
| `com.android.contacts.hybrid.ContactsHybridActivity` | `false` | `com.android.contacts.action.VIEW_WEB`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.android.contacts.list.AccountFilterActivity` | `false` | `miui.intent.search.CONTACTS_FILTER`, `android.intent.category.DEFAUL` |
| `com.android.contacts.list.CustomContactListFilterActivity` | `implicit` | — |
| `com.android.contacts.activities.ShowOrCreateActivity` | `true` | `com.android.contacts.action.SHOW_OR_CREATE_CONTACT`, `android.intent.category.DEFAULT` |
| `com.android.contacts.group.GroupDetailActivity` | `implicit` | — |
| `com.android.contacts.quickcontact.QuickContactActivity` | `true` | `com.android.contacts.action.QUICK_CONTACT`, `android.provider.action.QUICK_CONTACT`, `android.intent.category.DEFAULT` |
| `com.android.contacts.activities.PeopleDetailActivity` | `implicit` | — |
| `com.android.contacts.activities.ContactDetailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.contacts.detail.ContactDetailCalllogActivity` | `implicit` | — |
| `com.android.contacts.activities.QRCodeCardActivity` | `implicit` | — |
| `com.android.contacts.activities.ContactEditorAccountsChangedActivity` | `true` | `android.provider.action.SET_DEFAULT_ACCOUNT`, `android.intent.category.DEFAULT` |
| `com.android.contacts.activities.ContactEditorActivity` | `true` | `android.intent.action.EDIT`, `android.intent.category.DEFAULT`, `android.intent.action.INSERT` |
| `com.android.contacts.activities.AttachPhotoActivity` | `true` | `android.intent.action.ATTACH_DATA`, `android.intent.category.DEFAULT` |
| `com.android.contacts.CallContactActivity` | `implicit` | — |
| `com.android.contacts.vcard.ImportVCardActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.contacts.vcard.NfcImportVCardActivity` | `true` | `android.nfc.action.NDEF_DISCOVERED`, `android.intent.category.DEFAULT` |
| `com.android.contacts.vcard.CancelActivity` | `implicit` | — |
| `com.android.contacts.vcard.SelectAccountActivity` | `implicit` | — |
| `com.android.contacts.vcard.ExportVCardActivity` | `implicit` | — |
| `com.android.contacts.activities.UnknownContactActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.contacts.activities.MultiNumberActivity` | `implicit` | — |
| `com.android.contacts.activities.ContactCardActivity` | `implicit` | — |
| `com.android.contacts.share.ContactShareActivity` | `implicit` | — |
| `com.miui.bindsimcard.BindSimCardActivity` | `implicit` | — |
| `com.android.contacts.activities.ImportContactCardActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.contacts.activities.ImportContactCardAggregationSuggestionPickerActivity` | `true` | `com.xiaomi.contacts.action.AGGREGATION_SUGGESTION_PICKER`, `android.intent.category.DEFAULT` |
| `com.android.contacts.preference.ImportAndExportActivity` | `true` | `miui.intent.search.IMPORT_AND_EXPORT`, `android.intent.category.DEFAUL` |
| `com.android.contacts.preference.PrivacySettingsActivity` | `false` | `miui.intent.search.PRIVACY_SETTINGS`, `android.intent.category.DEFAUL` |
| `com.android.contacts.preference.RemoveDuplicateActivity` | `false` | `miui.intent.search.REMOVE_DUPLICATE`, `android.intent.category.DEFAUL` |
| `com.android.contacts.activities.MigrateContactsToXiaomiAccountActivity` | `implicit` | — |
| `com.android.contacts.activities.NickNameEditActivity` | `true` | `android.intent.action.PICK`, `android.intent.category.DEFAULT` |
| `com.android.contacts.group.SmartGroupBrowserActivity` | `implicit` | — |
| `com.miui.transfer.ui.TransferActivity` | `true` | — |
| `com.android.contacts.activities.BatchProcessActivity` | `implicit` | — |

*...and 9 additional activities omitted for brevity.*

### Services (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.contacts.util.EmptyService` | `false` | — |
| `com.android.contacts.ContactSaveService` | `false` | — |
| `com.android.contacts.vcard.VCardService` | `false` | — |
| `com.android.contacts.calllog.CallLogNotificationsService` | `false` | — |
| `com.android.contacts.ViewNotificationService` | `true` | — |
| `com.android.contacts.cloudbackup.ContactsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.android.contacts.preference.ExportToSimContactsService` | `false` | — |
| `com.android.contacts.preference.RemoveDuplicateService` | `false` | — |
| `com.android.contacts.simcontacts.MiuiSimContactService` | `implicit` | — |
| `com.miui.receiver.MiCloudSyncDeleteContactsService` | `false` | — |
| `com.android.contacts.telephony.FakeInCallServiceImp` | `false` | — |

### Broadcast Receivers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.contacts.quickcontact.QuickContactBroadcastReceiver` | `false` | — |
| `com.miui.contacts.common.ElderlyModeBroadcastReceiver` | `false` | `com.xiaomi.action.ELDERLY_MODE` |
| `com.android.contacts.group.LocaleReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.android.contacts.preference.AccountBroadcastReceiver` | `true` | — |
| `com.miui.contacts.common.ProvisionCompleteReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.miui.contacts.common.AddShortCutBroadcastReceiver` | `true` | — |
| `com.android.contacts.push.ContactsPushReceiver` | `true` | — |
| `com.android.contacts.cloud.MiCloudPrivacyReceiver` | `true` | `com.xiaomi.action.MICLOUD_PRIVACY_DENIED` |
| `com.miui.receiver.ThemeUpgradeReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.miui.receiver.MiCloudSyncDeleteContactsReceiver` | `true` | `miui.intent.action.MI_CLOUD_SYNC_DELETE_NOTIFICATION` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.contacts.ContactsSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.android.contacts.ContactsAiActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.android.contacts.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.bugreport.DEFAULT_LOG_DIR`
- `com.miui.system`
- `log`
- `micloud-sdk`
- `miui_private_label`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.pcmode`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.miui.support_esim`

### ContentProvider URIs

- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.thememanager.theme_provider`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.contacts/rebuild_t9_index`
- `content://com.miui.contacts/t9_data_amount`
- `content://com.miui.contacts/t9_look_up`
- `content://com.miui.home.app.hide`
- `content://com.miui.maml.provider`
- `content://com.miui.micloud/status_info`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.virtualsim.provider.virtualsimInfo`
- `content://com.xiaomi.aiasst.service.aicall.provider`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://contacts/groups`
- `content://contacts/people`
- `content://icc/adn`
- `content://icc/adnstroage`
- `content://icc/fdn`
- `content://icc/freeadn`
- `content://icc/isphonebookloaded`
- `content://icc/isphonebookready`
- `content://icc/isusimphonebook`
- `content://icc/lasterror`
- `content://icc/sdn`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_IMS_REGISTED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_SHORTCUT`
- `android.intent.action.DELETE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EDIT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`27` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`2.3 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/maml/no_calls/bg.png` (`2.8 KB`)
- `assets/maml/no_calls/bgmask.png` (`49.9 KB`)
- `assets/maml/no_calls/board.png` (`5.2 KB`)
- `assets/maml/no_calls/manifest.xml` (`4.1 KB`)
- `assets/maml/no_calls/shape.png` (`1.4 KB`)
- `assets/maml/no_calls_night/bg.png` (`2.7 KB`)
- `assets/maml/no_calls_night/bgmask.png` (`11.8 KB`)
- `assets/maml/no_calls_night/board.png` (`4.9 KB`)
- `assets/maml/no_calls_night/manifest.xml` (`4.1 KB`)
- `assets/maml/no_calls_night/shape.png` (`1.4 KB`)
- `assets/maml/no_contacts/bg.png` (`0.8 KB`)
- `assets/maml/no_contacts/bgmask.png` (`34.9 KB`)
- `assets/maml/no_contacts/board.png` (`2.8 KB`)
- `assets/maml/no_contacts/manifest.xml` (`4.1 KB`)
- `assets/maml/no_contacts/shape.png` (`0.8 KB`)
- `assets/maml/no_contacts_night/bg.png` (`0.9 KB`)
- `assets/maml/no_contacts_night/bgmask.png` (`7.2 KB`)
- `assets/maml/no_contacts_night/board.png` (`2.8 KB`)
- `assets/maml/no_contacts_night/manifest.xml` (`4.1 KB`)
- `assets/maml/no_contacts_night/shape.png` (`0.9 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/protobuf/calllog2.proto` (`0.5 KB`)
- `assets/protobuf/contact2.proto` (`4.2 KB`)
- `assets/protobuf/contactSettings.proto` (`0.5 KB`)
- `assets/protobuf/syncroot.proto` (`0.4 KB`)

