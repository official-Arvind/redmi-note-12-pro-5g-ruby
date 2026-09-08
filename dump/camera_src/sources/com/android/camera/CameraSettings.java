package com.android.camera;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import com.android.camera.constant.AutoFocus;
import com.android.camera.constant.BeautyConstant;
import com.android.camera.constant.SkinColorConstant;
import com.android.camera.constant.VideoBokehConstant;
import com.android.camera.data.DataRepository;
import com.android.camera.data.data.config.ComponentConfigBeautyMode;
import com.android.camera.data.data.config.ComponentConfigFlash;
import com.android.camera.data.data.config.ComponentConfigHdr;
import com.android.camera.data.data.config.ComponentConfigMutexBeauty;
import com.android.camera.data.data.config.ComponentConfigUltraWide;
import com.android.camera.data.data.config.ComponentConfigVideoQuality;
import com.android.camera.data.data.config.ComponentRunningMasterFilter;
import com.android.camera.data.data.config.ComponentRunningUltraPixel;
import com.android.camera.data.data.global.DataItemGlobal;
import com.android.camera.data.data.runing.ComponentRunningAiAudioNew;
import com.android.camera.data.data.runing.ComponentRunningAiAudioSingle;
import com.android.camera.data.data.runing.ComponentRunningDualVideo;
import com.android.camera.data.data.runing.ComponentRunningFilter;
import com.android.camera.data.data.runing.ComponentRunningShine;
import com.android.camera.data.data.runing.DataItemRunning;
import com.android.camera.data.provider.DataProvider;
import com.android.camera.display.Display;
import com.android.camera.display.device.FlatSelfieManager;
import com.android.camera.dualvideo.recorder.MultiRecorderManager;
import com.android.camera.dualvideo.util.RenderSourceType;
import com.android.camera.effect.FilterInfo;
import com.android.camera.fragment.beauty.BeautyJsonData;
import com.android.camera.fragment.beauty.BeautyValues;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.lib.compatibility.util.CompatibilityUtils;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.ModuleManager;
import com.android.camera.module.common.ModuleUtil;
import com.android.camera.module.loader.camera2.Camera2DataContainer;
import com.android.camera.preferences.CameraSettingPreferences;
import com.android.camera.protocol.protocols.CloneProcess;
import com.android.camera.protocol.protocols.StandaloneRecorderProtocol;
import com.android.camera.statistic.CameraStatUtils;
import com.android.camera.watermark.gen2.WaterMarkUtil2;
import com.android.camera.zoom.HybridZoomingSystem;
import com.android.camera2.CameraCapabilities;
import com.android.camera2.CameraCapabilitiesUtil;
import com.android.camera2.HardwareCapabilities;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.cvwatermark.CVWatermark;
import com.ot.pubsub.util.t;
import com.xiaomi.camera.base.Constants;
import com.xiaomi.camera.util.SystemProperties;
import com.xiaomi.compat.miui.MiuiSettingsCompat;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.mimoji.common.MimojiProcessing;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class CameraSettings {
    public static final int APP_V10_SETTINGS_VERSION = 1;
    public static final int APP_V20_SETTINGS_VERSION = 3;
    public static final int APP_V30_SETTINGS_VERSION = 4;
    public static final int APP_V40_SETTINGS_VERSION = 5;
    public static final int ASPECT_RATIO_16_9 = 1;
    public static final int ASPECT_RATIO_18_9 = 3;
    public static final int ASPECT_RATIO_1_1 = 2;
    public static final int ASPECT_RATIO_4_3 = 0;
    public static final int AUTO_FOCUS_POSITION = 1000;
    public static final String DATA_CONFIG_RATIO_CINEMATIC = "is_cinematic";
    public static final String DATA_CONFIG_RATIO_SQUARE = "is_square";
    public static final int DEFAULT_VIDEO_DURATION = 0;
    public static final String EXPOSURE_DEFAULT_VALUE = "0";
    private static final String FILE_NAME_PREFIX_SIMPLE_MODE_LOCAL = "camera_settings_simple_mode_local_";
    private static final String FILE_NAME_SIMPLE_MODE_GLOBAL = "camera_settings_simple_mode_global";
    public static final float GAIN_VALUE_DEFAULT = 50.0f;
    public static final String KEY_AE_AF_LOCK_SUPPORT = "pref_camera_ae_af_lock_support_key";
    public static final String KEY_AI_AUDIO = "pref_ai_audio";
    public static final String KEY_AI_AUDIO_3D = "pref_ai_audio_3d";
    public static final String KEY_AI_AUDIO_3D_EFFECT_COMPARATION = "pref_ai_audio_3d_effect_comparation";
    public static final String KEY_AI_AUDIO_NEW = "pref_ai_audio_new";
    public static final String KEY_AI_AUDIO_SINGLE = "pref_ai_audio_single";
    public static final String KEY_AI_ENHANCED_VIDEO = "pref_camera_ai_enhanced_video";
    public static final String KEY_AI_SCENE_MODE = "pref_camera_ai_scene_mode_key";
    public static final String KEY_AI_SHUTTER = "pref_camera_ai_shutter_key";
    public static final String KEY_AI_TIP_DETECT_DOC = "pref_camera_ai_detect_doc";
    public static final String KEY_AI_TIP_DETECT_ID_CARD = "pref_camera_ai_detect_id_card";
    public static final String KEY_AMBIENT_LIGHTING_BLUE = "pref_ambient_lighting_blue";
    public static final String KEY_AMBIENT_LIGHTING_COLD = "pref_ambient_lighting_clod";
    public static final String KEY_AMBIENT_LIGHTING_NATURE = "pref_ambient_lighting_nature";
    public static final String KEY_AMBIENT_LIGHTING_NONE = "pref_ambient_lighting_none";
    public static final String KEY_AMBIENT_LIGHTING_PURPLE = "pref_ambient_lighting_purple";
    public static final String KEY_AMBIENT_LIGHTING_TYPE = "pref_ambient_lighting_type";
    public static final String KEY_AMBIENT_LIGHTING_WARM = "pref_ambient_lighting_warm";
    public static final String KEY_AMBIENT_LIGHT_FLASH_DESC_TIP_ENABLE = "pref_ambient_light_desc_tip_enable";
    public static final String KEY_ANTIBANDING = "pref_camera_antibanding_key";
    public static final String KEY_AUTOEXPOSURE = "pref_camera_autoexposure_key";
    public static final String KEY_AUTO_BOOT = "pref_auto_boot";
    public static final String KEY_AUTO_HIBERNATION = "pref_camera_auto_hibernation_key";
    public static final String KEY_AUTO_ZOOM = "pref_camera_auto_zoom";
    public static final String KEY_BAUTY_MODE = "pref_camera_beauty_mode_key";
    public static final String KEY_BEAUTIFY_BLUSHER_RATIO = "pref_beautify_blusher_ratio_key";
    public static final String KEY_BEAUTIFY_CHEEKBONE = "pref_beautify_cheekbone";
    public static final String KEY_BEAUTIFY_CHIN_RATIO = "pref_beautify_chin_ratio_key";
    public static final String KEY_BEAUTIFY_COLOR_SKIN_RATIO = "pref_beautify_color_skin_ratio_key";
    public static final String KEY_BEAUTIFY_ENLARGE_EYE_RATIO = "pref_beautify_enlarge_eye_ratio_key";
    public static final String KEY_BEAUTIFY_EYEBROW_DYE_RATIO = "pref_beautify_eyebrow_dye_ratio_key";
    public static final String KEY_BEAUTIFY_HAIRLINE_RATIO = "pref_beautify_hairline_ratio_key";
    public static final String KEY_BEAUTIFY_HAIR_PUFFY = "pref_beautify_hair_puffy_key";
    public static final String KEY_BEAUTIFY_HEAD_NARROW = "pref_beautify_down_head_narrow";
    public static final String KEY_BEAUTIFY_JAW = "pref_beautify_jaw";
    public static final String KEY_BEAUTIFY_JELLY_LIPS_RATIO = "pref_beautify_jelly_lips_ratio_key";
    public static final String KEY_BEAUTIFY_LEVEL_CAPTURE = "pref_old_beautify_level_key_capture";
    public static final String KEY_BEAUTIFY_LEVEL_VIDEO = "pref_old_beautify_level_key_video";
    public static final String KEY_BEAUTIFY_LIPS_RATIO = "pref_beautify_lips_ratio_key";
    public static final String KEY_BEAUTIFY_MAKEUPS_LEVEL = "pref_beautify_makeups_level_key";
    public static final String KEY_BEAUTIFY_MAKEUPS_TYPE = "pref_beautify_makeups_type_key";
    public static final String KEY_BEAUTIFY_MAKEUP_MALE_SWITCH = "pref_beautify_makeup_male_switch";
    public static final String KEY_BEAUTIFY_MAKEUP_RATIO = "pref_beautify_makeup_ratio_key";
    public static final String KEY_BEAUTIFY_NECK_RATIO = "pref_beautify_neck_ratio_key";
    public static final String KEY_BEAUTIFY_NEVUS_WIPE_SWITCH = "pref_beautify_nevus_wipe_switch";
    public static final String KEY_BEAUTIFY_NOSE_RATIO = "pref_beautify_nose_ratio_key";
    public static final String KEY_BEAUTIFY_NOSE_TIP = "pref_beautify_nose_tip";
    public static final String KEY_BEAUTIFY_PUPIL_LINE_RATIO = "pref_beautify_pupil_line_ratio_key";
    public static final String KEY_BEAUTIFY_RISORIUS_RATIO = "pref_beautify_risorius_ratio_key";
    public static final String KEY_BEAUTIFY_SKIN_COLOR_RATIO = "pref_beautify_skin_color_ratio_key";
    public static final String KEY_BEAUTIFY_SKIN_SMOOTH_RATIO = "pref_beautify_skin_smooth_ratio_key";
    public static final String KEY_BEAUTIFY_SLIM_FACE_RATIO = "pref_beautify_slim_face_ratio_key";
    public static final String KEY_BEAUTIFY_SLIM_NOSE_RATIO = "pref_beautify_slim_nose_ratio_key";
    public static final String KEY_BEAUTIFY_SMILE_RATIO = "pref_beautify_smile_ratio_key";
    public static final String KEY_BEAUTIFY_SOLID_RATIO = "pref_beautify_solid_ratio_key";
    public static final String KEY_BEAUTIFY_TEMPLE = "pref_beautify_temple";
    public static final String KEY_BEAUTIFY_WHITEN_RATIO = "pref_beautify_whiten_ratio_key";
    public static final String KEY_BEAUTY_BODY_SLIM_RATIO = "pref_beauty_body_slim_ratio";
    public static final String KEY_BEAUTY_BUTT_SLIM_RATIO = "pref_beauty_butt_slim_ratio";
    public static final String KEY_BEAUTY_HEAD_SLIM_RATIO = "pref_beauty_head_slim_ratio";
    public static final String KEY_BEAUTY_LEG_SLIM_RATIO = "key_beauty_leg_slim_ratio";
    public static final String KEY_BEAUTY_LENS = "pref_portrait_beauty_lens";
    public static final String KEY_BEAUTY_SHOULDER_SLIM_RATIO = "pref_beauty_shoulder_slim_ratio";
    public static final String KEY_BEAUTY_WHOLE_BODY_SLIM_RATIO = "pref_beauty_whole_body_slim_ratio";
    public static final String KEY_BROADCAST_KILL_SERVICE_TIME = "pref_broadcast_kill_service_key";
    public static final String KEY_CAMERA_ASD_NIGHT = "pref_camera_asd_night_key";
    public static final String KEY_CAMERA_AUDIO_MAP = "pref_audio_map_key";
    public static final String KEY_CAMERA_BACK_CHANGE_STATE = "pref_camera_back_change_state";
    public static final String KEY_CAMERA_BOKEH = "pref_camera_bokeh_key";
    public static final String KEY_CAMERA_CONFIRM_LOCATION_SHOWN = "pref_camera_confirm_location_shown_key";
    public static final String KEY_CAMERA_DOWNLOAD_HINT_CHECK_ON_WIFI_CHECKED = "pref_camera_download_hint_check_on_wifi_checked_key";
    public static final String KEY_CAMERA_DOWNLOAD_HINT_CHECK_ON_WIFI_SHOWN = "pref_camera_download_hint_check_on_wifi_shown_key";
    public static final String KEY_CAMERA_DUAL_ENABLE = "pref_camera_dual_enable_key";
    public static final String KEY_CAMERA_DUAL_SAT_ENABLE = "pref_camera_dual_sat_enable_key";
    public static final String KEY_CAMERA_EFFECT_COMPARISON = "pref_open_effect_comparison_type";
    public static final String KEY_CAMERA_EXPOSURE_FEEDBACK = "pref_camera_exposure_feedback";
    public static final String KEY_CAMERA_FACE_DETECTION_AUTO_HIDDEN = "pref_camera_facedetection_auto_hidden_key";
    public static final String KEY_CAMERA_FASTMOTION_QUALITY = "pref_camera_fastmotion_quality";
    public static final String KEY_CAMERA_FIRST_AI_SCENE_USE_HINT_SHOWN = "pref_camera_first_ai_scene_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_BEAUTY_LENS_USE_HINT_SHOWN = "pref_camera_first_beauty_lens_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_CVTYPE_USE_HINT_SHOWN = "pref_camera_first_cvtype_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_CV_LENS_USE_HINT_SHOW = "pref_camera_first_cv_lens_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_ID_CARD_MODE_USE_HINT_SHOWN = "pref_camera_first_id_card_mode_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_MACRO_MODE_USE_HINT_SHOWN = "pref_camera_first_macro_mode_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_PORTRAIT_USE_HINT_SHOWN = "pref_camera_first_portrait_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_PRIVACY_WATERMARK_USE_HINT_SHOWN = "pref_camera_first_privacy_watermark_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_TRACK_FOCUS_USE_HINT_SHOWN = "pref_camera_first_track_focus_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_TRUE_COLOUR_USE_HINT_SHOWN = "pref_camera_first_true_colour_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_ULTRA_TELE_USE_HINT_SHOWN = "pref_camera_first_ultra_tele_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_ULTRA_WIDE_SAT_USE_HINT_SHOWN = "pref_camera_first_ultra_wide_sat_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_USE_HINT_SHOWN = "pref_camera_first_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_USE_PERMISSION_SHOWN = "pref_camera_first_use_permission_shown_key";
    public static final String KEY_CAMERA_FIRST_VLOG_PRO_USE_HINT_SHOWN = "pref_camera_first_vlog_pro_use_hint_shown_key";
    public static final String KEY_CAMERA_FIRST_VV_USE_HINT_SHOWN = "pref_camera_first_vv_hint_shown_key";
    public static final String KEY_CAMERA_FOCUS_MODE = "pref_camera_focus_mode_key";
    public static final String KEY_CAMERA_FROM_PRO_VIDEO_MODULE = "pref_camera_from_pro_video_module";
    public static final String KEY_CAMERA_FROM_SUPER_NIGHT_VIDEO_MODULE = "pref_camera_from_super_nigtht_video_module";
    public static final String KEY_CAMERA_FUN_VIDEO_QUALITY = "pref_camera_fun_video_quality";
    public static final String KEY_CAMERA_GRADIENTER_KEY = "pref_camera_gradienter_key";
    public static final String KEY_CAMERA_HDR = "pref_camera_hdr_key";
    public static final String KEY_CAMERA_HIGH_QUALITY_PREFERRED = "pref_camera_high_quality_preferred_key";
    public static final String KEY_CAMERA_HSR_VALUE = "pref_camera_hsr_value_key";
    public static final String KEY_CAMERA_ID = "pref_camera_id_key";
    public static final String KEY_CAMERA_LAB_SUB_OPTIONS = "pref_camera_lab_option_key";
    public static final String KEY_CAMERA_LYING_TIP_SWITCH = "pref_camera_lying_tip_switch_key";
    public static final String KEY_CAMERA_MANUALLY_DESCRIPTION_TIP = "pref_camera_manual_description_tip";
    public static final String KEY_CAMERA_MANUALLY_LENS = "pref_camera_manually_lens";
    public static final String KEY_CAMERA_MANUAL_MODE = "pref_camera_manual_mode_key";
    public static final String KEY_CAMERA_MFNR_SAT_ENABLE = "pref_camera_mfnr_sat_enable_key";
    public static final String KEY_CAMERA_MORE_MODE_STYLE = "pref_open_more_mode_type";
    public static final String KEY_CAMERA_MOTION_DETECTION = "pref_camera_motion_detection";
    public static final String KEY_CAMERA_MOTION_DETECTION_RANGE = "pref_camera_motion_detection_range";
    public static final String KEY_CAMERA_NEAR_RANGE = "pref_camera_near_range_key";
    public static final String KEY_CAMERA_OBJECT_TRACK_HINT_SHOWN = "pref_camera_first_tap_screen_hint_shown_key";
    public static final String KEY_CAMERA_PARALLEL_PROCESS_ENABLE = "pref_camera_parallel_process_enable_key";
    public static final String KEY_CAMERA_PEAKING_FOCUS = "pref_camera_peak_key";
    public static final String KEY_CAMERA_PIXEL_LENS = "pref_camera_pixel_lens";
    public static final String KEY_CAMERA_PORTRAIT_MODE = "pref_camera_portrait_mode_key";
    public static final String KEY_CAMERA_PORTRAIT_WITH_FACEBEAUTY = "pref_camera_portrait_with_facebeauty_key";
    public static final String KEY_CAMERA_PROXIMITY_LOCK = "pref_camera_proximity_lock_key";
    public static final String KEY_CAMERA_PRO_HISTOGRAM = "pref_camera_pro_video_histogram";
    public static final String KEY_CAMERA_PRO_VIDEO_LENS = "pref_camera_pro_video_lens";
    public static final String KEY_CAMERA_PRO_VIDEO_LOG_FROMAT = "pref_camera_pro_video_log_format";
    public static final String KEY_CAMERA_PRO_VIDEO_QUALITY = "pref_camera_pro_video_quality";
    public static final String KEY_CAMERA_QUICK_SHOT_ANIM_ENABLE = "pref_camera_quick_shot_anim_enable_key";
    public static final String KEY_CAMERA_QUICK_SHOT_ENABLE = "pref_camera_quick_shot_enable_key";
    public static final String KEY_CAMERA_SNAP = "pref_camera_snap_key";
    public static final String KEY_CAMERA_SOUND = "pref_camerasound_key";
    public static final String KEY_CAMERA_SQUARE_MODE = "pref_camera_square_mode_key";
    public static final String KEY_CAMERA_SR_ENABLE = "pref_camera_sr_enable_key";
    public static final String KEY_CAMERA_SUPER_NIGHT = "pref_camera_super_night_mode";
    public static final String KEY_CAMERA_SUPER_NIGHT_VIDEO_QUALITY = "pref_camera_super_night_video_quality";
    public static final String KEY_CAMERA_TILT_SHIFT = "pref_camera_tilt_shift_key";
    public static final String KEY_CAMERA_TILT_SHIFT_MODE = "pref_camera_tilt_shift_mode";
    public static final String KEY_CAMERA_TIMER_BURST = "pref_camera_timer_burst";
    public static final String KEY_CAMERA_TIMER_BURST_INTERVAL = "pref_camera_timer_burst_interval";
    public static final String KEY_CAMERA_TIMER_BURST_TOTAL_COUNT = "pref_camera_timer_burst_total_count";
    public static final String KEY_CAMERA_TIMER_BURST_TYPE = "pref_camera_timer_burst_type";
    public static final String KEY_CAMERA_TOUCH_FOCUS_DELAY_ENABLE = "pref_camera_touch_focus_delay_key";
    public static final String KEY_CAMERA_VIDEO_SAT_ENABLE = "pref_camera_video_sat_enable_key";
    public static final String KEY_CAMERA_ZOOM_MODE = "pref_camera_zoom_mode_key";
    public static final String KEY_CAPTURE_ULTRA_WIDE_MODE = "pref_ultra_wide_status";
    public static final String KEY_CAPTURE_WHEN_STABLE = "pref_capture_when_stable_key";
    public static final String KEY_CATEGORY_ADVANCE_SETTING = "category_advance_setting";
    public static final String KEY_CATEGORY_AI_AUDIO_3D_EFFECT_COMPARATION = "pref_category_ai_audio_3d_effect_comparation";
    public static final String KEY_CATEGORY_COMMON_SETTING = "category_common_setting";
    public static final String KEY_CATEGORY_MODULE_SETTING = "category_module_setting";
    public static final String KEY_CATEGORY_NOISE_REDUCTION_SETTING = "category_noise_reduction_setting";
    public static final String KEY_CATEGORY_QUICK_SETTING = "category_quick_setting";
    public static final String KEY_CENTER_MARK = "pref_camera_center_mark_key";
    public static final String KEY_COLOR_EFFECT = "pref_camera_coloreffect_key";
    public static final String KEY_COLOR_ENHANCE = "pref_color_enhance";
    public static final String KEY_COSMETIC_MIRROR_MODE = "pref_cosmetic_mirror_mode_key";
    public static final String KEY_CROP = "pref_camera_crop_preferred_key";
    public static final String KEY_CUP_CAMERA_POSITION_HINT = "pref_cup_camera_position_key";
    public static final String KEY_CUSTOMIZATION = "pref_customization_key";
    public static final String KEY_CUSTOM_WATERMARK = "pref_custom_watermark";
    public static final String KEY_CV_TYPE = "pref_camera_cv_type_key";
    public static final String KEY_CV_WATERMARK = "pref_cv_watermark_key";
    public static final String KEY_CV_WATERMARK_LOCATION = "pref_cv_watermark_location";
    public static final String KEY_CV_WATERMARK_TIME = "pref_cv_watermark_time";
    public static final String KEY_DELAY_CAPTURE_MODE = "pref_delay_capture_mode";
    public static final String KEY_DEVICE_NAME = "pref_device_name_key";
    public static final String KEY_DEVICE_WATERMARK = "pref_dualcamera_watermark_key";
    public static final String KEY_DOCUMENT_MODE = "pref_document_mode_key";
    public static final String KEY_DOCUMENT_MODE_VALUE = "pref_document_mode_value_key";
    public static final String KEY_EAR_PHONE_RADIO = "pref_earphone_key";
    public static final String KEY_EXPOSURE = "pref_camera_exposure_key";
    public static final String KEY_E_S_P_MODE = "pref_camera_e_s_p_key";
    public static final String KEY_FACE_BEAUTY_ADVANCED = "pref_camera_face_beauty_advanced_key";
    public static final String KEY_FACE_BEAUTY_SWITCH = "pref_camera_old_face_beauty_switch_key";
    public static final String KEY_FACE_DETECTION = "pref_camera_facedetection_key";
    public static final String KEY_FASTMOTION_PRO_AUTOEXPOSURE = "pref_fastmotion_pro_autoexposure_key";
    public static final String KEY_FASTMOTION_PRO_WHITE_BALANCE = "pref_camera_fastmotion_pro_whitebalance_key";
    public static final String KEY_FAST_MOTION = "pref_fast_motion_key";
    public static final String KEY_FAST_MOTION_HDR = "pref_fast_motion_hdr_key";
    public static final String KEY_FAST_MOTION_PRO = "pref_fast_motion_pro_key";
    public static final String KEY_FEATURE_AUTO_DOWNLOAD = "pref_feature_auto_download_key";
    public static final String KEY_FIRST_GUIDE_LOCATION_SHOWN = "pref_first_guide_location_shown_key";
    public static final String KEY_FLASH_MODE = "pref_camera_flashmode_key";
    public static final String KEY_FLASH_MODE_AI_WATERMARK = "pref_camera_flashmode_ai_watermark_key";
    public static final String KEY_FLASH_MODE_CAPTURE_SOFTLIGHT_STYLE = "pref_camera_capture_flashmode_softlight_style_key";
    public static final String KEY_FLASH_MODE_COSMETIC_MIRROR = "pref_camera_flashmode_ai_watermark_key";
    public static final String KEY_FLASH_MODE_DOC = "pref_camera_flashmode_doc_key";
    public static final String KEY_FLASH_MODE_MI_LIVE = "pref_camera_flashmode_mi_live_key";
    public static final String KEY_FLASH_MODE_RECORD_VIDEO = "pref_camera_flashmode_record_vdieo_key";
    public static final String KEY_FLASH_MODE_SUPERNIGHT = "pref_camera_flashmode_supernight_key";
    public static final String KEY_FLASH_MODE_WIDE_SELFIE = "pref_camera_flashmode_wide_selfie_key";
    public static final String KEY_FOCUS_SHOOT = "pref_camera_focus_shoot_key";
    public static final String KEY_FRONT_DENOISE = "pref_front_denoise";
    public static final String KEY_FRONT_MIRROR = "pref_front_mirror_boolean_key";
    public static final String KEY_F_NUMBER = "pref_f_number";
    public static final String KEY_F_NUMBER_ULTRA = "pref_f_number_ultra";
    public static final String KEY_HAND_GESTURE = "pref_hand_gesture";
    public static final String KEY_HAND_GESTURE_STATUS = "pref_hand_gesture_status";
    public static final String KEY_HDR10PLUS_VIDEO_ENCODER = "pref_hdr10plus_video_mode_key";
    public static final String KEY_HDR10PRO_VIDEO_ENCODER = "pref_hlg_video_mode_key";
    public static final String KEY_HDR10_VIDEO_ENCODER = "pref_hdr10_video_mode_key";
    public static final String KEY_HEIC_FORMAT = "pref_camera_heic_image_format_key";
    public static final String KEY_INTELLIGENT_NOISE_REDUCTION = "pref_intelligent_noise_reduction_key";
    public static final String KEY_JPEG_QUALITY = "pref_camera_jpegquality_key";
    public static final String KEY_KALEIDOSCOPE = "pref_kaleidoscope";
    public static final String KEY_KARAOKE_REDUCTION = "pref_karaoke_key";
    public static final String KEY_LAST_SETTING_UPDATE_TIME = "key_last_setting_update_time";
    public static final String KEY_LENS_DIRTY_DETECT_DATE = "pref_lens_dirty_detect_date_key";
    public static final String KEY_LENS_DIRTY_DETECT_ENABLED = "pref_lens_dirty_detect_enabled_key";
    public static final String KEY_LENS_DIRTY_DETECT_TIMES = "pref_lens_dirty_detect_times_key";
    public static final String KEY_LENS_DIRTY_TIP = "pref_lens_dirty_tip";
    public static final String KEY_LIVE_ALL_SWITCH_ADD_VALUE = "pref_live_all_switch_add_value";
    public static final String KEY_LIVE_BEAUTY_STATUS = "pref_live_beauty_status";
    public static final String KEY_LIVE_FILTER = "key_live_filter";
    public static final String KEY_LIVE_MUSIC_HINT = "pref_live_music_hint_key";
    public static final String KEY_LIVE_MUSIC_PATH = "pref_live_music_path_key";
    public static final String KEY_LIVE_SHOT = "pref_live_shot_enabled";
    public static final String KEY_LIVE_SPEED = "pref_live_speed_key";
    public static final String KEY_LIVE_STICKER = "pref_live_sticker_key";
    public static final String KEY_LIVE_STICKER_HINT = "pref_live_sticker_hint_key";
    public static final String KEY_LIVE_STICKER_LAST_CACHE_TIME = "pref_live_sticker_last_cache_time";
    public static final String KEY_LIVE_STICKER_NAME = "pref_live_sticker_name_key";
    public static final String KEY_LIVE_STICKER_NEED_RED_DOT = "pref_live_sticker_need_red_dot";
    public static final String KEY_LIVE_STICKER_RED_DOT_TIME = "pref_live_sticker_red_dot_time";
    public static final String KEY_LONG_PRESS_SHUTTER = "pref_camera_long_press_shutter_key";
    public static final String KEY_MACRO_SCENE_MODE = "pref_camera_macro_scene_mode_key";
    public static final String KEY_MAKEUPS_DANYAN_RATIOS = "pref_beautify_danyan_makeups_ratio_key";
    public static final String KEY_MAKEUPS_FEMALE_BLUE_RATIOS = "pref_beautify_female_blue_makeups_ratio_key";
    public static final String KEY_MAKEUPS_FEMALE_PINK_RATIOS = "pref_beautify_female_pink_makeups_ratio_key";
    public static final String KEY_MAKEUPS_GENTLEMAN_RATIOS = "pref_beautify_gentleman_makeups_ratio_key";
    public static final String KEY_MAKEUPS_NONE = "pref_beautify_makeups_none";
    public static final String KEY_MAKEUPS_NUDE_RATIOS = "pref_beautify_nude_makeups_ratio_key";
    public static final String KEY_MAKEUPS_QIANJIN_RATIOS = "pref_beautify_qianjin_makeups_ratio_key";
    public static final String KEY_MAKEUPS_RUANMEI_RATIOS = "pref_beautify_ruanmei_makeups_ratio_key";
    public static final String KEY_MAKEUPS_SOLID_RATIOS = "pref_beautify_solid_makeups_ratio_key";
    public static final String KEY_MAKEUPS_TOUGHMAN_RATIOS = "pref_beautify_toughman_makeups_ratio_key";
    public static final String KEY_MAKEUPS_TYPE = "pref_makeups_type_key";
    public static final String KEY_MAKEUPS_XIAZHI_RATIOS = "pref_beautify_xiazhi_makeups_ratio_key";
    public static final String KEY_MAKEUPS_YANKU_RATIOS = "pref_beautify_yanku_makeups_ratio_key";
    public static final String KEY_MAKEUPS_YUANQI_RATIOS = "pref_beautify_yuanqi_makeups_ratio_key";
    public static final String KEY_MASTER_SHADER_COLOR_EFFECT = "pref_camera_master_shader_coloreffect_key";
    public static final String KEY_MIC_STATE = "pref_mic_state";
    public static final String KEY_MIMOJI_DOWNLOAD_TIME = "pref_mimoji_download_time";
    public static final String KEY_MIMOJI_MODEL_VERSION = "pref_mimoji_model_verion";
    public static final String KEY_MIMOJI_MODE_VALUE = "pref_mimoji_mode_value_key";
    public static final String KEY_MIMOJI_PHOTO_FLASH_MODE = "pref_camera_fun_ar_photo_flashmode_key";
    public static final String KEY_MIMOJI_VIDEO_FLASH_MODE = "pref_camera_fun_ar_video_flashmode_key";
    public static final String KEY_MIUICAMERA_VERSION_CODE = "pref_app_version_code_key";
    public static final String KEY_MI_LIVE_DURATION = "pref_mi_live_duration";
    public static final String KEY_MI_LIVE_QUALITY = "pref_mi_live_quality";
    public static final String KEY_MODULE_ULTRA_PIXEL_TIP = "pref_module_ultra_pixel_tip";
    public static final String KEY_MOTION_DETECTION_ANIMATOR = "pref_motion_detection_animator";
    public static final String KEY_MOTION_DETECTION_STATE = "pref_motion_detection_state";
    public static final String KEY_MOVIE_SOLID = "pref_camera_movie_solid_key";
    public static final String KEY_NEED_OCR_FIRST_USE_BUBBLE = "pref_need_ocr_first_use_bubble";
    public static final String KEY_NEW_VIDEO_TIME_LAPSE_DURATION = "pref_new_video_time_lapse_duration_key";
    public static final String KEY_NEW_VIDEO_TIME_LAPSE_FRAME_INTERVAL = "pref_new_video_time_lapse_frame_interval_key";
    public static final String KEY_NONE_BEAUTY = "pref_none_beauty_key";
    public static final String KEY_NONE_BEAUTY_STATUS = "pref_none_beauty_status";
    public static final String KEY_NORMAL_WIDE_LDC = "pref_camera_normal_wide_ldc_key";
    public static final String KEY_OCR_ENABLED = "pref_camera_ocr_enabled";
    public static final String KEY_OPEN_CAMERA_FAIL = "open_camera_fail_key";
    public static final String KEY_PANORAMA_MOVE_DIRECTION = "pref_panorana_move_direction_key";
    public static final String KEY_PHOTO_ASSISTANCE_TIPS = "pref_photo_assistance_tips";
    public static final String KEY_PICTURE_FLAW_TIP = "pref_pic_flaw_tip";
    public static final String KEY_PICTURE_SIZE = "pref_camera_picturesize_key";
    public static final String KEY_PICTURE_STYLE = "pref_picture_style";
    private static final String KEY_PLAY_TONE_ON_CAPTURE_START = "pref_play_tone_on_capture_start_key";
    public static final String KEY_POPUP_TIPS_COLLECTION = "pref_tips_guide";
    public static final String KEY_POPUP_ULTRA_WIDE_INTRO_SHOW_TIMES = "pre_popup_ultra_wide_intro_show_times";
    public static final String KEY_PORTRAIT_CV_LENS = "pref_portrait_cv_lens";
    public static final String KEY_PORTRAIT_FLASH_MODE = "pref_camera_portrait_flashmode_key";
    public static final String KEY_PORTRAIT_HDR = "pref_portrait_hdr_key";
    public static final String KEY_PORTRAIT_LIGHTING = "pref_portrait_lighting";
    public static final String KEY_PORTRAIT_REPAIR = "pref_portrait_repair_enabled";
    public static final String KEY_PRIORITY_STORAGE = "pref_priority_storage";
    public static final String KEY_PRIVACY_WATERMARK = "pref_privacy_watermark";
    private static final String KEY_PRIVACY_WATERMARK_EDIT_HISTORY = "pref_privacy_watermark_edit_history";
    public static final String KEY_PRIVACY_WATERMARK_ENABLED = "pref_privacy_watermark_enabled";
    public static final String KEY_PRIVACY_WATERMARK_ENTRY = "pref_privacy_watermark_entry";
    public static final String KEY_PROFESSION_DISPLAY = "pref_professional_display_key";
    public static final String KEY_PRO_MODE_MOVIE_SOLID = "pref_camera_pro_mode_movie_solid_key";
    public static final String KEY_PRO_VIDEO_AUTOEXPOSURE = "pref_pro_video_autoexposure_key";
    public static final String KEY_PRO_VIDEO_GAIN_VALUE = "pro_set_gain_value";
    public static final String KEY_PRO_VIDEO_HDR = "pref_pro_video_hdr_key";
    public static final String KEY_PRO_VIDEO_RECORDING_SIMPLE = "pref_pro_video_recording_simple";
    public static final String KEY_PRO_VIDEO_WHITE_BALANCE = "pref_camera_video_whitebalance_key";
    public static final String KEY_QC_CONTRAST = "pref_qc_camera_contrast_key";
    public static final String KEY_QC_EXPOSURETIME = "pref_qc_camera_exposuretime_key";
    public static final String KEY_QC_FASTMOTION_PRO_EXPOSURETIME = "pref_qc_camera_fastmotion_pro_exposuretime_key";
    public static final String KEY_QC_FASTMOTION_PRO_EXPOSURE_VALUE = "pref_qc_camera_fastmotion_pro_exposure_value_key";
    public static final String KEY_QC_FASTMOTION_PRO_FOCUS_POSITION = "pref_fastmotion_pro_focus_position_key";
    public static final String KEY_QC_FASTMOTION_PRO_ISO = "pref_qc_fastmotion_pro_camera_iso_key";
    public static final String KEY_QC_FASTMOTION_PRO_MANUAL_WHITEBALANCE_VALUE = "pref_qc_fastmotion_pro_manual_whitebalance_k_value_key";
    public static final String KEY_QC_FOCUS_MODE_SWITCHING = "pref_qc_focus_mode_switching_key";
    public static final String KEY_QC_FOCUS_POSITION = "pref_focus_position_key";
    public static final String KEY_QC_ISO = "pref_qc_camera_iso_key";
    public static final String KEY_QC_MANUAL_EXPOSURE_VALUE = "pref_qc_camera_manual_exposure_value_key";
    public static final String KEY_QC_MANUAL_WHITEBALANCE_VALUE = "pref_qc_manual_whitebalance_k_value_key";
    public static final String KEY_QC_PRO_VIDEO_EXPOSURETIME = "pref_qc_camera_pro_video_exposuretime_key";
    public static final String KEY_QC_PRO_VIDEO_EXPOSURE_VALUE = "pref_qc_camera_pro_video_exposure_value_key";
    public static final String KEY_QC_PRO_VIDEO_FOCUS_POSITION = "pref_pro_video_focus_position_key";
    public static final String KEY_QC_PRO_VIDEO_ISO = "pref_qc_pro_video_camera_iso_key";
    public static final String KEY_QC_PRO_VIDEO_WHITEBALANCE_VALUE = "pref_qc_pro_video_whitebalance_k_value_key";
    public static final String KEY_QC_SATURATION = "pref_qc_camera_saturation_key";
    public static final String KEY_QC_SHARPNESS = "pref_qc_camera_sharpness_key";
    public static final String KEY_RAW = "pref_camera_raw_key";
    public static final String KEY_RECORD_LOCATION = "pref_camera_recordlocation_key";
    public static final String KEY_REFERENCE_LINE = "pref_camera_referenceline_key";
    public static final String KEY_REFERENCE_LINE_TYPE = "pref_camera_referenceline_type_key";
    public static final String KEY_RETAIN_AI_SCENE = "pref_retain_ai_scene_key";
    public static final String KEY_RETAIN_BEAUTY = "pref_retain_beauty_key";
    public static final String KEY_RETAIN_CAMERA_MODE = "pref_retain_camera_mode_key";
    public static final String KEY_RETAIN_CAMERA_STATUS = "pref_retain_camera_status_key";
    public static final String KEY_RETAIN_LIVE_SHOT = "pref_retain_live_shot";
    public static final String KEY_RETAIN_ZOOM = "pref_camera_zoom_retain_key";
    public static final String KEY_SCAN_QRCODE = "pref_scan_qrcode_key";
    public static final String KEY_SELECT_ZOOM_RATIO_BY_USER = "pref_select_zoom_ratio_by_user_key";
    public static final String KEY_SHADER_CLASSICS_COLOR_EFFECT = "pref_camera_shader_classics_coloreffect_key";
    public static final String KEY_SHADER_COLOR_EFFECT = "pref_camera_shader_coloreffect_key";
    public static final String KEY_SKIN_COLOR_TYPE = "pref_skin_color_type_key";
    public static final String KEY_SOUND_SETTING = "pref_sound_setting_key";
    public static final String KEY_SPEECH_SHUTTER = "pref_speech_shutter";
    public static final String KEY_SPEECH_SHUTTER_STATUS = "pref_speech_shutter_status";
    public static final String KEY_STICKER_PATH = "pref_sticker_path_key";
    public static final String KEY_SUPER_EIS = "pref_camera_super_eis";
    public static final String KEY_SUSPEND_SHUTTER_BACK = "suspend_shutter_back";
    public static final String KEY_SUSPEND_SHUTTER_BUTTON = "pref_suspend_shutter_button";
    public static final String KEY_SUSPEND_SHUTTER_POSITION = "key_camera_smart_shutter_position";
    public static final String KEY_TARGET_ZOOM = "pref_camera_target_zoom_key";
    public static final String KEY_TIME_WATERMARK = "pref_time_watermark_key";
    public static final String KEY_TRACK_EYE_FOCUS = "pref_camera_track_eye_preferred_key";
    public static final String KEY_TRACK_FOCUS = "pref_camera_track_focus_preferred_key";
    public static final String KEY_TRACK_FOCUS_VIDEO = "pref_camera_track_focus_preferred_video_key";
    public static final String KEY_TRUE_COLOUR_VIDEO_ENCODER = "pref_true_colour_video_mode_key";
    public static final String KEY_TT_LIVE_STICKER_JSON_CACHE = "pref_key_tt_live_sticker_json_cache";
    public static final String KEY_ULTRA_PIXEL = "pref_ultra_pixel";
    public static final String KEY_ULTRA_PIXEL_PORTRAIT = "pref_camera_ultra_pixel_portrait_mode_key";
    public static final String KEY_ULTRA_WIDE_BOKEH = "pref_ultra_wide_bokeh_enabled";
    public static final String KEY_ULTRA_WIDE_LDC = "pref_camera_ultra_wide_ldc_key";
    public static final String KEY_USERDEFINE_WATERMARK = "user_define_watermark_key";
    public static final String KEY_VERSION = "pref_version_key";
    public static final String KEY_VIDEOCAMERA_FLASH_MODE = "pref_camera_video_flashmode_key";
    public static final String KEY_VIDEO_AUTOEXPOSURE = "pref_video_autoexposure_key";
    public static final String KEY_VIDEO_BOKEH_ADJUST = "pref_video_bokeh_adjust_key";
    public static final String KEY_VIDEO_BOKEH_BLUR_NULL = "key_video_bokeh_blur_null";
    public static final String KEY_VIDEO_BOKEH_BLUR_RATIO = "key_video_bokeh_blur_ratio";
    public static final String KEY_VIDEO_BOKEH_COLOR_POINT_RATIO = "key_video_bokeh_color_point_ratio";
    public static final String KEY_VIDEO_BOKEH_COLOR_RETENTION = "key_video_bokeh_color_point_retention";
    public static final String KEY_VIDEO_BOKEH_COLOR_RETENTION_MODE = "pref_video_bokeh_color_retention_mode_key";
    public static final String KEY_VIDEO_BOKEH_PRO_SWITCH = "pref_video_bokeh_pro_switch";
    public static final String KEY_VIDEO_BOKEH_SPIN_RATIO = "key_video_bokeh_spin_ratio";
    public static final String KEY_VIDEO_BOKEH_ZOOM_RATIO = "key_video_bokeh_zoom_ratio";
    public static final String KEY_VIDEO_CAPTURE_REPEATING = "pref_video_capture_repeating";
    public static final String KEY_VIDEO_CAST = "pref_video_cast";
    public static final String KEY_VIDEO_DENOISE = "pref_video_denoise";
    public static final String KEY_VIDEO_DYNAMIC_FRAME_RATE = "pref_camera_dynamic_frame_rate_key";
    public static final String KEY_VIDEO_ENCODER = "pref_video_encoder_key";
    public static final String KEY_VIDEO_HDR = "pref_video_hdr_key";
    public static final int KEY_VIDEO_HSR_120 = 120;
    public static final int KEY_VIDEO_HSR_24 = 24;
    public static final int KEY_VIDEO_HSR_30 = 0;
    public static final int KEY_VIDEO_HSR_60 = 60;
    public static final String KEY_VIDEO_ITEM_BEAUTY_SWITCH = "pref_video_item_beauty_switch";
    public static final String KEY_VIDEO_NEW_SLOW_MOTION = "pref_video_new_slow_motion_key";
    public static final String KEY_VIDEO_PROMPTER = "pref_video_prompter_key";
    public static final String KEY_VIDEO_PROMPTER_EDIT_EXIT_DIALOG_SHOWN = "pref_video_prompter_edit_exit_dialog_shown_key";
    public static final String KEY_VIDEO_PROMPTER_EDIT_TIP_DIALOG_SHOWN = "pref_video_prompter_edit_tip_dialog_shown_key";
    public static final String KEY_VIDEO_PROMPTER_LOCATION = "pref_video_prompter_location_key";
    public static final String KEY_VIDEO_PROMPTER_TEXT_SIZE = "pref_camera_video_prompter_text_size";
    public static final String KEY_VIDEO_PROMPTER_TEXT_SIZE_LEVEL = "pref_camera_video_prompter_text_size_level";
    public static final String KEY_VIDEO_PROMPTER_TEXT_SPEED = "pref_camera_video_prompter_text_speed";
    public static final String KEY_VIDEO_PROMPTER_TEXT_SPEED_LEVEL = "pref_camera_video_prompter_text_speed_level";
    public static final String KEY_VIDEO_QUALITY = "pref_video_quality_key";
    public static final String KEY_VIDEO_SHOW_FACE_VIEW = "pref_camera_video_show_faceview";
    public static final String KEY_VIDEO_SKY = "pref_video_sky";
    public static final String KEY_VIDEO_SKY_RESOURCE_VERSION = "pref_video_sky_resource_version";
    public static final String KEY_VIDEO_SPEED = "pref_video_speed_key";
    public static final String KEY_VIDEO_SPEED_FAST = "pref_video_speed_fast_key";
    public static final String KEY_VIDEO_SUBTITLE = "pref_video_subtitle_key";
    public static final String KEY_VIDEO_SUB_FPS = "pref_video_sub_fps_key";
    public static final String KEY_VIDEO_SUB_QUALITY = "pref_video_sub_quality_key";
    public static final String KEY_VIDEO_TAG = "pref_camera_video_tag_key";
    public static final String KEY_VIDEO_TIME_LAPSE_FRAME_INTERVAL = "pref_video_time_lapse_frame_interval_key";
    public static final String KEY_VOLUME_CAMERA_FUNCTION = "pref_camera_volumekey_function_key";
    public static final String KEY_WATERMARK = "pref_watermark_key";
    public static final String KEY_WHITE_BALANCE = "pref_camera_whitebalance_key";
    public static final String KEY_WIND_DENOISE = "pref_wind_denoise";
    public static final int LIVE_SPEED_DEFAULT = 2;
    public static final int MORE_MODE_STYLE_DEFAULT = 0;
    public static final int MORE_MODE_STYLE_POPUP = 1;
    public static final int MORE_MODE_STYLE_TAB = 0;
    public static final String QRCODE_RECEIVER_PACKAGE = "com.xiaomi.scanner";
    private static final String TAG = "CameraSettings";
    public static final int UI_STYLE_16_9 = 1;
    public static final int UI_STYLE_1_1 = 4;
    public static final int UI_STYLE_4_3 = 0;
    public static final int UI_STYLE_CINEMATIC = 5;
    public static final int UI_STYLE_ERROR = -1;
    public static final int UI_STYLE_FULL_SCREEN = 3;
    public static final String VIDEO_MODE_120 = "fps120";
    public static final String VIDEO_MODE_240 = "fps240";
    public static final String VIDEO_MODE_480 = "fps480";
    public static final String VIDEO_MODE_960 = "fps960";
    public static final String VIDEO_MODE_FILM_EXPOSUREDELAY = "film_exposuredelay";
    public static final String VIDEO_MODE_FUN = "fun";
    public static final String VIDEO_MODE_LIVE = "live";
    public static final String VIDEO_SPEED_FAST = "fast";
    public static final String VIDEO_SPEED_NORMAL = "normal";
    private static final Rect DISPLAY_RECT = Util.getDisplayRect(1);
    public static boolean sCroppedIfNeeded = false;
    private static boolean sGoolgeLensAvilability = false;
    public static ArrayList<String> sRemindMode = new ArrayList<>();
    public static long sManualFlashTorchThreshold = 166700000;
    public static final int[] sLiveSpeedTextList = {R.string.live_speed_extreme_slow, R.string.live_speed_slow, R.string.live_speed_normal, R.string.live_speed_fast, R.string.live_speed_extreme_fast};
    public static final ChangeManager sCameraChangeManager = new ChangeManager();

    @Retention(RetentionPolicy.SOURCE)
    public @interface UiStyle {
    }

    @JacocoIgnore(ignore = false, key = "isSupportLensDirtyDetected", type = 0)
    public static void addLensDirtyDetectedTimes() {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataNormalItemConfig().editor();
        setLensDirtyDetectEnable(providerEditorEditor, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(DataRepository.dataNormalItemConfig().getLong(KEY_LENS_DIRTY_DETECT_DATE, jCurrentTimeMillis));
        int i = 1;
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
            i = 1 + DataRepository.dataNormalItemConfig().getInt(KEY_LENS_DIRTY_DETECT_TIMES, 0);
        }
        providerEditorEditor.putInt(KEY_LENS_DIRTY_DETECT_TIMES, i);
        providerEditorEditor.putLong(KEY_LENS_DIRTY_DETECT_DATE, jCurrentTimeMillis);
        providerEditorEditor.apply();
        Log.i(TAG, "add lens dirty detected times: " + i, new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isGlobalDevice", type = 1)
    public static boolean checkLensAvailability() {
        return !o000Oo0.OooO0O0.f10383OooO0OO && (o000Oo0.OooO0O0.OooO0o() || o000Oo0.OooO00o.o000o0o0().o000ooO()) && sGoolgeLensAvilability;
    }

    public static void checkReopenRequestForEisProOn(int i) {
        DataRepository.dataItemGlobal().setReopenCameraForEisProOn(false);
        if (i == 162 && o000Oo0.OooO00o.o000o0o0().o0O0OOO0() && isSuperEisNormalOn(i) && CameraCapabilitiesUtil.isEISNeedReopenCamera(Camera2DataContainer.getInstance().getCurrentCameraCapabilities())) {
            DataRepository.dataItemGlobal().setReopenCameraForEisProOn(true);
        }
    }

    public static int dealVideoQuality(String str, int i, int i2) {
        String strSubstring;
        String strSubstring2;
        if (str == null || TextUtils.isEmpty(str)) {
            return Integer.parseInt("5");
        }
        boolean z = isUltraWideConfigOpen(i2) || i == Camera2DataContainer.getInstance().getUltraWideCameraId();
        int iIndexOf = str.indexOf(t.b);
        if (iIndexOf > 0) {
            strSubstring = str.substring(0, iIndexOf);
            strSubstring2 = str.substring(iIndexOf + 1);
        } else {
            strSubstring = str;
            strSubstring2 = null;
        }
        setHSRValue(z, strSubstring2);
        return Integer.parseInt(strSubstring);
    }

    @JacocoForceIgnore
    private static void deleteObsoletePreferences() {
        int[] iArr = {0, 1};
        String str = String.format("/data/data/%s/shared_prefs", CameraAppImpl.getAndroidContext().getPackageName());
        for (int i : ModuleUtil.CAMERA_MODES) {
            if (i != 0) {
                for (int i2 = 0; i2 < 2; i2++) {
                    File file = new File(str, ("camera_settings_simple_mode_local_" + getPreferencesLocalId(iArr[i2], i)) + ".xml");
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
        File file2 = new File(str, "camera_settings_simple_mode_global.xml");
        if (file2.exists()) {
            file2.delete();
        }
    }

    public static int get4kProfile() {
        if (o000Oo0.OooO00o.o000o0o0().oo0oO0()) {
            return Integer.parseInt(getString(R.string.pref_video_quality_entry_value_4kuhd));
        }
        return -1;
    }

    public static int get8kProfile() {
        if (o000Oo0.OooO00o.o000o0o0().oo0oO0()) {
            return CompatibilityUtils.get8KProfile(CameraAppImpl.getAndroidContext());
        }
        return -1;
    }

    public static byte getAISDefaultBehavior(boolean z) {
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(getCameraId());
        byte aiShutterSupport = 0;
        if (capabilities != null) {
            aiShutterSupport = (byte) ((((!o000Oo0.OooO0O0.OooOOoo() || DataRepository.dataItemGlobal().isNormalIntent()) ? CameraCapabilitiesUtil.getAiShutterSupport(capabilities) : 0) & Constants.MotionCaptureEnableMask.MASK_DEFAULT_BEHAVIOR) >> 11);
        }
        if (aiShutterSupport != 0) {
            if (z) {
                return (CameraCapabilitiesUtil.isMiviNightModeSupported(capabilities) && DataRepository.dataItemCloud().motionCaptureNightClose()) ? (byte) 3 : (byte) 2;
            }
            return !DataRepository.dataItemCloud().motionCaptureCompletelyClose() ? (byte) 1 : (byte) 0;
        }
        if (z) {
            return (byte) 1;
        }
        return aiShutterSupport;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean getAiNoiseReductionState() {
        return DataRepository.dataItemGlobal().isNormalIntent() && DataRepository.dataItemGlobal().getBoolean(KEY_INTELLIGENT_NOISE_REDUCTION, getBool(R.bool.pref_camera_ai_noise_reduction_default));
    }

    public static boolean getAiSceneOpen(int i) {
        if (isBeautyLensOn()) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigAi().isAiSceneOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static SettingUiState getAiShutterSettingUiState(int i) {
        SettingUiState settingUiState = new SettingUiState();
        boolean z = false;
        if (!isCurrentModeSupportAIS(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        boolean zIsMacroModeEnabled = isMacroModeEnabled(i);
        String flashMode = getFlashMode(i);
        boolean z2 = flashMode.equals("1") || flashMode.equals(ComponentConfigFlash.FLASH_VALUE_SCREEN_LIGHT_ON);
        if (zIsMacroModeEnabled || z2) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (o000Oo0.OooO0O0.OooOOoo()) {
            if (ifReplaceSRWithMFNR(i)) {
                Range<Float> supportAiShutterRange = getSupportAiShutterRange(Camera2DataContainer.getInstance().getCurrentCameraCapabilities());
                float retainZoom = getRetainZoom(i);
                if (supportAiShutterRange != null && !supportAiShutterRange.contains(Float.valueOf(retainZoom))) {
                    settingUiState.isMutexEnable = true;
                }
            } else if (getRetainZoom(i) != 1.0f) {
                settingUiState.isMutexEnable = true;
                return settingUiState;
            }
        }
        ComponentConfigHdr componentHdr = DataRepository.dataItemConfig().getComponentHdr();
        if (!componentHdr.isEmpty() && ComponentConfigHdr.getHdrUIStatus(componentHdr.getComponentValue(i)) == 1) {
            z = true;
        }
        if (z && !isCurrentModeSupportHdrAIS(i)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static String getAmbientLightingType(int i) {
        return DataRepository.dataItemRunning().getComponentRunningAmbientLighting().getComponentValue(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static int getAmbientLightingTypeValue(int i) {
        return BeautyConstant.getTypeIndexBySupportTypes(BeautyConstant.getAmbientLightingCategory(), getAmbientLightingType(i));
    }

    public static String getAntiBanding() {
        return DataRepository.dataItemGlobal().getString(KEY_ANTIBANDING, getDefaultValueByKey(KEY_ANTIBANDING));
    }

    public static int getAppCurrentVersion() {
        try {
            return Integer.parseInt("5.1.001370.1".split(t.a)[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return 5;
        }
    }

    public static int getAspectRatio(int i, int i2) {
        if (isNearRatio16_9(i, i2)) {
            return 1;
        }
        if (isNearRatio18_9(i, i2)) {
            return 3;
        }
        return ((ModuleManager.isSquareModule() || ModuleManager.isProPhotoModule()) && CameraCapabilitiesUtil.isSupportedRealSquare(Camera2DataContainer.getInstance().getCurrentCameraCapabilities()) && i == i2) ? 2 : 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public static SettingUiState getAutoHibernationUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isIntentAction() || z) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 169 && i != 163 && i != 167 && i != 180 && i != 162 && i != 187) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!o000Oo0.OooO00o.o000o0o0().oo00oO() || (!o000Oo0.OooO00o.o000o0o0().o0oOOo() && !o000Oo0.OooO00o.o000o0o0().o0ooOO())) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 163 || i == 167) {
            if (!o000Oo0.OooO00o.o000o0o0().o0OoO0Oo()) {
                settingUiState.isNeed = false;
                return settingUiState;
            }
            settingUiState.isMutexEnable = !isTimerBurstEnable();
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean getBackSlowMotionUIState() {
        return DataRepository.dataItemRunning().getBoolean(KEY_CAMERA_BACK_CHANGE_STATE, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static String getBeautyLens() {
        return DataRepository.dataItemRunning().getComponentRunningBeautyLens().getComponentValue(171);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static int getBeautyMakeups2TypeValue() {
        return BeautyConstant.getTypeIndexBySupportTypes(BeautyConstant.BEAUTY_CATEGORY_FRONT_MAKEUPS_2, getMakeups2Type());
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static int getBeautyMakeupsTypeValue() {
        return BeautyConstant.getTypeIndexBySupportTypes(BeautyConstant.BEAUTY_CATEGORY_FRONT_MAKEUPS, getMakeupsType());
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public static String getBeautyMode() {
        return DataRepository.dataItemConfig().getComponentConfigBeautyMode().getComponentValue(163);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static int getBeautyRatioForSubEffect(String str, String str2) {
        int defaultValueByKey = BeautyConstant.getDefaultValueByKey(str2);
        return DataRepository.dataItemConfig().getInt(BeautyConstant.wrappedSettingKeyForMakeupSubEffect(str2, str), defaultValueByKey);
    }

    @JacocoIgnore(ignore = false, key = "isLevelBeautyVersion", type = 2)
    public static int getBeautyShowLevel() {
        return BeautyConstant.getLevelInteger(getFaceBeautifyLevel());
    }

    public static int getBogusCameraId() {
        return DataRepository.dataItemGlobal().getCurrentCameraId();
    }

    public static boolean getBool(int i) {
        return CameraAppImpl.getAndroidContext().getResources().getBoolean(i);
    }

    @JacocoForceIgnore
    public static long getBroadcastKillServiceTime() {
        return DataRepository.dataItemGlobal().getLong(KEY_BROADCAST_KILL_SERVICE_TIME, 0L);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean getCameraAiAudio3DNeed(int i) {
        if (DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o00o0000()) {
            return i == 162 || i == 180;
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static boolean getCameraBluetoothHeadsetNeed(int i) {
        return DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o00o0O00() && SoundSetting.isSupportHeadset(i);
    }

    public static int getCameraId() {
        return Camera2DataContainer.getInstance().getActualOpenCameraId(DataRepository.dataItemGlobal().getCurrentCameraId(), DataRepository.dataItemGlobal().getCurrentMode());
    }

    @JacocoIgnore(ignore = false, key = "isSupportKaraoke", type = 0)
    public static boolean getCameraKaraokeFunctionNeed(int i) {
        if (DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o00ooO0O()) {
            return i == 162 || i == 180 || i == 204;
        }
        return false;
    }

    public static String getCameraLensType(int i) {
        return DataRepository.dataItemConfig().getManuallyDualLens().getComponentValue(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportNs", type = 0)
    public static boolean getCameraNSNeed(int i) {
        if (DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o0O000O()) {
            return i == 162 || i == 180 || i == 204;
        }
        return false;
    }

    public static boolean getCameraOnlyVideoHistogramNeed(int i) {
        return CameraCapabilitiesUtil.isSupportHistogram(Camera2DataContainer.getInstance().getCapabilities(getCameraId())) && !o000Oo0.OooO00o.o000o0o0().o00o000o() && i == 180;
    }

    @JacocoIgnore(ignore = false, key = "isSupportProHistogram", type = 0)
    public static boolean getCameraPhotoHistogramNeed(int i) {
        return CameraCapabilitiesUtil.isSupportHistogram(Camera2DataContainer.getInstance().getCapabilities(getCameraId())) && o000Oo0.OooO00o.o000o0o0().o0O00OO() && i == 167;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static boolean getCameraProfessionalDisplayNeed(int i) {
        return o000Oo0.OooO00o.o000o0o0().o00o000o() && i == 180;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedQuickSnap", type = 0)
    public static boolean getCameraSnapSettingNeed(int i, boolean z) {
        return !z && i == 163 && o000Oo0.OooO00o.o000o0o0().o0O0ooo0();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSoundSettingPreference", type = 0)
    public static boolean getCameraSoundSettingNeed(int i) {
        return DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o0O0O0oO() && (i == 162 || i == 180 || i == 204);
    }

    @JacocoForceIgnore
    public static String getContrast() {
        String defaultContrast = getDefaultContrast();
        String string = DataRepository.dataItemGlobal().getString(KEY_QC_CONTRAST, defaultContrast);
        if (defaultContrast.equals(string) || Util.isStringValueContained(string, R.array.pref_camera_contrast_entryvalues)) {
            return string;
        }
        Log.e(TAG, "reset invalid contrast " + string, new Object[0]);
        resetContrast();
        return defaultContrast;
    }

    public static int getCountDownTimes() {
        return DataRepository.dataItemRunning().getComponentRunningTimer().getTimer();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static String[] getCurrentLiveMusic() {
        return new String[]{DataRepository.dataItemLive().getString(KEY_LIVE_MUSIC_PATH, ""), DataRepository.dataItemLive().getString(KEY_LIVE_MUSIC_HINT, "")};
    }

    public static String getCurrentLiveSpeed() {
        return DataRepository.dataItemLive().getString(KEY_LIVE_SPEED, String.valueOf(2));
    }

    public static int getCustomWB() {
        int integer = CameraAppImpl.getAndroidContext().getResources().getInteger(R.integer.default_manual_whitebalance_value);
        return DataRepository.dataItemGlobal().getCurrentMode() == 169 ? DataRepository.dataItemConfig().getInt(KEY_QC_FASTMOTION_PRO_MANUAL_WHITEBALANCE_VALUE, integer) : DataRepository.dataItemConfig().getInt("pref_qc_manual_whitebalance_k_value_key", integer);
    }

    public static String getCustomWatermark() {
        return DataRepository.dataItemGlobal().getString(KEY_CUSTOM_WATERMARK, WaterMarkUtil2.getDefaultWatermarkStr());
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static String getCvLens() {
        return isSupportedCvLens() ? DataRepository.dataItemRunning().getComponentRunningCvLens().getComponentValue(171) : DataRepository.dataItemRunning().getComponentRunningCvLens().getDefaultValue(171);
    }

    public static int getCvLensVersion() {
        return CameraCapabilitiesUtil.getCvLensVersion(Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getBokehCameraId()));
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static int getCvType() {
        return Integer.parseInt(!o000Oo0.OooO00o.o000o0o0().o00o0Ooo() ? "0" : DataRepository.dataItemConfig().getComponentConfigCvType().getComponentValue(160));
    }

    public static String getDefaultContrast() {
        return o000Oo0.OooO0O0.OooOo0() ? getString(R.string.pref_camera_contrast_default) : SkinColorConstant.BACK;
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehAdjust", type = 0)
    public static String getDefaultFNumber(int i) {
        return DataRepository.dataItemRunning().getComponentRunningFNumber().getDefaultValue(i);
    }

    @JacocoForceIgnore
    public static String getDefaultValueByKey(String str) {
        str.hashCode();
        if (str.equals("pref_video_quality_key")) {
            return isFrontCamera() ? getString(R.string.pref_mi_front_video_quality_default) : o000Oo0.OooO00o.o000o0o0().OooO0oo();
        }
        if (!str.equals(KEY_ANTIBANDING)) {
            return "";
        }
        if (Util.isAntibanding60()) {
            return getString(R.string.pref_camera_antibanding_entryvalue_60hz);
        }
        return o000Oo0.OooO0O0.OooO0o0() ? getString(R.string.pref_camera_antibanding_entryvalue_auto) : o000Oo0.OooO00o.o000o0o0().OooO0o0();
    }

    public static boolean getDualCameraWaterMarkState(boolean z) {
        return z ? o000Oo0.OooO00o.o000o0o0().o0OOo0O0() : o000Oo0.OooO00o.o000o0o0().o0Oo0OO0();
    }

    public static ComponentRunningDualVideo getDualVideoConfig() {
        return DataRepository.dataItemRunning().getComponentRunningDualVideo();
    }

    public static EncodingQuality getEncodingQuality(boolean z) {
        EncodingQuality encodingQuality;
        EncodingQuality encodingQualityEnumOf = EncodingQuality.enumOf(DataRepository.dataItemConfig().getString(KEY_JPEG_QUALITY, CameraAppImpl.getAndroidContext().getResources().getString(R.string.pref_camera_jpegquality_default)));
        if (z) {
            encodingQuality = EncodingQuality.NORMAL;
        } else {
            encodingQuality = o000Oo0.OooO00o.o000o0o0().o0OOoo() ? EncodingQuality.SUPER : EncodingQuality.HIGH;
        }
        return (encodingQualityEnumOf == null || encodingQualityEnumOf.ordinal() > encodingQuality.ordinal()) ? encodingQuality : encodingQualityEnumOf;
    }

    public static int getExposureMeteringMode() {
        String componentValue;
        if (ModuleManager.isProModule() || (ModuleManager.isFastMotionModule() && o000Oo0.OooO00o.o000o0o0().o0ooOO())) {
            componentValue = DataRepository.dataItemConfig().getComponentConfigMeter().getComponentValue(DataRepository.dataItemGlobal().getCurrentMode());
        } else {
            componentValue = getString(R.string.pref_camera_autoexposure_default);
        }
        return Util.parseInt(componentValue, 1);
    }

    public static long getExposureTime() {
        CameraSettingPreferences cameraSettingPreferencesInstance = CameraSettingPreferences.instance();
        String string = getString(R.string.pref_camera_exposuretime_default);
        if (ModuleManager.isProModule()) {
            string = cameraSettingPreferencesInstance.getString(KEY_QC_EXPOSURETIME, string);
        }
        return Long.parseLong(string);
    }

    public static String getFaceBeautifyLevel() {
        if (!o000Oo0.OooO00o.o000o0o0().o0O0ooo()) {
            return BeautyConstant.LEVEL_CLOSE;
        }
        return BeautyConstant.PREFIX_BEAUTY_LEVEL + getFaceBeautyRatio("pref_old_beautify_level_key_capture");
    }

    public static int getFaceBeautyRatio(String str) {
        return DataRepository.dataItemConfig().getInt(BeautyConstant.wrappedSettingKey(str), BeautyConstant.getDefaultValueByKey(str));
    }

    public static String getFlashMode(int i) {
        return DataRepository.dataItemConfig().getComponentFlash().getComponentValue(i);
    }

    public static String getFocusMode() {
        if (ModuleManager.isProModule() || (ModuleManager.isFastMotionModule() && o000Oo0.OooO00o.o000o0o0().o0ooOO())) {
            return getMappingFocusMode(getFocusPosition());
        }
        return (ModuleManager.isVideoModule() || ModuleManager.isFunModule() || ModuleManager.isMiLiveModule()) ? getString(R.string.pref_video_focusmode_entryvalue_default) : getString(R.string.pref_camera_focusmode_value_default);
    }

    public static int getFocusPosition() {
        return Integer.parseInt(DataRepository.dataItemConfig().getManuallyFocus().getComponentValue(ModuleManager.getActiveModuleIndex()));
    }

    public static boolean getFocusShootSettingNeed(int i) {
        if (i == 171 || i == 163 || i == 173 || i == 175 || i == 205 || i == 188 || i == 186) {
            return true;
        }
        if (i == 184) {
            return ((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiPhoto();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static float getGainValueReset() {
        return DataRepository.dataItemConfig().getFloat(KEY_PRO_VIDEO_GAIN_VALUE, 50.0f);
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10OrPlusModeSupported", type = 2)
    public static SettingUiState getHDR10PlusUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isIntentAction() || i == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (o000Oo0.OooO0O0.f10398OooOOoo) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10().isSATShow()) {
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10().getSupportVideoHdrMode() == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        int availableVideoHdrMode = DataRepository.dataItemConfig().getComponentConfigHDR10().getAvailableVideoHdrMode();
        if (availableVideoHdrMode == 0 || DataRepository.dataItemConfig().getComponentConfigHDR10().isMutexEnable(availableVideoHdrMode)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isJ1S", type = 1)
    public static SettingUiState getHDR10UiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isIntentAction() || i == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!o000Oo0.OooO0O0.f10398OooOOoo) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!DataRepository.dataItemConfig().getComponentConfigHDR10().isSupportedHdr10()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10().isMutexEnable(1)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static int getHSRIntegerValue() {
        String hSRValue = getHSRValue(getCameraId() == Camera2DataContainer.getInstance().getUltraWideCameraId());
        if (hSRValue == null || hSRValue.isEmpty() || hSRValue.equals("off")) {
            return 0;
        }
        return Integer.parseInt(hSRValue);
    }

    public static String getHSRValue(boolean z) {
        return DataRepository.dataItemConfig().getString(z ? "pref_camera_hsr_value_key_u" : KEY_CAMERA_HSR_VALUE, null);
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10ProModeSupported", type = 2)
    public static SettingUiState getHdr10ProUiNeedRemove(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isIntentAction() || i == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isSATShow()) {
            return settingUiState;
        }
        if (!DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isSupported()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isMutexEnable()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static boolean getHeadSetState() {
        return DataRepository.dataItemGlobal().isNormalIntent() && DataRepository.dataItemGlobal().getBoolean(KEY_EAR_PHONE_RADIO, getBool(R.bool.pref_camera_headset_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean getIntelligentNoiseReductionNeed(int i) {
        if (DataRepository.dataItemGlobal().isNormalIntent() && o000Oo0.OooO00o.o000o0o0().o00o0000()) {
            return i == 162 || i == 180;
        }
        return false;
    }

    public static SettingUiState getJpegQualityUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (isInAllRecordModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 185 && i != 186 && i != 210 && i != 213) {
            return settingUiState;
        }
        settingUiState.isNeed = false;
        return settingUiState;
    }

    public static boolean getKaraokeState() {
        return DataRepository.dataItemGlobal().isNormalIntent() && DataRepository.dataItemGlobal().getBoolean(KEY_KARAOKE_REDUCTION, getBool(R.bool.pref_camera_karaoke_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static String getMakeups2Type() {
        return DataRepository.dataItemRunning().getComponentRunningMakeups().getComponentValue(160);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static String getMakeupsType() {
        return DataRepository.dataItemRunning().getComponentRunningMakeups().getComponentValue(160);
    }

    public static String getManualFocusName(Context context, int i) {
        if (i == 1000) {
            return context.getString(R.string.pref_camera_focusmode_entry_auto_abbr);
        }
        double d = i;
        if (d >= 600.0d) {
            return context.getString(R.string.pref_camera_focusmode_entry_macro);
        }
        return d >= 200.0d ? context.getString(R.string.pref_camera_focusmode_entry_normal) : context.getString(R.string.pref_camera_focusmode_entry_infinity);
    }

    public static String getMappingFocusMode(int i) {
        if (i == 1000) {
            return (ModuleManager.isProVideoModule() || ModuleManager.isFastMotionModule()) ? AutoFocus.LEGACY_CONTINUOUS_VIDEO : AutoFocus.LEGACY_CONTINUOUS_PICTURE;
        }
        return "manual";
    }

    public static boolean getMicState() {
        return DataRepository.dataItemConfig().getBoolean(KEY_MIC_STATE, true);
    }

    public static long getMimojiDownloadTime() {
        return DataRepository.dataItemLive().getLong(KEY_MIMOJI_DOWNLOAD_TIME, 0L);
    }

    public static String getMimojiModleVersion() {
        return DataRepository.dataItemLive().getString(KEY_MIMOJI_MODEL_VERSION, "v0");
    }

    public static boolean getMirrorSettingUiNeed(int i, boolean z) {
        if ((!z && FlatSelfieManager.getInstance().getState() == 0) || i == 161 || i == 166 || i == 183 || i == 215 || i == 176 || i == 179 || i == 209 || i == 172 || i == 184 || i == 186 || i == 182 || i == 185 || i == 213 || i == 204 || i == 205 || i == 219 || i == 218) {
            return false;
        }
        Log.d(TAG, "filterByConfig: isSupportVideoFrontMirror = " + o000Oo0.OooO00o.o000o0o0().o0OO000o(), new Object[0]);
        return !(i == 162 || i == 169) || o000Oo0.OooO00o.o000o0o0().o0OO000o();
    }

    @JacocoForceIgnore
    public static String getMiuiSettingsKeyForStreetSnap(String str) {
        return (str.equals(getString(R.string.pref_camera_snap_value_take_picture)) || str.equals(getString(R.string.pref_camera_snap_value_take_movie))) ? MiuiSettingsCompat.Key.LONG_PRESS_VOLUME_DOWN_STREET_SNAP_PICTURE : "none";
    }

    public static int getMoreModeStyle() {
        if (o000Oo0.OooO00o.o000o0o0().o00OOO0O()) {
            return DataRepository.dataItemGlobal().getInt(KEY_CAMERA_MORE_MODE_STYLE, 0);
        }
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean getMotionDetectionAnimator() {
        return DataRepository.dataItemConfig().getBoolean(KEY_MOTION_DETECTION_ANIMATOR, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static RectF getMotionDetectionRange() {
        Rect rect = DISPLAY_RECT;
        float f = (rect.right / 720.0f) * 8.0f;
        DataItemRunning dataItemRunning = DataRepository.dataItemRunning();
        int i = rect.right;
        int i2 = rect.bottom;
        int i3 = rect.top;
        String string = dataItemRunning.getString(KEY_CAMERA_MOTION_DETECTION_RANGE, ((i / 3.0f) - f) + " " + (((i2 / 3.0f) + ((i3 / 3.0f) * 2.0f)) - f) + " " + (((i / 3.0f) * 2.0f) + f) + " " + ((i2 / 3.0f) + (i / 3.0f) + ((i3 / 3.0f) * 2.0f) + f));
        String[] strArrSplit = string.split(" ");
        float[] fArr = new float[4];
        for (int i4 = 0; i4 < strArrSplit.length; i4++) {
            fArr[i4] = Float.parseFloat(strArrSplit[i4]);
        }
        CameraStatUtils.trackDetectionRectPosition("[" + string + "]");
        Log.d(TAG, "position[i]  = " + fArr[0] + "  " + fArr[1] + "  " + fArr[2] + "  " + fArr[3], new Object[0]);
        return new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean getMotionDetectionState() {
        return DataRepository.dataItemConfig().getBoolean(KEY_MOTION_DETECTION_STATE, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    public static SettingUiState getMovieSolidUiState(int i, boolean z, int i2) {
        SettingUiState settingUiState = new SettingUiState();
        boolean z2 = false;
        if (!o000Oo0.OooO00o.o000o0o0().o0O0oo0()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isInAllCaptureModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 0 || i == 184 || i == 172 || i == 209 || i == 211 || i == 210 || i == 185 || i == 213 || i == 214 || i == 188 || i == 162 || i == 183 || i == 204 || i == 218 || i == 219) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i2 == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        int cameraId = getCameraId();
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(cameraId);
        boolean z3 = getHSRIntegerValue() == 60;
        int preferVideoQuality = getPreferVideoQuality(cameraId, i);
        if (z) {
            if (!CameraCapabilitiesUtil.isCurrentQualitySupportEis(capabilities, preferVideoQuality, z3 ? 60 : 30)) {
                settingUiState.isNeed = false;
                return settingUiState;
            }
        }
        if (isVideoQuality8KOpen(i) && !CameraCapabilitiesUtil.isCurrentQualitySupportEis(capabilities, Integer.parseInt("3001"), 24)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (DataRepository.dataItemRunning().getComponentRunningShine().isVideoShineForceOn(i, z) || isMasterFilterOn(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isMacroModeEnabled(DataRepository.dataItemGlobal().getCurrentMode())) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (!z3 || CameraCapabilitiesUtil.isCurrentQualitySupportEis(capabilities, preferVideoQuality, 60)) {
            if (!z3 && is4KHigherVideoQuality(preferVideoQuality) && !CameraCapabilitiesUtil.isCurrentQualitySupportEis(capabilities, preferVideoQuality, 30)) {
                settingUiState.isMutexEnable = !o000Oo0.OooO00o.o000o0o0().o000oo00();
            }
            return settingUiState;
        }
        if (!CameraCapabilitiesUtil.is4K60FpsEISSupported(capabilities) && !is1080P60FpsEISSupported(capabilities, preferVideoQuality)) {
            z2 = true;
        }
        settingUiState.isMutexEnable = z2;
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportNormalWideLDC", type = 0)
    public static SettingUiState getNormalWideLDCUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (!shouldNormalWideLDCBeVisibleInMode(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!CameraCapabilitiesUtil.isSupportNormalWideLDC(Camera2DataContainer.getInstance().getCapabilities(getCameraId()))) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        boolean zIsUltraWideOnInMode = DataRepository.dataItemConfig().getComponentConfigUltraWide().isUltraWideOnInMode(i);
        Log.i("SettingUiState", "   currentMode:" + i + "   isUltraWideConfigOpen:" + zIsUltraWideOnInMode + "   isUltraPixelOn:" + isUltraPixelOn() + "   isMacroModeEnabled:" + isMacroModeEnabled(i), new Object[0]);
        if (zIsUltraWideOnInMode || isUltraPixelOn() || isMacroModeEnabled(i)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static int getPanoramaMoveDirection(Context context) {
        int i = Util.isLayoutRTL(context) ? 4 : 3;
        int i2 = DataRepository.dataItemRunning().getInt("pref_panorana_move_direction_key", i);
        return (o000Oo0.OooO00o.o000o0o0().o0O000o0() || i2 == 4 || i2 == 3) ? i2 : i;
    }

    public static String getPictureSizeRatioString(int i) {
        return DataRepository.dataItemConfig().getComponentConfigRatio().getPictureSizeRatioString(i);
    }

    @JacocoIgnore(ignore = false, key = "!supportAlgoTypeShotInstance", type = 0)
    public static boolean getPlayToneOnCaptureStart() {
        return DataRepository.dataItemConfig().getBoolean(KEY_PLAY_TONE_ON_CAPTURE_START, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitLighting", type = 2)
    public static int getPortraitLightingPattern() {
        return Integer.valueOf(DataRepository.dataItemRunning().getComponentRunningLighting().getComponentValue(171)).intValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static int getPreferLiveVideoQuality(int i, int i2) {
        return dealVideoQuality(DataRepository.dataItemLive().getComponentLiveVideoQuality().getComponentValue(i2), i, i2);
    }

    @JacocoForceIgnore
    public static int getPreferVideoQuality(int i, int i2) {
        return dealVideoQuality(DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i2), i, i2);
    }

    @JacocoForceIgnore
    public static int getPreferencesLocalId(int i, int i2) {
        return i + i2;
    }

    public static float getPreviewAspectRatio(int i, int i2, CameraCapabilities cameraCapabilities) {
        return getPreviewAspectRatio(i / i2, cameraCapabilities);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdcard", type = 0)
    public static boolean getPriorityStoragePreference() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_PRIORITY_STORAGE, Boolean.valueOf(getString(R.bool.priority_storage)).booleanValue());
    }

    public static String getPrivacyWatermark() {
        return DataRepository.dataItemGlobal().getString(KEY_PRIVACY_WATERMARK, "");
    }

    public static String getPrivacyWatermarkEditHistory() {
        return DataRepository.dataItemGlobal().getString(KEY_PRIVACY_WATERMARK_EDIT_HISTORY, "[]");
    }

    @JacocoIgnore(ignore = false, key = "isSupportHighQualityPreferred", type = 2)
    public static SettingUiState getQualityPreferredUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (!CameraCapabilitiesUtil.isSupportHighQualityPreferred(Camera2DataContainer.getInstance().getCapabilities(getCameraId()))) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (z) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 163) {
            settingUiState.isNeed = false;
        }
        return settingUiState;
    }

    public static int getRenderAspectRatio(int i, int i2) {
        return getAspectRatio(i, i2);
    }

    public static float getResourceFloat(int i, float f) {
        return getResourceFloat(CameraAppImpl.getAndroidContext(), i, f);
    }

    public static float getRetainZoom(int i) {
        return HybridZoomingSystem.toFloat(DataRepository.dataItemRunning().getComponentRunningZoom().getComponentValue(i), 1.0f);
    }

    @JacocoIgnore(ignore = false, key = "isSupportScanQrcode", type = 0)
    public static boolean getScanQrcodeSettingNeed(int i, boolean z) {
        return (!o000Oo0.OooO00o.o000o0o0().o0O00o() || z || o000Oo0.OooO00o.o000o0o0().o000ooO() || o000Oo0.OooO00o.o000o0o0().o000ooO0() || i != 163 || i == 0 || !DataRepository.dataItemGlobal().isNormalIntent()) ? false : true;
    }

    public static int getScreenLightBrightness() {
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(getCameraId());
        int screenLightBrightness = capabilities == null ? -1 : CameraCapabilitiesUtil.getScreenLightBrightness(capabilities);
        return screenLightBrightness <= 0 ? SystemProperties.getInt("camera_screen_light_brightness", o000Oo0.OooO00o.o000o0o0().o0OOOOoO()) : screenLightBrightness;
    }

    public static int getShaderEffect() {
        int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
        return Util.parseInt(DataRepository.dataItemRunning().getComponentRunningFilter().getComponentValue(currentMode), DataRepository.dataItemRunning().getComponentRunningShine().supportVideoFilter() ? 0 : FilterInfo.FILTER_ID_NONE);
    }

    @JacocoForceIgnore
    public static String getSharpness() {
        String string = getString(R.string.pref_camera_sharpness_default);
        String string2 = DataRepository.dataItemGlobal().getString(KEY_QC_SHARPNESS, string);
        if (string.equals(string2) || Util.isStringValueContained(string2, R.array.pref_camera_sharpness_entryvalues)) {
            return string2;
        }
        Log.e(TAG, "reset invalid sharpness " + string2, new Object[0]);
        resetSharpness();
        return string;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static String getSkinColorType() {
        return CameraCapabilitiesUtil.isSupportSkinColor(Camera2DataContainer.getInstance().getCurrentCameraCapabilities()) ? DataRepository.dataItemConfig().getString(KEY_SKIN_COLOR_TYPE, "0") : "0";
    }

    @JacocoIgnore(ignore = false, key = "!isSupportRenderEngineV2", type = 0)
    public static int getSkipFrameNumber() {
        if (DataRepository.dataItemRunning().getIsWidgetLauncher()) {
            return 2;
        }
        if (isFrontCamera() || getCameraId() == Camera2DataContainer.getInstance().getUltraWideCameraId()) {
            return CameraAppImpl.getAndroidContext().getResources().getInteger(R.integer.camera_skip_frame_num);
        }
        return 0;
    }

    public static int getStrictAspectRatio(int i, int i2) {
        if (isAspectRatio16_9(i, i2)) {
            return 1;
        }
        if (isAspectRatio4_3(i, i2)) {
            return 0;
        }
        return isAspectRatio1_1(i, i2) ? 2 : -1;
    }

    public static String getString(int i) {
        return CameraAppImpl.getAndroidContext().getString(i);
    }

    public static String getSuperEISProValue(int i) {
        return DataRepository.dataItemRunning().getComponentRunningEisPro().getComponentValue(i);
    }

    public static int getSuperNightEvMappingMaskByMode(CameraCapabilities cameraCapabilities, int i) {
        int i2;
        if (i == 163) {
            i2 = 1;
        } else {
            i2 = i == 173 ? 0 : -1;
        }
        return CameraCapabilitiesUtil.getSuperNightManualEvMappingMask(cameraCapabilities, i2);
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public static Range<Float> getSupportAiShutterRange(CameraCapabilities cameraCapabilities) {
        return CameraCapabilitiesUtil.getSupportAiShutterRange(cameraCapabilities);
    }

    public static ArrayList<String> getSupportedHfrSettings(CameraCapabilities cameraCapabilities) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (cameraCapabilities == null) {
            Log.w(TAG, "getSupportedHfrSettings: CameraCapabilities is null!!!", new Object[0]);
            return arrayList;
        }
        for (Size size : CameraCapabilitiesUtil.getSupportedHighSpeedVideoSize(cameraCapabilities)) {
            if (size.getWidth() == 1920 || size.getWidth() == 1280 || size.getWidth() == 3840) {
                for (Range<Integer> range : CameraCapabilitiesUtil.getSupportedHighSpeedVideoFPSRange(cameraCapabilities, size)) {
                    String str = String.format(Locale.ENGLISH, "%dx%d:%d", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()), range.getUpper());
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static int getSuspendShutterBack() {
        return DataRepository.dataItemGlobal().getInt(KEY_SUSPEND_SHUTTER_BACK, 1);
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static boolean getSuspendShutterButtonSettingNeed(int i) {
        return i == 163 || i == 171 || i == 173 || i == 175 || i == 186 || i == 205 || i == 182;
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static String getSuspendShutterPosition() {
        return DataRepository.dataItemGlobal().getString(KEY_SUSPEND_SHUTTER_POSITION, "");
    }

    public static String getSuspendShutterSnapRegion() {
        return DataRepository.dataItemRunning().getSuspendShutterSnapRegion();
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static SettingUiState getSuspendShutterUiState() {
        SettingUiState settingUiState = new SettingUiState();
        settingUiState.isMutexEnable = Util.isAccessible();
        return settingUiState;
    }

    public static long getTimeDelayRecord(int i) {
        return o000Oo0.OooO00o.o000o0o0().o000Oo00(i);
    }

    public static boolean getTimeWaterMarkState(int i) {
        return (isInAllRecordModeSet(i) || i == 186 || i == 166 || i == 182 || i == 176 || i == 205 || i == 210 || i == 185 || i == 204 || i == 213) ? false : true;
    }

    public static int getTimerBurstInterval() {
        return DataRepository.dataItemRunning().getInt(KEY_CAMERA_TIMER_BURST_INTERVAL, 5);
    }

    public static int getTimerBurstTotalCount() {
        return DataRepository.dataItemRunning().getInt(KEY_CAMERA_TIMER_BURST_TOTAL_COUNT, 3) * 10;
    }

    public static float getTimerBurstViewX(String str) {
        return DataRepository.dataItemRunning().getFloat("pref_camera_timer_burst_type_" + str, 0.0f);
    }

    @JacocoForceIgnore
    public static SettingUiState getTrackEyeUiState(int i) {
        SettingUiState settingUiState = new SettingUiState();
        if (!DataRepository.dataItemGlobal().getComponentConfigTrackEye().isSupported()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isMacroModeEnabled(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isUltraAndULSupportAF(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isTiltShiftOn()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static SettingUiState getTrackFocusUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (i == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!DataRepository.dataItemConfig().getComponentConfigTrackFocus().isSupported()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigTrackFocus().isMutexEnable()) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isUltraAndULSupportAF(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isTiltShiftOn()) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isHdr10VideoModeOn() || isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn() || isTrueColourVideoModeOn()) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isTrackFocusDynamicClose()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static SettingUiState getTrueColourUiNeedRemove(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isIntentAction() || i == 0) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigTrueColour().isSATShow()) {
            return settingUiState;
        }
        if (!DataRepository.dataItemConfig().getComponentConfigTrueColour().isSupported()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigTrueColour().isMutexEnable()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (o000Oo0.OooO00o.o000o0o0().o00Oo000() != false) goto L11;
     */
    @com.android.camera.jacoco.JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getUIStyleByPreview(int r12, int r13) {
        /*
            boolean r0 = com.android.camera.CameraSettings.sCroppedIfNeeded
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            double r2 = (double) r12
            double r12 = (double) r13
            double r2 = r2 / r12
            int r12 = com.android.camera.display.Display.getAppBoundHeight()
            double r12 = (double) r12
            int r0 = com.android.camera.display.Display.getAppBoundWidth()
            double r4 = (double) r0
            double r12 = r12 / r4
            double r12 = r12 - r2
            double r12 = java.lang.Math.abs(r12)
            r4 = 4581421828931458171(0x3f947ae147ae147b, double:0.02)
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 3
            r0 = 0
            if (r12 >= 0) goto L38
            boolean r12 = com.android.camera.display.Display.fitDisplayFat()
            if (r12 == 0) goto L36
            o000Oo0.OooO00o r12 = o000Oo0.OooO00o.o000o0o0()
            boolean r12 = r12.o00Oo000()
            if (r12 == 0) goto L36
        L34:
            r1 = r0
            goto L87
        L36:
            r1 = r13
            goto L87
        L38:
            r6 = 4608683618675807573(0x3ff5555555555555, double:1.3333333333333333)
            double r6 = r2 - r6
            double r6 = java.lang.Math.abs(r6)
            r8 = 4610685218510194460(0x3ffc71c71c71c71c, double:1.7777777777777777)
            double r8 = r2 - r8
            double r10 = java.lang.Math.abs(r8)
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 > 0) goto L77
            r6 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            double r6 = r2 - r6
            double r6 = java.lang.Math.abs(r6)
            int r12 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r12 >= 0) goto L5f
            goto L77
        L5f:
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 != 0) goto L67
            r1 = 4
            goto L87
        L67:
            r12 = 4612564220354725151(0x40031eb851eb851f, double:2.39)
            double r2 = r2 - r12
            double r12 = java.lang.Math.abs(r2)
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 >= 0) goto L34
            r1 = 5
            goto L87
        L77:
            double r4 = java.lang.Math.abs(r8)
            r6 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 - r6
            double r2 = java.lang.Math.abs(r2)
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 <= 0) goto L87
            goto L36
        L87:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.camera.CameraSettings.getUIStyleByPreview(int, int):int");
    }

    public static SettingUiState getUltraWideLDCUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (DataRepository.dataItemGlobal().isImageIntent()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isInAllRecordModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 186 || i == 205) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (shouldUltraWideLDCBeVisibleInMode(i) && ((!o000Oo0.OooO00o.o000o0o0().o000o0oO() || isUltraWideConfigOpen(i)) && ((!o000Oo0.OooO00o.o000o0o0().o000o0oo() || i != 167) && (o000Oo0.OooO00o.o000o0o0().o000o0oo() || isSupportedOpticalZoom() || isUltraWideConfigOpen(i))))) {
            return settingUiState;
        }
        settingUiState.isNeed = false;
        return settingUiState;
    }

    public static int getVideoBokehColorRetentionMode() {
        return DataRepository.dataItemRunning().getInt(KEY_VIDEO_BOKEH_COLOR_RETENTION_MODE, 0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetention", type = 2)
    public static int getVideoBokehRatio(String str) {
        return DataRepository.dataItemRunning().getInt(BeautyConstant.wrappedSettingKey(str), VideoBokehConstant.getDefaultValueByKey(str));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudio", type = 0)
    public static SettingUiState getVideoDenoiseUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (!o000Oo0.OooO00o.o000o0o0().o00Ooooo()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 162 && i != 180) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!z) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (Util.isWiredHeadsetOn()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static SettingUiState getVideoDynamicFpsSettingUiState(int i, boolean z, int i2) {
        SettingUiState settingUiState = new SettingUiState();
        boolean z2 = false;
        if (!DataRepository.dataItemGlobal().isNormalIntent()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (z && !o000Oo0.OooO00o.o000o0o0().o00O0OO()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if ((i != 180 || o000Oo0.OooO00o.o000o0o0().OooOO0()) && i != 162) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i2 == -1) {
            i2 = getCameraId();
        }
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(i2);
        if (!CameraCapabilitiesUtil.is30fpsDynamicSupported(capabilities) && !CameraCapabilitiesUtil.is60fpsDynamicSupported(capabilities)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (CameraCapabilitiesUtil.isdynamicFpsSupported(capabilities)) {
            if (!CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIds(capabilities, i2) || isVhdrOn(capabilities, i)) {
                settingUiState.isMutexEnable = true;
                return settingUiState;
            }
            boolean z3 = getHSRIntegerValue() == 0;
            boolean z4 = getHSRIntegerValue() == 60;
            if (isSuperEISEnabled(i) && o000Oo0.OooO00o.o000o0o0().OooOO0()) {
                settingUiState.isMutexEnable = true;
                return settingUiState;
            }
            if (CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 30) && !CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 60)) {
                settingUiState.isMutexEnable = !z3;
                return settingUiState;
            }
            if (CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 60) && !CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 30)) {
                settingUiState.isMutexEnable = !z4;
                return settingUiState;
            }
            if (CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 30) && CameraCapabilitiesUtil.isdynamicFpsSupportedByCameraIdsAndFps(capabilities, i2, 60)) {
                if (!z3 && !z4) {
                    z2 = true;
                }
                settingUiState.isMutexEnable = z2;
                return settingUiState;
            }
        } else {
            if (i2 != Camera2DataContainer.getInstance().getVideoSATCameraId() && i2 != Camera2DataContainer.getInstance().getMainBackCameraId() && i2 != Camera2DataContainer.getInstance().getFrontCameraId()) {
                settingUiState.isMutexEnable = true;
                return settingUiState;
            }
            boolean z5 = getHSRIntegerValue() == 0;
            boolean z6 = getHSRIntegerValue() == 60;
            if (CameraCapabilitiesUtil.is30fpsDynamicSupported(capabilities) && !CameraCapabilitiesUtil.is60fpsDynamicSupported(capabilities)) {
                settingUiState.isMutexEnable = !z5;
                return settingUiState;
            }
            if (CameraCapabilitiesUtil.is60fpsDynamicSupported(capabilities) && !CameraCapabilitiesUtil.is30fpsDynamicSupported(capabilities)) {
                settingUiState.isMutexEnable = !z6;
                return settingUiState;
            }
            if (CameraCapabilitiesUtil.is30fpsDynamicSupported(capabilities) && CameraCapabilitiesUtil.is60fpsDynamicSupported(capabilities)) {
                if (!z5 && !z6) {
                    z2 = true;
                }
                settingUiState.isMutexEnable = z2;
            }
        }
        return settingUiState;
    }

    public static int getVideoEncoder() {
        String string = DataRepository.dataItemGlobal().getString(KEY_VIDEO_ENCODER, getString(R.string.pref_video_encoder_default));
        int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
        boolean zIsVideoQuality8KOpen = isVideoQuality8KOpen(currentMode);
        CameraCapabilities currentCameraCapabilities = Camera2DataContainer.getInstance().getCurrentCameraCapabilities();
        if ("h265".equals(string) || zIsVideoQuality8KOpen) {
            return 5;
        }
        return (isProVideoLogOpen(currentMode) && CameraCapabilitiesUtil.getVideoLogFormat(currentCameraCapabilities) == 10) ? 5 : 2;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static int getVideoMasterFilter() {
        return Util.parseInt(DataRepository.dataItemRunning().getComponentRunningMasterFilter().getComponentValue(DataRepository.dataItemGlobal().getCurrentMode()), 0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static Rect getVideoPrompterLocation() {
        return Rect.unflattenFromString(DataRepository.dataItemGlobal().getString(KEY_VIDEO_PROMPTER_LOCATION, ""));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static int getVideoPrompterTextSize() {
        return DataRepository.dataItemRunning().getInt(KEY_VIDEO_PROMPTER_TEXT_SIZE, CameraAppImpl.getAndroidContext().getResources().getDimensionPixelSize(R.dimen.video_prompter_adjust_default_text_size));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static int getVideoPrompterTextSizeLevel() {
        return DataRepository.dataItemRunning().getInt(KEY_VIDEO_PROMPTER_TEXT_SIZE_LEVEL, 24);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static int getVideoPrompterTextSpeed() {
        return DataRepository.dataItemRunning().getInt(KEY_VIDEO_PROMPTER_TEXT_SPEED, CameraAppImpl.getAndroidContext().getResources().getInteger(R.integer.video_prompter_default_text_speed));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static int getVideoPrompterTextSpeedLevel() {
        return DataRepository.dataItemRunning().getInt(KEY_VIDEO_PROMPTER_TEXT_SPEED_LEVEL, 14);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoSky", type = 0)
    public static String getVideoSkyResourceVersion() {
        return DataRepository.dataItemGlobal().getString(KEY_VIDEO_SKY_RESOURCE_VERSION, "");
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoTag", type = 0)
    public static SettingUiState getVideoTagSettingUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        Log.i("SettingUiState", "FucName videoTag  mode: " + i + " isFront:" + z, new Object[0]);
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isInAllCaptureModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 180 && i != 162 && i != 214) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!o000Oo0.OooO00o.o000o0o0().o0O0o0oO()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isHdr10VideoModeOn() || isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn() || isTrueColourVideoModeOn()) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isSubtitleEnabled(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        String componentValue = DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i);
        boolean zEquals = "3001".equals(componentValue);
        boolean zEquals2 = ComponentConfigVideoQuality.QUALITY_8K_24FPS.equals(componentValue);
        boolean zIs4K120FpsOn = is4K120FpsOn(i);
        if (zEquals || zEquals2 || zIs4K120FpsOn || isTeleX()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFastmotionButNotEnhance", type = 0)
    public static boolean getVideoTimeLapseNeed(int i, boolean z) {
        return (!DataRepository.dataItemGlobal().isNormalIntent() || i != 169 || o000Oo0.OooO00o.o000o0o0().o0oOOo() || o000Oo0.OooO00o.o000o0o0().o0ooOO() || isVideoQuality8KOpen(i)) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    public static String getVolumeCameraFunction(int i) {
        String string = getString(R.string.pref_camera_volumekey_function_entryvalue_shutter);
        String string2 = getString(R.string.pref_camera_volumekey_function_entryvalue_volume);
        String string3 = getString(R.string.pref_camera_volumekey_function_entryvalue_timer);
        if (i == 0 || i == 163 || i == 167) {
            string = string3;
            i = 163;
        } else if (i == 171 || i == 173 || i == 175) {
            string = string3;
        } else if (i == 179) {
            string = string2;
        } else if (i == 205) {
            string = string3;
        } else if (i == 183) {
            string = string2;
        } else if (i != 184) {
            if (i != 212 && i != 213) {
                switch (i) {
                    case 187:
                        string = string3;
                        break;
                    case 188:
                        string = string3;
                        i = 163;
                        break;
                    default:
                        switch (i) {
                            case 207:
                            case 208:
                                break;
                            case 209:
                            case 210:
                                string = string2;
                                break;
                            default:
                                switch (i) {
                                    case 218:
                                    case 219:
                                        string = string2;
                                        break;
                                }
                                break;
                        }
                    case 189:
                        i = 211;
                        break;
                }
            } else {
                i = 211;
            }
        } else if (((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).getPreviewState() != 0) {
            string = string2;
        }
        return DataRepository.dataItemGlobal().getString(KEY_VOLUME_CAMERA_FUNCTION + i, string);
    }

    public static SettingUiState getVolumeCameraSettingNeed(int i) {
        SettingUiState settingUiState = new SettingUiState();
        if (i == 185 || i == 215 || i == 210 || i == 209 || i == 179 || i == 213 || i == 219 || i == 218 || (i == 184 && !((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiPhoto())) {
            settingUiState.isNeed = false;
        }
        if (i == 184) {
            settingUiState.isNeed = ((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiPhoto();
        }
        if (isAutoZoomEnabled(i)) {
            settingUiState.isNeed = false;
        }
        if (isTeleX()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static String getVolumeKeyFunc(boolean z, int i) {
        if (z) {
            return Util.getString(R.string.pref_camera_volumekey_function_entryvalue_shutter);
        }
        if (ModuleManager.isVideoCategory(i)) {
            return getVolumeCameraFunction(i);
        }
        String volumeCameraFunction = getVolumeCameraFunction(i);
        return ((173 == i || 186 == i) && volumeCameraFunction.equals(Util.getString(R.string.pref_camera_volumekey_function_entryvalue_timer))) ? Util.getString(R.string.pref_camera_volumekey_function_entryvalue_shutter) : volumeCameraFunction;
    }

    public static SettingUiState getWaterMarkSettingUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (isInAllRecordModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 188) {
            settingUiState.isMutexEnable = isSuperMoonTextWatermarkOn();
            return settingUiState;
        }
        if (isAIWatermarkOn(i)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudio", type = 0)
    public static SettingUiState getWindDenoiseUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (!o000Oo0.OooO00o.o000o0o0().o00Ooooo()) {
            settingUiState.isNeed = false;
        }
        if (i != 162 && i != 180) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (z) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isMacroLensOn(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isAutoZoomEnabled(i)) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (Util.isWiredHeadsetOn()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    public static boolean ifReplaceSRWithMFNR(int i) {
        if (i != 163) {
            return false;
        }
        if (o000Oo0.OooO0O0.OooOOoo() && !DataRepository.dataItemGlobal().isNormalIntent()) {
            return false;
        }
        return CameraCapabilitiesUtil.isNeedReplaceSrWithMfnr(Camera2DataContainer.getInstance().getCapabilities(getCameraId()));
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyBody", type = 0)
    private static void initBeautyComponentBody(BeautyValues beautyValues) {
        beautyValues.mBeautyHeadSlim = getFaceBeautyRatio("pref_beauty_head_slim_ratio");
        beautyValues.mBeautyBodySlim = getFaceBeautyRatio("pref_beauty_body_slim_ratio");
        beautyValues.mBeautyShoulderSlim = getFaceBeautyRatio("pref_beauty_shoulder_slim_ratio");
        beautyValues.mBeautyLegSlim = getFaceBeautyRatio("key_beauty_leg_slim_ratio");
        beautyValues.mBeautyWholeBodySlim = getFaceBeautyRatio("pref_beauty_whole_body_slim_ratio");
        beautyValues.mBeautyButtSlim = getFaceBeautyRatio("pref_beauty_butt_slim_ratio");
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSuperNightBeauty", type = 0)
    private static void initBeautyComponentFrontSuperNight(BeautyValues beautyValues, BeautyJsonData.BeautyData beautyData) {
        beautyValues.mBeautySlimFace = getFaceBeautyRatio("pref_beautify_slim_face_ratio_key", beautyData);
        beautyValues.mBeautyEnlargeEye = getFaceBeautyRatio("pref_beautify_enlarge_eye_ratio_key", beautyData);
        beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key", beautyData);
    }

    @JacocoIgnore(ignore = false, key = "isLegacyBeautyVersion", type = 2)
    private static void initBeautyComponentLegacy(BeautyValues beautyValues) {
        beautyValues.mBeautySlimFace = getFaceBeautyRatio("pref_beautify_slim_face_ratio_key");
        beautyValues.mBeautyEnlargeEye = getFaceBeautyRatio("pref_beautify_enlarge_eye_ratio_key");
        beautyValues.mBeautySkinColor = getFaceBeautyRatio("pref_beautify_skin_color_ratio_key");
        beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
    }

    @JacocoIgnore(ignore = false, key = "isSupportShortVideoBeautyModel", type = 0)
    private static void initBeautyComponentMiLive(BeautyValues beautyValues, BeautyJsonData.BeautyData beautyData) {
        beautyValues.mBeautySlimFace = getFaceBeautyRatio("pref_beautify_slim_face_ratio_key", beautyData);
        beautyValues.mBeautyEnlargeEye = getFaceBeautyRatio("pref_beautify_enlarge_eye_ratio_key", beautyData);
    }

    private static void initBeautyComponentModel(BeautyValues beautyValues, BeautyJsonData.BeautyData beautyData) {
        beautyValues.mBeautySlimFace = getFaceBeautyRatio("pref_beautify_slim_face_ratio_key", beautyData);
        beautyValues.mBeautyEnlargeEye = getFaceBeautyRatio("pref_beautify_enlarge_eye_ratio_key", beautyData);
        beautyValues.mBeautyNose = getFaceBeautyRatio("pref_beautify_nose_ratio_key", beautyData);
        beautyValues.mBeautyRisorius = getFaceBeautyRatio("pref_beautify_risorius_ratio_key", beautyData);
        beautyValues.mBeautyLips = getFaceBeautyRatio("pref_beautify_lips_ratio_key", beautyData);
        beautyValues.mBeautyChin = getFaceBeautyRatio("pref_beautify_chin_ratio_key", beautyData);
        beautyValues.mBeautyNeck = getFaceBeautyRatio("pref_beautify_neck_ratio_key", beautyData);
        beautyValues.mBeautySmile = getFaceBeautyRatio("pref_beautify_smile_ratio_key", beautyData);
        beautyValues.mBeautySlimNose = getFaceBeautyRatio("pref_beautify_slim_nose_ratio_key", beautyData);
        beautyValues.mBeautyHairLine = getFaceBeautyRatio("pref_beautify_hairline_ratio_key", beautyData);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    private static void initBeautyMode(BeautyValues beautyValues, ComponentRunningShine componentRunningShine, CameraCapabilities cameraCapabilities) {
        int currentMode = componentRunningShine.getCurrentMode();
        switch (CameraCapabilitiesUtil.getBeautyVersion(cameraCapabilities)) {
            case 5:
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.FEMALE_MODE)) {
                    beautyValues.mBeautyModeType = 0;
                }
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.MALE_MODE)) {
                    beautyValues.mBeautyModeType = 1;
                }
                break;
            case 6:
                if (isFrontCamera() && currentMode == 163) {
                    beautyValues.mBeautyModeType = 0;
                    break;
                }
                break;
            case 7:
                if (currentMode == 171 && isFrontCamera()) {
                    beautyValues.mBeautyModeType = 1;
                }
                if (isFrontCamera() && currentMode == 163) {
                    beautyValues.mBeautyModeType = 1;
                    break;
                }
                break;
            case 8:
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.FEMALE_MODE) || (currentMode == 171 && isFrontCamera())) {
                    beautyValues.mBeautyModeType = 0;
                }
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.MALE_MODE)) {
                    beautyValues.mBeautyModeType = 1;
                }
                break;
            case 9:
                if (!isUseNewBeautyMode(ComponentConfigBeautyMode.FEMALE_MODE)) {
                    beautyValues.mBeautyModeType = isFrontCamera() ? 1 : 2;
                } else {
                    beautyValues.mBeautyModeType = 0;
                }
                break;
        }
    }

    public static void initBeautyValues(BeautyValues beautyValues, CameraCapabilities cameraCapabilities, int i) {
        if (beautyValues == null || cameraCapabilities == null) {
            return;
        }
        ComponentConfigMutexBeauty mutexConfigBeauty = DataRepository.dataItemConfig().getMutexConfigBeauty();
        ComponentRunningShine componentRunningShine = DataRepository.dataItemRunning().getComponentRunningShine();
        beautyValues.resetAll();
        if (mutexConfigBeauty.isClosed(i) || componentRunningShine.isClosed()) {
            LogC.v(BeautyConstant.TAG, "mutexBeauty", new Object[0]);
            return;
        }
        if (componentRunningShine.supportFrontMakeups()) {
            beautyValues.mBeautyMakeupType = getBeautyMakeupsTypeValue();
            beautyValues.mBeautyMakeupLevel = getFaceBeautyRatio("pref_beautify_makeups_level_key");
        }
        if (componentRunningShine.supportFrontMakeups2()) {
            beautyValues.mBeautyMakeupType = getBeautyMakeups2TypeValue();
            beautyValues.mBeautyMakeupLevel = getBeautyRatioForSubEffect(BeautyConstant.MAKEUP2_SUB_MAKEUP, getMakeups2Type());
            beautyValues.mBeautyMakeup2Filter = getBeautyRatioForSubEffect(BeautyConstant.MAKEUP2_SUB_FILTER, getMakeups2Type());
        }
        if (componentRunningShine.supportFrontAmbientLighting()) {
            beautyValues.setmAmbientLightingType(getAmbientLightingTypeValue(i));
        }
        BeautyJsonData.BeautyData halJsonBeautyData = componentRunningShine.getHalJsonBeautyData();
        if (!CameraCapabilitiesUtil.supportHalJsonBeautyItem(cameraCapabilities) || halJsonBeautyData == null) {
            initBeautyMode(beautyValues, componentRunningShine, cameraCapabilities);
        } else {
            beautyValues.mBeautyModeType = halJsonBeautyData.getBeautyMode();
        }
        if (componentRunningShine.isShineComparing()) {
            LogC.v(BeautyConstant.TAG, "compareBeauty", new Object[0]);
            beautyValues.mBeautyComparation = 1;
            return;
        }
        if (isMaleMakeupSwitchNeed(i, isFrontCamera())) {
            beautyValues.mMaleMakeupSwitch = isMaleMakeupOpen() ? 1 : 0;
        }
        if (isNoneBeautyStatus()) {
            LogC.v(BeautyConstant.TAG, "select none beauty", new Object[0]);
            return;
        }
        initBeautyValues(beautyValues, componentRunningShine, cameraCapabilities);
        if (isNevusWipeNeed(i, isFrontCamera())) {
            beautyValues.mNevusWipeSwitch = isNevusWipeOpen() ? 1 : 0;
        }
        if (!componentRunningShine.supportFrontMakeups2() || "pref_beautify_makeups_none".equals(getMakeups2Type())) {
            return;
        }
        beautyValues.mBeautyWhiten = 0;
        beautyValues.mBeautySolid = 0;
        beautyValues.mBeautyMakeup = 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitBeautyItem", type = 2)
    private static void initPortraitBeautyItem(BeautyJsonData.BeautyData beautyData, BeautyValues beautyValues, ComponentRunningShine componentRunningShine) {
        if (componentRunningShine.supportPortraitBeautyItem()) {
            beautyValues.mBeautyWhiten = getFaceBeautyRatio("pref_beautify_whiten_ratio_key", beautyData);
            beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key", beautyData);
            beautyValues.mBeautyJaw = getFaceBeautyRatio("pref_beautify_jaw", beautyData);
            beautyValues.mBeautyTemple = getFaceBeautyRatio("pref_beautify_temple", beautyData);
            beautyValues.mBeautyHeadNarrow = getFaceBeautyRatio("pref_beautify_down_head_narrow", beautyData);
            beautyValues.mBeautyCheekBone = getFaceBeautyRatio("pref_beautify_cheekbone", beautyData);
            beautyValues.mBeautyNoseTip = getFaceBeautyRatio("pref_beautify_nose_tip", beautyData);
        }
        if (CameraCapabilitiesUtil.supportHalJsonBeautyItem(componentRunningShine.getCapabilities())) {
            beautyValues.mBeautyHairPuffy = getFaceBeautyRatio("pref_beautify_hair_puffy_key", beautyData);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    private static void initVideoBeautyItem(BeautyJsonData.BeautyData beautyData, BeautyValues beautyValues, ComponentRunningShine componentRunningShine) {
        if (componentRunningShine.supportVideoBeautyItem()) {
            if (!isVideoItemBeautyOn()) {
                beautyValues.resetSmoothLevel();
                return;
            }
            beautyValues.mBeautySolid = BeautyConstant.DEFAULT_VIDEO_SOLID_LEVEL;
            beautyValues.mBeautyMakeup = BeautyConstant.DEFAULT_VIDEO_MAKEUP_LEVEL;
            beautyValues.mBeautySlimFace = getFaceBeautyRatio("pref_beautify_slim_face_ratio_key", beautyData);
            beautyValues.mBeautyHeadNarrow = getFaceBeautyRatio("pref_beautify_down_head_narrow", beautyData);
            beautyValues.mBeautyEnlargeEye = getFaceBeautyRatio("pref_beautify_enlarge_eye_ratio_key", beautyData);
            beautyValues.mBeautyNose = getFaceBeautyRatio("pref_beautify_nose_ratio_key", beautyData);
            beautyValues.mBeautyHairLine = getFaceBeautyRatio("pref_beautify_hairline_ratio_key", beautyData);
        }
    }

    @JacocoIgnore(ignore = false, key = "is1080P60FpsEISSupported", type = 2)
    public static boolean is1080P60FpsEISSupported(CameraCapabilities cameraCapabilities, int i) {
        if (i == 6) {
            return CameraCapabilitiesUtil.is1080P60FpsEISSupported(cameraCapabilities);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean is3DAudioOn() {
        return DataRepository.dataItemGlobal().isNormalIntent() && DataRepository.dataItemGlobal().getBoolean(KEY_AI_AUDIO_3D, getBool(R.bool.pref_3d_audio_denoise_default));
    }

    public static boolean is4K120FpsOn(CameraCapabilities cameraCapabilities, int i) {
        return is4K120FpsOn(i);
    }

    public static boolean is4KHDR10POrPro(int i) {
        if (isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn()) {
            return isVideoQuality4KOpen(i);
        }
        return false;
    }

    public static boolean is4KHigherVideoQuality(int i) {
        if (o000Oo0.OooO00o.o000o0o0().oo0oO0()) {
            return get4kProfile() <= i || i == 1;
        }
        return false;
    }

    public static boolean is8KHigherVideoQuality(int i) {
        if (o000Oo0.OooO00o.o000o0o0().oo0oO0()) {
            return get8kProfile() <= i || i == 1;
        }
        return false;
    }

    public static boolean isAEAFLockSupport() {
        return (ModuleManager.isSuperNightScene() || isSuperNightOn() || !DataRepository.dataItemGlobal().getBoolean(KEY_AE_AF_LOCK_SUPPORT, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_AEAF_lock_support))) ? false : true;
    }

    public static boolean isAIWatermarkOn() {
        return DataRepository.dataItemRunning().getComponentRunningAIWatermark().getAIWatermarkEnable();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean isAiAudioNewEnabled(int i) {
        return DataRepository.dataItemRunning().getComponentRunningAiAudioNew().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean isAiAudioNewNeedMutex(int i) {
        return o000Oo0.OooO00o.o000o0o0().o000oo0o() == 1 && isSuperEISEnabled(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean isAiAudioOn(int i) {
        if (!o000Oo0.OooO00o.o000o0o0().o00Ooooo() && !o000Oo0.OooO00o.o000o0o0().o00o0000()) {
            return false;
        }
        if ((i != 162 && i != 180) || isMacroLensOn(i) || isAutoZoomEnabled(i)) {
            return false;
        }
        if (o000Oo0.OooO00o.o000o0o0().o00o0000()) {
            ComponentRunningAiAudioNew componentRunningAiAudioNew = DataRepository.dataItemRunning().getComponentRunningAiAudioNew();
            ComponentRunningAiAudioSingle componentRunningAiAudioSingle = DataRepository.dataItemRunning().getComponentRunningAiAudioSingle();
            int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
            boolean zIsSwitchOn = componentRunningAiAudioNew.isSwitchOn(currentMode);
            boolean zIsSwitchOn2 = componentRunningAiAudioSingle.isSwitchOn(currentMode);
            if (!zIsSwitchOn && !zIsSwitchOn2 && !getAiNoiseReductionState() && !is3DAudioOn()) {
                Log.d(TAG, "SupportAiAudioNew.isAiAudioOn = false", new Object[0]);
                return false;
            }
        } else if (DataRepository.dataItemRunning().getComponentRunningAiAudio().getCurrentRecType(i) == 1 && !isWindDenoiseOn() && !isFrontDenoiseOn()) {
            return false;
        }
        Log.d(TAG, "isAiAudioOn = true", new Object[0]);
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean isAiAudioSingleEnabled(int i) {
        return DataRepository.dataItemRunning().getComponentRunningAiAudioSingle().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public static boolean isAiEnhancedVideoEnabled(int i) {
        return DataRepository.dataItemRunning().getComponentRunningAiEnhancedVideo().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static boolean isAiShutterOn(int i) {
        if (!isCurrentModeSupportAIS(i)) {
            return false;
        }
        if (isHdrOn(i) && !isCurrentModeSupportHdrAIS(i)) {
            return false;
        }
        if (getAISDefaultBehavior(false) == 0 && isMtkAiShutterVersionOneOrTwoAndNot1X(i)) {
            return false;
        }
        return DataRepository.dataItemGlobal().getBoolean(KEY_AI_SHUTTER, o000Oo0.OooO00o.o000o0o0().Oooo0O0());
    }

    public static boolean isAiTipNeed(int i, boolean z) {
        return !z && i == 163 && o000Oo0.OooO00o.o000o0o0().o00o000();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean isAlgo3840AndMotionDetection(int i) {
        return i == 172 && isMotionDetectionOn() && DataRepository.dataItemConfig().getComponentConfigSlowMotion().isSlowMotionFps3840();
    }

    @JacocoIgnore(ignore = false, key = "useSlowMotionTab", type = 0)
    public static boolean isAlgoFPS(int i) {
        if (i != 172 || o000Oo0.OooO00o.o000o0o0().o0000OO() < 480) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigSlowMotion().isSlowMotionFps480() || DataRepository.dataItemConfig().getComponentConfigSlowMotion().isSlowMotionFps960() || DataRepository.dataItemConfig().getComponentConfigSlowMotion().isSlowMotionFps1920() || DataRepository.dataItemConfig().getComponentConfigSlowMotion().isSlowMotionFps3840();
    }

    public static boolean isAmbientLightingFlashDescTipEnable() {
        return DataRepository.dataItemRunning().getBoolean(KEY_AMBIENT_LIGHT_FLASH_DESC_TIP_ENABLE, false);
    }

    public static boolean isAsdNightNeed(int i, boolean z) {
        CameraCapabilities currentCameraCapabilities = Camera2DataContainer.getInstance().getCurrentCameraCapabilities();
        if (currentCameraCapabilities == null) {
            currentCameraCapabilities = Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getMainBackCameraId());
        }
        return !z && (i == 163 || (i == 171 && CameraCapabilitiesUtil.isMiviBokehSuperNightSupported(currentCameraCapabilities))) && !DataRepository.dataItemGlobal().isIntentAction() && !CameraCapabilitiesUtil.isSupportHighQualityPreferred(currentCameraCapabilities) && CameraCapabilitiesUtil.isMiviNightSeSupported(currentCameraCapabilities);
    }

    public static boolean isAsdNightOn() {
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            return false;
        }
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_ASD_NIGHT, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_asd_night_default));
    }

    public static boolean isAspectRatio16_9(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        return Math.abs((((double) i) / ((double) i2)) - 1.7777777777777777d) < 0.02d;
    }

    public static boolean isAspectRatio18_9(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        return Math.abs((((double) i) / ((double) i2)) - 2.0d) < 0.02d;
    }

    public static boolean isAspectRatio1_1(int i, int i2) {
        return i == i2;
    }

    public static boolean isAspectRatio4_3(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        return Math.abs((((double) i) / ((double) i2)) - 1.3333333333333333d) < 0.02d;
    }

    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public static boolean isAspectRatio9_8(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        return Math.abs((((double) i) / ((double) i2)) - 1.125d) < 0.03d;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoHibernation", type = 0)
    public static boolean isAutoHibernationOn() {
        return o000Oo0.OooO00o.o000o0o0().oo00oO() && DataRepository.dataItemGlobal().getBoolean(KEY_AUTO_HIBERNATION, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoZoom", type = 0)
    public static boolean isAutoZoomEnabled(int i) {
        if (getBogusCameraId() == 0) {
            return DataRepository.dataItemRunning().getComponentRunningAutoZoom().isSwitchOn(i);
        }
        return false;
    }

    public static boolean isBackCamera() {
        return DataRepository.dataItemGlobal().getCurrentCameraId() == 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean isBeautyLensOn() {
        if (isSupportedBeautyLens()) {
            return DataRepository.dataItemRunning().getComponentRunningBeautyLens().isSwitchOn();
        }
        return false;
    }

    public static boolean isCameraFaceDetectionAutoHidden() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_FACE_DETECTION_AUTO_HIDDEN, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_facedetection_auto_hidden_default));
    }

    public static boolean isCameraFirstPrivacyWatermarkUseHintShown() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_FIRST_PRIVACY_WATERMARK_USE_HINT_SHOWN, true);
    }

    @JacocoIgnore(ignore = false, key = "supportLyingDirectHint", type = 0)
    public static boolean isCameraLyingHintOn() {
        return o000Oo0.OooO00o.o000o0o0().o0OOooOO() && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_LYING_TIP_SWITCH, false);
    }

    public static boolean isCameraParallelProcessEnable() {
        return o000Oo0.OooO00o.o000o0o0().o0OOOo0O() && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_PARALLEL_PROCESS_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_parallel_process_enable_default));
    }

    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public static boolean isCameraQuickShotAnimateEnable() {
        if (o000Oo0.OooO00o.o000o0o0().o00O0O0()) {
            return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_QUICK_SHOT_ANIM_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_quick_shot_anim_enable_default));
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public static boolean isCameraQuickShotEnable() {
        if (o000Oo0.OooO00o.o000o0o0().o00O0O0()) {
            return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_QUICK_SHOT_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_quick_shot_enable_default));
        }
        return false;
    }

    public static boolean isCameraSoundOpen() {
        return o000Oo0.OooO00o.o000o0o0().o00() || DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_SOUND, true);
    }

    public static boolean isCameraSpecific(String str) {
        return str.equals(KEY_JPEG_QUALITY) || str.equals("pref_video_quality_key") || str.equals("pref_sticker_path_key") || str.equals(KEY_FLASH_MODE) || str.equals(KEY_VIDEOCAMERA_FLASH_MODE) || str.equals(KEY_CAMERA_HDR) || str.equals(KEY_VIDEO_HDR) || str.equals(KEY_WHITE_BALANCE) || str.equals("pref_qc_manual_whitebalance_k_value_key") || str.equals(KEY_QC_FOCUS_POSITION) || str.equals(KEY_QC_EXPOSURETIME) || str.equals(KEY_QC_ISO) || str.equals(KEY_CAMERA_ZOOM_MODE) || str.equals(KEY_CAMERA_MANUALLY_LENS) || str.equals("pref_old_beautify_level_key_capture") || str.equals(KEY_FACE_BEAUTY_SWITCH) || str.equals("pref_beautify_slim_face_ratio_key") || str.equals("pref_beautify_skin_smooth_ratio_key") || str.equals("pref_beautify_skin_color_ratio_key") || str.equals("pref_beautify_enlarge_eye_ratio_key") || str.equals(KEY_QC_MANUAL_EXPOSURE_VALUE) || str.equals(KEY_PRO_VIDEO_WHITE_BALANCE) || str.equals(KEY_QC_PRO_VIDEO_FOCUS_POSITION) || str.equals(KEY_QC_PRO_VIDEO_EXPOSURETIME) || str.equals(KEY_QC_PRO_VIDEO_EXPOSURE_VALUE) || str.equals(KEY_QC_PRO_VIDEO_ISO) || str.equals(KEY_QC_FASTMOTION_PRO_ISO) || str.equals(KEY_QC_FASTMOTION_PRO_EXPOSURE_VALUE) || str.equals(KEY_QC_FASTMOTION_PRO_EXPOSURETIME) || str.equals(KEY_QC_FASTMOTION_PRO_FOCUS_POSITION) || str.equals(KEY_FASTMOTION_PRO_WHITE_BALANCE) || str.equals(KEY_QC_FASTMOTION_PRO_MANUAL_WHITEBALANCE_VALUE);
    }

    @JacocoIgnore(ignore = false, key = "isLabOptionsVisible", type = 0)
    public static boolean isCameraTouchFocusDelayEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_TOUCH_FOCUS_DELAY_ENABLE, false);
    }

    public static boolean isCenterMarkOn() {
        return DataRepository.dataItemConfig().getComponentConfigCenterMark().isSwitchOn(DataRepository.dataItemGlobal().getCurrentMode());
    }

    public static boolean isCinematicAspectRatioEnabled(int i) {
        return DataRepository.dataItemRunning().getCinematicAspectRatio().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCrop", type = 0)
    public static boolean isCropOn() {
        return o000Oo0.OooO00o.o000o0o0().o00o0OOo() && DataRepository.dataItemGlobal().getBoolean(KEY_CROP, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_crop_preferred_default));
    }

    @JacocoIgnore(ignore = false, key = "isFrontCUPLens", type = 0)
    public static boolean isCupCameraPositionHintOn() {
        return o000Oo0.OooO00o.o000o0o0().oo0o0O0() && DataRepository.dataItemGlobal().getBoolean(KEY_CUP_CAMERA_POSITION_HINT, false);
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public static boolean isCurrentModeSupportAIS(int i) {
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(getCameraId());
        if ((DataRepository.dataItemGlobal().isNormalIntent() || !(o000Oo0.OooO0O0.OooOOoo() || CameraCapabilitiesUtil.isSupportLightTripartite(capabilities))) && !isMacroModeEnabled(i)) {
            return (CameraCapabilitiesUtil.isCaptureAiShutterEnable(capabilities) && i == 163) || (CameraCapabilitiesUtil.isPortraitAiShutterEnable(capabilities) && i == 171);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureType", type = 2)
    public static boolean isCurrentModeSupportAISDenoise(int i) {
        if (o000Oo0.OooO0O0.OooOOoo() && !DataRepository.dataItemGlobal().isNormalIntent()) {
            return false;
        }
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(getCameraId());
        return (CameraCapabilitiesUtil.isCaptureAiShutterDenoiseEnable(capabilities) && i == 163) || (CameraCapabilitiesUtil.isPortraitAiShutterDenoiseEnable(capabilities) && i == 171);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static boolean isCurrentModeSupportHdrAIS(int i) {
        if (o000Oo0.OooO0O0.OooOOoo() && !DataRepository.dataItemGlobal().isNormalIntent()) {
            return false;
        }
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(getCameraId());
        return (CameraCapabilitiesUtil.isCaptureAiShutterHDREnable(capabilities) && i == 163) || (CameraCapabilitiesUtil.isPortraitAiShutterHDREnable(capabilities) && i == 171);
    }

    public static boolean isCustomWatermarkOpen() {
        return !DataRepository.dataItemGlobal().getString(KEY_CUSTOM_WATERMARK, WaterMarkUtil2.getDefaultWatermarkStr()).equals(WaterMarkUtil2.getDefaultWatermarkStr());
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean isCvLensOn() {
        if (isSupportedCvLens()) {
            return DataRepository.dataItemRunning().getComponentRunningCvLens().isSwitchOn();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static boolean isCvTypeHintShow() {
        if (o000Oo0.OooO00o.o000o0o0().o00o0Ooo()) {
            return DataRepository.dataItemGlobal().getBoolean("pref_camera_first_cvtype_use_hint_shown_key", true);
        }
        return false;
    }

    public static boolean isCvWaterMarkEnabled() {
        return CVWatermark.getInstance().isEnabled(ModuleManager.getActiveModuleIndex());
    }

    public static boolean isCvWaterMarkLocationEnabled() {
        return CVWatermark.getInstance().isSupportLocation() && DataRepository.dataItemGlobal().getBoolean(KEY_CV_WATERMARK_LOCATION, false);
    }

    public static boolean isCvWaterMarkTimeEnabled() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CV_WATERMARK_TIME, false);
    }

    public static boolean isDebugInfoAsWatermarkEnabled() {
        return SystemProperties.getBoolean("show_debug_info_as_watermark", false);
    }

    public static boolean isDualCameraEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_DUAL_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_dual_enable_default));
    }

    public static boolean isDualCameraSatEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_DUAL_SAT_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_dual_sat_enable_default));
    }

    public static boolean isDualCameraWaterMarkOpen() {
        if (ModuleManager.isDocumentMode() || ModuleManager.isIDCardMode() || !o000Oo0.OooO00o.o000o0o0().o0Oo0OO0() || !isBackCamera()) {
            return false;
        }
        return DataRepository.dataItemGlobal().getBoolean("pref_dualcamera_watermark_key", false);
    }

    @JacocoIgnore(ignore = false, key = "isFrontCUPLens", type = 0)
    public static boolean isDualVideoModuleWithFrontCamera(int i) {
        ConcurrentHashMap<RenderSourceType, Integer> localCameraId;
        return i == 204 && (localCameraId = getDualVideoConfig().getLocalCameraId()) != null && localCameraId.size() > 0 && localCameraId.values().contains(1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public static boolean isDualVideoRecording() {
        MultiRecorderManager recorderManager;
        StandaloneRecorderProtocol standaloneRecorderProtocolImpl2 = StandaloneRecorderProtocol.impl2();
        return (standaloneRecorderProtocolImpl2 == null || (recorderManager = standaloneRecorderProtocolImpl2.getRecorderManager(null)) == null || !recorderManager.isRecording()) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static boolean isESPDisplayOn() {
        return DataRepository.dataItemRunning().getmComponentRunningESPDisplay().isSwitchOn();
    }

    public static boolean isEvAdjustable() {
        CameraCapabilities currentCameraCapabilities = Camera2DataContainer.getInstance().getCurrentCameraCapabilities();
        boolean z = isBackCamera() && CameraCapabilitiesUtil.isSuperNightEvMappingSupported(currentCameraCapabilities, getSuperNightEvMappingMaskByMode(currentCameraCapabilities, 173));
        if (isTiltShiftOn() || ((ModuleManager.isSuperNightScene() && !z) || ModuleManager.isProModule() || (ModuleManager.isFastMotionModule() && o000Oo0.OooO00o.o000o0o0().o0ooOO() && isBackCamera()))) {
            return false;
        }
        if (o000Oo0.OooO00o.o000o0o0().oo0o0O0() && isFrontCamera() && (ModuleManager.isCameraModule() || ModuleManager.isPortraitModule() || ModuleManager.isMimojiModule())) {
            return false;
        }
        return (ModuleManager.getActiveModuleIndex() == 214 && CameraCapabilitiesUtil.isVideoNightNeedCloseEV(Camera2DataContainer.getInstance().getCurrentCameraCapabilities())) ? false : true;
    }

    public static boolean isFaceBeautyOn(int i, @Nullable BeautyValues beautyValues) {
        if (beautyValues == null) {
            beautyValues = new BeautyValues();
        }
        ComponentRunningShine componentRunningShine = DataRepository.dataItemRunning().getComponentRunningShine();
        if (componentRunningShine == null) {
            return false;
        }
        if (componentRunningShine.supportVideoBeautyItem()) {
            return isVideoItemBeautyOn();
        }
        initBeautyValues(beautyValues, componentRunningShine.getCapabilities(), i);
        return (i == 162 || i == 180 || i == 169) ? componentRunningShine.isVideoShineForceOn(i, isFrontCamera()) : beautyValues.isFaceBeautyOn();
    }

    public static boolean isFaceDetectionOpen() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_FACE_DETECTION, getBool(R.bool.pref_camera_facedetection_default));
    }

    @JacocoIgnore(ignore = false, key = "isIspV3SupportedForNightVideo", type = 0)
    public static boolean isFakeSuperNightVideo4k() {
        return DataRepository.dataItemCloud().isFakeSuperNightVideo4k();
    }

    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public static boolean isFeatureAutoDownloadEnable() {
        return isSupportFeatureAutoDownload() && DataRepository.dataItemGlobal().getBoolean(KEY_FEATURE_AUTO_DOWNLOAD, false);
    }

    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public static boolean isFeatureAutoDownloadUseHintShow() {
        if (isSupportFeatureAutoDownload() && !DataRepository.dataItemGlobal().contains(KEY_FEATURE_AUTO_DOWNLOAD)) {
            return DataRepository.dataItemGlobal().getBoolean(DataItemGlobal.DATA_COMMON_FEATURE_AUTO_DOWNLOAD_USE_HINT_SHOWN, true);
        }
        return false;
    }

    public static boolean isFirstShowLocationGuide() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_FIRST_GUIDE_LOCATION_SHOWN, (!Util.IS_XIAOMI_ROM || o000Oo0.OooO0O0.OooO0o() || o000Oo0.OooO00o.o000o0o0().o000ooO()) ? false : true);
    }

    public static boolean isFlashSupportedInManualMode() {
        CameraSettingPreferences cameraSettingPreferencesInstance = CameraSettingPreferences.instance();
        String string = cameraSettingPreferencesInstance.getString(KEY_QC_EXPOSURETIME, getString(R.string.pref_camera_exposuretime_default));
        if (o000Oo0.OooO00o.o000o0o0().o00O00OO()) {
            return string.equals(getString(R.string.pref_camera_exposuretime_default)) && cameraSettingPreferencesInstance.getString(KEY_QC_ISO, getString(R.string.pref_camera_iso_default)).equals(getString(R.string.pref_camera_iso_default));
        }
        return Long.parseLong(string) <= sManualFlashTorchThreshold;
    }

    public static boolean isFocusModeSwitching() {
        return DataRepository.dataItemConfig().getBoolean("pref_qc_focus_mode_switching_key", false);
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public static boolean isFromProVideoMudule() {
        return DataRepository.dataItemConfig().getBoolean(KEY_CAMERA_FROM_PRO_VIDEO_MODULE, false);
    }

    public static boolean isFromSuperNightVideoMudule() {
        return DataRepository.dataItemConfig().getBoolean(KEY_CAMERA_FROM_SUPER_NIGHT_VIDEO_MODULE, false);
    }

    public static boolean isFrontCamera() {
        return DataRepository.dataItemGlobal().getCurrentCameraId() == 1;
    }

    @JacocoIgnore(ignore = false, key = "supportFrontCameraWaterMark", type = 0)
    public static boolean isFrontCameraWaterMarkOpen() {
        if (o000Oo0.OooO00o.o000o0o0().o0OOo0O0() && isFrontCamera()) {
            return DataRepository.dataItemGlobal().getBoolean("pref_dualcamera_watermark_key", false);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudio", type = 0)
    public static boolean isFrontDenoiseOn() {
        return isFrontCamera() && DataRepository.dataItemGlobal().getBoolean(KEY_FRONT_DENOISE, getBool(R.bool.pref_front_denoise_default));
    }

    public static boolean isFrontMirror() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_FRONT_MIRROR, getBool(R.bool.pref_front_mirror_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public static boolean isGradienterOn() {
        return DataRepository.dataItemConfig().getComponentConfigGradienter().isSwitchOn(DataRepository.dataItemGlobal().getCurrentMode());
    }

    public static SettingUiState isH265EncoderUiState(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        settingUiState.isNeed = false;
        int codecCount = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < codecCount; i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder() && codecInfoAt.getName().toLowerCase(Locale.ENGLISH).contains("hevc")) {
                settingUiState.isNeed = true;
                break;
            }
        }
        if (!settingUiState.isNeed) {
            return settingUiState;
        }
        if (isInAllCaptureModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 183 || i == 161 || i == 215) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i == 185 || i == 210 || i == 209 || i == 188) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (DataRepository.dataItemConfig().getComponentConfigHDR10().isHdr10On() || DataRepository.dataItemConfig().getComponentConfigHDR10().isHdr10PlusOn() || DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isFeatureOn() || DataRepository.dataItemConfig().getComponentConfigTrueColour().isFeatureOn()) {
            settingUiState.isMutexEnable = true;
            return settingUiState;
        }
        if (isVideoQuality8KOpen(i)) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public static boolean isHandGestureOpen() {
        if (DataRepository.dataItemRunning().supportHandGesture()) {
            return DataRepository.dataItemRunning().getBoolean("pref_hand_gesture", false);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10PlusModeSupported", type = 2)
    public static boolean isHdr10PlusVideoModeOn() {
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigHDR10().isHdr10PlusOn();
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10ProModeSupported", type = 2)
    public static boolean isHdr10ProVideoModeOn() {
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isFeatureOn();
    }

    @JacocoIgnore(ignore = false, key = "isVideoHdr10ModeSupported", type = 2)
    public static boolean isHdr10VideoModeOn() {
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigHDR10().isHdr10On();
    }

    public static boolean isHdrOn(int i) {
        ComponentConfigHdr componentHdr = DataRepository.dataItemConfig().getComponentHdr();
        if (componentHdr.isEmpty()) {
            return false;
        }
        return "on".equals(componentHdr.getComponentValue(i)) || "normal".equals(componentHdr.getComponentValue(i));
    }

    @JacocoIgnore(ignore = false, key = "allowCapturingHeicImage", type = 0)
    public static SettingUiState isHeicImageFormatSelectable(int i, boolean z) {
        SettingUiState settingUiState = new SettingUiState();
        if (!o000Oo0.OooO00o.o000o0o0().OooO0OO()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isInAllRecordModeSet(i)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!isCameraParallelProcessEnable()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (!DataRepository.dataItemGlobal().isNormalIntent()) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (i != 163 && (!o000Oo0.OooO00o.o000o0o0().o0O00() || i != 175)) {
            settingUiState.isNeed = false;
            return settingUiState;
        }
        if (isLiveShotOn()) {
            settingUiState.isMutexEnable = true;
        }
        return settingUiState;
    }

    @JacocoIgnore(ignore = false, key = "allowCapturingHeicImage", type = 0)
    public static boolean isHeicImageFormatSelected() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_HEIC_FORMAT, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_heic_image_format_default));
    }

    public static boolean isHighQualityPreferred() {
        if (CameraCapabilitiesUtil.isSupportHighQualityPreferred(Camera2DataContainer.getInstance().getCurrentCameraCapabilities())) {
            return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_HIGH_QUALITY_PREFERRED, Boolean.valueOf(getString(R.bool.pref_camera_high_quality_preferred_default)).booleanValue());
        }
        if (o000Oo0.OooO0O0.f10398OooOOoo || o000Oo0.OooO0O0.f10396OooOOo || o000Oo0.OooO0O0.f10395OooOOOo || o000Oo0.OooO0O0.f10397OooOOo0) {
            return false;
        }
        return Boolean.valueOf(getString(R.bool.pref_camera_high_quality_preferred_default)).booleanValue();
    }

    public static boolean isInAllCaptureModeSet(int i) {
        if (i == 163 || i == 166 || i == 176 || i == 167 || i == 173 || i == 175 || i == 171 || i == 186 || i == 182 || i == 187 || i == 205 || i == 224) {
            return true;
        }
        if (i == 185) {
            CloneProcess cloneProcessImpl2 = CloneProcess.impl2();
            return cloneProcessImpl2 != null && cloneProcessImpl2.getMode() == FenShenCam.Mode.PHOTO;
        }
        if (i == 184) {
            return ((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiPhoto();
        }
        return false;
    }

    public static boolean isInAllRecordModeSet(int i) {
        if (i == 161 || i == 183 || i == 215 || i == 179 || i == 209 || i == 210 || i == 211 || i == 162 || i == 204 || i == 169 || i == 172 || i == 180 || i == 214 || i == 189 || i == 208 || i == 212 || i == 207 || i == 213 || i == 217 || i == 219 || i == 218) {
            return true;
        }
        if (i == 185) {
            CloneProcess cloneProcessImpl2 = CloneProcess.impl2();
            return (cloneProcessImpl2 == null || cloneProcessImpl2.getMode() == FenShenCam.Mode.PHOTO) ? false : true;
        }
        if (i == 184) {
            return !((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiPhoto();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportLensDirtyDetect", type = 2)
    public static boolean isLensDirtyDetectEnabled(CameraCapabilities cameraCapabilities) {
        if (CameraCapabilitiesUtil.isSupportLensDirtyDetect(cameraCapabilities)) {
            return DataRepository.dataNormalItemConfig().getBoolean(KEY_LENS_DIRTY_DETECT_ENABLED, true);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportLensDirtyDetected", type = 0)
    public static boolean isLensDirtyTipOn() {
        return o000Oo0.OooO00o.o000o0o0().o00ooO() && DataRepository.dataItemGlobal().getBoolean(KEY_LENS_DIRTY_TIP, o000Oo0.OooO00o.o000o0o0().OooO0o());
    }

    public static boolean isLiveShotOn() {
        return DataRepository.dataItemConfig().getComponentConfigLiveShot().isSwitchOn(160);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean isMacroLensOn(int i) {
        return isMacroModeEnabled(i) || TextUtils.equals(getCameraLensType(i), "macro");
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 0)
    public static boolean isMacroModeEnabled(int i) {
        return i != 188 && DataRepository.dataItemRunning().supportMacroMode(getBogusCameraId(), i) && DataRepository.dataItemRunning().getComponentRunningMacroMode().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static boolean isMakeup2Open() {
        return getBeautyMakeups2TypeValue() > 0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static boolean isMakeupOpen() {
        return getBeautyMakeupsTypeValue() > 0;
    }

    public static boolean isMaleMakeupOpen() {
        return DataRepository.dataItemGlobal().getBoolean("pref_beautify_makeup_male_switch", getBool(R.bool.pref_camera_male_makeup_switch_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMaleMakeupSwitch", type = 2)
    public static boolean isMaleMakeupSwitchNeed(int i, boolean z) {
        if (i == 163 && z) {
            return CameraCapabilitiesUtil.isSupportMaleMakeupSwitch(Camera2DataContainer.getInstance().getCurrentCameraCapabilities());
        }
        return false;
    }

    public static boolean isMasterFilterOn(int i) {
        return DataRepository.dataItemRunning().getComponentRunningMasterFilter().isSwitchOn(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMfnr", type = 2)
    public static boolean isMfnrSatEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_MFNR_SAT_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_mfnr_sat_enable_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static boolean isMotionDetectionOn() {
        return DataRepository.dataItemRunning().getBoolean(KEY_CAMERA_MOTION_DETECTION, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedMovieSolid", type = 0)
    public static boolean isMovieSolidOn() {
        if (!o000Oo0.OooO00o.o000o0o0().o0O0oo0()) {
            return false;
        }
        int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
        boolean z = DataRepository.dataItemGlobal().getBoolean(currentMode != 180 ? KEY_MOVIE_SOLID : KEY_PRO_MODE_MOVIE_SOLID, Boolean.valueOf(getString(R.string.pref_camera_movie_solid_default)).booleanValue());
        if (currentMode == 162 || currentMode == 183 || currentMode == 204) {
            return true;
        }
        return z;
    }

    @JacocoIgnore(ignore = false, key = "isMtkAiShutterVersionOne", type = 2)
    public static boolean isMtkAiShutterVersionOne(CameraCapabilities cameraCapabilities) {
        if (!o000Oo0.OooO0O0.OooOOoo() || DataRepository.dataItemGlobal().isNormalIntent()) {
            return CameraCapabilitiesUtil.isMtkAiShutterVersionOne(cameraCapabilities);
        }
        Log.d(TAG, "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    public static boolean isMtkAiShutterVersionOneOrTwo(CameraCapabilities cameraCapabilities) {
        return isMtkAiShutterVersionOne(cameraCapabilities) || isMtkAiShutterVersionTwo(cameraCapabilities);
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    private static boolean isMtkAiShutterVersionOneOrTwoAndNot1X(int i) {
        if (!isMtkAiShutterVersionOneOrTwo(Camera2DataContainer.getInstance().getCapabilities(getCameraId()))) {
            return false;
        }
        float retainZoom = getRetainZoom(i);
        Log.d(TAG, "zoom: " + retainZoom + "; run mtk aishutter 1.0", new Object[0]);
        return retainZoom != 1.0f;
    }

    @JacocoIgnore(ignore = false, key = "isMtkAiShutterVersionTwo", type = 2)
    public static boolean isMtkAiShutterVersionTwo(CameraCapabilities cameraCapabilities) {
        if (!o000Oo0.OooO0O0.OooOOoo() || DataRepository.dataItemGlobal().isNormalIntent()) {
            return CameraCapabilitiesUtil.isMtkAiShutterVersionTwo(cameraCapabilities);
        }
        Log.d(TAG, "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    public static boolean isNearAspectRatio(int i, int i2, int i3, int i4) {
        return getAspectRatio(i, i2) == getAspectRatio(i3, i4);
    }

    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public static boolean isNearRangeUiNeed(int i, boolean z) {
        if (!CameraCapabilitiesUtil.supportNearRangeMode(Camera2DataContainer.getInstance().getCurrentCameraCapabilities()) || z) {
            return false;
        }
        return i == 163 || i == 186;
    }

    public static boolean isNearRatio16_9(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        double d = ((double) i) / ((double) i2);
        double d2 = d - 1.7777777777777777d;
        return (Math.abs(d - 1.3333333333333333d) > Math.abs(d2) || Math.abs(d - 1.5d) < 0.02d) && Math.abs(d2) <= Math.abs(d - 2.0d);
    }

    public static boolean isNearRatio18_9(int i, int i2) {
        if (i < i2) {
            i2 = i;
            i = i2;
        }
        double d = ((double) i) / ((double) i2);
        double d2 = d - 1.7777777777777777d;
        return (Math.abs(d - 1.3333333333333333d) > Math.abs(d2) || Math.abs(d - 1.5d) < 0.02d) && Math.abs(d2) > Math.abs(d - 2.0d);
    }

    public static boolean isNeededAbandonAudioFocus(int i) {
        AudioManager audioManager = (AudioManager) CameraAppImpl.getAndroidContext().getSystemService("audio");
        return (audioManager != null && SoundSetting.isSupportHeadset(i) && DataRepository.dataItemGlobal().getBoolean(KEY_EAR_PHONE_RADIO, getBool(R.bool.pref_camera_headset_default)) && audioManager.isBluetoothScoAvailableOffCall() && audioManager.isBluetoothScoOn()) ? false : true;
    }

    public static boolean isNeededSetCamcorder(int i) {
        if (i == 183 || i == 180 || i == 162) {
            return true;
        }
        return i == 184 && ((MimojiProcessing) DataRepository.dataItemObservable().get(MimojiProcessing.class)).isInMimojiVideo();
    }

    @JacocoIgnore(ignore = false, key = "isSupportNevusWipeSwitch", type = 2)
    public static boolean isNevusWipeNeed(int i, boolean z) {
        CameraCapabilities currentCameraCapabilities = Camera2DataContainer.getInstance().getCurrentCameraCapabilities();
        if (!CameraCapabilitiesUtil.isSupportNevusWipeSwitch(currentCameraCapabilities)) {
            return false;
        }
        if (i == 163 || i == 171) {
            if (z) {
                return true;
            }
            return true ^ CameraCapabilitiesUtil.isBeautyFrontTsBackArc(currentCameraCapabilities);
        }
        if (i == 173 || i == 205) {
            return z;
        }
        return false;
    }

    public static boolean isNevusWipeOpen() {
        return DataRepository.dataItemGlobal().getBoolean("pref_beautify_nevus_wipe_switch", getBool(R.bool.pref_camera_nevus_wipe_default));
    }

    public static boolean isNoneBeautyStatus() {
        return DataRepository.dataItemConfig().getBoolean(BeautyConstant.wrappedSettingKey(KEY_NONE_BEAUTY), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportNormalWideLDC", type = 2)
    public static boolean isNormalWideLDCEnabled() {
        if (CameraCapabilitiesUtil.isSupportNormalWideLDC(Camera2DataContainer.getInstance().getCapabilities(getCameraId()))) {
            return DataRepository.dataItemGlobal().getBoolean(KEY_NORMAL_WIDE_LDC, getBool(R.bool.pref_camera_normal_wide_ldc_default));
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static boolean isOCREnabled() {
        return isOCRNeed() && DataRepository.dataItemGlobal().getBoolean(KEY_OCR_ENABLED, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static boolean isOCRNeed() {
        return DataRepository.dataItemGlobal().isNormalIntent() && ModuleManager.getActiveModuleIndex() == 163 && !isFrontCamera() && o000Oo0.OooO00o.o000o0o0().o0OoOoOo() && !o000Oo0.OooO0O0.OooO0o() && !o000Oo0.OooO00o.o000o0o0().o000ooO();
    }

    public static boolean isPanoramaVertical(Context context) {
        int panoramaMoveDirection = getPanoramaMoveDirection(context);
        return panoramaMoveDirection == 5 || panoramaMoveDirection == 6;
    }

    public static boolean isParameterDescriptionEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_MANUALLY_DESCRIPTION_TIP, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPictureFlawCheck", type = 0)
    public static boolean isPictureFlawCheckOn() {
        return o000Oo0.OooO00o.o000o0o0().o0O000oo() && DataRepository.dataItemGlobal().getBoolean(KEY_PICTURE_FLAW_TIP, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_pic_flaw_tip_default));
    }

    public static boolean isPopupMoreStyle() {
        return o000Oo0.OooO00o.o000o0o0().o00OOO0O() && DataRepository.dataItemGlobal().getInt(KEY_CAMERA_MORE_MODE_STYLE, 0) == 1;
    }

    public static boolean isPortraitModeBackOn() {
        return DataRepository.dataItemRunning().isSwitchOn("pref_camera_portrait_mode_key");
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitRepair", type = 2)
    public static boolean isPortraitRepairOn() {
        return DataRepository.dataItemRunning().isSwitchOn("pref_portrait_repair_enabled");
    }

    public static boolean isPrivacyWatermarkEnabled() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_PRIVACY_WATERMARK_ENABLED, false);
    }

    public static boolean isProAmbilightOpen() {
        return DataRepository.dataItemGlobal().getCurrentMode() == 187;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public static boolean isProColorEnable() {
        return DataRepository.dataItemRunning().getComponentRunningColorEnhance().isEnabled(DataRepository.dataItemGlobal().getCurrentMode());
    }

    @JacocoIgnore(ignore = false, key = "isSupportProHistogram", type = 0)
    public static boolean isProPhotoHistogramOpen(int i) {
        return CameraCapabilitiesUtil.isSupportHistogram(Camera2DataContainer.getInstance().getCapabilities(getCameraId())) && i == 167 && o000Oo0.OooO00o.o000o0o0().o0O00OO() && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_PRO_HISTOGRAM, o000Oo0.OooO00o.o000o0o0().oo0o0Oo());
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static boolean isProVideoAudioMapOpen(int i) {
        return i == 180 && o000Oo0.OooO00o.o000o0o0().o00o000o() && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_AUDIO_MAP, o000Oo0.OooO00o.o000o0o0().Oooo());
    }

    public static boolean isProVideoHistogramOpen(int i) {
        return CameraCapabilitiesUtil.isSupportHistogram(Camera2DataContainer.getInstance().getCapabilities(getCameraId())) && i == 180 && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_PRO_HISTOGRAM, o000Oo0.OooO00o.o000o0o0().oo0o0Oo());
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public static boolean isProVideoLogOpen(int i) {
        return i == 180 && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_PRO_VIDEO_LOG_FROMAT, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPSensorPocketMode", type = 0)
    public static boolean isProximityLockOpen() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_PROXIMITY_LOCK, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportScanQrcode", type = 0)
    public static boolean isQRCodeReceiverAvailable(Context context) {
        return Util.isPackageAvailable(context, "com.xiaomi.scanner");
    }

    public static boolean isReal8K() {
        return CameraCapabilitiesUtil.isReal8K(Camera2DataContainer.getInstance().getCurrentCameraCapabilities());
    }

    public static boolean isRecordLocation() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_RECORD_LOCATION, false);
    }

    public static boolean isReopenRequestForEisProOn(int i) {
        if (!DataRepository.dataItemGlobal().isReopenCameraForEisProOn()) {
            return i == 162 && CameraCapabilitiesUtil.isEISNeedReopenCamera(Camera2DataContainer.getInstance().getCurrentCameraCapabilities()) && isSuperEisNormalOn(i);
        }
        DataRepository.dataItemGlobal().setReopenCameraForEisProOn(false);
        return true;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    public static boolean isSREnable() {
        return o000Oo0.OooO00o.o000o0o0().o0O0OOo() && DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_SR_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_sr_enable_default));
    }

    @JacocoIgnore(ignore = false, key = "supportAI108M", type = 0)
    public static boolean isSRTo108mModeOn() {
        return o000Oo0.OooO00o.o000o0o0().o0OOOOo() && DataRepository.dataItemRunning().getAi108Running();
    }

    @JacocoIgnore(ignore = false, key = "isSupportScanQrcode", type = 0)
    public static boolean isScanQRCode(Context context) {
        return o000Oo0.OooO00o.o000o0o0().o0O00o() && !isFrontCamera() && isQRCodeReceiverAvailable(context) && DataRepository.dataItemGlobal().getBoolean(KEY_SCAN_QRCODE, Boolean.valueOf(getString(R.string.pref_scan_qrcode_default)).booleanValue());
    }

    public static boolean isSelectedZoomRatioByUser(int i) {
        if (!HardwareCapabilities.isSupportFrontZoomInCurrentModule(i)) {
            return false;
        }
        return DataRepository.dataItemRunning().getBoolean("pref_select_zoom_ratio_by_user_key_" + i, false);
    }

    public static boolean isSettingAiTipOfCardEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_AI_TIP_DETECT_ID_CARD, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_smart_tip_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportDocumentMode", type = 0)
    public static boolean isSettingAiTipOfDocEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_AI_TIP_DETECT_DOC, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_smart_tip_default)) && o000Oo0.OooO00o.o000o0o0().o00o0oO0();
    }

    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public static boolean isSettingNearRangeEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_NEAR_RANGE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_near_range_default));
    }

    @JacocoIgnore(ignore = false, key = "isLabOptionsVisible", type = 0)
    public static boolean isSettingsVideoSATEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_VIDEO_SAT_ENABLE, CameraAppImpl.getAndroidContext().getResources().getBoolean(R.bool.pref_camera_video_sat_enable_default));
    }

    @JacocoIgnore(ignore = false, key = "isGlobalDevice", type = 1)
    public static boolean isShowCTAInKRRegion() {
        if (DataRepository.dataItemGlobal().getBoolean(KEY_CAMERA_FIRST_USE_PERMISSION_SHOWN, true)) {
            return (o000Oo0.OooO0O0.OooO0o() || o000Oo0.OooO00o.o000o0o0().o000ooO()) && "KR".equals(Util.sRegion);
        }
        return false;
    }

    public static boolean isShowFirstLocationUseHint(boolean z) {
        Log.d(TAG, "isFromThirdParty  " + z, new Object[0]);
        return DataRepository.dataItemGlobal().getBoolean("pref_camera_confirm_location_shown_key", !z);
    }

    public static boolean isShowFirstUseHint() {
        return DataRepository.dataItemGlobal().getBoolean("pref_camera_first_use_hint_shown_key", Util.isSupportCTAShow());
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static boolean isSkinColorOpen() {
        return !"0".equals(getSkinColorType());
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static boolean isSpeechShutterOpen() {
        if (DataRepository.dataItemRunning().supportSpeechShutter()) {
            return DataRepository.dataItemRunning().getBoolean("pref_speech_shutter", false);
        }
        return false;
    }

    public static boolean isSubtitleEnabled(int i) {
        return DataRepository.dataItemRunning().getComponentRunningSubtitle().isSwitchOn(i);
    }

    public static boolean isSuperEISEnabled(int i) {
        return o000Oo0.OooO00o.o000o0o0().o0O0OOO0() ? !getSuperEISProValue(i).equals("off") : DataRepository.dataItemRunning().getComponentRunningSuperEIS().isEnabled(i);
    }

    private static boolean isSuperEisNormalOn(int i) {
        if (o000Oo0.OooO00o.o000o0o0().o0O0OOO0()) {
            return "normal".equals(getSuperEISProValue(i));
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperMoonMode", type = 0)
    public static boolean isSuperMoonTextWatermarkOn() {
        return DataRepository.dataItemRunning().getComponentRunningAIWatermark().getSuperMoonTextEnable();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public static boolean isSuperNightOn() {
        return DataRepository.dataItemRunning().isSwitchOn(KEY_CAMERA_SUPER_NIGHT);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightUW", type = 0)
    public static boolean isSuperNightUWOpen(int i) {
        return o000Oo0.OooO00o.o000o0o0().o0OO000() && i == 173;
    }

    public static boolean isSuperNightVideo4K(int i) {
        if (i == 214 && isSuperNightVideo4kSupported()) {
            String componentValue = DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i);
            if (!TextUtils.isEmpty(componentValue) && componentValue.startsWith(ComponentConfigVideoQuality.QUALITY_4K_24FPS)) {
                return true;
            }
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "supportMultiQualitySuperNightVideo", type = 0)
    public static boolean isSuperNightVideo4kSupported() {
        if (o000Oo0.OooO00o.o000o0o0().o00O0oOO()) {
            return isSupportMultiQualitySuperNightVideo() && DataRepository.dataItemCloud().isSuperNightVideo4kSupported();
        }
        return isSupportMultiQualitySuperNightVideo();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAFSaliencyCheck", type = 0)
    public static boolean isSupportAFSaliencyCheckOn(int i) {
        return o000Oo0.OooO00o.o000o0o0().o0O00o0() && !isCinematicAspectRatioEnabled(i) && !isAutoZoomEnabled(i) && (((i == 167 || i == 180) && "wide".equals(getCameraLensType(i))) || ((i == 163 || i == 162) && isBackCamera()));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiShutter", type = 2)
    public static boolean isSupportAiShutter(CameraCapabilities cameraCapabilities) {
        if (!o000Oo0.OooO0O0.OooOOoo() || DataRepository.dataItemGlobal().isNormalIntent()) {
            return CameraCapabilitiesUtil.isSupportAiShutter(cameraCapabilities);
        }
        Log.d(TAG, "getAiShutterSupport not normal intent", new Object[0]);
        return false;
    }

    @JacocoForceIgnore
    public static boolean isSupportBeautyBody() {
        return DataRepository.dataItemRunning().getComponentRunningShine().supportBeautyBody();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean isSupportBeautyLensDevice() {
        CameraCapabilities capabilities;
        if (Camera2DataContainer.getInstance().hasBokehCamera()) {
            capabilities = Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getBokehCameraId());
        } else {
            capabilities = Camera2DataContainer.getInstance().hasUWPortraitCamera() ? Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getUltraWideBokehCameraId()) : null;
        }
        return CameraCapabilitiesUtil.isSupportedBeautyLens(capabilities);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean isSupportCvLensDevice() {
        return CameraCapabilitiesUtil.isSupportCvLens(Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getBokehCameraId()));
    }

    public static boolean isSupportCvWatermark() {
        return CVWatermark.getInstance().isSupport(ModuleManager.getActiveModuleIndex());
    }

    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    private static boolean isSupportFeatureAutoDownload() {
        return o000Oo0.OooO00o.o000o0o0().o0OOOoO() && !isShowFirstUseHint();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public static boolean isSupportFrontCameraScreenLight(int i) {
        if (i == 218 || i == 219) {
            return false;
        }
        return isFrontCamera() || (isCupCameraPositionHintOn() && isDualVideoModuleWithFrontCamera(i));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static boolean isSupportMasterFilter() {
        return !DataRepository.dataItemRunning().getComponentRunningMasterFilter().isEmpty();
    }

    public static boolean isSupportMultiQualitySuperNightVideo() {
        List<Integer> listSupportSuperNightVideoQuality = CameraCapabilitiesUtil.supportSuperNightVideoQuality(Camera2DataContainer.getInstance().getCurrentCameraCapabilities());
        return listSupportSuperNightVideoQuality != null && listSupportSuperNightVideoQuality.size() > 1;
    }

    public static boolean isSupportRecordingZoom(int i) {
        if (i != 161) {
            if (i != 162) {
                if (i != 180) {
                    if (i != 183) {
                        if (i != 214) {
                            return false;
                        }
                    }
                }
                return isBackCamera() && !isTeleX();
            }
            boolean zIsFrontCamera = isFrontCamera();
            if (DataRepository.dataItemGlobal().isVideoCastIntent() && zIsFrontCamera) {
                return true;
            }
            return (!isBackCamera() || isAutoZoomEnabled(i) || isSuperEISEnabled(162) || (o000Oo0.OooO00o.o000o0o0().o00O() && isHdr10PlusVideoModeOn())) ? false : true;
        }
        return isBackCamera();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSatZoomSplineData", type = 2)
    public static boolean isSupportSatZoomSpline() {
        if (o000Oo0.OooO00o.o000o0o0().o0OOoo0o()) {
            return true;
        }
        boolean zIsSupportSatZoomSplineData = CameraCapabilitiesUtil.isSupportSatZoomSplineData(Camera2DataContainer.getInstance().getCurrentCameraCapabilities());
        Log.d(TAG, "isSupportSatZoomSpline: " + zIsSupportSatZoomSplineData, new Object[0]);
        return zIsSupportSatZoomSplineData;
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static boolean isSupportTrackFocusOrTrackEye() {
        return DataRepository.dataItemConfig().getComponentConfigTrackFocus().isSupported() || DataRepository.dataItemGlobal().getComponentConfigTrackEye().isSupported();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean isSupportedBeautyLens() {
        return !DataRepository.dataItemRunning().getComponentRunningBeautyLens().isEmpty();
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean isSupportedCvLens() {
        return !DataRepository.dataItemRunning().getComponentRunningCvLens().isEmpty();
    }

    public static boolean isSupportedNonSatUWPortrait() {
        return o000Oo0.OooO00o.o000o0o0().oo0oOOo() && !isSupportedOpticalZoom() && !Camera2DataContainer.getInstance().hasPortraitCamera() && Camera2DataContainer.getInstance().hasUWPortraitCamera();
    }

    public static boolean isSupportedOpticalZoom() {
        return o000Oo0.OooO00o.o000o0o0().o0O0oo() && Camera2DataContainer.getInstance().hasSATCamera();
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static boolean isSuspendShutterOn(int i) {
        if (getSuspendShutterButtonSettingNeed(i)) {
            return DataRepository.dataItemGlobal().getBoolean(KEY_SUSPEND_SHUTTER_BUTTON, getBool(R.bool.pref_camera_suspend_shutter_button_default));
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "supportTeleMacroCamera", type = 0)
    public static boolean isTeleMacro(int i) {
        return o000Oo0.OooO00o.o000o0o0().o0oO0O00() && isMacroModeEnabled(i) && getCameraId() == Camera2DataContainer.getInstance().getAuxCameraId();
    }

    @JacocoIgnore(ignore = false, key = "isSupportTeleX", type = 0)
    public static boolean isTeleX() {
        return CameraCapabilitiesUtil.isTeleX(Camera2DataContainer.getInstance().getCapabilities(getCameraId()));
    }

    public static boolean isTiltShiftOn() {
        return DataRepository.dataItemRunning().isSwitchOn("pref_camera_tilt_shift_mode");
    }

    public static boolean isTimeWaterMarkOpen() {
        if (ModuleManager.isDocumentMode() || ModuleManager.isIDCardMode()) {
            return false;
        }
        return DataRepository.dataItemGlobal().getBoolean("pref_time_watermark_key", false);
    }

    public static boolean isTimerBurstEnable() {
        return DataRepository.dataItemRunning().getBoolean(KEY_CAMERA_TIMER_BURST, false);
    }

    public static boolean isTrackEyeOn() {
        return (!DataRepository.dataItemGlobal().getComponentConfigTrackEye().isTrackEyeOn() || isTiltShiftOn() || isHdr10VideoModeOn() || isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn() || isTrueColourVideoModeOn()) ? false : true;
    }

    private static boolean isTrackFocusDynamicClose() {
        return DataRepository.dataItemConfig().getComponentConfigTrackFocus().isNeedDynamicClose() && ThermalDetector.getInstance().isReachTemperatureLimit();
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static boolean isTrackFocusFeatureOn(int i) {
        return (!DataRepository.dataItemConfig().getComponentConfigTrackFocus().isTrackFocusOn(i) || isHdr10VideoModeOn() || isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn() || isTrueColourVideoModeOn()) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static boolean isTrackFocusHintShow() {
        if (DataRepository.dataItemConfig().getComponentConfigTrackFocus().isSupported()) {
            return DataRepository.dataItemGlobal().getBoolean("pref_camera_first_track_focus_use_hint_shown_key", MiThemeCompat.getOperationFragment().isNeedTrackFocusHintShow());
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static boolean isTrackFocusOn(int i) {
        return (!DataRepository.dataItemConfig().getComponentConfigTrackFocus().isTrackFocusOn(i) || isTrackFocusDynamicClose() || isTiltShiftOn() || isHdr10VideoModeOn() || isHdr10PlusVideoModeOn() || isHdr10ProVideoModeOn() || isTrueColourVideoModeOn()) ? false : true;
    }

    public static boolean isTransient(String str) {
        return str.equals("pref_delay_capture_mode") || str.equals("pref_camera_shader_coloreffect_key") || str.equals("pref_camera_tilt_shift_key") || str.equals("pref_camera_tilt_shift_mode") || str.equals("pref_video_speed_fast_key") || str.equals("pref_camera_portrait_mode_key") || str.equals("pref_camera_manual_mode_key") || str.equals("pref_camera_square_mode_key") || str.equals("pref_camera_peak_key") || str.equals("pref_camera_exposure_feedback") || str.equals(KEY_NEW_VIDEO_TIME_LAPSE_FRAME_INTERVAL);
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static boolean isTrueColour4K60FpsOrHigher(int i) {
        if (isTrueColourVideoModeOn() && getHSRIntegerValue() >= 60) {
            return isVideoQuality4KOpen(i);
        }
        return false;
    }

    @JacocoForceIgnore
    public static boolean isTrueColourHintShow() {
        if (o000Oo0.OooO00o.o000o0o0().o0OO00Oo()) {
            return DataRepository.dataItemGlobal().getBoolean("pref_camera_first_true_colour_use_hint_shown_key", true);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isTrueColourVideoSupported", type = 0)
    public static boolean isTrueColourVideoModeOn() {
        if (DataRepository.dataItemGlobal().isIntentAction()) {
            return false;
        }
        return DataRepository.dataItemConfig().getComponentConfigTrueColour().isFeatureOn();
    }

    private static boolean isUltraAndULSupportAF(int i) {
        return getRetainZoom(i) < 1.0f && !CameraCapabilitiesUtil.isAFRegionSupported(Camera2DataContainer.getInstance().getCapabilities(Camera2DataContainer.getInstance().getUltraWideCameraId()));
    }

    public static boolean isUltraPixelOn() {
        if (DataRepository.dataItemRunning().supportUltraPixel()) {
            return DataRepository.dataItemRunning().getComponentUltraPixel().isSwitchOn();
        }
        return false;
    }

    public static boolean isUltraPixelRawOn() {
        return isUltraPixelOn() && DataRepository.dataItemConfig().getComponentConfigRaw().isSwitchOn(ModuleManager.getActiveModuleIndex());
    }

    public static boolean isUltraPixelRearOn() {
        if (DataRepository.dataItemRunning().supportUltraPixel()) {
            return DataRepository.dataItemRunning().getComponentUltraPixel().isRearSwitchOn();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixelSelfie", type = 0)
    public static boolean isUltraPixelSelfEnable() {
        return DataRepository.dataItemGlobal().getBoolean(DataItemGlobal.DATA_ULTRA_PIXEL_SELF, false);
    }

    public static boolean isUltraWideConfigOpen(int i) {
        if (o000Oo0.OooO00o.o000o0o0().o000o0oo()) {
            return false;
        }
        ComponentConfigUltraWide componentConfigUltraWide = DataRepository.dataItemConfig().getComponentConfigUltraWide();
        if (componentConfigUltraWide.isSupportUltraWide()) {
            return componentConfigUltraWide.isUltraWideOnInMode(i);
        }
        return false;
    }

    public static boolean isUltraWideLDCEnabled() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_ULTRA_WIDE_LDC, getBool(R.bool.pref_camera_ultra_wide_ldc_default));
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public static boolean isUseNewBeautyMode(String str) {
        return getBeautyMode().equals(str) && DataRepository.dataItemRunning().getComponentRunningShine().supportBeautyMode();
    }

    public static boolean isVhdrOn(CameraCapabilities cameraCapabilities, int i) {
        if (CameraCapabilitiesUtil.isSupportVideoHdr(cameraCapabilities)) {
            return isVhdrOn(i);
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjustPro", type = 2)
    public static boolean isVideoBokehProOn() {
        String str = isFrontCamera() ? "front" : "back";
        return DataRepository.dataItemRunning().getBoolean(KEY_VIDEO_BOKEH_PRO_SWITCH + str, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjust", type = 2)
    public static boolean isVideoBokenOn() {
        return (getVideoBokehRatio() == 0.0f || getVideoBokehColorRetentionMode() == 0) ? false : true;
    }

    @JacocoIgnore(ignore = false, key = "isLabOptionsVisible", type = 0)
    public static boolean isVideoCaptureRepeatingOpen() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_CAPTURE_REPEATING, getBool(R.bool.pref_video_capture_repeating_default));
    }

    public static boolean isVideoDynamicFpsOn(int i, int i2) {
        SettingUiState videoDynamicFpsSettingUiState = getVideoDynamicFpsSettingUiState(i, isFrontCamera(), i2);
        return DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_DYNAMIC_FRAME_RATE, getBool(R.bool.pref_camera_dynamic_frame_rate_default)) && videoDynamicFpsSettingUiState.isNeed && !videoDynamicFpsSettingUiState.isMutexEnable;
    }

    public static boolean isVideoEisBeautyMeanwhileEnable() {
        int currentMode;
        if (!CameraCapabilitiesUtil.isVideoBeautyForceEis(Camera2DataContainer.getInstance().getCurrentCameraCapabilities()) || (currentMode = DataRepository.dataItemGlobal().getCurrentMode()) == 204 || currentMode == 183 || currentMode == 215) {
            return false;
        }
        if (isMasterFilterOn(currentMode) || isVideoBokehProOn()) {
            return true;
        }
        return DataRepository.dataItemRunning().getComponentRunningShine().determineStatus(currentMode);
    }

    public static boolean isVideoFaceViewShownEnable() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_SHOW_FACE_VIEW, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    public static boolean isVideoItemBeautyOn() {
        return DataRepository.dataItemRunning().getBoolean(KEY_VIDEO_ITEM_BEAUTY_SWITCH, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static boolean isVideoPrompterEnabled(int i) {
        return DataRepository.dataItemRunning().getComponentRunningVideoPrompter().isSwitchOn(i);
    }

    public static boolean isVideoQuality4KOpen(int i) {
        String componentValue = DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i);
        return !TextUtils.isEmpty(componentValue) && componentValue.startsWith("8");
    }

    public static boolean isVideoQuality8KOpen(CameraCapabilities cameraCapabilities, int i) {
        if (cameraCapabilities == null) {
            return false;
        }
        return isVideoQuality8KOpen(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoTag", type = 0)
    public static boolean isVideoTagOn() {
        return o000Oo0.OooO00o.o000o0o0().o0O0o0oO() && DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_TAG, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudio", type = 0)
    public static boolean isWindDenoiseOn() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_WIND_DENOISE, getBool(R.bool.pref_wind_denoise_default));
    }

    public static boolean isZoomByCameraSwitchingSupported() {
        int activeModuleIndex = ModuleManager.getActiveModuleIndex();
        if (activeModuleIndex == -1) {
            Log.e(TAG, "FIXME: sCurrentModuleIndex is -1!", new IllegalStateException());
        }
        return isZoomByCameraSwitchingSupported(activeModuleIndex);
    }

    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static boolean needOCRFirstUseBubble() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_NEED_OCR_FIRST_USE_BUBBLE, true);
    }

    public static int readExposure() {
        return Util.parseInt(DataRepository.dataItemConfig().getString(KEY_EXPOSURE, "0"), 0);
    }

    public static String readFNumber() {
        return DataRepository.dataItemRunning().getComponentRunningFNumber().getComponentValue(160);
    }

    public static float readTargetZoom() {
        return DataRepository.dataItemConfig().getFloat(KEY_TARGET_ZOOM, 0.0f);
    }

    public static void recordFirstShowLocationGuide(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean(KEY_FIRST_GUIDE_LOCATION_SHOWN, z);
        providerEditorEditor.apply();
    }

    public static void recordFirstUse(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean("pref_camera_first_use_hint_shown_key", z);
        providerEditorEditor.apply();
    }

    public static void recordLocationFirstUse(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean("pref_camera_confirm_location_shown_key", z);
        providerEditorEditor.apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void recordVideoPrompterEditExitDialogIfNeeded(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean(KEY_VIDEO_PROMPTER_EDIT_EXIT_DIALOG_SHOWN, z);
        providerEditorEditor.apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void recordVideoPrompterEditTipDialogIfNeeded(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean(KEY_VIDEO_PROMPTER_EDIT_TIP_DIALOG_SHOWN, z);
        providerEditorEditor.apply();
    }

    @JacocoForceIgnore
    public static void resetContrast() {
        DataRepository.dataItemGlobal().editor().remove(KEY_QC_CONTRAST).apply();
    }

    public static void resetExposure() {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemConfig().editor();
        providerEditorEditor.remove(KEY_EXPOSURE);
        providerEditorEditor.apply();
    }

    public static void resetRetainZoom() {
        DataRepository.dataItemRunning().remove("pref_camera_zoom_retain_key");
    }

    @JacocoForceIgnore
    public static void resetSharpness() {
        DataRepository.dataItemGlobal().editor().remove(KEY_QC_SHARPNESS).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiScene", type = 0)
    public static boolean retainAiScene() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_RETAIN_AI_SCENE, true);
    }

    public static boolean retainBeauty() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_RETAIN_BEAUTY, true);
    }

    public static boolean retainCameraMode() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_RETAIN_CAMERA_MODE, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public static boolean retainLiveShot() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_RETAIN_LIVE_SHOT, true);
    }

    public static void set4K120FpsOff(int i) {
        if (is4K120FpsOn(i)) {
            DataRepository.dataItemConfig().getComponentConfigVideoQuality().reset(i);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static void setAiAudioNewEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningAiAudioNew().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static void setAiAudioSingleEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningAiAudioSingle().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "supportAiEnhancedVideo", type = 2)
    public static void setAiEnhancedVideoEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningAiEnhancedVideo().setEnabled(i, z);
    }

    public static void setAiSceneOpen(int i, boolean z) {
        DataRepository.dataItemConfig().getComponentConfigAi().setAiScene(i, z);
    }

    public static void setAmbientLightingFlashDescTipEnable(boolean z) {
        if (DataRepository.dataItemRunning().getBoolean(KEY_AMBIENT_LIGHT_FLASH_DESC_TIP_ENABLE, false) != z) {
            DataRepository.dataItemRunning().putBoolean(KEY_AMBIENT_LIGHT_FLASH_DESC_TIP_ENABLE, z);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static void setAmbientLightingType(String str, int i) {
        DataRepository.dataItemRunning().getComponentRunningAmbientLighting().setComponentValue(i, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static void setAudioMapParameter(Context context, int i, boolean z) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager != null && i == 180 && o000Oo0.OooO00o.o000o0o0().o00o000o()) {
            audioManager.setParameters(z ? "pro_video_preview=on" : "pro_video_preview=off");
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAutoZoom", type = 0)
    public static void setAutoZoomEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningAutoZoom().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void setBackSlowMotionUIState(boolean z) {
        DataRepository.dataItemRunning().putBoolean(KEY_CAMERA_BACK_CHANGE_STATE, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static void setBeautyLens(String str) {
        DataRepository.dataItemRunning().getComponentRunningBeautyLens().setComponentValue(171, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static void setBeautyMakeups2Type(String str) {
        DataRepository.dataItemRunning().getComponentRunningMakeups().setComponentValue(160, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static void setBeautyMakeupsType(String str) {
        DataRepository.dataItemRunning().getComponentRunningMakeups().setComponentValue(160, str);
    }

    public static void setBeautyNoneStatus(boolean z) {
        DataRepository.dataItemConfig().editor().putBoolean(BeautyConstant.wrappedSettingKey(KEY_NONE_BEAUTY), z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static void setBeautyRatioForSubEffect(String str, String str2, int i) {
        DataRepository.dataItemConfig().editor().putInt(BeautyConstant.wrappedSettingKeyForMakeupSubEffect(str2, str), i).apply();
    }

    @JacocoForceIgnore
    public static void setBroadcastKillServiceTime(long j) {
        DataRepository.dataItemGlobal().editor().putLong(KEY_BROADCAST_KILL_SERVICE_TIME, j).apply();
    }

    public static void setCameraFirstPrivacyWatermarkUseHintShown(boolean z) {
        DataRepository.dataItemGlobal().editor().putBoolean(KEY_CAMERA_FIRST_PRIVACY_WATERMARK_USE_HINT_SHOWN, z).apply();
    }

    public static void setCenterMarkOn(boolean z) {
        if (isFrontCamera()) {
            return;
        }
        DataRepository.dataItemConfig().getComponentConfigCenterMark().setComponentValue(DataRepository.dataItemGlobal().getCurrentMode(), z ? "on" : "off");
    }

    public static void setCinematicAspectRatioEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getCinematicAspectRatio().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiLiveModule", type = 0)
    public static void setCurrentLiveMusic(String str, String str2) {
        DataRepository.dataItemLive().editor().putString(KEY_LIVE_MUSIC_PATH, str).apply();
        DataRepository.dataItemLive().editor().putString(KEY_LIVE_MUSIC_HINT, str2).apply();
    }

    public static void setCurrentLiveSpeed(String str) {
        DataRepository.dataItemLive().editor().putString(KEY_LIVE_SPEED, str).apply();
    }

    public static void setCustomWatermark(String str) {
        if (TextUtils.equals(str, WaterMarkUtil2.getDefaultWatermarkStr())) {
            DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
            providerEditorEditor.remove(KEY_CUSTOM_WATERMARK);
            providerEditorEditor.apply();
        } else {
            DataProvider.ProviderEditor providerEditorEditor2 = DataRepository.dataItemGlobal().editor();
            providerEditorEditor2.putString(KEY_CUSTOM_WATERMARK, str);
            providerEditorEditor2.apply();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static void setCvLens(String str) {
        if (isSupportedCvLens()) {
            DataRepository.dataItemRunning().getComponentRunningCvLens().setComponentValue(171, str);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static void setCvType(String str) {
        DataRepository.dataItemConfig().getComponentConfigCvType().setComponentValue(160, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvType", type = 0)
    public static void setCvTypeHintShown() {
        DataRepository.dataItemGlobal().editor().putBoolean("pref_camera_first_cvtype_use_hint_shown_key", false).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public static void setESPSDisplaywitch(boolean z) {
        DataRepository.dataItemRunning().getmComponentRunningESPDisplay().setEnabled(z);
    }

    public static void setFaceBeautyLevel(int i) {
        setFaceBeautyRatio("pref_old_beautify_level_key_capture", i);
    }

    public static void setFaceBeautyRatio(String str, int i) {
        DataRepository.dataItemConfig().editor().putInt(BeautyConstant.wrappedSettingKey(str), i).apply();
    }

    public static void setFaceBeautySmoothLevel(int i) {
        setFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key", i);
    }

    public static void setFlashMode(int i, String str) {
        DataRepository.dataItemConfig().getComponentFlash().setComponentValue(i, str);
    }

    public static void setFocusModeSwitching(boolean z) {
        DataRepository.dataItemConfig().editor().putBoolean("pref_qc_focus_mode_switching_key", z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public static void setFromSuperNightVideoMudule(boolean z) {
        DataRepository.dataItemConfig().putBoolean(KEY_CAMERA_FROM_SUPER_NIGHT_VIDEO_MODULE, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static void setGainValueReset(float f) {
        DataRepository.dataItemConfig().putFloat(KEY_PRO_VIDEO_GAIN_VALUE, f).apply();
    }

    @JacocoIgnore(ignore = false, key = "isGlobalDevice", type = 1)
    public static void setGoogleLensAvailability(boolean z) {
        sGoolgeLensAvilability = z;
    }

    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public static void setGradienterOn(boolean z) {
        if (isFrontCamera() || !o000Oo0.OooO00o.o000o0o0().o00oo0oO()) {
            return;
        }
        DataRepository.dataItemConfig().getComponentConfigGradienter().setComponentValue(DataRepository.dataItemGlobal().getCurrentMode(), z ? "on" : "off");
    }

    public static void setHSRValue(boolean z, String str) {
        String str2 = z ? "pref_camera_hsr_value_key_u" : KEY_CAMERA_HSR_VALUE;
        String string = DataRepository.dataItemConfig().getString(str2, null);
        if (string == null && str == null) {
            return;
        }
        if (string == null || str == null || !string.equals(str)) {
            DataRepository.dataItemConfig().editor().putString(str2, str).apply();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportHandGesture", type = 0)
    public static void setHandGestureStatus(boolean z) {
        if (DataRepository.dataItemRunning().getBoolean("pref_hand_gesture", false) != z) {
            DataRepository.dataItemRunning().putBoolean("pref_hand_gesture", z);
        }
    }

    public static void setIsFromProVideoMudule(boolean z) {
        DataRepository.dataItemConfig().putBoolean(KEY_CAMERA_FROM_PRO_VIDEO_MODULE, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static void setKeyFirstUseCvLensHintShown() {
        DataRepository.dataItemGlobal().editor().putBoolean("pref_camera_first_cv_lens_use_hint_shown_key", false).apply();
    }

    @JacocoForceIgnore
    public static void setKeyFirstUseTrackFocusHintShown() {
        DataRepository.dataItemGlobal().editor().putBoolean("pref_camera_first_track_focus_use_hint_shown_key", false).apply();
    }

    @JacocoForceIgnore
    public static void setKeyFirstUseTrueColourHintShown() {
        DataRepository.dataItemGlobal().editor().putBoolean("pref_camera_first_true_colour_use_hint_shown_key", false).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportLensDirtyDetected", type = 0)
    public static void setLensDirtyDetectEnable(DataProvider.ProviderEditor providerEditor, boolean z) {
        if (providerEditor != null) {
            providerEditor.putBoolean(KEY_LENS_DIRTY_DETECT_ENABLED, z);
        } else {
            DataRepository.dataNormalItemConfig().editor().putBoolean(KEY_LENS_DIRTY_DETECT_ENABLED, z).apply();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportLiveShot", type = 0)
    public static void setLiveShotOn(boolean z) {
        if (o000Oo0.OooO00o.o000o0o0().o00ooOO0()) {
            DataRepository.dataItemConfig().getComponentConfigLiveShot().setLiveShotOn(z);
        }
    }

    public static void setMicState(boolean z) {
        DataRepository.dataItemConfig().putBoolean(KEY_MIC_STATE, z).apply();
    }

    public static void setMimojiDownloadTime(long j) {
        DataRepository.dataItemLive().editor().putLong(KEY_MIMOJI_DOWNLOAD_TIME, j).apply();
    }

    public static void setMimojiModleVersion(String str) {
        DataRepository.dataItemLive().editor().putString(KEY_MIMOJI_MODEL_VERSION, str).apply();
    }

    public static void setMoreModeStyle(int i) {
        if (getMoreModeStyle() != i) {
            DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
            providerEditorEditor.putInt(KEY_CAMERA_MORE_MODE_STYLE, i);
            providerEditorEditor.apply();
            DataRepository.dataItemGlobal().applyMoreModeStyle();
            DataRepository.dataItemGlobal().getComponentModuleList().reInit(true);
            DataRepository.dataItemGlobal().setCurrentMode(163);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void setMotionDetectionAnimator(boolean z) {
        DataRepository.dataItemConfig().putBoolean(KEY_MOTION_DETECTION_ANIMATOR, z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void setMotionDetectionRange(RectF rectF) {
        DataItemRunning dataItemRunning = DataRepository.dataItemRunning();
        String str = rectF.left + " " + rectF.top + " " + rectF.right + " " + rectF.bottom;
        dataItemRunning.putString(KEY_CAMERA_MOTION_DETECTION_RANGE, str);
        CameraStatUtils.trackDetectionRectPosition("[" + str + "]");
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void setMotionDetectionState(boolean z) {
        DataRepository.dataItemConfig().putBoolean(KEY_MOTION_DETECTION_STATE, z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public static void setMotionDetectionSwitch(boolean z) {
        DataRepository.dataItemRunning().putBoolean(KEY_CAMERA_MOTION_DETECTION, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public static void setOCRFirstUseBubble(boolean z) {
        DataRepository.dataItemGlobal().editor().putBoolean(KEY_NEED_OCR_FIRST_USE_BUBBLE, z).apply();
    }

    public static void setPanoramaMoveDirection(int i) {
        DataRepository.dataItemRunning().putInt("pref_panorana_move_direction_key", i);
    }

    public static void setPlayToneOnCaptureStart(boolean z) {
        DataRepository.dataItemConfig().editor().putBoolean(KEY_PLAY_TONE_ON_CAPTURE_START, z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSdcard", type = 0)
    public static void setPriorityStoragePreference(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean(KEY_PRIORITY_STORAGE, z);
        providerEditorEditor.apply();
    }

    public static void setPrivacyWatermark(String str) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        if (str == null || str.isEmpty()) {
            providerEditorEditor.remove(KEY_PRIVACY_WATERMARK);
        } else {
            providerEditorEditor.putString(KEY_PRIVACY_WATERMARK, str);
        }
        providerEditorEditor.apply();
    }

    public static void setPrivacyWatermarkEditHistory(String str) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        if (str == null || str.isEmpty()) {
            providerEditorEditor.remove(KEY_PRIVACY_WATERMARK_EDIT_HISTORY);
        } else {
            providerEditorEditor.putString(KEY_PRIVACY_WATERMARK_EDIT_HISTORY, str);
        }
        providerEditorEditor.apply();
    }

    public static void setPrivacyWatermarkEnabled(boolean z) {
        DataRepository.dataItemGlobal().editor().putBoolean(KEY_PRIVACY_WATERMARK_ENABLED, z).apply();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedVideoLogFormat", type = 2)
    public static void setProVideoLog(boolean z) {
        DataRepository.dataItemGlobal().putBoolean(KEY_CAMERA_PRO_VIDEO_LOG_FROMAT, z);
    }

    public static void setRetainZoom(float f, int i) {
        DataRepository.dataItemRunning().getComponentRunningZoom().setComponentValue(i, Float.toString(f));
    }

    public static void setSelectZoomRatioByUser(int i, boolean z) {
        if (HardwareCapabilities.isSupportFrontZoomInCurrentModule(i)) {
            DataRepository.dataItemRunning().putBoolean("pref_select_zoom_ratio_by_user_key_" + i, z);
        }
    }

    public static void setShaderEffect(int i) {
        int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
        DataItemRunning dataItemRunning = DataRepository.dataItemRunning();
        ComponentRunningFilter componentRunningFilter = dataItemRunning.getComponentRunningFilter();
        componentRunningFilter.setComponentValue(currentMode, String.valueOf(i));
        if (currentMode == 180 || (currentMode == 169 && (o000Oo0.OooO00o.o000o0o0().o0oOOo() || o000Oo0.OooO00o.o000o0o0().o0ooOO()))) {
            dataItemRunning.getComponentRunningShine().setVideoShineForceOn(currentMode, i != 0);
        }
        Log.d(TAG, "setShaderEffect: getValue = " + componentRunningFilter.getComponentValue(currentMode), new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static void setSkinColor(String str) {
        if (CameraCapabilitiesUtil.isSupportSkinColor(Camera2DataContainer.getInstance().getCurrentCameraCapabilities())) {
            DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemConfig().editor();
            providerEditorEditor.putString(KEY_SKIN_COLOR_TYPE, str);
            providerEditorEditor.apply();
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static void setSpeechShutterStatus(boolean z) {
        if (DataRepository.dataItemRunning().getBoolean("pref_speech_shutter", false) != z) {
            DataRepository.dataItemRunning().putBoolean("pref_speech_shutter", z);
        }
    }

    public static void setSubtitleEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningSubtitle().setEnabled(i, z);
    }

    public static void setSuperEISEnabled(int i, boolean z) {
        if (!z) {
            DataRepository.dataItemRunning().getComponentRunningEisPro().setComponentValue(i, "off");
        }
        DataRepository.dataItemRunning().getComponentRunningSuperEIS().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public static void setSuperNightOn(boolean z) {
        DataRepository.dataItemRunning().putBoolean(KEY_CAMERA_SUPER_NIGHT, z);
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static void setSuspendShutterBack(int i) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putInt(KEY_SUSPEND_SHUTTER_BACK, i);
        providerEditorEditor.apply();
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static void setSuspendShutterOn(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        if (providerEditorEditor != null) {
            providerEditorEditor.putBoolean(KEY_SUSPEND_SHUTTER_BUTTON, z).apply();
        }
    }

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static void setSuspendShutterPosition(String str) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putString(KEY_SUSPEND_SHUTTER_POSITION, str);
        providerEditorEditor.apply();
    }

    public static void setSuspendShutterSnapRegion(String str) {
        DataRepository.dataItemRunning().setSuspendShutterSnapRegion(str);
    }

    public static void setTimerBurstEnable(boolean z) {
        DataRepository.dataItemRunning().putBoolean(KEY_CAMERA_TIMER_BURST, z);
    }

    public static void setTimerBurstInterval(int i) {
        DataRepository.dataItemRunning().putInt(KEY_CAMERA_TIMER_BURST_INTERVAL, i);
    }

    public static void setTimerBurstTotalCount(int i) {
        DataRepository.dataItemRunning().putInt(KEY_CAMERA_TIMER_BURST_TOTAL_COUNT, i);
    }

    public static void setTimerBurstViewX(String str, float f) {
        DataRepository.dataItemRunning().putFloat("pref_camera_timer_burst_type_" + str, f);
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void setTrackFocusOn(boolean z, int i) {
        DataRepository.dataItemConfig().getComponentConfigTrackFocus().setTrackFocusOn(z, i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraPixelSelfie", type = 0)
    public static void setUltraPixelSelf(boolean z) {
        DataRepository.dataItemGlobal().putBoolean(DataItemGlobal.DATA_ULTRA_PIXEL_SELF, z);
    }

    public static void setUltraWideConfig(int i, boolean z) {
        DataRepository.dataItemConfig().getComponentConfigUltraWide().setComponentValue(i, z ? "ON" : "OFF");
    }

    public static void setVideoBokehColorRetentionMode(int i) {
        DataRepository.dataItemRunning().putInt(KEY_VIDEO_BOKEH_COLOR_RETENTION_MODE, i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehColorRetention", type = 2)
    public static void setVideoBokehRatio(String str, int i) {
        DataRepository.dataItemRunning().putInt(BeautyConstant.wrappedSettingKey(str), i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoMasterFilter", type = 2)
    public static void setVideoMasterFilter(int i) {
        int currentMode = DataRepository.dataItemGlobal().getCurrentMode();
        ComponentRunningMasterFilter componentRunningMasterFilter = DataRepository.dataItemRunning().getComponentRunningMasterFilter();
        if (componentRunningMasterFilter.isEmpty()) {
            return;
        }
        Log.d(TAG, "setVideoMasterFilter: mode = " + currentMode + ", value = " + i, new Object[0]);
        componentRunningMasterFilter.setComponentValue(currentMode, String.valueOf(i));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterEnabled(int i, boolean z) {
        DataRepository.dataItemRunning().getComponentRunningVideoPrompter().setEnabled(i, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterLocation(Rect rect) {
        if (rect != null) {
            DataRepository.dataItemGlobal().putString(KEY_VIDEO_PROMPTER_LOCATION, rect.flattenToString());
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterTextSize(int i) {
        DataRepository.dataItemRunning().putInt(KEY_VIDEO_PROMPTER_TEXT_SIZE, i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterTextSizeLevel(int i) {
        DataRepository.dataItemRunning().putInt(KEY_VIDEO_PROMPTER_TEXT_SIZE_LEVEL, i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterTextSpeed(int i) {
        DataRepository.dataItemRunning().putInt(KEY_VIDEO_PROMPTER_TEXT_SPEED, i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static void setVideoPrompterTextSpeedLevel(int i) {
        DataRepository.dataItemRunning().putInt(KEY_VIDEO_PROMPTER_TEXT_SPEED_LEVEL, i);
    }

    public static void setVideoQuality8KOff(int i) {
        if (isVideoQuality8KOpen(i)) {
            DataRepository.dataItemConfig().getComponentConfigVideoQuality().reset(i);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoSky", type = 0)
    public static void setVideoSkyResourceVersion(String str) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putString(KEY_VIDEO_SKY_RESOURCE_VERSION, str);
        providerEditorEditor.apply();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0027  */
    /* JADX WARN: Code duplicated, block: B:23:0x002a  */
    public static void setVolumeCameraFunction(int i, String str) {
        if (i == 0 || i == 163 || i == 167) {
            i = 163;
        } else if (i == 217) {
            i = 211;
        } else if (i == 188) {
            i = 163;
        } else if (i == 189 || i == 207 || i == 208 || i == 212 || i == 213) {
            i = 211;
        }
        DataRepository.dataItemGlobal().putString(KEY_VOLUME_CAMERA_FUNCTION + i, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraWideLDC", type = 0)
    private static boolean shouldBackUltraWideLDCBeVisibleInMode(int i) {
        boolean zO0O0o0 = o000Oo0.OooO00o.o000o0o0().o0O0o0();
        if (i != 163 && i != 167) {
            if (i == 173) {
                return isSuperNightUWOpen(i) && zO0O0o0;
            }
            if (i == 175) {
                return zO0O0o0 && HardwareCapabilities.isUltraPixelSupportedByUltraWide();
            }
            if (i != 186) {
                return false;
            }
        }
        return zO0O0o0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static boolean shouldEnableSpeechShutter(int i) {
        if (i != 210) {
            return isSpeechShutterOpen();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontUltraWideLDC", type = 0)
    public static boolean shouldFrontUltraWideLDCBeVisibleInMode(int i) {
        boolean zO00oo0O0 = o000Oo0.OooO00o.o000o0o0().o00oo0O0();
        if (i != 163) {
            return i == 173 && isSuperNightUWOpen(i) && zO00oo0O0;
        }
        return zO00oo0O0;
    }

    @JacocoIgnore(ignore = false, key = "isSupportNormalWideLDC", type = 0)
    public static boolean shouldNormalWideLDCBeVisibleInMode(int i) {
        if (i == 163 || i == 167) {
            return o000Oo0.OooO00o.o000o0o0().o0O0000o();
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportLensDirtyDetect", type = 2)
    public static boolean shouldShowLensDirtyDetectHintByTimes() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(DataRepository.dataNormalItemConfig().getLong(KEY_LENS_DIRTY_DETECT_DATE, jCurrentTimeMillis));
        return (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5) && DataRepository.dataNormalItemConfig().getInt(KEY_LENS_DIRTY_DETECT_TIMES, 0) >= 3) ? false : true;
    }

    public static boolean shouldUltraWideLDCBeVisibleInMode(int i) {
        if (o000Oo0.OooO00o.o000o0o0().o00O0ooo()) {
            return false;
        }
        return isBackCamera() ? shouldBackUltraWideLDCBeVisibleInMode(i) : shouldFrontUltraWideLDCBeVisibleInMode(i);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static boolean showVideoPrompterEditExitDialogIfNeeded() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_PROMPTER_EDIT_EXIT_DIALOG_SHOWN, true);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoPrompter", type = 0)
    public static boolean showVideoPrompterEditTipDialogIfNeeded() {
        return DataRepository.dataItemGlobal().getBoolean(KEY_VIDEO_PROMPTER_EDIT_TIP_DIALOG_SHOWN, true);
    }

    public static void switchOffUltraPixel() {
        DataRepository.dataItemRunning().getComponentUltraPixel().switchOff();
    }

    public static void switchOnUltraPixel(@ComponentRunningUltraPixel.UltraPixelSupport String str) {
        DataRepository.dataItemRunning().getComponentUltraPixel().switchOn(str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehAdjustPro", type = 2)
    public static void switchVideoBokehPro(boolean z) {
        String str = isFrontCamera() ? "front" : "back";
        DataRepository.dataItemRunning().putBoolean(KEY_VIDEO_BOKEH_PRO_SWITCH + str, z);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBeautyItem", type = 0)
    public static void switchVideoItemBeauty(boolean z) {
        DataRepository.dataItemRunning().putBoolean(KEY_VIDEO_ITEM_BEAUTY_SWITCH, z);
    }

    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public static void updateAutoDownloadFeaturePreference(boolean z) {
        DataRepository.dataItemGlobal().editor().putBoolean(KEY_FEATURE_AUTO_DOWNLOAD, z).apply();
    }

    public static long updateOpenCameraFailTimes() {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        long j = DataRepository.dataItemGlobal().getLong(KEY_OPEN_CAMERA_FAIL, 0L) + 1;
        providerEditorEditor.putLong(KEY_OPEN_CAMERA_FAIL, j);
        providerEditorEditor.apply();
        return j;
    }

    public static void updateRecordLocationPreference(boolean z) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemGlobal().editor();
        providerEditorEditor.putBoolean(KEY_RECORD_LOCATION, z);
        providerEditorEditor.apply();
    }

    @JacocoForceIgnore
    public static void upgradeGlobalPreferences(DataItemGlobal dataItemGlobal) {
        int appCurrentVersion = getAppCurrentVersion();
        int i = dataItemGlobal.getInt(KEY_VERSION, appCurrentVersion);
        if (i != appCurrentVersion) {
            Log.d(TAG, "upgradeGlobalPreferences version is " + i + ", currentVersion is " + appCurrentVersion, new Object[0]);
            dataItemGlobal.editor().clear().apply();
            int[] iArr = {0, 1};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                DataProvider dataProviderProvider = DataRepository.provider();
                dataProviderProvider.dataConfig(0, i3).editor().clear().apply();
                dataProviderProvider.dataConfig(1, i3).editor().clear().apply();
            }
            dataItemGlobal.editor().putInt(KEY_VERSION, appCurrentVersion).putString(KEY_DEVICE_NAME, o000Oo0.OooO00o.o000o0o0().o000oOoO()).apply();
            if (i == 1) {
                deleteObsoletePreferences();
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public static boolean videoSatCameraSupportTargetVideoQuality(int i, String str) {
        int videoSATCameraId;
        if (i != 162 || !DataRepository.dataItemGlobal().isNormalIntent() || !o000Oo0.OooO00o.o000o0o0().o0OoO0oo() || (videoSATCameraId = Camera2DataContainer.getInstance().getVideoSATCameraId()) == -1 || !isSettingsVideoSATEnable() || isAiEnhancedVideoEnabled(i) || DataRepository.dataItemConfig().getComponentConfigHDR10().isActualOn() || DataRepository.dataItemConfig().getComponentConfigHDR10PRO().isActualOn() || DataRepository.dataItemConfig().getComponentConfigTrueColour().isActualOn()) {
            return false;
        }
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(videoSATCameraId);
        if (CameraCapabilitiesUtil.supportVideoSatQualityTag(capabilities)) {
            return (ComponentConfigVideoQuality.getMappedVideoQualityFlag(str, isVhdrOn(capabilities, i)) & CameraCapabilitiesUtil.getVideoSatSupportedQualities(capabilities)) != 0;
        }
        return "5".equals(str) || "6".equals(str);
    }

    public static void writeExposure(int i) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemConfig().editor();
        providerEditorEditor.putString(KEY_EXPOSURE, Integer.toString(i));
        providerEditorEditor.apply();
    }

    public static void writeFNumber(String str) {
        DataRepository.dataItemRunning().getComponentRunningFNumber().setComponentValue(160, str);
    }

    public static void writeTargetZoom(float f) {
        DataProvider.ProviderEditor providerEditorEditor = DataRepository.dataItemConfig().editor();
        providerEditorEditor.putFloat(KEY_TARGET_ZOOM, f);
        providerEditorEditor.apply();
    }

    public static String getCustomWatermark(String str) {
        return DataRepository.dataItemGlobal().getString(KEY_CUSTOM_WATERMARK, str);
    }

    @JacocoForceIgnore
    public static float getPreviewAspectRatio(float f, CameraCapabilities cameraCapabilities) {
        if ((ModuleManager.isSquareModule() || ModuleManager.isProPhotoModule()) && CameraCapabilitiesUtil.isSupportedRealSquare(cameraCapabilities) && f == 1.0f) {
            return 1.0f;
        }
        if (Display.getDisplayRatio().equals("unknown") && Math.abs(f - 1.1273487f) < 0.02d) {
            return 1.1273487f;
        }
        double d = f;
        double d2 = d - 1.7777777777777777d;
        if (Math.abs(d - 1.3333333333333333d) <= Math.abs(d2)) {
            return 1.3333334f;
        }
        double d3 = d - 2.2777777777777777d;
        if (Math.abs(d3) > Math.abs(d - 2.3333333333333335d)) {
            return 2.3333333f;
        }
        double d4 = d - 2.2222222222222223d;
        if (Math.abs(d4) > Math.abs(d3)) {
            return 2.2777777f;
        }
        double d5 = d - 2.1666666666666665d;
        if (Math.abs(d5) > Math.abs(d4)) {
            return 2.2222223f;
        }
        double d6 = d - 2.0d;
        if (Math.abs(d6) > Math.abs(d5)) {
            return 2.1666667f;
        }
        if (Math.abs(d2) > Math.abs(d6)) {
            return 2.0f;
        }
        if (Math.abs(d - 2.0833333333333335d) < Math.abs(d2)) {
            return 2.0833333f;
        }
        double dAbs = Math.abs(d - 1.6d);
        double d7 = d - 1.6666666666666667d;
        if (dAbs < Math.abs(d7)) {
            return 1.6f;
        }
        return Math.abs(d7) < Math.abs(d2) ? 1.6666666f : 1.7777778f;
    }

    @JacocoForceIgnore
    public static float getResourceFloat(Context context, int i, float f) {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i, typedValue, true);
            return typedValue.getFloat();
        } catch (Exception unused) {
            Log.e(TAG, "Missing resource " + Integer.toHexString(i), new Object[0]);
            return f;
        }
    }

    public static boolean is4K120FpsOn(int i) {
        return TextUtils.equals(DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i), ComponentConfigVideoQuality.QUALITY_4K_120FPS);
    }

    public static boolean isAIWatermarkOn(int i) {
        return DataRepository.dataItemRunning().getComponentRunningAIWatermark().getAIWatermarkEnable(i);
    }

    public static boolean isVideoQuality8KOpen(int i) {
        if (i == 172) {
            return false;
        }
        String componentValue = DataRepository.dataItemConfig().getComponentConfigVideoQuality().getComponentValue(i);
        return TextUtils.equals(componentValue, "3001") || TextUtils.equals(componentValue, ComponentConfigVideoQuality.QUALITY_8K_24FPS);
    }

    public static void setVideoBokehRatio(float f) {
        DataRepository.dataItemRunning().putFloat(KEY_VIDEO_BOKEH_ADJUST, f);
    }

    public static int getFaceBeautyRatio(String str, BeautyJsonData.BeautyData beautyData) {
        return DataRepository.dataItemConfig().getInt(BeautyConstant.wrappedSettingKey(str), BeautyConstant.getDefaultValueByKey(str, beautyData));
    }

    public static int getPreferVideoQuality(String str, int i, int i2) {
        return dealVideoQuality(DataRepository.dataItemConfig().getComponentConfigVideoQuality().getPreferComponentValue(i2, str), i, i2);
    }

    public static float getVideoBokehRatio() {
        return DataRepository.dataItemRunning().getFloat(KEY_VIDEO_BOKEH_ADJUST, 0.0f);
    }

    public static boolean isSupportCvWatermark(int i) {
        return CVWatermark.getInstance().isSupport(i);
    }

    public static boolean isVhdrOn(int i) {
        if (i != 162) {
            return false;
        }
        ComponentConfigHdr componentHdr = DataRepository.dataItemConfig().getComponentHdr();
        Log.d(TAG, "isVhdrOn: componentConfigHdr " + componentHdr, new Object[0]);
        if (componentHdr != null && !componentHdr.isEmpty()) {
            return "normal".equals(componentHdr.getComponentValue(i));
        }
        Log.d(TAG, "isVhdrOn: hdr component not init or empty", new Object[0]);
        return false;
    }

    public static boolean isZoomByCameraSwitchingSupported(int i) {
        if (i == 166 || i == 167) {
            return true;
        }
        if (i != 175) {
            return i == 176 || i == 180;
        }
        return o000Oo0.OooO00o.o000o0o0().o0O00O0() && !isSRTo108mModeOn() && HardwareCapabilities.isUltraPixelSupportedByUltraTele() && !HardwareCapabilities.isUltraPixelSupportedByUltraWide();
    }

    @JacocoForceIgnore
    public static int getCameraId(int i) {
        return Camera2DataContainer.getInstance().getActualOpenCameraId(DataRepository.dataItemGlobal().getCurrentCameraId(), i);
    }

    private static void initBeautyValues(BeautyValues beautyValues, ComponentRunningShine componentRunningShine, CameraCapabilities cameraCapabilities) {
        int currentMode = componentRunningShine.getCurrentMode();
        BeautyJsonData.BeautyData halJsonBeautyData = componentRunningShine.getHalJsonBeautyData();
        switch (CameraCapabilitiesUtil.getBeautyVersion(cameraCapabilities)) {
            case 1:
                if (componentRunningShine.supportBeautyLevel()) {
                    beautyValues.mBeautyLevel = getFaceBeautifyLevel();
                }
                if (!beautyValues.isBeautyLevelOn()) {
                    return;
                }
                break;
            case 2:
                if (componentRunningShine.supportBeautyLevel()) {
                    beautyValues.mBeautyLevel = getFaceBeautifyLevel();
                }
                if (!beautyValues.isBeautyLevelOn()) {
                    return;
                }
                break;
            case 3:
            default:
                if (CameraCapabilitiesUtil.isSmoothDependBeautyVersion(cameraCapabilities)) {
                    if (componentRunningShine.supportSmoothLevel()) {
                        beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                    }
                    if (componentRunningShine.supportBeautyMakeUp()) {
                        beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                    }
                }
                break;
            case 4:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                }
                if (componentRunningShine.supportBeautyMakeUp()) {
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                }
                break;
            case 5:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                }
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.FEMALE_MODE)) {
                    beautyValues.mBeautyWhiten = getFaceBeautyRatio("pref_beautify_whiten_ratio_key");
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                    beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key");
                }
                if (isUseNewBeautyMode(ComponentConfigBeautyMode.MALE_MODE)) {
                    beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key");
                }
                break;
            case 6:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                }
                if (isFrontCamera() && currentMode == 163) {
                    beautyValues.mBeautyWhiten = getFaceBeautyRatio("pref_beautify_whiten_ratio_key");
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                    beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key");
                }
                break;
            case 7:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                }
                if (currentMode == 163 && isFrontCamera()) {
                    beautyValues.mBeautyWhiten = getFaceBeautyRatio("pref_beautify_whiten_ratio_key");
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                    beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key");
                    beautyValues.mBeautyJaw = getFaceBeautyRatio("pref_beautify_jaw");
                    beautyValues.mBeautyTemple = getFaceBeautyRatio("pref_beautify_temple");
                    beautyValues.mBeautyHeadNarrow = getFaceBeautyRatio("pref_beautify_down_head_narrow");
                    beautyValues.mBeautyCheekBone = getFaceBeautyRatio("pref_beautify_cheekbone");
                    beautyValues.mBeautyNoseTip = getFaceBeautyRatio("pref_beautify_nose_tip");
                }
                initPortraitBeautyItem(halJsonBeautyData, beautyValues, componentRunningShine);
                break;
            case 8:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key", halJsonBeautyData);
                }
                if (currentMode == 163 && isFrontCamera()) {
                    beautyValues.mBeautyWhiten = getFaceBeautyRatio("pref_beautify_whiten_ratio_key", halJsonBeautyData);
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key", halJsonBeautyData);
                    beautyValues.mBeautySolid = getFaceBeautyRatio("pref_beautify_solid_ratio_key", halJsonBeautyData);
                    beautyValues.mBeautyJaw = getFaceBeautyRatio("pref_beautify_jaw", halJsonBeautyData);
                    beautyValues.mBeautyTemple = getFaceBeautyRatio("pref_beautify_temple", halJsonBeautyData);
                    beautyValues.mBeautyHeadNarrow = getFaceBeautyRatio("pref_beautify_down_head_narrow", halJsonBeautyData);
                    beautyValues.mBeautyCheekBone = getFaceBeautyRatio("pref_beautify_cheekbone", halJsonBeautyData);
                    beautyValues.mBeautyNoseTip = getFaceBeautyRatio("pref_beautify_nose_tip", halJsonBeautyData);
                    beautyValues.mBeautyHairPuffy = getFaceBeautyRatio("pref_beautify_hair_puffy_key", halJsonBeautyData);
                }
                initPortraitBeautyItem(halJsonBeautyData, beautyValues, componentRunningShine);
                initVideoBeautyItem(halJsonBeautyData, beautyValues, componentRunningShine);
                break;
            case 9:
                if (componentRunningShine.supportSmoothLevel()) {
                    beautyValues.mBeautySkinSmooth = getFaceBeautyRatio("pref_beautify_skin_smooth_ratio_key");
                }
                if (componentRunningShine.supportBeautyMakeUp()) {
                    beautyValues.mBeautyMakeup = getFaceBeautyRatio("pref_beautify_makeup_ratio_key");
                }
                break;
        }
        if (CameraCapabilitiesUtil.isLegacyBeautyVersion(cameraCapabilities)) {
            if (componentRunningShine.supportBeautyModel()) {
                initBeautyComponentLegacy(beautyValues);
                return;
            }
            return;
        }
        if (componentRunningShine.supportBeautyModel()) {
            initBeautyComponentModel(beautyValues, halJsonBeautyData);
        }
        if (componentRunningShine.supportBeautyBody()) {
            initBeautyComponentBody(beautyValues);
        }
        if (componentRunningShine.supportBeautyMiLive()) {
            initBeautyComponentMiLive(beautyValues, halJsonBeautyData);
        }
        if (componentRunningShine.supportFrontNightBeauty()) {
            initBeautyComponentFrontSuperNight(beautyValues, halJsonBeautyData);
        }
    }

    public static SettingUiState getVideoDynamicFpsSettingUiState(int i, boolean z) {
        return getVideoDynamicFpsSettingUiState(i, z, -1);
    }
}
