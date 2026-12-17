# Deep Reverse Engineering Analysis: `com.miui.misound`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.misound` |
| **Label** | `Earphones` |
| **APK Path** | `/product/app/MiSound/MiSound.apk` |
| **APK Size** | `26.61 MB` (`27,898,444` bytes) |
| **SHA-256** | `1b83fbe1ce4f69b7aff557fa5b07c943b84f37c866a2211360e6aad68ea67e89` |
| **Version** | `2.0` (code `250228`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,144` | **Methods**: `49,969` | **Fields**: `33,511` | **Strings**: `41,713`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `287` |
| `androidx.recyclerview.widget` | `213` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `191` |
| `androidx.fragment.app` | `153` |
| `androidx.transition` | `149` |
| `androidx.core.app` | `145` |
| `androidx.preference` | `115` |
| `com.miui.misound.soundid` | `107` |
| `h1` | `99` |
| `androidx.lifecycle` | `96` |
| `miuix.appcompat.internal.app` | `94` |
| `androidx.appcompat.app` | `90` |
| `androidx.media` | `88` |
| `miuix.appcompat.app` | `87` |
| `androidx.constraintlayout.core.motion` | `79` |
| `androidx.annotation` | `69` |
| `android.support.v4.media` | `64` |
| `androidx.window.layout` | `64` |
| `androidx.core.widget` | `62` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `y` | `56` |
| `miuix.animation.controller` | `54` |
| `miuix.appcompat.internal.view` | `54` |
| `androidx.core.graphics` | `53` |
| `androidx.constraintlayout.widget` | `50` |
| `miuix.preference` | `50` |
| `androidx.core.location` | `49` |
| `androidx.constraintlayout.motion.utils` | `48` |
| `miuix.animation.internal` | `48` |
| `androidx.core.os` | `46` |
| `androidx.appcompat.view.menu` | `45` |
| `androidx.constraintlayout.core.widgets` | `45` |
| `com.miui.misound` | `45` |
| `miuix.animation` | `45` |

### AIDL / Binder IPC Stubs

- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `28` | **Services**: `5` | **Receivers**: `1` | **Providers**: `3`
- **Uses Permissions**: `36` | **Custom Permissions**: `3` | **Shared Libraries**: `8`

### Activities (`28`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misound.voiceprintrecording.VoiceprintDialogActivity` | `true` | — |
| `com.miui.misound.voiceprintrecording.VoiceprintManageActivity` | `true` | — |
| `com.miui.misound.voiceprintrecording.RecordingVoiceActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.voiceprintrecording.VoiceCompleteActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.HeadsetSettingsActivity` | `true` | `miui.intent.action.HEADSET_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.misound.HeadsetTypeSelectionActivity` | `true` | `miui.intent.action.HEADSET_SELECTION`, `android.intent.category.DEFAULT` |
| `com.miui.misound.AudioVisualPreviewActivity` | `implicit` | — |
| `com.miui.misound.HeadsetModeSettingsActivity` | `true` | `miui.intent.action.HEADSET_MODE`, `android.intent.category.DEFAULT` |
| `com.miui.misound.HeadsetCalibrateActivity` | `true` | `miui.intent.action.HEADSET_CALIBRATE`, `android.intent.category.DEFAULT` |
| `com.miui.misound.DiracEqualizer` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.HeadsetSoundIdActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.PersonalSoundIdListActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.SelectMusicForSoundIdActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.SoundIdEffectTestActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.SoundEffectDetailActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.EarCanalScanActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.soundid.EarCanalCompleteActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.misound.CustomizedSoundActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.misound.PersonalizeSoundActivity` | `implicit` | — |
| `com.miui.misound.PersonalizeListenSoundActivity` | `implicit` | — |
| `com.miui.misound.StartTestSoundTipActivity` | `implicit` | — |
| `com.miui.misound.playervolume.SoundAssistActivity` | `true` | `miui.intent.action.SOUND_ASSIST`, `android.intent.category.DEFAULT` |
| `com.miui.misound.transaudioient.WirelessTransmissionActivity` | `true` | `miui.intent.action.SOUND_TRANSMISSION`, `android.intent.category.DEFAULT` |
| `com.miui.misound.mihearingassist.TransmissionExitConfirmActivity` | `true` | `miui.intent.action.TransmissionExitConfirmActivity`, `android.intent.category.DEFAULT` |
| `com.miui.misound.mihearingassist.MiHearingAssistActivity` | `true` | `miui.intent.action.MI_HEARING_ASSIST`, `android.intent.category.DEFAULT` |
| `com.miui.misound.AudioRouterChooserActivity` | `true` | — |
| `com.miui.misound.dolby.DolbyEqActivity` | `true` | `miui.intent.action.DOLBY_GEQ_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.misound.cleanspeaker.CleanSpeakerActivity` | `true` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misound.soundid.UpdateSoundIdService` | `true` | — |
| `com.miui.misound.hearingprotection.HearingProtectionService` | `true` | — |
| `com.miui.misound.hearingprotection.ChildHearingProtectionService` | `true` | — |
| `com.miui.misound.playervolume.VolumeUIService` | `true` | — |
| `com.miui.misound.mihearingassist.HearingAssistService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misound.soundid.receiver.BTChangeStaticBroadCastReceiver` | `true` | `android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED`, `android.bluetooth.adapter.action.STATE_CHANGED`, `android.intent.action.BOOT_COMPLETED` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.misound.MisoundSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.misound.database.AppVolumeProvider` | `true` | — |
| `com.miui.misound.provider.ActionProvider` | `true` | — |

### Custom Permissions Declared

- `com.miui.permission.CHILD_PROTECT_SERVICE`
- `com.miui.permission.HEAR_PROTECT_SERVICE`
- `com.xiaomi.permission.AUDOO_ROUTE_CHOOSER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `audio.supportVPNR`
- `com.hyperos.AI_ACTION_DESCRIPTION`
- `com.miui.core`
- `notch.config`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.button_jack_profile`
- `persist.sys.button_jack_switch`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.audio.3dsurround.enable`
- `persist.vendor.audio.button_jack.profile`
- `persist.vendor.audio.button_jack.switch`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.audio.adsp.spatial`
- `ro.vendor.audio.bluetooth.support.misound`
- `ro.vendor.audio.dolby.dax.support`
- `ro.vendor.audio.dolby.fade_switch`
- `ro.vendor.audio.dpaudio`
- `ro.vendor.audio.ear.scan.support`
- `ro.vendor.audio.feature.customizedsound`
- `ro.vendor.audio.feature.spatial`
- `ro.vendor.audio.fweffect`
- `ro.vendor.audio.geq.headset.only`
- `ro.vendor.audio.hifi`
- `ro.vendor.audio.misound.bluetooth.disable`
- `ro.vendor.audio.misound.bluetooth.enable`
- `ro.vendor.audio.misound.bt.cust.enable`
- `ro.vendor.audio.misound.headset.only`
- `ro.vendor.audio.ring.filter`
- `ro.vendor.audio.scenario.headphone.only`
- `ro.vendor.audio.sfx.audiovisual`
- `ro.vendor.audio.sfx.earadj`
- `ro.vendor.audio.sfx.harmankardon`
- `ro.vendor.audio.sfx.independentequalizer`

### ContentProvider URIs

- `content://com.android.bluetooth.ble.app.headsetdata.provider/device_classify`
- `content://com.mi.health.provider.main/hearing/addHeadsetRecord`
- `content://com.mi.health.provider.main/hearing/addNoiseRecord`
- `content://com.mi.health.provider.main/hearing/querySetup`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `com.miui.misound.action.EAR_CANAL_SCAN`
- `miui.intent.action.ACTION_AUDIO_EFFECT_REFRESH`
- `miui.intent.action.ACTION_SYSTEM_UI_DOLBY_EFFECT_SWITCH`
- `miui.intent.action.DOLBY_GEQ_SETTING`
- `miui.intent.action.DiracServiceConnected`
- `miui.intent.action.HEADSET_CALIBRATE`
- `miui.intent.action.HEADSET_MODE`
- `miui.intent.action.HEADSET_SETTINGS`
- `miui.intent.action.SEPARATE_APP_SEARCH_RESULT_UPDATE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmp3lame.so` | `226.1 KB` |
| `lib/arm64-v8a/libnative-lib.so` | `272.1 KB` |

### Bundled Assets (`10` total, top 40 shown)

- `assets/1000hz.wav` (`120.8 KB`)
- `assets/2000hz.wav` (`119.9 KB`)
- `assets/250hz.wav` (`119.9 KB`)
- `assets/4000hz.wav` (`119.9 KB`)
- `assets/500hz.wav` (`119.9 KB`)
- `assets/8000hz.wav` (`119.9 KB`)
- `assets/NightFever220311.aac` (`272.5 KB`)
- `assets/RainyCity220311.aac` (`490.1 KB`)
- `assets/Trace220311.aac` (`744.3 KB`)
- `assets/demo.mp3` (`740.1 KB`)

