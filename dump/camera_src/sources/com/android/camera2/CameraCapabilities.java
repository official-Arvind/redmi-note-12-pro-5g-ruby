package com.android.camera2;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.hardware.camera2.params.ReprocessFormatsMap;
import android.hardware.camera2.params.StreamConfiguration;
import android.hardware.camera2.params.StreamConfigurationDuration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import com.android.camera.CameraAppImpl;
import com.android.camera.CameraSettings;
import com.android.camera.CameraSize;
import com.android.camera.R;
import com.android.camera.Util;
import com.android.camera.constant.BeautyConstant;
import com.android.camera.data.data.config.ComponentConfigVideoQuality;
import com.android.camera.hdr10.HDR10Characteristics;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogUtil;
import com.android.camera.trackfocus.TrackFocusCharacteristicsTag;
import com.android.camera.trackfocus.TrackFocusRequestTag;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.vendortag.CameraCharacteristicsVendorTags;
import com.android.camera2.vendortag.CaptureRequestVendorTags;
import com.android.camera2.vendortag.CaptureResultVendorTags;
import com.android.camera2.vendortag.VendorTag;
import com.android.camera2.vendortag.VendorTagHelper;
import com.android.camera2.vendortag.struct.BinningSrData;
import com.android.camera2.vendortag.struct.FakeSatStreamConfiguration;
import com.android.camera2.vendortag.struct.SatFusionCalibrationData;
import com.android.camera2.vendortag.struct.SatZoomSplineData;
import com.android.camera2.vendortag.struct.SlowMotionVideoConfiguration;
import com.xiaomi.compat.camera2.CameraCharacteristicsCompat;
import com.xiaomi.compat.camera2.CameraConstructCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
public class CameraCapabilities {
    public static final int CAMERA_ILLEGALSTATE_EXCEPTION = 256;
    private static final boolean DEBUG = false;
    public static final int DEFAULT_BINNING_FACTOR = 3;
    private static final float DEFAULT_VIEW_ANGLE = 51.5f;
    public static final int END_OF_STREAM_TYPE_PREVIEW = 1;
    public static final int END_OF_STREAM_TYPE_VIDEO = 0;
    public static final int HAL_PIXEL_FORMAT_BLOB = 33;
    public static final int HAL_PIXEL_FORMAT_IMPLEMENTATION_DEFINED = 34;
    public static final int HAL_PIXEL_FORMAT_YCbCr_420_888 = 35;
    private static final int INDEX_16X9 = 1;
    private static final int INDEX_4X3 = 0;
    private static final int INDEX_FULL = 2;
    private static final int INDEX_FULL_EXTRA = 3;
    public static final int SESSION_OPERATION_MODE_AI_VIDEO_ENHANCED = 32809;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_DUAL_BOKEH = 36864;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_HD = 36868;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_MANUAL = 36872;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_MANUAL_G7 = 36870;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_MANUAL_ULTRA_PIXEL = 36871;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_NORMAL = 36869;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_QCFA = 36865;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_SAT = 36866;
    public static final int SESSION_OPERATION_MODE_ALGO_UP_SINGLE_BOKEH = 36867;
    public static final int SESSION_OPERATION_MODE_AMBILIGHT = 37632;
    public static final int SESSION_OPERATION_MODE_AUTO_ZOOM = 33012;
    public static final int SESSION_OPERATION_MODE_CLONE_MODE = 33016;
    public static final int SESSION_OPERATION_MODE_COSMETIC_MIRROR = 36874;
    public static final int SESSION_OPERATION_MODE_DOLLY_ZOOM = 32782;
    public static final int SESSION_OPERATION_MODE_DUAL_VIDEO = 32784;
    public static final int SESSION_OPERATION_MODE_FOVC = 61456;
    public static final int SESSION_OPERATION_MODE_FRONT_PORTRAIT = 33009;
    public static final int SESSION_OPERATION_MODE_FUN_LOW_FPS = 36880;
    public static final int SESSION_OPERATION_MODE_HDR10 = 32804;
    public static final int SESSION_OPERATION_MODE_HFR_120 = 32888;
    public static final int SESSION_OPERATION_MODE_HIGH_SPEED = 1;
    public static final int SESSION_OPERATION_MODE_HSR_60 = 32828;
    public static final int SESSION_OPERATION_MODE_MANUAL = 32771;
    public static final int SESSION_OPERATION_MODE_MCTF = 32816;
    public static final int SESSION_OPERATION_MODE_MIMOJI = 32779;
    public static final int SESSION_OPERATION_MODE_MIUI_BACK = 32769;
    public static final int SESSION_OPERATION_MODE_MIUI_FRONT = 32773;
    public static final int SESSION_OPERATION_MODE_MI_LIVE = 32780;
    public static final int SESSION_OPERATION_MODE_NORMAL = 0;
    public static final int SESSION_OPERATION_MODE_NORMAL_ULTRA_PIXEL_PHOTOGRAPHY = 33011;
    public static final int SESSION_OPERATION_MODE_PANORMA = 32776;
    public static final int SESSION_OPERATION_MODE_PORTRAIT = 32770;
    public static final int SESSION_OPERATION_MODE_PROFESSIONAL_ULTRA_PIXEL_PHOTOGRAPHY = 33013;
    public static final int SESSION_OPERATION_MODE_QCFA = 32775;
    public static final int SESSION_OPERATION_MODE_SUPER_NIGHT = 32778;
    public static final int SESSION_OPERATION_MODE_ULTRA_PIXEL_SELF = 36873;
    public static final int SESSION_OPERATION_MODE_VIDEO = 32772;
    public static final int SESSION_OPERATION_MODE_VIDEO_BEAUTY = 32777;
    public static final int SESSION_OPERATION_MODE_VIDEO_BEAUTY_WITH_PREVIEW_EIS = 32793;
    public static final int SESSION_OPERATION_MODE_VIDEO_BOKEH_MTK_BACK = 32786;
    public static final int SESSION_OPERATION_MODE_VIDEO_EIS_8K = 32797;
    public static final int SESSION_OPERATION_MODE_VIDEO_HDR = 61442;
    public static final int SESSION_OPERATION_MODE_VIDEO_SUPEREIS = 32781;
    public static final int SESSION_OPERATION_MODE_VIDEO_SUPEREISPRO = 32783;
    public static final int SESSION_OPERATION_MODE_VIDEO_SUPER_NIGHT = 32817;
    public static final int SESSION_OPERATION_MODE_VV = 32780;
    private static final List<VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>>> STREAM_CONFIGURATIONS_VENDOR_KEYS = new ArrayList<VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>>>(3) { // from class: com.android.camera2.CameraCapabilities.1
        {
            add(CameraCharacteristicsVendorTags.QCFA_STREAM_CONFIGURATIONS);
            add(CameraCharacteristicsVendorTags.SCALER_AVAILABLE_LIMIT_STREAM_CONFIGURATIONS);
            add(CameraCharacteristicsVendorTags.SCALER_AVAILABLE_SR_STREAM_CONFIGURATIONS);
        }
    };
    private static final String TAG = "CameraCapabilities";
    public static final int TUNING_BUFFER_FORMAT_RAW = 2;
    public static final int TUNING_BUFFER_FORMAT_YUV = 1;
    public static final int ULTRA_PIXEL_REAR_100M_INDEX = 5;
    public static final int ULTRA_PIXEL_REAR_108M_INDEX = 3;
    public static final int ULTRA_PIXEL_REAR_48M_INDEX = 1;
    public static final int ULTRA_PIXEL_REAR_50M_INDEX = 4;
    public static final int ULTRA_PIXEL_REAR_64M_INDEX = 2;
    public static final int ULTRA_PIXEL_REAR_XXX_INDEX = 6;
    public static final int XIAOMI_YUV_FORMAT_INVALID = -1;
    public static final int XIAOMI_YUV_FORMAT_NV12 = 1;
    public static final int XIAOMI_YUV_FORMAT_NV21 = 2;
    private int mBeautyAlgoType;
    private int mBeautyVersion;
    private final HashMap<String, List<CameraSize>> mCameraBufferMap;
    private final int mCameraId;
    private final HashSet<String> mCaptureRequestVendorKeys;
    private final CameraCharacteristics mCharacteristics;
    private int mDelayTimeFactor;
    private final long mDelayTimeMask;
    private Integer mFacing;
    private final int mFeatureMask;
    private final boolean mIsIncomplete;
    private int mOperatingMode;
    private final int mQuickShotNextCaptureMask;
    private Integer mSensorOrientation;
    private final HashSet<String> mSessionKeys;
    private int mSnapshotQuickViewStreamMask;
    private SparseArray<StreamConfigurationMap> mStreamConfigurationMap;
    private final int mSuperNightMask;
    private Boolean mSupportParallelCameraDevice;
    private Boolean mSupportedColorEnhance;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OperatingMode {
    }

    public CameraCapabilities(CameraCharacteristics cameraCharacteristics, int i) {
        this.mDelayTimeFactor = 100;
        if (cameraCharacteristics == null) {
            throw new IllegalArgumentException("Null CameraCharacteristics");
        }
        this.mCharacteristics = cameraCharacteristics;
        this.mCameraId = i;
        if (((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
            this.mCaptureRequestVendorKeys = new HashSet<>();
            this.mSessionKeys = new HashSet<>();
            this.mIsIncomplete = false;
        } else {
            this.mCaptureRequestVendorKeys = new HashSet<>();
            ArrayList allVendorKeys = CameraCharacteristicsCompat.getNativeCopy(cameraCharacteristics).getAllVendorKeys(CaptureRequest.Key.class);
            if (allVendorKeys != null) {
                Iterator it = allVendorKeys.iterator();
                while (it.hasNext()) {
                    this.mCaptureRequestVendorKeys.add(((CaptureRequest.Key) it.next()).getName());
                }
            }
            this.mSessionKeys = new HashSet<>();
            List<CaptureRequest.Key<?>> availableSessionKeys = this.mCharacteristics.getAvailableSessionKeys();
            if (availableSessionKeys != null) {
                Iterator<CaptureRequest.Key<?>> it2 = availableSessionKeys.iterator();
                while (it2.hasNext()) {
                    this.mSessionKeys.add(it2.next().getName());
                }
            }
            this.mIsIncomplete = this.mCaptureRequestVendorKeys.isEmpty();
        }
        this.mCameraBufferMap = new HashMap<>();
        int highQualityQuickShotSupportMask = getHighQualityQuickShotSupportMask();
        this.mFeatureMask = highQualityQuickShotSupportMask;
        long quickShotDelayTimeMask = getQuickShotDelayTimeMask();
        this.mDelayTimeMask = quickShotDelayTimeMask;
        Log.d(TAG, "HQQuickShot: mFeatureMask: " + highQualityQuickShotSupportMask + "   mDelayTimeMask: " + quickShotDelayTimeMask, new Object[0]);
        this.mDelayTimeFactor = getQuickShotDelayTimeFactor();
        StringBuilder sb = new StringBuilder();
        sb.append("QuickShot: mDelayTimeFactor: ");
        sb.append(this.mDelayTimeFactor);
        Log.d(TAG, sb.toString(), new Object[0]);
        int miviSuperNightSupportedMask = getMiviSuperNightSupportedMask();
        this.mSuperNightMask = miviSuperNightSupportedMask;
        Log.d(TAG, "MiviSuperNight: mSuperNightMask: " + miviSuperNightSupportedMask, new Object[0]);
        int supportQuickShotNextCaptureMask = getSupportQuickShotNextCaptureMask();
        this.mQuickShotNextCaptureMask = supportQuickShotNextCaptureMask;
        Log.d(TAG, "QuickShotNextCaptureMask: mQuickShotNextCaptureMask: " + supportQuickShotNextCaptureMask, new Object[0]);
        int beautyVersionData = getBeautyVersionData();
        this.mBeautyVersion = BeautyConstant.parseBeautyVersion(beautyVersionData);
        this.mBeautyAlgoType = BeautyConstant.parseBeautyAlgoType(beautyVersionData);
        Log.d(TAG, "getBeautyVersionData: " + beautyVersionData + " ,beautyVersion: " + this.mBeautyVersion + " ,beautyAlgo: " + this.mBeautyAlgoType, new Object[0]);
        if (this.mBeautyVersion < 0) {
            this.mBeautyVersion = o000Oo0.OooO00o.o000o0o0().o0O000Oo() ? 1 : 2;
        }
        this.mSnapshotQuickViewStreamMask = getSupportSnapshotQuickviewStreamMask();
        Log.d(TAG, "SnapshotQuickViewStreamMask: " + this.mSnapshotQuickViewStreamMask, new Object[0]);
    }

    private void addStreamConfigurationToList(List<StreamConfiguration> list, VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag) {
        if (vendorTag == null) {
            Log.w(TAG, "addStreamConfigurationToList: but the key is null!", new Object[0]);
            return;
        }
        StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (streamConfigurationArr == null) {
            Log.w(TAG, "addStreamConfigurationToList: " + vendorTag.getName() + "'s configurations is null!", new Object[0]);
            return;
        }
        list.addAll(Arrays.asList(streamConfigurationArr));
        Log.d(TAG, "addStreamConfigurationToList: " + vendorTag.getName() + ": size = " + streamConfigurationArr.length, new Object[0]);
    }

    private static boolean contains(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private static Size[] convertToSizes(int[] iArr) {
        Size[] sizeArr = null;
        if (iArr != null && iArr.length != 0) {
            int length = iArr.length;
            if (length % 2 != 0) {
                Log.d(TAG, "length must be odd", new Object[0]);
                return null;
            }
            sizeArr = new Size[length / 2];
            for (int i = 0; i < length - 1; i += 2) {
                sizeArr[i / 2] = new Size(iArr[i], iArr[i + 1]);
            }
        }
        return sizeArr;
    }

    @Deprecated
    private int getAiVideoColorCorrectionVersion() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_AI_ENHANCED_VIDEO;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag) : null;
        if (b == null) {
            return 0;
        }
        return b.byteValue();
    }

    private static int getAnchorFrameMaskBit(int i, int i2) {
        if (i != 0) {
            switch (i2) {
                case 100:
                    return 1;
                case 101:
                    return 2;
                case 102:
                    return 4;
                case 103:
                    return 8;
                default:
                    return 0;
            }
        }
        if (i2 == 201) {
            return 16;
        }
        switch (i2) {
            case 1:
                return 256;
            case 2:
                return 512;
            case 3:
                return 2048;
            case 4:
                return 4096;
            case 5:
                return 8192;
            case 6:
                return 16384;
            case 7:
                return 1024;
            case 8:
                return 65536;
            case 9:
                return 32768;
            case 10:
                return 131072;
            case 11:
                return 262144;
            case 12:
                return 4194304;
            default:
                return 0;
        }
    }

    private String getComponentConfigVideoQuality(String str) {
        str.hashCode();
        switch (str) {
            case "3001,24":
                return ComponentConfigVideoQuality.QUALITY_8K_24FPS;
            case "5":
                return "5";
            case "6":
                return "6";
            case "8":
                return "8";
            case "3001":
                return "3001";
            case "6,24":
                return ComponentConfigVideoQuality.QUALITY_1080P_24FPS;
            case "6,60":
                return ComponentConfigVideoQuality.QUALITY_1080P_60FPS;
            case "8,24":
                return ComponentConfigVideoQuality.QUALITY_4K_24FPS;
            case "8,60":
                return ComponentConfigVideoQuality.QUALITY_4K_60FPS;
            case "8,120":
                return ComponentConfigVideoQuality.QUALITY_4K_120FPS;
            default:
                Log.e(TAG, "getComponentConfigVideoQuality unknown quality: " + str, new Object[0]);
                return null;
        }
    }

    private byte getDngPostProcValue() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.DNG_POSTPROC_SUPPORTED;
        if (!isTagDefined(vendorTag.getName()) || (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) == null) {
            return (byte) 0;
        }
        return b.byteValue();
    }

    private List<MiHighSpeedVideoConfiguration> getExtraHighSpeedVideoConfiguration() {
        Integer num;
        int[] iArr;
        if (!isSupportExtraHighSpeedVideoConfiguration() || (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.EXTRA_HIGH_SPEED_VIDEO_NUMBER)) == null || num.intValue() <= 0 || (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.EXTRA_HIGH_SPEED_VIDEO_CONFIGURATIONS)) == null) {
            return null;
        }
        return MiHighSpeedVideoConfiguration.unmarshal(iArr, num.intValue());
    }

    private int getHighQualityQuickShotSupportMask() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.HIGH_QUALITY_QUICK_SHOT_SUPPORT_MASK;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private int[] getOptimalMasterBokeh1XSizes(int i) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag;
        if (i == 32) {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_MASTER_1X_RAW_SIZE;
        } else if (i != 35) {
            Log.w(TAG, "getOptimalMasterBokeh1XSizes: unsupported format: " + i, new Object[0]);
            vendorTag = null;
        } else {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_MASTER_1X_SIZE;
        }
        if (vendorTag != null && isTagDefined(vendorTag.getName())) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    private int[] getOptimalMasterBokehSizes(int i) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag;
        if (i == 32) {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_MASTER_RAW_SIZE;
        } else if (i != 35) {
            Log.w(TAG, "getOptimalMasterBokehSizes: unsupported format: " + i, new Object[0]);
            vendorTag = null;
        } else {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_MASTER_SIZE;
        }
        if (vendorTag != null && isTagDefined(vendorTag.getName())) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    private int[] getOptimalPictureBokehSizes(boolean z) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_PICTURE_SIZE;
        if (!isTagDefined(vendorTag.getName()) && !isTagDefined(CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_PICTURE_1X_SIZE.getName())) {
            return null;
        }
        if (!z || !isSupportBokehRole()) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        Log.d(TAG, "getOptimalPictureBokehSizes from 1x", new Object[0]);
        return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_PICTURE_1X_SIZE);
    }

    private int[] getOptimalSlaveBokeh1XSizes(int i) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag;
        if (i == 32) {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_SLAVE_1X_RAW_SIZE;
        } else if (i != 35) {
            Log.w(TAG, "getOptimalSlaveBokeh1XSizes: unsupported format: " + i, new Object[0]);
            vendorTag = null;
        } else {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_SLAVE_1X_SIZE;
        }
        if (vendorTag != null && isTagDefined(vendorTag.getName())) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    private int[] getOptimalSlaveBokehSizes(int i) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag;
        if (i == 32) {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_SLAVE_RAW_SIZE;
        } else if (i != 35) {
            Log.w(TAG, "getOptimalSlaveBokehSizes: unsupported format: " + i, new Object[0]);
            vendorTag = null;
        } else {
            vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_OPTIMAL_SLAVE_SIZE;
        }
        if (vendorTag != null && isTagDefined(vendorTag.getName())) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    private int getQuickShotDelayTimeFactor() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.QUICK_SHOT_DELAYTIME_FACTOR;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        } else {
            Log.d(TAG, "QuickShotDelayTimeFactor tag not defined", new Object[0]);
            num = null;
        }
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    private long getQuickShotDelayTimeMask() {
        Long l;
        VendorTag<CameraCharacteristics.Key<Long>> vendorTag = CameraCharacteristicsVendorTags.QUICK_SHOT_DELAYTIME;
        if (isTagDefined(vendorTag.getName())) {
            l = (Long) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        } else {
            Log.d(TAG, "QuickShotDelayTime tag not defined", new Object[0]);
            l = null;
        }
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    private SizeF getSensorSize() {
        if (isSupportedFovCrop()) {
            VendorTag<CameraCharacteristics.Key<SizeF>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_SENSOR_INFO_PHYSICAL_SIZE;
            if (isTagDefined(vendorTag.getName())) {
                return (SizeF) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
            }
        }
        return (SizeF) this.mCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
    }

    private SlowMotionVideoConfiguration[] getSlowMotionVideoConfiguration() {
        if (!isSupportSlowMotionVideoConfiguration()) {
            return null;
        }
        SlowMotionVideoConfiguration[] slowMotionVideoConfigurationArrUnmarshal = SlowMotionVideoConfiguration.unmarshal((int[]) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.SLOW_MOTION_VIDEO_CONFIGURATIONS));
        Log.d(TAG, "Slow motion configs: " + Arrays.deepToString(slowMotionVideoConfigurationArrUnmarshal), new Object[0]);
        return slowMotionVideoConfigurationArrUnmarshal;
    }

    private StreamConfigurationMap getStreamConfigurationMap(int i) {
        int i2;
        if (this.mStreamConfigurationMap == null) {
            this.mStreamConfigurationMap = new SparseArray<>(5);
        }
        if (this.mStreamConfigurationMap.get(i) == null) {
            List<StreamConfiguration> streamConfigurations = getStreamConfigurations(i);
            if (streamConfigurations.size() == 0) {
                this.mStreamConfigurationMap.put(i, (StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP));
                i2 = i;
            } else {
                i2 = i;
                this.mStreamConfigurationMap.put(i2, CameraConstructCompat.getStreamConfigurationMap((StreamConfiguration[]) streamConfigurations.toArray(new StreamConfiguration[0]), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.SCALER_AVAILABLE_MIN_FRAME_DURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.SCALER_AVAILABLE_STALL_DURATIONS), (StreamConfiguration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DEPTH_STREAM_CONFIGURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DEPTH_MIN_FRAME_DURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DEPTH_STALL_DURATIONS), (StreamConfiguration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DYNAMIC_DEPTH_STREAM_CONFIGURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DYNAMIC_DEPTH_MIN_FRAME_DURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.DEPTH_AVAILABLE_DYNAMIC_DEPTH_STALL_DURATIONS), (StreamConfiguration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.HEIC_AVAILABLE_HEIC_STREAM_CONFIGURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.HEIC_AVAILABLE_HEIC_MIN_FRAME_DURATIONS), (StreamConfigurationDuration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.HEIC_AVAILABLE_HEIC_STALL_DURATIONS), (HighSpeedVideoConfiguration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.CONTROL_AVAILABLE_HIGH_SPEED_VIDEO_CONFIGURATIONS), (ReprocessFormatsMap) this.mCharacteristics.get(CameraCharacteristicsCompat.SCALER_AVAILABLE_INPUT_OUTPUT_FORMATS_MAP), true));
            }
        } else {
            i2 = i;
        }
        return this.mStreamConfigurationMap.get(i2);
    }

    private List<StreamConfiguration> getStreamConfigurations(int i) {
        ArrayList arrayList = new ArrayList();
        VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag = CameraCharacteristicsVendorTags.SCALER_AVAILABLE_LIMIT_STREAM_CONFIGURATIONS;
        boolean zIsTagDefined = isTagDefined(vendorTag.getName());
        VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag2 = CameraCharacteristicsVendorTags.SCALER_AVAILABLE_SR_STREAM_CONFIGURATIONS;
        boolean zIsTagDefined2 = isTagDefined(vendorTag2.getName());
        VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag3 = CameraCharacteristicsVendorTags.QCFA_STREAM_CONFIGURATIONS;
        boolean zIsTagDefined3 = isTagDefined(vendorTag3.getName());
        if (zIsTagDefined2 && isUltraPixelPhotographyMode(i)) {
            addStreamConfigurationToList(arrayList, vendorTag2);
            return arrayList;
        }
        if (!isSupportedQcfa() || !zIsTagDefined3 || (!isQcfaMode(i) && zIsTagDefined && !isUltraPixelPhotographyMode(i))) {
            if (zIsTagDefined) {
                addStreamConfigurationToList(arrayList, vendorTag);
            }
            if (arrayList.size() == 0) {
                addStreamConfigurationToList(arrayList, MiCameraCompat.getDefaultSteamConfigurationsTag());
            }
            return arrayList;
        }
        if (i != 36867) {
            addStreamConfigurationToList(arrayList, vendorTag3);
        }
        if (zIsTagDefined) {
            addStreamConfigurationToList(arrayList, vendorTag);
        } else {
            addStreamConfigurationToList(arrayList, CameraCharacteristicsVendorTags.SCALER_AVAILABLE_STREAM_CONFIGURATIONS);
        }
        return arrayList;
    }

    private int getSupportSnapshotQuickviewStreamMask() {
        Integer num;
        if (isDefinedSnapshotQuickviewStreamMask() && (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.SUPPORT_SNAPSHOT_QUICKVIEW_STREAM_MASK)) != null) {
            return num.intValue();
        }
        return 0;
    }

    private boolean isQcfaMode(int i) {
        return i == 32775 || i == 36865;
    }

    private boolean isSupportFallbackRoleId() {
        return isTagDefined(CaptureResultVendorTags.SAT_FALLBACKROLE.getName());
    }

    private boolean isSupportVideoBokehColorVersion() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_COLOR_BOKEH_VERSION;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && num.intValue() > 0;
    }

    private boolean isSupportedFovCrop() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_FOV_CROP;
        Boolean bool = isTagDefined(vendorTag.getName()) ? (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag) : null;
        return bool != null && bool.booleanValue();
    }

    private boolean isTrackFocusDefined() {
        return isTagDefined(TrackFocusCharacteristicsTag.SUPPORT_TRACK_FOCUS.getName());
    }

    private boolean isUltraPixelPhotographyMode(int i) {
        return i == 33011 || i == 36868 || i == 33013 || i == 36871 || i == 36873;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSupportedHeicOutputStreamSizes$1(List list, StreamConfiguration streamConfiguration) {
        list.add(new CameraSize(streamConfiguration.getSize()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isHeicSupported$0(int i) {
        return i == 1212500294;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isPortraitSupportMFNRAlgo$2(Integer num) {
        return Boolean.valueOf((num.intValue() & 8) != 0);
    }

    private Size matchBokehSize(String str, Size[] sizeArr) {
        str.hashCode();
        switch (str) {
            case "18.75x9":
            case "15x9":
            case "18x9":
            case "19x9":
            case "20x9":
            case "21x9":
            case "16x10":
            case "19.5x9":
            case "20.5x9":
                return sizeArr[2];
            case "4x3":
                return sizeArr[0];
            case "9x8":
                return sizeArr[3];
            case "16x9":
                return sizeArr[1];
            default:
                return null;
        }
    }

    private void outputSizeDebugLog(Size[] sizeArr) {
        if (android.util.Log.isLoggable("OUTPUT_SIZE", 2) && LogUtil.isDebugOsBuild()) {
            Log.d(TAG, "==================support output size list:=======================", new Object[0]);
            Log.d(TAG, Arrays.toString(sizeArr), new Object[0]);
        }
    }

    public List<CameraSize> convertToPictureSize(Size[] sizeArr) {
        ArrayList arrayList = new ArrayList();
        if (sizeArr != null) {
            for (Size size : sizeArr) {
                arrayList.add(new CameraSize(size.getWidth(), size.getHeight()));
            }
        }
        return arrayList;
    }

    public boolean disableRtStreamForSrExceptFistFrame() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.DISABLE_RT_STREAM;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        return num != null && num.intValue() == 2;
    }

    public boolean disableRtStreamForSrRequired() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.DISABLE_RT_STREAM;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            Log.d(TAG, "disableRtStreamForSrRequired : " + num, new Object[0]);
        } else {
            num = null;
        }
        return (num == null || num.intValue() == 0) ? false : true;
    }

    public int get8KMaxFpsSupported() {
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.SPECIAL_VIDEOSIZE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.w(TAG, "get8KMaxFpsSupported SPECIAL_VIDEOSIZE is not defined", new Object[0]);
            return 30;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (numArr == null) {
            Log.w(TAG, "get8KMaxFpsSupported.support is null", new Object[0]);
            return 30;
        }
        if (numArr.length % 4 != 0) {
            Log.e(TAG, "get8KMaxFpsSupported.support.length % 4 != 0", new Object[0]);
            return 30;
        }
        for (int i = 0; i < numArr.length; i += 4) {
            if (numArr[i].intValue() == 7680 && numArr[i + 1].intValue() == 4320) {
                return numArr[i + 2].intValue();
            }
        }
        return 30;
    }

    public Rect getActiveArraySize(boolean z) {
        if (z) {
            VendorTag<CameraCharacteristics.Key<Rect>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_ACTIVE_ARRAY_SIZE;
            if (isTagDefined(vendorTag.getName())) {
                return (Rect) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            }
        }
        if (isSupportedQcfa()) {
            VendorTag<CameraCharacteristics.Key<Rect>> vendorTag2 = CameraCharacteristicsVendorTags.QCFA_ACTIVE_ARRAY_SIZE;
            if (isTagDefined(vendorTag2.getName())) {
                return (Rect) VendorTagHelper.getValue(this.mCharacteristics, vendorTag2);
            }
        }
        if (isSupportedFovCrop()) {
            VendorTag<CameraCharacteristics.Key<Rect>> vendorTag3 = CameraCharacteristicsVendorTags.XIAOMI_ACTIVE_ARRAY_SIZE;
            if (isTagDefined(vendorTag3.getName())) {
                return (Rect) VendorTagHelper.getValue(this.mCharacteristics, vendorTag3);
            }
        }
        return (Rect) this.mCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
    }

    public int getAiColorCorrectionVersion(boolean z) {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_AI_COLOR_CORRECTION_VERSION;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag) : null;
        if (b != null) {
            return (z ? b.byteValue() : b.byteValue()) & 15;
        }
        return 0;
    }

    public int getAiShutterSupport() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_AISHUTTER_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "getAiShutterSupport not defined", new Object[0]);
            return 0;
        }
        Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        if (num != null) {
            return num.intValue();
        }
        Log.d(TAG, "getAiShutterSupport support is null", new Object[0]);
        return 0;
    }

    public int getAnchorFrameMask() {
        Integer num;
        if (!isSupportAnchorFrame()) {
            return 0;
        }
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.ANCHOR_FRAME_MASK;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public int getBeautyAlgoType() {
        return this.mBeautyAlgoType;
    }

    public int getBeautyVersion() {
        return this.mBeautyVersion;
    }

    public int getBeautyVersionData() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.BEAUTY_VERSION;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (b != null) {
            return b.byteValue();
        }
        return -1;
    }

    public int getBinningFactor() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.BINNING_FACTOR;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num == null || num.intValue() <= 0) {
            return 3;
        }
        return num.intValue();
    }

    public BinningSrData getBinningSrData() {
        VendorTag<CameraCharacteristics.Key<byte[]>> vendorTag = CameraCharacteristicsVendorTags.BINNING_SR_INFO;
        if (!isTagDefined(vendorTag.getName())) {
            return new BinningSrData();
        }
        byte[] bArr = (byte[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        return bArr == null ? new BinningSrData() : BinningSrData.parseData(bArr);
    }

    public CameraSize getBokeBufferSize() {
        int[] iArr;
        int i;
        int i2;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_BOKEH_DEPTH_BUFFER_Size;
        if (!isTagDefined(vendorTag.getName()) || (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) == null || iArr.length < 2 || (i = iArr[0]) <= 0 || (i2 = iArr[1]) <= 0) {
            return null;
        }
        return new CameraSize(i, i2);
    }

    public CameraSize getBokehPreviewSize(float f) {
        String str;
        Size[] sizeArrConvertToSizes = convertToSizes(getBokehPreviewSizes());
        if (sizeArrConvertToSizes != null && sizeArrConvertToSizes.length == 3) {
            Size sizeMatchBokehSize = matchBokehSize(f, sizeArrConvertToSizes);
            if (sizeMatchBokehSize != null) {
                return new CameraSize(sizeMatchBokehSize.getWidth(), sizeMatchBokehSize.getHeight());
            }
            Log.d(TAG, "not supported reduce preview size in portrait, ratio " + f, new Object[0]);
            return null;
        }
        Locale locale = Locale.ENGLISH;
        if (sizeArrConvertToSizes == null) {
            str = "got null bokeh preview size";
        } else {
            str = "got invalid bokeh preview size with length = " + sizeArrConvertToSizes.length;
        }
        Log.w(TAG, String.format(locale, str, new Object[0]), new Object[0]);
        return null;
    }

    public int[] getBokehPreviewSizes() {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_PREVIEW_SIZE;
        if (isTagDefined(vendorTag.getName())) {
            return (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    public byte[] getCameraCalibrationData() {
        VendorTag<CameraCharacteristics.Key<byte[]>> vendorTag = CameraCharacteristicsVendorTags.CAM_CALIBRATION_DATA;
        if (isTagDefined(vendorTag.getName())) {
            return (byte[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        }
        return null;
    }

    public CameraCharacteristics getCameraCharacteristics() {
        return this.mCharacteristics;
    }

    public int getCameraId() {
        return this.mCameraId;
    }

    public int getCameraRoleId() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.CAMERA_ROLE_ID;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public int[] getCameraRoleIds() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.CAMERA_ROLE_IDS;
        if (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && iArr.length > 0) {
            return iArr;
        }
        return null;
    }

    public HashSet<String> getCaptureRequestVendorKeys() {
        return this.mCaptureRequestVendorKeys;
    }

    public CameraSize getCustomManualPictureSize(int i) {
        StreamConfiguration[] streamConfigurationArr;
        VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag = CameraCharacteristicsVendorTags.SCALER_AVAILABLE_MANUAL_RAW_STREAM_CONFIGURATIONS;
        if (isTagDefined(vendorTag.getName()) && (streamConfigurationArr = (StreamConfiguration[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && streamConfigurationArr.length != 0) {
            for (StreamConfiguration streamConfiguration : streamConfigurationArr) {
                if (streamConfiguration.getFormat() == i) {
                    return new CameraSize(streamConfiguration.getSize());
                }
            }
        }
        return null;
    }

    public int getCvLensVersion() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_CV_LENS;
        if (isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() > 0) {
            return b.byteValue();
        }
        return 0;
    }

    public int getDualBokehVendorId() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.MI_DUAL_BOKEH_VENDOR;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int getEndOfStreamType() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.END_OF_STREAM_TYPE;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public Range<Integer> getExposureCompensationRange() {
        return (Range) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
    }

    public Rational getExposureCompensationRational() {
        return (Rational) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
    }

    public float getExposureCompensationStep() {
        Rational rational = (Rational) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
        if (rational != null) {
            return rational.floatValue();
        }
        return 1.0f;
    }

    public Range<Long> getExposureTimeRange() {
        long[] jArr;
        Range<Long> range = (Range) this.mCharacteristics.get(CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE);
        if (range == null) {
            range = new Range<>(0L, 0L);
        }
        VendorTag<CameraCharacteristics.Key<long[]>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_SENSOR_INFO_EXPOSURE_RANGE;
        return (isTagDefined(vendorTag.getName()) && (jArr = (long[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && jArr.length == 2) ? new Range<>(Long.valueOf(Math.min(jArr[0], ((Long) range.getLower()).longValue())), Long.valueOf(Math.max(jArr[1], ((Long) range.getUpper()).longValue()))) : range;
    }

    public float getExtendedMaxZoomCaps() {
        Float f;
        VendorTag<CameraCharacteristics.Key<Float>> vendorTag = CameraCharacteristicsVendorTags.EXTENDED_MAX_ZOOM_CAPS;
        if (isTagDefined(vendorTag.getName()) && (f = (Float) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public int getFacing() {
        if (this.mFacing == null) {
            Integer num = (Integer) this.mCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num == null) {
                return 1;
            }
            this.mFacing = num;
        }
        return this.mFacing.intValue();
    }

    public int[] getFusionPhysicalIds() {
        Integer num;
        if (!isSupportFusionPhysicalIds() || (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.FUSION_PHYSICAL_ID)) == null || num.intValue() == 0) {
            return null;
        }
        int iBitCount = Integer.bitCount(num.intValue());
        int[] iArr = new int[iBitCount];
        for (int i = 0; i < iBitCount; i++) {
            if ((num.intValue() & 1) != 0) {
                iArr[i] = 0;
            } else if ((num.intValue() & 2) != 0) {
                iArr[i] = 1;
            } else if ((num.intValue() & 4) != 0) {
                iArr[i] = 2;
            }
        }
        return iArr;
    }

    public byte getHDRMsnrType() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.HDR_MSNR_TYPE;
        if (!isTagDefined(vendorTag.getName()) || (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) == null) {
            return (byte) 0;
        }
        return b.byteValue();
    }

    public String getHalJsonBeautyOptions() {
        if (supportHalJsonBeautyItem()) {
            return (String) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.BEAUTY_OPTIONS);
        }
        return null;
    }

    public int getHighQualityQuickShotThresholdCount() {
        return (this.mFeatureMask & CameraCharacteristicsVendorTags.HIGH_QUALITY_QUICK_SHOT_QUEUE_LENGTH_MASK) >> 16;
    }

    public HighSpeedVideoConfiguration[] getHighSpeedVideoConfigs() {
        try {
            return (HighSpeedVideoConfiguration[]) this.mCharacteristics.get(CameraCharacteristicsCompat.CONTROL_AVAILABLE_HIGH_SPEED_VIDEO_CONFIGURATIONS);
        } catch (Exception unused) {
            Log.w(TAG, "do not configuration android.control.availableHighSpeedVideoConfigurations", new Object[0]);
            return null;
        }
    }

    public boolean getHistogramValue() {
        Byte b;
        return isSupportHistogramTag() && (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.CONTROL_HISTOGRAM_FUNCTION_STATE_DEFAULT)) != null && b.byteValue() == 1;
    }

    public Range<Integer> getIsoRange() {
        int[] iArr;
        Range<Integer> range = (Range) this.mCharacteristics.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
        if (range == null) {
            range = new Range<>(0, 0);
        }
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_SENSOR_INFO_SENSITIVITY_RANGE;
        return (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && iArr.length == 2) ? new Range<>(Integer.valueOf(Math.min(iArr[0], ((Integer) range.getLower()).intValue())), Integer.valueOf(Math.max(iArr[1], ((Integer) range.getUpper()).intValue()))) : range;
    }

    public int getLiveShotSupportedUsePreviewValue() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.LIVE_SHOT_USE_PREVIEW;
        if (!isTagDefined(vendorTag.getName())) {
            return 0;
        }
        Integer num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        Log.d(TAG, "LIVE_SHOT_USE_PREVIEW：   LIVE_SHOT_USE_PREVIEW  value =   " + num, new Object[0]);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int getMaxExposureCompensation() {
        Range<Integer> exposureCompensationRange = getExposureCompensationRange();
        if (exposureCompensationRange == null) {
            return 0;
        }
        return ((Integer) exposureCompensationRange.getUpper()).intValue();
    }

    public int getMaxFaceCount() {
        Integer num = (Integer) this.mCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public float getMaxFocusDistance() {
        Float f = (Float) this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_HYPERFOCAL_DISTANCE);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public int getMaxIso() {
        Range<Integer> isoRange = getIsoRange();
        if (isoRange == null) {
            return 0;
        }
        return ((Integer) isoRange.getUpper()).intValue();
    }

    public int getMaxJpegSize() {
        Integer num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.ANDROID_JPEG_MAX_SIZE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public float getMaxZoomRatio() {
        VendorTag<CameraCharacteristics.Key<Float>> vendorTag = CameraCharacteristicsVendorTags.SAT_MAX_DIGITAL_ZOOM;
        Float f = isTagDefined(vendorTag.getName()) ? (Float) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (f == null) {
            f = (Float) this.mCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        }
        if (f != null) {
            return f.floatValue();
        }
        return 1.0f;
    }

    public float getMiAlgoASDVersion() {
        Float f;
        if (this.mCaptureRequestVendorKeys == null) {
            return 0.0f;
        }
        VendorTag<CameraCharacteristics.Key<Float>> vendorTag = CameraCharacteristicsVendorTags.MI_ALGO_ASD_VERSION;
        if (!isTagDefined(vendorTag.getName()) || (f = (Float) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public int getMinIso() {
        Range<Integer> isoRange = getIsoRange();
        if (isoRange == null) {
            return 0;
        }
        return ((Integer) isoRange.getLower()).intValue();
    }

    public float getMinZoomRatio(float f) {
        Float f2;
        VendorTag<CameraCharacteristics.Key<Float>> vendorTag = CameraCharacteristicsVendorTags.SCALER_AVAILABLE_MIN_DIGITAL_ZOOM;
        return (!isTagDefined(vendorTag.getName()) || (f2 = (Float) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) == null) ? f : f2.floatValue();
    }

    public float getMinimumFocusDistance() {
        Float f = (Float) this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public int getMiviSuperNightSupportedMask() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.MIVI_SUPER_NIGHT_SUPPORTED_MASK;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int getOperatingMode() {
        return this.mOperatingMode;
    }

    public int getOptimalMasterBokeh1XId() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_MASTER_1X_ID;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public Size getOptimalMasterBokeh1XSize(String str, int i) {
        Size[] sizeArrConvertToSizes = convertToSizes(getOptimalMasterBokeh1XSizes(i));
        if (sizeArrConvertToSizes == null || sizeArrConvertToSizes.length < 3) {
            Log.w(TAG, sizeArrConvertToSizes == null ? String.format(Locale.ENGLISH, "got null 1X master optimal size", new Object[0]) : String.format(Locale.ENGLISH, "got invalid 1X master optimal size with length = %d", Integer.valueOf(sizeArrConvertToSizes.length)), new Object[0]);
            return null;
        }
        Size sizeMatchBokehSize = matchBokehSize(str, sizeArrConvertToSizes);
        if (sizeMatchBokehSize == null) {
            Log.d(TAG, "not supported master size in portrait, ratio " + str, new Object[0]);
        }
        return sizeMatchBokehSize;
    }

    public int getOptimalMasterBokehId() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_MASTER_ID;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public Size getOptimalMasterBokehSize(String str, int i) {
        Size[] sizeArrConvertToSizes = convertToSizes(getOptimalMasterBokehSizes(i));
        if (sizeArrConvertToSizes == null || sizeArrConvertToSizes.length < 3) {
            Log.w(TAG, sizeArrConvertToSizes == null ? String.format(Locale.ENGLISH, "got null master optimal size", new Object[0]) : String.format(Locale.ENGLISH, "got invalid master optimal size with length = %d", Integer.valueOf(sizeArrConvertToSizes.length)), new Object[0]);
            return null;
        }
        Size sizeMatchBokehSize = matchBokehSize(str, sizeArrConvertToSizes);
        if (sizeMatchBokehSize == null) {
            Log.d(TAG, "not supported master size in portrait, ratio " + str, new Object[0]);
        }
        return sizeMatchBokehSize;
    }

    public Size getOptimalPictureBokehSize(String str, boolean z) {
        Size[] sizeArrConvertToSizes = convertToSizes(getOptimalPictureBokehSizes(z));
        if (sizeArrConvertToSizes == null || sizeArrConvertToSizes.length < 3) {
            Log.d(TAG, "could not get optimal picture size", new Object[0]);
            return null;
        }
        Size sizeMatchBokehSize = matchBokehSize(str, sizeArrConvertToSizes);
        if (sizeMatchBokehSize == null) {
            Log.d(TAG, "not supported picture size in portrait, ratio " + str, new Object[0]);
        }
        return sizeMatchBokehSize;
    }

    public int getOptimalSlaveBokeh1XId() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_SLAVE_1X_ID;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public Size getOptimalSlaveBokeh1XSize(String str, int i) {
        Size[] sizeArrConvertToSizes = convertToSizes(getOptimalSlaveBokeh1XSizes(i));
        if (sizeArrConvertToSizes == null || sizeArrConvertToSizes.length < 3) {
            Log.w(TAG, sizeArrConvertToSizes == null ? String.format(Locale.ENGLISH, "got null 1X slave optimal size", new Object[0]) : String.format(Locale.ENGLISH, "got invalid 1X slave optimal size with length = %d", Integer.valueOf(sizeArrConvertToSizes.length)), new Object[0]);
            return null;
        }
        Size sizeMatchBokehSize = matchBokehSize(str, sizeArrConvertToSizes);
        if (sizeMatchBokehSize == null) {
            Log.d(TAG, "not supported slave size in portrait, ratio " + str, new Object[0]);
        }
        return sizeMatchBokehSize;
    }

    public int getOptimalSlaveBokehId() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_SLAVE_ID;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public Size getOptimalSlaveBokehSize(String str, int i) {
        Size[] sizeArrConvertToSizes = convertToSizes(getOptimalSlaveBokehSizes(i));
        if (sizeArrConvertToSizes == null || sizeArrConvertToSizes.length < 3) {
            Log.w(TAG, sizeArrConvertToSizes == null ? String.format(Locale.ENGLISH, "got null slave optimal size", new Object[0]) : String.format(Locale.ENGLISH, "got invalid slave optimal size with length = %d", Integer.valueOf(sizeArrConvertToSizes.length)), new Object[0]);
            return null;
        }
        Size sizeMatchBokehSize = matchBokehSize(str, sizeArrConvertToSizes);
        if (sizeMatchBokehSize == null) {
            Log.d(TAG, "not supported slave size in portrait, ratio " + str, new Object[0]);
        }
        return sizeMatchBokehSize;
    }

    public Set<String> getPhysicalCameraIds() {
        return this.mCharacteristics.getPhysicalCameraIds();
    }

    public Size getPixelModeCustomSize() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.PIXEL_MODE_CUSTOM_SIZE;
        if (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && iArr.length >= 2) {
            return new Size(iArr[0], iArr[1]);
        }
        return null;
    }

    public float getPortraitBokehZoomRatio() {
        Float f;
        if (isSupportPortraitBokehZoomRatio() && (f = (Float) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_BOKEH_ZOOM_RATIO)) != null) {
            return f.floatValue();
        }
        return -1.0f;
    }

    public HashMap<Integer, Float> getPortraitBokehZoomRatioMap() {
        VendorTag<CameraCharacteristics.Key<byte[]>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_BOKEH_ZOOM_RATIO_MAP;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "portraitBokehZoomMap：   PORTRAIT_BOKEH_ZOOM_RATIO_MAP is null", new Object[0]);
            return new HashMap<>();
        }
        byte[] bArr = (byte[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        if (bArr == null) {
            Log.d(TAG, "portraitBokehZoomValue is null", new Object[0]);
            return new HashMap<>();
        }
        HashMap<Integer, Float> map = new HashMap<>(bArr.length / 16);
        int length = bArr.length / 16;
        float[] fArr = new float[length];
        int[] iArr = new int[bArr.length / 16];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            iArr[i2] = bArr[i];
            i += 16;
            i2++;
        }
        int i3 = 0;
        int i4 = 4;
        while (i4 < bArr.length) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr.length).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArr, i4, 4);
            byteBufferOrder.rewind();
            fArr[i3] = byteBufferOrder.getFloat();
            i4 += 16;
            i3++;
        }
        for (int i5 = 0; i5 < length; i5++) {
            map.put(Integer.valueOf(iArr[i5]), Float.valueOf(fArr[i5]));
        }
        return map;
    }

    public int[] getPortraitLightingArray() {
        Integer[] numArr;
        int[] intArray = CameraAppImpl.getAndroidContext().getResources().getIntArray(R.array.portrait_lighting_array_default);
        if (getPortraitLightingVersion() < 2) {
            return intArray;
        }
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_PORTRAIT_LIGHTING_ARRAY;
        if (!isTagDefined(vendorTag.getName()) || (numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) == null) {
            return intArray;
        }
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    public int getPortraitLightingVersion() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.PORTRAIT_LIGHTING_VERSION;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return 1;
    }

    public int[] getPortraitMDEVList() {
        int[] iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.BOKEH_CV_LENS_EV_VALUES);
        return iArr == null ? new int[0] : iArr;
    }

    public Range<Integer> getPreferBokehFpsRange() {
        int[] iArr;
        if (isBokehFpsRangeDefined() && (iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_AVAILABLE_FPS_RANGE)) != null && iArr.length == 2) {
            return new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
        }
        return null;
    }

    public long getQuickShotBackBokehDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & 15) != 0) {
            return (j & 15) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackBokehHdrDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_BOKEH_HDR_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_BOKEH_HDR_DELAY_TIME) >> 36) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackHdrDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_HDR_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_HDR_DELAY_TIME) >> 16) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackMacroModeDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_MACRO_MODE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_MACRO_MODE_DELAY_TIME) >> 32) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackNormalCaptureDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_NORMAL_CAPTURE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_NORMAL_CAPTURE_DELAY_TIME) >> 8) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackSRCaptureDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_SR_CAPTURE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_SR_CAPTURE_DELAY_TIME) >> 24) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotBackSuperNightSeDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_SUPER_NIGHT_SE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_BACK_SUPER_NIGHT_SE_DELAY_TIME) >> 20) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotFaceBeautyDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FACEBEAUTY_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FACEBEAUTY_DELAY_TIME) >> 40) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotFrontBokehDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & 240) != 0) {
            return ((j & 240) >> 4) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotFrontHdrDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FRONT_HDR_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FRONT_HDR_DELAY_TIME) >> 12) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotFrontNormalCaptureDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FRONT_NORMAL_CAPTURE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_FRONT_NORMAL_CAPTURE_DELAY_TIME) >> 28) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotUWDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_UW_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_UW_DELAY_TIME) >> 44) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public long getQuickShotWideDelayTime() {
        long j = this.mDelayTimeMask;
        if ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_WIDE_DELAY_TIME) != 0) {
            return ((j & CameraCharacteristicsVendorTags.QUICK_SHOT_WIDE_DELAY_TIME) >> 48) * ((long) this.mDelayTimeFactor);
        }
        return 0L;
    }

    public List<RoleIdAndQuickshotNoSRZoomRange> getQuickshotNoSRZoomRange() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        VendorTag<CameraCharacteristics.Key<byte[]>> vendorTag = CameraCharacteristicsVendorTags.QUICKSHOT_NOSR_ZOOM_INTERVAL;
        if (!isTagDefined(vendorTag.getName())) {
            return arrayList;
        }
        byte[] bArr = (byte[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        if (bArr == null) {
            Log.w(TAG, "getQuickshotNoSRZoomRange: null values!", new Object[0]);
            return arrayList;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        while (byteBufferWrap.position() < byteBufferWrap.limit()) {
            try {
                RoleIdAndQuickshotNoSRZoomRange roleIdAndQuickshotNoSRZoomRange = new RoleIdAndQuickshotNoSRZoomRange(byteBufferWrap.getInt());
                int i = byteBufferWrap.getInt();
                if (i % 2 != 0) {
                    Log.e(TAG, "getQuickshotNoSRZoomRange: illegal zoom count: " + i, new Object[0]);
                    z = true;
                } else {
                    z = false;
                }
                for (int i2 = 0; i2 < i / 2; i2++) {
                    roleIdAndQuickshotNoSRZoomRange.addZoomRange(byteBufferWrap.getFloat(), byteBufferWrap.getFloat());
                }
                arrayList.add(roleIdAndQuickshotNoSRZoomRange);
                if (z) {
                    byteBufferWrap.getFloat();
                }
            } catch (IndexOutOfBoundsException e) {
                Log.e(TAG, "getQuickshotNoSRZoomRange: " + e.getMessage(), new Object[0]);
            }
        }
        return arrayList;
    }

    public SatFusionCalibrationData[] getSatFusionCalibrationDataArray() {
        if (!isSupportSatFusionCalibrationData()) {
            Log.d(TAG, "getSatFusionCalibrationInfoArray: tag undefined", new Object[0]);
            return null;
        }
        SatFusionCalibrationData[] satFusionCalibrationDataArrUnmarshal = SatFusionCalibrationData.unmarshal((byte[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.SAT_FUSION_SHOT_CALIBRATION_INFO));
        Log.d(TAG, "getSatFusionCalibrationDataArray: " + Arrays.deepToString(satFusionCalibrationDataArrUnmarshal), new Object[0]);
        return satFusionCalibrationDataArrUnmarshal;
    }

    public SatZoomSplineData[] getSatZoomSplineData() {
        if (!isSupportSatZoomSplineData()) {
            return null;
        }
        SatZoomSplineData[] satZoomSplineDataArrUnmarshal = SatZoomSplineData.unmarshal((byte[]) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.SAT_ZOOM_SPLINE));
        Log.d(TAG, "getSatZoomSplineData -> " + Arrays.deepToString(satZoomSplineDataArrUnmarshal), new Object[0]);
        return satZoomSplineDataArrUnmarshal;
    }

    public int getScreenLightBrightness() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SCREEN_LIGHT_BRIGHTNESS;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "Screen light brightness: " + num, new Object[0]);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public int getSensorOrientation() {
        if (this.mSensorOrientation == null) {
            Integer num = (Integer) this.mCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
            if (num == null) {
                return 0;
            }
            this.mSensorOrientation = num;
        }
        return this.mSensorOrientation.intValue();
    }

    public int[] getSharpnessRange() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.SHARPNESS_RANGE;
        if (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && iArr.length > 0) {
            return iArr;
        }
        return null;
    }

    public int getSoundTimeWhenAnchor() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SOUND_TIME_WHEN_ANCHOR;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public List<CameraSize> getSuperNightLimitSize() {
        int[][] iArrO000O0o0 = o000Oo0.OooO00o.o000o0o0().o000O0o0();
        if (iArrO000O0o0 == null || iArrO000O0o0.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int[] iArr : iArrO000O0o0) {
            if (iArr.length == 2) {
                arrayList.add(new CameraSize(iArr[0], iArr[1]));
            }
        }
        return arrayList;
    }

    public int getSuperNightManualEvMappingMask(int i) {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.SUPER_NIGHT_MANUAL_EV_MAPPING_MASK;
        if (!isTagDefined(vendorTag.getName())) {
            return 0;
        }
        int[] iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (i < 0 || iArr.length <= i) {
            return 0;
        }
        return iArr[i];
    }

    public float getSuperNightManualEvMappingValue(float f, int i, boolean z) {
        if (!((i & 15) != 0)) {
            return 1.0f;
        }
        int i2 = (i & 240) >> 4;
        int i3 = (16776960 & i) >> 8;
        if (z) {
            i2 = -i2;
        }
        if (f >= i3 + i2) {
            return (((-16777216) & i) >> 24) / 4.0f;
        }
        return 1.0f;
    }

    public Range<Float> getSuperNightSEZoomRatioRange() {
        float[] fArr;
        VendorTag<CameraCharacteristics.Key<float[]>> vendorTag = CameraCharacteristicsVendorTags.SUPER_NIGHT_SE_ZOOM_RATIO_RANGE;
        if (isTagDefined(vendorTag.getName()) && (fArr = (float[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && fArr.length >= 2) {
            return new Range<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        }
        return null;
    }

    public Range<Float> getSupportAiShutterRange() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_AISHUTTER_SUPPORTED_RANGE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "XIAOMI_AISHUTTER_SUPPORTED_RANGE not defined", new Object[0]);
            return null;
        }
        Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        if (num == null) {
            Log.d(TAG, "getSupportAiShutterRange support is null", new Object[0]);
            return null;
        }
        return new Range<>(Float.valueOf((num.intValue() & 255) / 10.0f), Float.valueOf(((num.intValue() >> 8) & 255) / 10.0f));
    }

    public int[] getSupportFovCropModes() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_FOV_CROP_MODES;
        if (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && iArr.length > 0) {
            return iArr;
        }
        return null;
    }

    public int getSupportQuickShotNextCaptureMask() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_QUICK_SHOT_NEXT_CAPTURE_MASK;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public Integer[] getSupportQuickshotIsoThresholds() {
        if (isSupportQuickshotIsoThresholds()) {
            return (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.QUICKSHOT_SENSITIVITY);
        }
        return null;
    }

    public String[] getSupportVideoBokehQualities() {
        Integer[] numArr;
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BOKEH_SIZE_INFO;
        if (!isTagDefined(vendorTag.getName()) || (numArr = (Integer[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) == null || numArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < numArr.length; i += 2) {
            arrayList.add(getComponentConfigVideoQuality(String.valueOf(numArr[i])));
        }
        if (arrayList.size() < 1) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public int[] getSupportedAWBModes() {
        return (int[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
    }

    public int[] getSupportedAntiBandingModes() {
        return (int[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES);
    }

    public int[] getSupportedColorEffects() {
        return (int[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_EFFECTS);
    }

    public List<MiCustomFpsRange> getSupportedCustomFpsRange() {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.CUSTOM_HFR_FPS_TABLE;
        if (!isTagDefined(vendorTag.getName())) {
            return null;
        }
        int[] iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag2 = CameraCharacteristicsVendorTags.NUM_STRUCT_CUSTOM_HFR_FPS_TABLE;
        int iIntValue = isTagDefined(vendorTag2.getName()) ? ((Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag2)).intValue() : 3;
        if (iArr != null) {
            return MiCustomFpsRange.unmarshal(iArr, iIntValue);
        }
        return null;
    }

    public List<CameraSize> getSupportedFakeSatJpegSizes() {
        if (isFakeSatV1Supported()) {
            Size[] sizeArr = (Size[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.FAKE_SAT_JPEG_SIZE);
            Log.d(TAG, "getSupportedFakeSatJpegSizes: " + Arrays.toString(sizeArr), new Object[0]);
            return convertToPictureSize(sizeArr);
        }
        if (!isFakeSatV2Supported()) {
            return null;
        }
        FakeSatStreamConfiguration[] fakeSatStreamConfigurationArr = FakeSatStreamConfiguration.parse(this.mCharacteristics);
        Log.d(TAG, "getSupportedFakeSatJpegSizes: " + Arrays.toString(fakeSatStreamConfigurationArr), new Object[0]);
        if (fakeSatStreamConfigurationArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FakeSatStreamConfiguration fakeSatStreamConfiguration : fakeSatStreamConfigurationArr) {
            if (fakeSatStreamConfiguration != null && fakeSatStreamConfiguration.type == 3) {
                arrayList.add(new CameraSize(fakeSatStreamConfiguration.width, fakeSatStreamConfiguration.height));
            }
        }
        return arrayList;
    }

    public List<CameraSize> getSupportedFakeSatYuvSizes() {
        if (isFakeSatV1Supported()) {
            Size[] sizeArr = (Size[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.FAKE_SAT_YUV_SIZE);
            Log.d(TAG, "getSupportedFakeSatYuvSizes: " + Arrays.toString(sizeArr), new Object[0]);
            return convertToPictureSize(sizeArr);
        }
        if (!isFakeSatV2Supported()) {
            return null;
        }
        FakeSatStreamConfiguration[] fakeSatStreamConfigurationArr = FakeSatStreamConfiguration.parse(this.mCharacteristics);
        Log.d(TAG, "getSupportedFakeSatYuvSizes: " + Arrays.toString(fakeSatStreamConfigurationArr), new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (FakeSatStreamConfiguration fakeSatStreamConfiguration : fakeSatStreamConfigurationArr) {
            if (fakeSatStreamConfiguration != null && fakeSatStreamConfiguration.type == 2) {
                arrayList.add(new CameraSize(fakeSatStreamConfiguration.width, fakeSatStreamConfiguration.height));
            }
        }
        return arrayList;
    }

    public int[] getSupportedFlashModes() {
        return (int[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
    }

    public int[] getSupportedFocusModes() {
        return (int[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
    }

    public Range<Integer>[] getSupportedFpsRange() {
        return (Range[]) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
    }

    public int getSupportedHardwareLevel() {
        return ((Integer) this.mCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
    }

    public int getSupportedHdrType() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPPORTED_HDR_TYPE;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public List<CameraSize> getSupportedHeicOutputStreamSizes() {
        StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.XIAOMI_SCALER_HEIC_STREAM_CONFIGURATIONS);
        final ArrayList arrayList = new ArrayList();
        if (streamConfigurationArr == null) {
            return arrayList;
        }
        Arrays.stream(streamConfigurationArr).forEach(new Consumer() { // from class: com.android.camera2.OooO0OO
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                CameraCapabilities.lambda$getSupportedHeicOutputStreamSizes$1(arrayList, (StreamConfiguration) obj);
            }
        });
        return arrayList;
    }

    public Range<Integer>[] getSupportedHighSpeedVideoFPSRange(Size size) {
        List<MiHighSpeedVideoConfiguration> extraHighSpeedVideoConfiguration;
        SlowMotionVideoConfiguration[] slowMotionVideoConfiguration;
        Range<Integer>[] highSpeedVideoFpsRangesFor = ((StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getHighSpeedVideoFpsRangesFor(size);
        ArrayList arrayList = new ArrayList();
        if (o000Oo0.OooO0O0.OooOOoo()) {
            if (!isSupportSlowMotionVideoConfiguration() || (slowMotionVideoConfiguration = getSlowMotionVideoConfiguration()) == null) {
                return highSpeedVideoFpsRangesFor;
            }
            for (SlowMotionVideoConfiguration slowMotionVideoConfiguration2 : slowMotionVideoConfiguration) {
                if (size != null && size.getWidth() == slowMotionVideoConfiguration2.width && size.getHeight() == slowMotionVideoConfiguration2.height) {
                    arrayList.add(new Range(Integer.valueOf(slowMotionVideoConfiguration2.maxFps), Integer.valueOf(slowMotionVideoConfiguration2.maxFps)));
                }
            }
        } else {
            if (!isSupportExtraHighSpeedVideoConfiguration() || (extraHighSpeedVideoConfiguration = getExtraHighSpeedVideoConfiguration()) == null) {
                return highSpeedVideoFpsRangesFor;
            }
            for (MiHighSpeedVideoConfiguration miHighSpeedVideoConfiguration : extraHighSpeedVideoConfiguration) {
                if (size != null && size.equals(miHighSpeedVideoConfiguration.getSize())) {
                    arrayList.add(miHighSpeedVideoConfiguration.getFpsRange());
                }
            }
        }
        if (highSpeedVideoFpsRangesFor != null) {
            Collections.addAll(arrayList, highSpeedVideoFpsRangesFor);
        }
        return (Range[]) arrayList.toArray(new Range[arrayList.size()]);
    }

    public Size[] getSupportedHighSpeedVideoSize() {
        List<MiHighSpeedVideoConfiguration> extraHighSpeedVideoConfiguration;
        SlowMotionVideoConfiguration[] slowMotionVideoConfiguration;
        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getHighSpeedVideoSizes();
        ArrayList arrayList = new ArrayList();
        if (o000Oo0.OooO0O0.OooOOoo()) {
            if (!isSupportSlowMotionVideoConfiguration() || (slowMotionVideoConfiguration = getSlowMotionVideoConfiguration()) == null) {
                return highSpeedVideoSizes;
            }
            for (SlowMotionVideoConfiguration slowMotionVideoConfiguration2 : slowMotionVideoConfiguration) {
                Size size = new Size(slowMotionVideoConfiguration2.width, slowMotionVideoConfiguration2.height);
                if (!arrayList.contains(size)) {
                    arrayList.add(size);
                }
            }
        } else {
            if (!isSupportExtraHighSpeedVideoConfiguration() || (extraHighSpeedVideoConfiguration = getExtraHighSpeedVideoConfiguration()) == null) {
                return highSpeedVideoSizes;
            }
            Iterator<MiHighSpeedVideoConfiguration> it = extraHighSpeedVideoConfiguration.iterator();
            while (it.hasNext()) {
                Size size2 = it.next().getSize();
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        if (highSpeedVideoSizes != null) {
            for (Size size3 : highSpeedVideoSizes) {
                if (!arrayList.contains(size3)) {
                    arrayList.add(size3);
                }
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public List<CameraSize> getSupportedOutputSizeWithAssignedMode(int i) {
        return getSupportedOutputSizeWithAssignedMode(i, this.mOperatingMode);
    }

    public <T> List<CameraSize> getSupportedOutputSizeWithTargetMode(Class<T> cls, int i) {
        String str = i + "_" + cls;
        if (this.mCameraBufferMap.containsKey(str)) {
            return this.mCameraBufferMap.get(str);
        }
        StreamConfigurationMap streamConfigurationMap = getStreamConfigurationMap(i);
        if (streamConfigurationMap == null) {
            Log.w(TAG, "get supported output sizes, return empty list for key: " + str + ", camera id: " + this.mCameraId, new Object[0]);
            this.mCameraBufferMap.put(str, new ArrayList(0));
            return this.mCameraBufferMap.get(str);
        }
        LogC.v(TAG, "get output sizes class:" + cls.getSimpleName(), new Object[0]);
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(cls);
        outputSizeDebugLog(outputSizes);
        List<CameraSize> listConvertToPictureSize = convertToPictureSize(outputSizes);
        this.mCameraBufferMap.put(str, listConvertToPictureSize);
        return listConvertToPictureSize;
    }

    public List<CameraSize> getSupportedOutputStreamSizes(int i) {
        StreamConfiguration[] streamConfigurationArr;
        ArrayList arrayList = new ArrayList();
        for (VendorTag<CameraCharacteristics.Key<StreamConfiguration[]>> vendorTag : STREAM_CONFIGURATIONS_VENDOR_KEYS) {
            if (isTagDefined(vendorTag.getName()) && (streamConfigurationArr = (StreamConfiguration[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && streamConfigurationArr.length > 0) {
                for (StreamConfiguration streamConfiguration : streamConfigurationArr) {
                    if (streamConfiguration.getFormat() == i && streamConfiguration.isOutput()) {
                        arrayList.add(new CameraSize(streamConfiguration.getSize()));
                    }
                }
            }
        }
        return arrayList;
    }

    public List<CameraSize> getSupportedThumbnailSizes() {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.THUMBNAIL_SIZES;
        return convertToPictureSize(!isTagDefined(vendorTag.getName()) ? (Size[]) this.mCharacteristics.get(CameraCharacteristics.JPEG_AVAILABLE_THUMBNAIL_SIZES) : convertToSizes((int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)));
    }

    public Range<Integer> getSupportedVideoExposureDelay() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_EXPOSURE_DELAY_SUPPORTED;
        return (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && iArr.length == 2) ? new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1])) : new Range<>(30, 30);
    }

    public Range<Integer> getSupportedVideoTimelapseVideo() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_TIME_LAPSE_SUPPORTED;
        return (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && iArr.length == 2) ? new Range<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1])) : new Range<>(30, 30);
    }

    public int getThresholdForLimitNightTip() {
        return (this.mSuperNightMask >> 24) * 10;
    }

    public HashMap<Integer, Float> getThresholdZoomValue() {
        VendorTag<CameraCharacteristics.Key<byte[]>> vendorTag = CameraCharacteristicsVendorTags.SR_TRIGGER_OPTIMIZATION;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "thresholdZoomValue：   SR_TRIGGER_OPTIMIZATION is null", new Object[0]);
            return null;
        }
        byte[] bArr = (byte[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        if (bArr == null) {
            Log.d(TAG, "thresholdZoomValue is null", new Object[0]);
            return null;
        }
        HashMap<Integer, Float> map = new HashMap<>(bArr.length / 8);
        int length = bArr.length / 8;
        float[] fArr = new float[length];
        int[] iArr = new int[bArr.length / 8];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            iArr[i2] = bArr[i];
            i += 8;
            i2++;
        }
        int i3 = 0;
        int i4 = 4;
        while (i4 < bArr.length) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr.length).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArr, i4, 4);
            byteBufferOrder.rewind();
            fArr[i3] = byteBufferOrder.getFloat();
            i4 += 8;
            i3++;
        }
        for (int i5 = 0; i5 < length; i5++) {
            map.put(Integer.valueOf(iArr[i5]), Float.valueOf(fArr[i5]));
        }
        return map;
    }

    public CameraSize getTuningBufferSize(int i) {
        int[] iArr;
        int i2;
        int i3;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = i == 1 ? CameraCharacteristicsVendorTags.CONTROL_CAPTURE_ISP_TUNING_DATA_SIZE_FOR_YUV : CameraCharacteristicsVendorTags.CONTROL_CAPTURE_ISP_TUNING_DATA_SIZE_FOR_RAW;
        if (!isTagDefined(vendorTag.getName()) || (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) == null || iArr.length < 2 || (i2 = iArr[0]) <= 0 || (i3 = iArr[1]) <= 0) {
            return null;
        }
        return new CameraSize(i2, i3);
    }

    public int getVideoHdrSupportSetFreqValue() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_HDR_SUPPORT_SET_FREQ;
        if (isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return num.intValue();
        }
        return -1;
    }

    public int getVideoLogFormat() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.LOG_BITFORMAT;
        if (isTagDefined(vendorTag.getName())) {
            return ((Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)).intValue();
        }
        return 8;
    }

    public int getVideoSatSupportedQualities() {
        Integer num;
        if (supportVideoSatQualityTag() && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, CameraCharacteristicsVendorTags.SUPPORTED_VIDEO_SAT_QUALITY_RANGE)) != null) {
            return num.intValue();
        }
        return 0;
    }

    public float getViewAngle(boolean z) {
        float[] fArr = (float[]) this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        if (fArr != null && fArr.length > 0) {
            float f = fArr[0];
            SizeF sensorSize = getSensorSize();
            if (sensorSize != null) {
                float height = z ? sensorSize.getHeight() : sensorSize.getWidth();
                if (height > 0.0f) {
                    return (float) (Math.toDegrees(Math.atan((((double) height) * 0.5d) / ((double) f))) * 2.0d);
                }
            }
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[1];
        objArr[0] = z ? "vertical" : "horizontal";
        Log.e(TAG, String.format(locale, "failed to get %s view angle", objArr), new Object[0]);
        return DEFAULT_VIEW_ANGLE;
    }

    public int getXiaomiYuvFormat() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_YUV_FORMAT;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public List<Size> getZoomMapSizes() {
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.ZOOM_MAP_SIZE;
        if (!isTagDefined(vendorTag.getName())) {
            return Collections.emptyList();
        }
        int[] iArr = (int[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (iArr == null || iArr.length != 8) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new Size(iArr[i], iArr[i + 1]));
        }
        return arrayList;
    }

    public float[] getZoomRatiosMapForSmartFOV() {
        float[] fArr = new float[0];
        float[] fArr2 = (float[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.SMART_FOV_ZOOM_RATIO_MAP);
        if (fArr2 == null || fArr2.length < 7) {
            Log.w(TAG, "getOptimizedZoomRatioParamsForSmartFOV： tag is null or length < 7", new Object[0]);
            return fArr;
        }
        int i = (((int) fArr2[1]) * 2) + 2;
        if (fArr2.length <= i) {
            Log.w(TAG, "getOptimizedZoomRatioParamsForSmartFOV： the length of map and number dismatch", new Object[0]);
            return fArr;
        }
        float[] fArr3 = new float[i];
        int i2 = 0;
        for (int i3 = 0; i2 < i - 1 && i3 < fArr2.length; i3++) {
            if (i3 != 1 && i3 != 2) {
                float f = fArr2[i3];
                if (f >= 0.1f) {
                    fArr3[i2] = f;
                    i2++;
                }
            }
        }
        int i4 = i2 + 1;
        fArr3[i2] = fArr2[2];
        if (i4 >= i) {
            return fArr3;
        }
        Log.w(TAG, "getOptimizedZoomRatioParamsForSmartFOV： find problems with the map, has value <0.1f", new Object[0]);
        return fArr;
    }

    public boolean hasStandaloneHeicStreamConfigurations() {
        return isTagDefined(CameraCharacteristicsVendorTags.XIAOMI_SCALER_HEIC_STREAM_CONFIGURATIONS.getName());
    }

    public boolean is1080P60FpsEISSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.EIS_1080P_60FPS_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "is1080p60FpsEISSupported: false", new Object[0]);
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "is1080p60FpsEISSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean is30fpsDynamicSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.DYNAMIC_30FPS_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "is30fpsDynamicSupported: false", new Object[0]);
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "is30fpsDynamicSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean is4K60FpsEISSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.EIS_4K_60FPS_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "is4K60FpsEISSupported: false", new Object[0]);
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "is4K60FpsEISSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean is60fpsDynamicSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.DYNAMIC_60FPS_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "is60fpsDynamicSupported: false", new Object[0]);
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "is60fpsDynamicSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    @Deprecated
    public boolean is8KCamcorderSupported() {
        return o000Oo0.OooO00o.o000o0o0().oo0oO0() && getSupportedOutputSizeWithTargetMode(MediaRecorder.class, 32772).contains(new CameraSize(7680, 4320)) && CamcorderProfile.hasProfile(getCameraId(), CameraSettings.get8kProfile());
    }

    @TargetApi(23)
    public boolean isAELockSupported() {
        Boolean bool = (Boolean) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public boolean isAERegionSupported() {
        Integer num = (Integer) this.mCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        return num != null && num.intValue() > 0;
    }

    public boolean isAFRegionSupported() {
        Float f = (Float) this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
        return f != null && f.floatValue() > 0.0f;
    }

    public boolean isASDSceneSupported() {
        return isTagDefined(CaptureRequestVendorTags.AI_SCENE_APPLY.getName());
    }

    @TargetApi(23)
    public boolean isAWBLockSupported() {
        Boolean bool = (Boolean) this.mCharacteristics.get(CameraCharacteristics.CONTROL_AWB_LOCK_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public boolean isAdaptiveSnapshotSizeInSatModeSupported() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.ADAPTIVE_SNAPSHOT_SIZE_IN_SAT_MODE_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "isAdaptiveSnapshotSizeInSatModeSupported(): false", new Object[0]);
            return false;
        }
        Boolean bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        boolean z = bool != null && bool.booleanValue();
        Log.d(TAG, "isAdaptiveSnapshotSizeInSatModeSupported(): " + z, new Object[0]);
        return z;
    }

    public boolean isAddScanIn3ALockStatus() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.ADD_3A_LOCK_STATUS;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && num.intValue() == 1;
    }

    public boolean isAiMoonEffectEnableSupported() {
        return isTagDefined(CaptureRequestVendorTags.AI_MOON_EFFECT_ENABLED.getName());
    }

    public boolean isAiPortraitDeblurSupported() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_AI_PORTRAIT_DEBLUR;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && b.byteValue() > 0;
    }

    public boolean isAnchorFrameType(int i, int i2) {
        return (getAnchorFrameMask() & getAnchorFrameMaskBit(i, i2)) != 0;
    }

    public boolean isAsdAlgorithmEnable() {
        return isTagDefined(CaptureRequestVendorTags.ASD_ALGORITHM_ENABLE.getName());
    }

    public boolean isAsdDirtyEnable() {
        return isTagDefined(CaptureRequestVendorTags.ASD_DIRTY_ENABLE.getName());
    }

    public boolean isAsdEnabled() {
        return isTagDefined(CaptureRequestVendorTags.ASD_ENABLE.getName());
    }

    public boolean isAutoFocusSupported() {
        return Util.isSupported(1, getSupportedFocusModes());
    }

    public boolean isBackSoftLightSupported() {
        return isTagDefined(CaptureRequestVendorTags.BACK_SOFT_LIGHT.getName());
    }

    public boolean isBackwardCaptureSupported() {
        return isTagDefined(CaptureRequestVendorTags.BACKWARD_CAPTURE_HINT.getName());
    }

    public boolean isBeautyFrontTsBackArc() {
        return this.mBeautyAlgoType == 3;
    }

    public boolean isBeautyModeDependTsVersion() {
        return this.mBeautyVersion == 5;
    }

    public boolean isBeautyModeTextureVersion() {
        return this.mBeautyVersion == 9;
    }

    public boolean isBeautyNewModeTsVersion() {
        return this.mBeautyVersion == 7;
    }

    public boolean isBeautyTrueSightAlgo() {
        return isBeautyFrontTsBackArc() || this.mBeautyAlgoType == 2;
    }

    public boolean isBokehFpsRangeDefined() {
        return isTagDefined(CameraCharacteristicsVendorTags.PORTRAIT_AVAILABLE_FPS_RANGE.getName());
    }

    public boolean isBurstCaptureSupportRepeating() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.CSHOT_REPEATING;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isCapPreCollectEnable() {
        return isTagDefined(CaptureRequestVendorTags.CAPTURE_PRECOLLECT_ENABLE.getName());
    }

    public boolean isCaptureAiShutterDenoiseEnable() {
        int aiShutterSupport = getAiShutterSupport();
        return ((aiShutterSupport & 2) == 0 || (aiShutterSupport & 1) == 0) ? false : true;
    }

    public boolean isCaptureAiShutterEnable() {
        return (getAiShutterSupport() & 1) != 0;
    }

    public boolean isCaptureAiShutterHDREnable() {
        int aiShutterSupport = getAiShutterSupport();
        return ((aiShutterSupport & 4) == 0 || (aiShutterSupport & 1) == 0) ? false : true;
    }

    public boolean isCaptureExpTimeDefined() {
        return isTagDefined(CaptureResultVendorTags.CAPTURE_EXP_TIME.getName());
    }

    public boolean isCaptureModeBackSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 4) != 0;
    }

    public boolean isCaptureModeFrontSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 8) != 0;
    }

    public boolean isCaptureModeMacroSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 16) != 0;
    }

    public boolean isCaptureModeUltraWideSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 32) != 0;
    }

    public boolean isCinematicPhotoSupported() {
        return isTagDefined(CaptureRequestVendorTags.CINEMATIC_PHOTO_ENABLED.getName());
    }

    public boolean isCloneStreamOptimizationSupported() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.CLONE_STREAM_OPTIMIZATION_SUPPORTED;
        if (isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean isColorEnhanceEnabled() {
        return isTagDefined(CaptureRequestVendorTags.COLOR_ENHANCE_ENABLED.getName());
    }

    public boolean isCurrentQualitySupportEis(int i, int i2) {
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.EIS_QUALITY_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.w(TAG, "isCurrentQualitySupportEis EIS_QUALITY_SUPPORTED is not defined", new Object[0]);
            return false;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (numArr == null) {
            Log.w(TAG, "isCurrentQualitySupportEis.support is null", new Object[0]);
            return false;
        }
        if (numArr.length % 2 != 0) {
            Log.e(TAG, "isCurrentQualitySupportEis.support.length % 2 != 0", new Object[0]);
            return false;
        }
        for (int i3 = 0; i3 < numArr.length; i3 += 2) {
            if (numArr[i3].intValue() == i && numArr[i3 + 1].intValue() == i2) {
                return true;
            }
        }
        return false;
    }

    public boolean isCurrentQualitySupportHdr10(int i, int i2, int i3) {
        if (!isVideoHdr10ModeDefined()) {
            Log.w(TAG, "isCurrentQualitySupportHdr10 AVAILABLE_CONFIGURATIONS is not defined", new Object[0]);
            return false;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, HDR10Characteristics.AVAILABLE_CONFIGURATIONS);
        if (numArr == null || numArr.length == 0) {
            Log.w(TAG, "isCurrentQualitySupportHdr10.support is null", new Object[0]);
            return false;
        }
        if (numArr.length % 3 != 0) {
            Log.e(TAG, "isCurrentQualitySupportHdr10.support.length % 3 != 0", new Object[0]);
            return false;
        }
        for (int i4 = 0; i4 < numArr.length; i4 += 3) {
            if (numArr[i4].intValue() == i && numArr[i4 + 1].intValue() == i2 && numArr[i4 + 2].intValue() == i3) {
                return true;
            }
        }
        return false;
    }

    public boolean isCyberFocusVersion2() {
        Integer num;
        return (!isTrackFocusDefined() || (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, TrackFocusCharacteristicsTag.SUPPORT_TRACK_FOCUS)) == null || (num.intValue() & 4) == 0) ? false : true;
    }

    public boolean isDebugInfoAsWatermarkSupported() {
        return isTagDefined(CaptureRequestVendorTags.DEBUG_INFO_AS_WATERMARK.getName());
    }

    public boolean isDefinedSnapshotQuickviewStreamMask() {
        return isTagDefined(CameraCharacteristicsVendorTags.SUPPORT_SNAPSHOT_QUICKVIEW_STREAM_MASK.getName());
    }

    public boolean isDisableHeifGpuRotationInPixelMode() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.ENABLE_ZERO_DEGREE_ORIENTATION_IMAGE;
        return (!isTagDefined(vendorTag.getName()) || (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) == null || (num.intValue() & 2) == 0) ? false : true;
    }

    public boolean isDisableMfnrForMfnrHDR() {
        return isTagDefined(CaptureResultVendorTags.MFNR_HDR_DISABLE_MFRN.getName());
    }

    public boolean isDisableRtStreamForHDRAllFrame() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.HDR_DISABLE_RT_STREAM;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            Log.d(TAG, "isDisableRtStreamForHDRAllFrame : " + num, new Object[0]);
        } else {
            num = null;
        }
        return num != null && num.intValue() == 1;
    }

    public boolean isDisableRtStreamForHDROnlyFistFrame() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.HDR_DISABLE_RT_STREAM;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            Log.d(TAG, "isDisableRtStreamForHDROnlyFistFrame : " + num, new Object[0]);
        } else {
            num = null;
        }
        return num != null && num.intValue() == 2;
    }

    public boolean isDisableRtStreamForHDRRequired() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.HDR_DISABLE_RT_STREAM;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            Log.d(TAG, "isDisableRtStreamForHDRRequired : " + num, new Object[0]);
        } else {
            num = null;
        }
        return (num == null || num.intValue() == 0) ? false : true;
    }

    public boolean isDngPostProc() {
        return getDngPostProcValue() != 0;
    }

    public boolean isDualVideoKeepCapture() {
        Boolean bool = Boolean.FALSE;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.DUAL_VIDEO_SWITCH_KEEP_CAPTURE;
        if (isTagDefined(vendorTag.getName())) {
            bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        }
        return bool != null && bool.booleanValue();
    }

    public boolean isDynamicFpsConfigSupported() {
        return isTagDefined(CaptureRequestVendorTags.DYNAMIC_FPS_CONFIG.getName());
    }

    public boolean isEISNeedReopenCamera() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.EIS_NEED_REOPEN_CAMERA;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "isEISNeedReopenCamera not defined", new Object[0]);
            return false;
        }
        Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isEISNeedReopenCamera is " + num, new Object[0]);
        return num != null && num.intValue() == 1;
    }

    public boolean isEISPreviewSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.EIS_PREVIEW_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isEISPreviewSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isExposureMeteringSupported() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.EXPOSURE_METERING_AVAILABLE_MODES;
        if (!isTagDefined(vendorTag.getName())) {
            return true;
        }
        Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isExposureMeteringSupported: " + num, new Object[0]);
        return (num == null || num.intValue() == -1) ? false : true;
    }

    public boolean isFaceAnimationDefined() {
        return isTagDefined(CameraCharacteristicsVendorTags.IS_FACE_ANIMATION_SUPPORT.getName());
    }

    public boolean isFaceAnimationSupported() {
        if (isFaceAnimationDefined()) {
            return ((Boolean) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.IS_FACE_ANIMATION_SUPPORT)).booleanValue();
        }
        return false;
    }

    public boolean isFakeSatEnable() {
        return isTagDefined(CaptureRequestVendorTags.FAKE_SAT_ENABLE.getName());
    }

    public boolean isFakeSatV1Supported() {
        VendorTag<CameraCharacteristics.Key<Size[]>> vendorTag = CameraCharacteristicsVendorTags.FAKE_SAT_YUV_SIZE;
        if (!(isTagDefined(vendorTag.getName()) && isTagDefined(CameraCharacteristicsVendorTags.FAKE_SAT_JPEG_SIZE.getName()))) {
            return false;
        }
        Size[] sizeArr = (Size[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Size[] sizeArr2 = (Size[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, CameraCharacteristicsVendorTags.FAKE_SAT_JPEG_SIZE);
        return sizeArr != null && sizeArr.length > 0 && sizeArr2 != null && sizeArr2.length > 0;
    }

    public boolean isFakeSatV2Supported() {
        FakeSatStreamConfiguration[] fakeSatStreamConfigurationArr;
        return isTagDefined(CameraCharacteristicsVendorTags.FAKE_SAT_STREAM_CONFIGURATION.getName()) && (fakeSatStreamConfigurationArr = FakeSatStreamConfiguration.parse(this.mCharacteristics)) != null && fakeSatStreamConfigurationArr.length > 0;
    }

    public boolean isFlashSupported() {
        Boolean bool = (Boolean) this.mCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public boolean isFlawDetectEnable() {
        return isTagDefined(CaptureRequestVendorTags.FLAW_DETECT_ENABLE.getName()) && o000Oo0.OooO00o.o000o0o0().o0O000oo();
    }

    public boolean isForceDisableLLS() {
        return isTagDefined(CaptureRequestVendorTags.FORCE_DISABLE_LLS.getName());
    }

    public boolean isFovcSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.FOVC_SUPPORTED;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "isFovcSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isFrameByFrameSuperNightSupported() {
        int i = this.mSuperNightMask;
        return ((i & 1) == 0 || ((i >> 8) & 1) == 0) ? false : true;
    }

    public boolean isFusionSRZSLSupported() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.IS_FUSION_SR_ZSL_SUPPORT;
        if (isTagDefined(vendorTag.getName())) {
            Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            return (num == null || (num.intValue() & 2) == 0) ? false : true;
        }
        Log.d(TAG, "isFusionSRZSLSupported : IS_FUSIONSR_ZSL_SUPPORT not defined", new Object[0]);
        return false;
    }

    public boolean isHDRModeSupportSnapshotQuickviewStream() {
        return (this.mSnapshotQuickViewStreamMask & 1) != 0;
    }

    public boolean isHdrThermalDetectionSupported() {
        return isTagDefined(CaptureResultVendorTags.HDR_THERMAL_LEVEL.getName());
    }

    public boolean isHdsrZSLSupported() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.IS_HDSR_ZSL_SUPPORT;
        if (isTagDefined(vendorTag.getName())) {
            num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            Log.d(TAG, "isHdsrZSLSupported : " + num, new Object[0]);
        } else {
            num = null;
        }
        return num != null && num.intValue() == 1;
    }

    public boolean isHeicSupported() {
        int[] outputFormats;
        if (o000Oo0.OooO0O0.f10405OooOoO0) {
            return true;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.mCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null || (outputFormats = streamConfigurationMap.getOutputFormats()) == null || outputFormats.length == 0) {
            return false;
        }
        return Arrays.stream(outputFormats).anyMatch(new IntPredicate() { // from class: com.android.camera2.OooO00o
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return CameraCapabilities.lambda$isHeicSupported$0(i);
            }
        });
    }

    public boolean isHighPerformanceSessionKeySupported() {
        return isTagDefined(CaptureRequestVendorTags.CONTROL_HDR_HIGH_PERFORMANCE_MODE.getName());
    }

    public boolean isHighQualityQuickShotLimitMnfrInputNumFramesEnabled() {
        return (this.mFeatureMask & 2097152) != 0;
    }

    public boolean isHighQualityQuickShotSupportBackBokehHDR() {
        return (this.mFeatureMask & 512) != 0;
    }

    public boolean isHighQualityQuickShotSupportBackBokehMFNR() {
        return (this.mFeatureMask & 256) != 0;
    }

    public boolean isHighQualityQuickShotSupportFrontBokeh() {
        return (this.mFeatureMask & 4096) != 0;
    }

    public boolean isHighQualityQuickShotSupportFrontHDR() {
        return (this.mFeatureMask & 2048) != 0;
    }

    public boolean isHighQualityQuickShotSupportFrontMFNR() {
        return (this.mFeatureMask & 1024) != 0;
    }

    public boolean isHighQualityQuickShotSupportMacroMode() {
        return (this.mFeatureMask & 8192) != 0;
    }

    public boolean isHighQualityQuickShotSupportSatHDR() {
        return (this.mFeatureMask & 2) != 0;
    }

    public boolean isHighQualityQuickShotSupportSatHDRSR() {
        return (this.mFeatureMask & 16) != 0;
    }

    public boolean isHighQualityQuickShotSupportSatMFNR() {
        return (this.mFeatureMask & 1) != 0;
    }

    public boolean isHighQualityQuickShotSupportSatSuperNight() {
        return (this.mFeatureMask & 8) != 0;
    }

    public boolean isHighQualityQuickShotSupportSatSuperResolution() {
        return (this.mFeatureMask & 4) != 0;
    }

    public boolean isIncomplete() {
        return this.mIsIncomplete;
    }

    public boolean isLLSSupported() {
        return isTagDefined(CaptureResultVendorTags.IS_LLS_NEEDED.getName());
    }

    public boolean isLegacyBeautyVersion() {
        return this.mBeautyVersion == 1;
    }

    public boolean isLevelBeautyVersion() {
        return this.mBeautyVersion == 2;
    }

    public boolean isLimitPixelMode() {
        return true;
    }

    public boolean isMFNRBokehSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.MFNR_BOKEH_SUPPORTED;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "isMFNRBokehSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isMacroHdrMutex() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.MACRO_HDR_MUTEX;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        return b != null && b.byteValue() == 1;
    }

    public boolean isMakeupGenderDefined() {
        return isTagDefined(CameraCharacteristicsVendorTags.IS_MAKEUP_GENDER_SUPPORT.getName());
    }

    public boolean isMakeupSwitchSupported() {
        if (!isMakeupGenderDefined()) {
            Log.d(TAG, "isSupportMaleMakeupSwitch request : " + isSupportMaleMakeupSwitch(), new Object[0]);
            return isSupportMaleMakeupSwitch();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("isMakeupGenderDefined static support : ");
        CameraCharacteristics cameraCharacteristics = this.mCharacteristics;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.IS_MAKEUP_GENDER_SUPPORT;
        sb.append(VendorTagHelper.getValue(cameraCharacteristics, vendorTag));
        Log.d(TAG, sb.toString(), new Object[0]);
        return ((Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)).booleanValue();
    }

    public boolean isMakeups2TsVersion() {
        return this.mBeautyVersion == 8;
    }

    public boolean isMfnrMacroZoomSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.MACRO_ZOOM_FEATURE;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "isMfnrMacroZoomSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isMiviBokehSuperNightSupported() {
        return (this.mSuperNightMask & 4) != 0;
    }

    public boolean isMiviNightModeSupported() {
        return (this.mSuperNightMask & 2) != 0;
    }

    public boolean isMiviNightSeSupported() {
        return isTagDefined(CaptureResultVendorTags.SUPER_NIGHT_SE_CAPTURE_TIME.getName());
    }

    public boolean isMiviSatSuperNightSupported() {
        return (this.mSuperNightMask & 1) != 0;
    }

    public boolean isMixedQuickShotSupportBackPortrait() {
        return (this.mFeatureMask & 268435456) != 0;
    }

    public boolean isMixedQuickShotSupportFrontMFNR() {
        return (this.mFeatureMask & 33554432) != 0;
    }

    public boolean isMixedQuickShotSupportFrontPortrait() {
        return (this.mFeatureMask & 134217728) != 0;
    }

    public boolean isMixedQuickShotSupportMacroMode() {
        return (this.mFeatureMask & 67108864) != 0;
    }

    public boolean isMixedQuickShotSupportPixelMode() {
        return (this.mFeatureMask & 536870912) != 0;
    }

    public boolean isMixedQuickShotSupportSatMFNR() {
        return (this.mFeatureMask & 16777216) != 0;
    }

    public boolean isMotionDetectionSupported() {
        return isTagDefined(CaptureResultVendorTags.HDR_MOTION_DETECTED.getName());
    }

    public boolean isMtkAiShutterVersionOne() {
        return (getAiShutterSupport() & 65536) != 0;
    }

    public boolean isMtkAiShutterVersionTwo() {
        return (getAiShutterSupport() & 131072) != 0;
    }

    public boolean isMtkIsp7() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_ISP_VERSION;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 7;
    }

    public boolean isNeedReplaceSrWithMfnr() {
        return (getAiShutterSupport() & 8) != 0;
    }

    public boolean isNewMakeupsDependBeautyVersion() {
        return this.mBeautyVersion == 4;
    }

    public boolean isNightCaptureDisabled() {
        return isTagDefined(CaptureResultVendorTags.SUPER_NIGHT_CAPTURE_ENABLED.getName());
    }

    public boolean isNoneBeautyModeTsVersion() {
        int i = this.mBeautyVersion;
        return i == 6 || i == 7;
    }

    public boolean isOnlySupportMasterFilter720P() {
        List<Integer> listSupportMasterFilterQuality = supportMasterFilterQuality();
        if (listSupportMasterFilterQuality == null) {
            return false;
        }
        return listSupportMasterFilterQuality.contains(Integer.valueOf(ComponentConfigVideoQuality.wrapQuality(ComponentConfigVideoQuality.SIZE_720P, 30)));
    }

    public boolean isOnlySupportTorchFlash() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_CAMERA_LITE_FLASH_CONTROL;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 3;
    }

    public boolean isPartialMetadataSupported() {
        Integer num = (Integer) this.mCharacteristics.get(CameraCharacteristics.REQUEST_PARTIAL_RESULT_COUNT);
        return num != null && num.intValue() > 1;
    }

    public boolean isPortraitAiShutterDenoiseEnable() {
        int aiShutterSupport = getAiShutterSupport();
        return ((aiShutterSupport & 512) == 0 || (aiShutterSupport & 256) == 0) ? false : true;
    }

    public boolean isPortraitAiShutterEnable() {
        return (getAiShutterSupport() & 256) != 0;
    }

    public boolean isPortraitAiShutterHDREnable() {
        int aiShutterSupport = getAiShutterSupport();
        return ((aiShutterSupport & 1024) == 0 || (aiShutterSupport & 256) == 0) ? false : true;
    }

    public boolean isPortraitModeBackSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 1) != 0;
    }

    public boolean isPortraitModeFrontSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 2) != 0;
    }

    public boolean isPortraitRepairDefaultOn(int i) {
        Integer num;
        if (!isSupportPortraitRepair() || (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_REPAIR)) == null) {
            return false;
        }
        if (i == 163) {
            return ((num.intValue() >> 1) & 1) == 1;
        }
        if (i != 171) {
            return i == 173 && ((num.intValue() >> 5) & 1) == 1;
        }
        return ((num.intValue() >> 3) & 1) == 1;
    }

    public boolean isPortraitSupportMFNRAlgo() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.MFNR_ALGO_SUPPORTED_MODULE;
        if (isTagDefined(vendorTag.getName())) {
            return ((Boolean) Optional.ofNullable((Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)).map(new Function() { // from class: com.android.camera2.OooO0O0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return CameraCapabilities.lambda$isPortraitSupportMFNRAlgo$2((Integer) obj);
                }
            }).orElse(Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public boolean isPreCaptureSupportAF() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.XIAOMI_PRECAPTUREAF_SUPPORTED;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && num.intValue() == 1;
    }

    public boolean isProVideoLogEnabled() {
        return isTagDefined(CaptureRequestVendorTags.PRO_VIDEO_LOG_ENABLED.getName());
    }

    public boolean isQuickCameraSupported() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.QUICK_CAMERA_MODE;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isReal8K() {
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.SPECIAL_VIDEOSIZE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.w(TAG, "isReal8K SPECIAL_VIDEOSIZE is not defined", new Object[0]);
            return false;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (numArr == null) {
            Log.w(TAG, "isReal8K.support is null", new Object[0]);
            return false;
        }
        if (numArr.length % 4 != 0) {
            Log.e(TAG, "isReal8K.support.length % 4 != 0", new Object[0]);
            return false;
        }
        for (int i = 0; i < numArr.length; i += 4) {
            if (numArr[i].intValue() == 7680 && numArr[i + 1].intValue() == 4320) {
                int i2 = i + 3;
                return i2 < numArr.length && numArr[i2].intValue() == 1;
            }
        }
        return false;
    }

    public boolean isRemosaicDetecedSupported() {
        return isTagDefined(CaptureResultVendorTags.REMOSAIC_DETECTED.getName());
    }

    public boolean isRemoveNevusDefined() {
        return isTagDefined(CameraCharacteristicsVendorTags.IS_NEVUS_REMOVE_SUPPORT.getName());
    }

    public boolean isSFEParameterSupported() {
        return isTagDefined(CaptureResultVendorTags.SFE_PARAMETER.getName());
    }

    public boolean isSRModeSupportSnapshotQuickviewStream() {
        return (this.mSnapshotQuickViewStreamMask & 2) != 0;
    }

    public boolean isSatFallbackDisable() {
        return isTagDefined(CaptureRequestVendorTags.SAT_FALLBACK_DISABLE.getName());
    }

    public boolean isSatFallbackEnable() {
        return isTagDefined(CaptureRequestVendorTags.SAT_FALLBACK_ENABLE.getName());
    }

    public boolean isSatFusionShotSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_SAT_FUSION_SHOT;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "isSatFusionShotSupported: false, because tag undefined", new Object[0]);
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        boolean z = b != null && b.byteValue() > 0;
        Log.d(TAG, "isSatFusionShotSupported: " + z, new Object[0]);
        return z;
    }

    public boolean isSatPipSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_SAT_PIP;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Byte b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        boolean z = b != null && b.intValue() == 1;
        if (o000Oo0.OooO0O0.f10398OooOOoo || o000Oo0.OooO0O0.f10409OooOooO || o000Oo0.OooO0O0.f10410OooOooo) {
            return z;
        }
        return z && getZoomMapSizes().size() > 0;
    }

    public boolean isScreenLightHintSupported() {
        return isTagDefined(CaptureRequestVendorTags.SCREEN_LIGHT_HINT.getName());
    }

    public boolean isScreenLightLevelSupported() {
        return isTagDefined(CaptureRequestVendorTags.SCREEN_LIGHT_LEVEL.getName());
    }

    public boolean isSensorDepurpleDisable() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SENSOR_DEPURPLE_DISABLE;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        return b != null && b.byteValue() == 1;
    }

    public boolean isSensorHdrSupported() {
        return isTagDefined(CaptureResultVendorTags.SENSOR_HDR_ENABLE.getName());
    }

    public boolean isSessionKeyDefined(String str) {
        HashSet<String> hashSet = this.mSessionKeys;
        return hashSet != null && hashSet.contains(str);
    }

    public boolean isShowPortraitRepairIcon(int i) {
        Integer num;
        if (!isSupportPortraitRepair() || (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_REPAIR)) == null) {
            return false;
        }
        if (i == 163) {
            return (num.intValue() & 1) == 1;
        }
        if (i != 171) {
            return i == 173 && ((num.intValue() >> 4) & 1) == 1;
        }
        return ((num.intValue() >> 2) & 1) == 1;
    }

    public boolean isSkipPreviewBufferSupportedForBokehNight() {
        int i = this.mSuperNightMask;
        return ((i & 4) == 0 || ((i >> 16) & 4) == 0) ? false : true;
    }

    public boolean isSkipPreviewBufferSupportedForSE() {
        int i = this.mSuperNightMask;
        return ((i & 1) == 0 || ((i >> 16) & 1) == 0) ? false : true;
    }

    public boolean isSkipPreviewBufferSupportedForSuperNight() {
        int i = this.mSuperNightMask;
        return ((i & 2) == 0 || ((i >> 16) & 2) == 0) ? false : true;
    }

    public boolean isSmoothDependBeautyVersion() {
        return this.mBeautyVersion >= 3;
    }

    public boolean isSmoothTransitionEnabled() {
        return isTagDefined(CaptureRequestVendorTags.ST_ENABLED.getName());
    }

    public boolean isSpecshotModeSupported() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SPECSHOT_MODE;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSuperNightEvMappingSupported(int i) {
        return (i & 15) != 0;
    }

    public boolean isSuperNightExifTagDefined() {
        return isTagDefined(CaptureResultVendorTags.SUPER_NIGHT_EXIF.getName());
    }

    public boolean isSuperNightYUVReprocessSupported() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPER_NIGHT_YUV_REPROCESS_SUPPORTED;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 1;
    }

    public boolean isSupport3MicEnable() {
        return isTagDefined(CaptureRequestVendorTags.CONTROL_3MIC_ENABLE.getName());
    }

    public boolean isSupport4K24Fps() {
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.SPECIAL_VIDEOSIZE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.w(TAG, "support4K24Fps SPECIAL_VIDEOSIZE is not defined", new Object[0]);
            return false;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (numArr == null) {
            Log.w(TAG, "support4K24Fps.support is null", new Object[0]);
            return false;
        }
        if (numArr.length % 4 != 0) {
            Log.e(TAG, "support4K24Fps.support.length % 4 != 0", new Object[0]);
            return false;
        }
        for (int i = 0; i < numArr.length; i += 4) {
            if (numArr[i].intValue() == 3840 && numArr[i + 1].intValue() == 2160 && numArr[i + 2].intValue() == 24) {
                return true;
            }
        }
        return false;
    }

    public boolean isSupportAIIE() {
        return getAiColorCorrectionVersion(false) >= 1;
    }

    public boolean isSupportAIPreviewEnabled() {
        return isTagDefined(CaptureRequestVendorTags.AI_AIIE_PREVIEWENABLED.getName());
    }

    public boolean isSupportAiPortraitDeblur() {
        return isTagDefined(CaptureRequestVendorTags.ENABLE_AI_PORTRAIT_DEBLUR.getName());
    }

    public boolean isSupportAiShutter() {
        int aiShutterSupport = getAiShutterSupport();
        Log.d(TAG, "isSupportAiShutter: " + aiShutterSupport, new Object[0]);
        return aiShutterSupport > 0;
    }

    public boolean isSupportAmbientLighting() {
        return isTagDefined(CaptureRequestVendorTags.AMBIENT_LIGHTING_TYPE.getName());
    }

    public boolean isSupportAmbilightAeTarget() {
        return isTagDefined(CaptureRequestVendorTags.AMBILIGHT_AE_TARGET.getName());
    }

    public boolean isSupportAmbilightAutoAeTag() {
        return isTagDefined(CaptureRequestVendorTags.AMBILIGHT_MODE.getName());
    }

    public boolean isSupportAnchorFrame() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_ANCHOR_FRAME;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportAutoHdr() {
        return isTagDefined(CaptureRequestVendorTags.HDR_CHECKER_ENABLE.getName());
    }

    public boolean isSupportBeautyMakeup() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.BEAUTY_MAKEUP;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportBokehAdjust() {
        return isTagDefined(CaptureRequestVendorTags.BOKEH_F_NUMBER.getName());
    }

    public boolean isSupportBokehRole() {
        return isTagDefined(CaptureRequestVendorTags.BOKEH_ROLE.getName());
    }

    public boolean isSupportBurstHint() {
        return isTagDefined(CaptureRequestVendorTags.BURST_CAPTURE_HINT.getName());
    }

    public boolean isSupportCameraAi30() {
        return isTagDefined(CaptureRequestVendorTags.CAMERA_AI_30.getName());
    }

    public boolean isSupportCaptureRequestWithoutPreview() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.CAPTURE_REQUEST_WITHOUT_PREVIEW;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportColorRetentionBackRequestTag() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_FILTER_COLOR_RETENTION_BACK.getName());
    }

    public boolean isSupportColorRetentionFrontRequestTag() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_FILTER_COLOR_RETENTION_FRONT.getName());
    }

    public boolean isSupportContrast() {
        return isTagDefined(CaptureRequestVendorTags.CONTRAST_LEVEL.getName());
    }

    public boolean isSupportCustomFlashCurrent() {
        return isTagDefined(CaptureRequestVendorTags.FLASH_CURRENT.getName());
    }

    public boolean isSupportCustomWatermark() {
        return isTagDefined(CaptureRequestVendorTags.CUSTOM_WATERMARK_TEXT.getName());
    }

    public boolean isSupportCvLens() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_CV_LENS;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() > 0;
    }

    public boolean isSupportCvLensModeSession() {
        return isTagDefined(CaptureRequestVendorTags.SESSIONKEY_BOKEH_CV_LENS.getName());
    }

    public boolean isSupportCvType() {
        return isTagDefined(CaptureRequestVendorTags.CV_SESSIONKEY_TYPE.getName());
    }

    public boolean isSupportDepthFocus() {
        return isTagDefined(CaptureResultVendorTags.IS_DEPTH_FOCUS.getName());
    }

    public boolean isSupportDepthFocusForMTK() {
        return isTagDefined(CaptureResultVendorTags.AF_TYPE_FOR_MTK.getName());
    }

    public boolean isSupportDepurple() {
        return isTagDefined(CaptureRequestVendorTags.DEPURPLE.getName());
    }

    public boolean isSupportDeviceOrientation() {
        return isTagDefined(CaptureRequestVendorTags.DEVICE_ORIENTATION.getName());
    }

    public boolean isSupportDoZipWithBss() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.DO_ZIP_WITH_BSS;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Boolean bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isSupportDoZipWithBss" + bool, new Object[0]);
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportDocumentsMode() {
        return isTagDefined(CaptureRequestVendorTags.CONTROL_DOCUMENT_MODE.getName());
    }

    public boolean isSupportDualBokeh() {
        return isTagDefined(CaptureRequestVendorTags.DUAL_BOKEH_ENABLE.getName());
    }

    public boolean isSupportDualVideoOpMode() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.DUAL_VIDEO_OP_MODE;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportDynamicFovCrop() {
        int[] supportFovCropModes = getSupportFovCropModes();
        return supportFovCropModes != null && supportFovCropModes.length > 0;
    }

    public boolean isSupportEnableHighQualityQuickShotByTag() {
        return this.mFeatureMask != 0;
    }

    public boolean isSupportExtendedMaxZoom() {
        return isTagDefined(CaptureRequestVendorTags.EXTENDED_MAX_ZOOM.getName());
    }

    public boolean isSupportExtraBeautyPanel() {
        return isSupportSkinColor() && isNewMakeupsDependBeautyVersion();
    }

    public boolean isSupportExtraHighSpeedVideoConfiguration() {
        return isTagDefined(CameraCharacteristicsVendorTags.EXTRA_HIGH_SPEED_VIDEO_CONFIGURATIONS.getName()) && isTagDefined(CameraCharacteristicsVendorTags.EXTRA_HIGH_SPEED_VIDEO_NUMBER.getName());
    }

    public boolean isSupportExtremeDarkSeResult() {
        return isTagDefined(CaptureResultVendorTags.EXTREME_DARK_SE_RESULT.getName());
    }

    public boolean isSupportFaceAgeAnalyze() {
        return isTagDefined(CaptureRequestVendorTags.FACE_AGE_ANALYZE_ENABLED.getName());
    }

    public boolean isSupportFacePossEnable() {
        return isTagDefined(CaptureRequestVendorTags.MORE_FACE_POSE_INFORMATION_ENABLED.getName());
    }

    public boolean isSupportFlashHdr() {
        Boolean bool = Boolean.FALSE;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_FLASH_HDR;
        if (isTagDefined(vendorTag.getName())) {
            bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        }
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportFlashMode() {
        return isTagDefined(CaptureRequestVendorTags.FLASH_MODE.getName());
    }

    public boolean isSupportFrameRatio() {
        return isTagDefined(CaptureRequestVendorTags.FRAME_RATIO.getName());
    }

    public boolean isSupportFrontBokehHdr() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_BOKEH_HDR;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        if (num == null) {
            Log.w(TAG, "bokeh hdr result = NULL!!!", new Object[0]);
            return false;
        }
        Log.d(TAG, "bokeh hdr result = " + num.intValue(), new Object[0]);
        return Boolean.valueOf(num.intValue() == 1).booleanValue();
    }

    public boolean isSupportFrontMirror() {
        return isTagDefined(CaptureRequestVendorTags.FRONT_MIRROR.getName());
    }

    public boolean isSupportFrontSoftLightAdjust() {
        return isTagDefined(CaptureRequestVendorTags.FRONT_FLASH_COLOR.getName()) && isTagDefined(CaptureRequestVendorTags.SOFTLIGHT_FLASH_ADJUST_ENABLED.getName());
    }

    public boolean isSupportFusionPhysicalIds() {
        return isTagDefined(CameraCharacteristicsVendorTags.FUSION_PHYSICAL_ID.getName());
    }

    public boolean isSupportHHT() {
        return isTagDefined(CaptureRequestVendorTags.HHT_ENABLED.getName());
    }

    public boolean isSupportHHTFrameNumber() {
        return isTagDefined(CaptureResultVendorTags.HHT_FRAMENUMBER.getName());
    }

    public boolean isSupportHdr() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_HDR;
        if (!isTagDefined(vendorTag.getName())) {
            return isTagDefined(CaptureRequestVendorTags.HDR_ENABLED.getName());
        }
        Boolean bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportHdr10Video() {
        return isTagDefined((o000Oo0.OooO0O0.OooOOoo() ? CaptureRequestVendorTags.SESSIONKEY_VIDEO_HDR10 : CaptureRequestVendorTags.HDR10_VIDEO).getName());
    }

    public boolean isSupportHdrBokeh() {
        return isTagDefined(CaptureRequestVendorTags.HDR_BOKEH_ENABLED.getName());
    }

    public boolean isSupportHdrCheckerStatus() {
        return isTagDefined(CaptureRequestVendorTags.HDR_CHECKER_STATUS.getName());
    }

    public boolean isSupportHdrMode() {
        return isTagDefined(CaptureRequestVendorTags.HDR_MODE.getName());
    }

    public boolean isSupportHighQualityPreferred() {
        Integer num;
        if (isTagDefined(CameraCharacteristicsVendorTags.HIGHQUALITY_PREFERRED_SUPPORTED.getName()) && (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.HIGHQUALITY_PREFERRED_SUPPORTED)) != null && num.intValue() == 1) {
            return isTagDefined(CaptureRequestVendorTags.HIGHQUALITY_PREFERRED.getName());
        }
        return false;
    }

    public boolean isSupportHighQualityQuickShotAndQuickShotMixedUse() {
        return (this.mFeatureMask & CameraCharacteristicsVendorTags.SUPPORT_HIGH_QUALITY_QUICK_SHOT_AND_QUICK_SHOT_MIXED_USE) != 0;
    }

    public boolean isSupportHistogram() {
        return isTagDefined(CaptureResultVendorTags.HISTOGRAM_STATS.getName());
    }

    public boolean isSupportHistogramTag() {
        return isTagDefined(CameraCharacteristicsVendorTags.CONTROL_HISTOGRAM_FUNCTION_STATE_DEFAULT.getName());
    }

    public boolean isSupportISOGain() {
        return isTagDefined(CaptureResultVendorTags.ISO_DIGITAL_GAIN.getName());
    }

    public boolean isSupportInsensorZoom() {
        return isTagDefined(CaptureRequestVendorTags.INSENSORZOOM_ENABLE.getName());
    }

    public boolean isSupportIspHeif() {
        Integer num;
        if (!o000Oo0.OooO0O0.OooOOoo()) {
            return false;
        }
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.ISP_HEIF_AVAILABLE;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && num.intValue() == 1;
    }

    public boolean isSupportLensDirtyDetect() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_DIRTY_DETECT;
        if (!isTagDefined(vendorTag.getName())) {
            return isTagDefined(CaptureRequestVendorTags.LENS_DIRTY_DETECT.getName());
        }
        Boolean bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportLightTripartite() {
        Boolean bool = Boolean.FALSE;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.TRIPARTITE_LIGHT;
        if (isTagDefined(vendorTag.getName())) {
            bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
        }
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportLimitNightTip() {
        return (this.mSuperNightMask & 65536) != 0;
    }

    public boolean isSupportMacroMode() {
        return isTagDefined(CaptureRequestVendorTags.MACRO_MODE.getName());
    }

    public boolean isSupportMakeups() {
        return isTagDefined(CaptureRequestVendorTags.FRONT_MAKEUPS_TYPE.getName()) && isNewMakeupsDependBeautyVersion();
    }

    public boolean isSupportMakeups2() {
        return isTagDefined(CaptureRequestVendorTags.FRONT_MAKEUPS_TYPE.getName()) && isMakeups2TsVersion();
    }

    public boolean isSupportMaleMakeupSwitch() {
        return isTagDefined(CaptureRequestVendorTags.BEAUTY_MALE_MAKEUP_ENABLE.getName());
    }

    public boolean isSupportMfnr() {
        return isTagDefined(CaptureRequestVendorTags.MFNR_ENABLED.getName());
    }

    public boolean isSupportMiBokeh() {
        return isTagDefined(CaptureRequestVendorTags.SINGLE_CAMERA_BOKEH.getName());
    }

    public boolean isSupportMiTuningMode() {
        return isTagDefined(CaptureRequestVendorTags.MI_TUNING_MODE.getName());
    }

    public boolean isSupportMiviNightIconDisabled() {
        return isTagDefined(CaptureRequestVendorTags.MIVI_NIGHT_ICON_STATUS.getName());
    }

    public boolean isSupportMiviNightMotionCapture() {
        return isTagDefined(CaptureRequestVendorTags.MIVI_NIGHT_MOTION_MODE.getName());
    }

    public boolean isSupportMiviSuperNightMode() {
        return isTagDefined(CaptureRequestVendorTags.MIVI_SUPER_NIGHT_MODE.getName());
    }

    public boolean isSupportMotionCaptureType() {
        return isTagDefined(CaptureResultVendorTags.XIAOMI_MOTION_CAPTURE_TYPE.getName());
    }

    public boolean isSupportMotionDetectionArea() {
        return isTagDefined(CaptureRequestVendorTags.MOTION_DETECTION_AREA.getName());
    }

    public boolean isSupportMotionDetectionEnable() {
        return isTagDefined(CaptureRequestVendorTags.MOTION_DETECTION_ENABLE.getName());
    }

    public boolean isSupportMultiCameraIds() {
        return isTagDefined(CaptureResultVendorTags.MCC_MASTER_CAMERA_ID.getName());
    }

    public boolean isSupportNevusSupported() {
        if (!isRemoveNevusDefined()) {
            Log.d(TAG, "isRemoveNevusDefined request : " + isSupportNevusWipeSwitch(), new Object[0]);
            return isSupportNevusWipeSwitch();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("isRemoveNevusDefined static support : ");
        CameraCharacteristics cameraCharacteristics = this.mCharacteristics;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.IS_NEVUS_REMOVE_SUPPORT;
        sb.append(VendorTagHelper.getValue(cameraCharacteristics, vendorTag));
        Log.d(TAG, sb.toString(), new Object[0]);
        return ((Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)).booleanValue();
    }

    public boolean isSupportNevusWipeSwitch() {
        return isTagDefined(CaptureRequestVendorTags.BEAUTY_NEVUS_WIPE_ENABLE.getName());
    }

    @Deprecated
    public boolean isSupportNormalWideLDC() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_NORMAL_WIDE_LDC;
        if (isTagDefined(vendorTag.getName())) {
            return ((Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)).booleanValue();
        }
        if (isTagDefined(CaptureRequestVendorTags.NORMAL_WIDE_LENS_DISTORTION_CORRECTION_LEVEL.getName())) {
            Log.d(TAG, "isSupportNormalWideLDC: true", new Object[0]);
            return true;
        }
        Log.d(TAG, "isSupportNormalWideLDC: false", new Object[0]);
        return false;
    }

    public boolean isSupportOIS() {
        int[] iArr = (int[]) this.mCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
        if (iArr == null || iArr.length == 0) {
            return false;
        }
        return (iArr.length == 1 && iArr[0] == 0) ? false : true;
    }

    public boolean isSupportOfflineFlush() {
        return isTagDefined(CaptureRequestVendorTags.OFFLINE_LOG_FLUSH.getName());
    }

    public boolean isSupportOptimalBokehSize() {
        int[] optimalMasterBokehSizes = getOptimalMasterBokehSizes(35);
        int[] optimalMasterBokeh1XSizes = getOptimalMasterBokeh1XSizes(35);
        return (optimalMasterBokehSizes != null && optimalMasterBokehSizes.length > 0) || (optimalMasterBokeh1XSizes != null && optimalMasterBokeh1XSizes.length > 0);
    }

    public boolean isSupportP2done() {
        int[] iArr;
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.P2_KEY_SUPPORT_MODES;
        if (isTagDefined(vendorTag.getName()) && (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && iArr.length > 0) {
            for (int i : iArr) {
                if (i == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    public boolean isSupportParallelCameraDevice() {
        boolean z;
        if (this.mSupportParallelCameraDevice == null) {
            VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.PARALLEL_CAMERA_DEVICE;
            if (isTagDefined(vendorTag.getName())) {
                Byte b = (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
                if (b != null) {
                    z = b.byteValue() == 1;
                }
                this.mSupportParallelCameraDevice = Boolean.valueOf(z);
            } else {
                this.mSupportParallelCameraDevice = Boolean.FALSE;
            }
        }
        return this.mSupportParallelCameraDevice.booleanValue();
    }

    public boolean isSupportParallelCameraIds() {
        return isTagDefined(CaptureRequestVendorTags.PARALLEL_MASTER_CAMERA_ID.getName());
    }

    public boolean isSupportParallelImageName() {
        return isTagDefined(CaptureRequestVendorTags.SNAPSHOT_IMAGE_NAME.getName());
    }

    public boolean isSupportParallelSnapshot() {
        return isTagDefined(CaptureRequestVendorTags.IS_PARALLEL_SNAPSHOT.getName());
    }

    public boolean isSupportPortraitBeautyItem() {
        return isBeautyNewModeTsVersion() || isMakeups2TsVersion() || isBeautyModeTextureVersion();
    }

    public boolean isSupportPortraitBokehZoomRatio() {
        return isTagDefined(CameraCharacteristicsVendorTags.PORTRAIT_BOKEH_ZOOM_RATIO.getName());
    }

    public boolean isSupportPortraitLighting() {
        return isTagDefined(CaptureRequestVendorTags.PORTRAIT_LIGHTING.getName());
    }

    public boolean isSupportPortraitRepair() {
        return isTagDefined(CameraCharacteristicsVendorTags.PORTRAIT_REPAIR.getName());
    }

    public boolean isSupportPortraitRepairByMode(int i) {
        Integer num;
        if (!isSupportPortraitRepair() || (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, CameraCharacteristicsVendorTags.PORTRAIT_REPAIR)) == null) {
            return false;
        }
        if (i == 163) {
            return (num.intValue() & 1) == 1 || ((num.intValue() >> 1) & 1) == 1;
        }
        if (i == 171) {
            return ((num.intValue() >> 2) & 1) == 1 || ((num.intValue() >> 3) & 1) == 1;
        }
        if (i != 173) {
            return false;
        }
        return ((num.intValue() >> 4) & 1) == 1 || ((num.intValue() >> 5) & 1) == 1;
    }

    public boolean isSupportPreviewFullSize() {
        return isTagDefined(CaptureRequestVendorTags.PREVIEW_FULL_SIZE.getName());
    }

    public boolean isSupportPreviewInSensorZoom() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.INSENSOR_ZOOM;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && num.intValue() == CameraCharacteristicsVendorTags.PREVIEW_INSENSOR_ZOOM;
    }

    public boolean isSupportPreviewMirror() {
        return isTagDefined(CaptureRequestVendorTags.PREVIEW_MIRROR.getName());
    }

    public boolean isSupportQcomVideoHdr() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_VIDEO_HDR;
        if (isTagDefined(vendorTag.getName())) {
            return ((Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)).booleanValue();
        }
        return isVideoHdrEnabled() || isVideoMfnrEnabled();
    }

    public boolean isSupportQuickShot() {
        return isTagDefined(CaptureRequestVendorTags.IS_QUICK_SHOT.getName());
    }

    public boolean isSupportQuickshotIsoThresholds() {
        return isTagDefined(CameraCharacteristicsVendorTags.QUICKSHOT_SENSITIVITY.getName());
    }

    public boolean isSupportQvgaLux() {
        return isTagDefined(CaptureResultVendorTags.QVGA_LUX.getName());
    }

    public boolean isSupportRaw() {
        return contains((int[]) this.mCharacteristics.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES), 3);
    }

    public boolean isSupportRealBV() {
        return isTagDefined(CaptureResultVendorTags.REAL_BV.getName());
    }

    public boolean isSupportReduceBokehPreviewSize() {
        int[] bokehPreviewSizes = getBokehPreviewSizes();
        return bokehPreviewSizes != null && bokehPreviewSizes.length > 0;
    }

    public boolean isSupportRemosaicYuvLpnr() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.REMOSAIC_YUV_LPNR;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportReplaceSession() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.REPLACE_SESSION_SUPPORTED;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "isSupportReplaceSession: false", new Object[0]);
            return false;
        }
        Boolean bool = (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isSupportReplaceSession: " + bool, new Object[0]);
        return bool != null && bool.booleanValue();
    }

    public boolean isSupportSatFusionCalibrationData() {
        return isTagDefined(CameraCharacteristicsVendorTags.SAT_FUSION_SHOT_CALIBRATION_INFO.getName());
    }

    public boolean isSupportSatRawSize() {
        return isTagDefined(CaptureResultVendorTags.SAT_RAW_BUFFER_SIZE.getName());
    }

    public boolean isSupportSatZoomSplineData() {
        return isTagDefined(CameraCharacteristicsVendorTags.SAT_ZOOM_SPLINE.getName());
    }

    public boolean isSupportShutterTimestamp() {
        return isTagDefined(CaptureRequestVendorTags.SHUTTER_TIMESTAMP.getName());
    }

    public boolean isSupportSkinColor() {
        return isTagDefined(CaptureRequestVendorTags.SKIN_COLOR_TYPE.getName());
    }

    public boolean isSupportSlowMotionVideoConfiguration() {
        return isTagDefined(CameraCharacteristicsVendorTags.SLOW_MOTION_VIDEO_CONFIGURATIONS.getName());
    }

    public boolean isSupportSnapShotTorch() {
        return isTagDefined(CaptureRequestVendorTags.SNAP_SHOT_TORCH.getName());
    }

    public boolean isSupportSnapshotReqInfo() {
        return isTagDefined(CaptureRequestVendorTags.SNAPSHOT_REQ_INFO.getName());
    }

    public boolean isSupportSnapshotReqInfoResult() {
        return isTagDefined(CaptureResultVendorTags.SNAPSHOT_REQ_INFO.getName());
    }

    public boolean isSupportSuperNight() {
        return isTagDefined(CaptureRequestVendorTags.SUPER_NIGHT_SCENE_ENABLED.getName());
    }

    public boolean isSupportSuperNightBokeh() {
        return isTagDefined(CaptureRequestVendorTags.SUPER_NIGHT_BOKEH_ENABLED.getName());
    }

    public boolean isSupportSuperNightMfnr() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.MFNR_SUPER_NIGHT;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportSuperResolution() {
        return isTagDefined(CaptureRequestVendorTags.SUPER_RESOLUTION_ENABLED.getName());
    }

    public boolean isSupportSwMfnr() {
        return isTagDefined(CaptureRequestVendorTags.SW_MFNR_ENABLED.getName());
    }

    public boolean isSupportSwMfnrDisabled() {
        return isTagDefined(CaptureResultVendorTags.SW_MFNR_DISABLED.getName());
    }

    public boolean isSupportTargetZoom() {
        return isTagDefined(CaptureRequestVendorTags.TARGET_ZOOM.getName());
    }

    public boolean isSupportThermalAlgoDisableMask() {
        return isTagDefined(CaptureResultVendorTags.THERMAL_ALGO_DISABLE_MASK.getName());
    }

    public boolean isSupportThermalLevel() {
        return isTagDefined(CaptureRequestVendorTags.THERMAL_LEVEL.getName());
    }

    public boolean isSupportTrackEye() {
        Integer num;
        return (!isTrackFocusDefined() || (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, TrackFocusCharacteristicsTag.SUPPORT_TRACK_FOCUS)) == null || (num.intValue() & 2) == 0) ? false : true;
    }

    public boolean isSupportTrackFeatureEnable() {
        return isSupportTrackFocus() && isTagDefined(TrackFocusRequestTag.TRACK_FEATURE_ENABLED.getName());
    }

    public boolean isSupportTrackFocus() {
        Integer num;
        return (!isTrackFocusDefined() || (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, TrackFocusCharacteristicsTag.SUPPORT_TRACK_FOCUS)) == null || (num.intValue() & 1) == 0) ? false : true;
    }

    public boolean isSupportUltraWideLDC() {
        if (isTagDefined(CaptureRequestVendorTags.ULTRA_WIDE_LENS_DISTORTION_CORRECTION_LEVEL.getName())) {
            Log.d(TAG, "isSupportUltraWideLDC: true", new Object[0]);
            return true;
        }
        Log.d(TAG, "isSupportUltraWideLDC: false", new Object[0]);
        return false;
    }

    public boolean isSupportVHdrEIS() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.EIS_VHDR_SUPPORTED;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 1;
    }

    public boolean isSupportVideoBeauty() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BEAUTY;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoBeautyScreenshot() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BEAUTY_SCREENSHOT_SUPPORTED;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && num.intValue() == 1;
    }

    public boolean isSupportVideoBokeh1080P() {
        Integer[] numArr;
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BOKEH_SUPPORT_QUALITY;
        return !isTagDefined(vendorTag.getName()) || (numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) == null || numArr.length == 0 || Arrays.asList(numArr).contains(6);
    }

    public boolean isSupportVideoBokehAdjustBack() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BOKEH_ADJUEST;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoBokehAdjustFront() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BOKEH_FRONT_ADJUEST;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoBokehColorRetention() {
        if (getFacing() == 0) {
            return isSupportVideoBokehColorVersion() && isSupportVideoBokehColorRetentionFront();
        }
        return isSupportVideoBokehColorVersion() && isSupportVideoBokehColorRetentionBack();
    }

    public boolean isSupportVideoBokehColorRetentionBack() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_BOKEH_COLOR_RETENTION_BACK_MODE.getName());
    }

    public boolean isSupportVideoBokehColorRetentionFront() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_BOKEH_COLOR_RETENTION_FRONT_MODE.getName());
    }

    public boolean isSupportVideoBokehLevelBack() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_BOKEH_BACK_LEVEL.getName());
    }

    public boolean isSupportVideoBokehLevelFront() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_BOKEH_FRONT_LEVEL.getName());
    }

    public boolean isSupportVideoFilter() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_FILTER;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoFilterColorRetentionBack() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_COLOR_RENTENTION_BACK;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoFilterColorRetentionFront() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_COLOR_RENTENTION_FRONT;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportVideoFilterRequestTag() {
        return isTagDefined(CaptureRequestVendorTags.VIDEO_FILTER_ID.getName());
    }

    public boolean isSupportVideoHdr() {
        int[] iArr;
        if (isSupportQcomVideoHdr()) {
            return true;
        }
        VendorTag<CameraCharacteristics.Key<int[]>> vendorTag = CameraCharacteristicsVendorTags.HDR_KEY_AVAILABLE_HDR_MODES_VIDEO;
        return isTagDefined(vendorTag.getName()) && isTagDefined(CaptureRequestVendorTags.MTK_HDR_KEY_DETECTION_MODE.getName()) && (iArr = (int[]) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && iArr.length > 1;
    }

    public boolean isSupportVideoMasterFilter() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_MASTER_FILTER;
        return isTagDefined(vendorTag.getName()) && (num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && num.intValue() == 1;
    }

    public boolean isSupportWatermark() {
        return isTagDefined(CaptureRequestVendorTags.WATERMARK_APPLIEDTYPE.getName());
    }

    public boolean isSupportZeroDegreeOrientationImage() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.ENABLE_ZERO_DEGREE_ORIENTATION_IMAGE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.d(TAG, "isSupportZeroDegreeOrientationImage: false", new Object[0]);
            return false;
        }
        Integer num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        Log.d(TAG, "isSupportZeroDegreeOrientationImage: " + num, new Object[0]);
        return (num == null || (num.intValue() & 1) == 0) ? false : true;
    }

    public boolean isSupportZoomMapDisplay() {
        return isTagDefined(CaptureResultVendorTags.IS_SAT_MAP_DISPLAY.getName());
    }

    public boolean isSupportZoomMapEis() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_PIP_ZOOM_EIS;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 1;
    }

    public boolean isSupportZoomMapRect() {
        return isTagDefined(CaptureResultVendorTags.ZOOM_MAP_RECT.getName());
    }

    public boolean isSupported4K120Fps() {
        ArrayList arrayList = new ArrayList();
        for (Size size : getSupportedHighSpeedVideoSize()) {
            if (size.getWidth() == 3840) {
                for (Range<Integer> range : getSupportedHighSpeedVideoFPSRange(size)) {
                    String str = String.format(Locale.ENGLISH, "%dx%d:%d", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()), range.getUpper());
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList.contains("3840x2160:120");
    }

    public boolean isSupportedBeautyLens() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_BEAUTY_LENS;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && b.byteValue() > 0;
    }

    public boolean isSupportedBoKehFallBackEnable() {
        return isTagDefined(CaptureRequestVendorTags.BOKEH_FALL_BACK_ENABLE.getName());
    }

    public boolean isSupportedBokehFallback() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_BOKEH_FALLBACK;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 1;
    }

    public boolean isSupportedCaptureRaw10() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.CONTROL_CAPTURE_MFNR_RAW10_SUPPORT;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportedCinematicVideo() {
        return isTagDefined(CaptureRequestVendorTags.CINEMATIC_VIDEO_ENABLED.getName());
    }

    @Deprecated
    public boolean isSupportedColorEnhance() {
        boolean z = false;
        if (!o000Oo0.OooO0O0.OooO0oo()) {
            return false;
        }
        if (this.mSupportedColorEnhance == null) {
            VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.COLOR_ENHANCE;
            Boolean bool = isTagDefined(vendorTag.getName()) ? (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag) : null;
            if (bool != null && bool.booleanValue()) {
                z = true;
            }
            this.mSupportedColorEnhance = Boolean.valueOf(z);
        }
        return this.mSupportedColorEnhance.booleanValue();
    }

    public boolean isSupportedHistogramStats() {
        return isTagDefined(CaptureRequestVendorTags.HISTOGRAM_STATS_ENABLED.getName());
    }

    public boolean isSupportedQcfa() {
        Byte b;
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.IS_QCFA_SENSOR;
        return isTagDefined(vendorTag.getName()) && (b = (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && b.byteValue() == 1;
    }

    public boolean isSupportedRealSquare() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.REAL_SQUARE;
        Integer num = isTagDefined(vendorTag.getName()) ? (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag) : null;
        return num != null && num.intValue() == 1;
    }

    public boolean isSupportedUWSpecshot() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.IS_SUPPORT_UWSPECSHOT;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValue(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isSupportedVideoLogFormat() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.LOG_FORMAT;
        if (isTagDefined(vendorTag.getName())) {
            return ((Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)).booleanValue();
        }
        return false;
    }

    public boolean isSupportedVideoMiMovie() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_MIMOVIE;
        if (isTagDefined(vendorTag.getName())) {
            return ((Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)).booleanValue();
        }
        return false;
    }

    public boolean isTagDefined(String str) {
        HashSet<String> hashSet = this.mCaptureRequestVendorKeys;
        return hashSet != null && hashSet.contains(str);
    }

    public boolean isTeleOISSupported() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.TELE_OIS_SUPPORTED;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "isTeleOISSupported: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isTeleX() {
        VendorTag<CameraCharacteristics.Key<Byte>> vendorTag = CameraCharacteristicsVendorTags.TELEX;
        Byte b = isTagDefined(vendorTag.getName()) ? (Byte) VendorTagHelper.getValue(this.mCharacteristics, vendorTag) : null;
        Log.d(TAG, "isTeleX: " + b, new Object[0]);
        return b != null && b.byteValue() == 1;
    }

    public boolean isTrackAFQualityDefined() {
        return isTagDefined(TrackFocusCharacteristicsTag.QUALITY_SUPPORTED.getName());
    }

    public boolean isUltraPixelModeSupportQuickShotNextCapture() {
        return (this.mQuickShotNextCaptureMask & 64) != 0;
    }

    public boolean isUltraPixelPhotographySupported(Size size) {
        if (size == null) {
            return false;
        }
        for (CameraSize cameraSize : getSupportedOutputStreamSizes(33)) {
            if (size.getWidth() == cameraSize.getWidth() && size.getHeight() == cameraSize.getHeight()) {
                return true;
            }
        }
        return false;
    }

    public boolean isUltraPixelRawPhotographySupported(Size size) {
        List<CameraSize> supportedOutputSizeWithAssignedMode;
        if (size != null && (supportedOutputSizeWithAssignedMode = getSupportedOutputSizeWithAssignedMode(32, 33011)) != null && supportedOutputSizeWithAssignedMode.size() > 0) {
            for (CameraSize cameraSize : supportedOutputSizeWithAssignedMode) {
                if (cameraSize.width >= size.getWidth() && cameraSize.height >= size.getHeight()) {
                    Log.d(TAG, "isUltraPixelRawPhotographySupported size:" + cameraSize.toString(), new Object[0]);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isUltraPixelSupportMFNRAlgo() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.MFNR_ALGO_SUPPORTED_MODULE;
        return (!isTagDefined(vendorTag.getName()) || (num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) == null || (num.intValue() & 4) == 0) ? false : true;
    }

    public boolean isVideoBeautyForceEis() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.VIDEO_BEAUTY_FORCE_EIS;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isVideoHdr10ModeDefined() {
        return isTagDefined(HDR10Characteristics.AVAILABLE_CONFIGURATIONS.getName());
    }

    public boolean isVideoHdr10ModeSupported(int i) {
        if (!isVideoHdr10ModeDefined()) {
            Log.w(TAG, "isCurrentDeviceSupportHdr10 AVAILABLE_CONFIGURATIONS is not defined", new Object[0]);
            return false;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, HDR10Characteristics.AVAILABLE_CONFIGURATIONS);
        if (numArr == null || numArr.length == 0) {
            Log.w(TAG, "isCurrentDeviceSupportHdr10.support is null", new Object[0]);
            return false;
        }
        for (int i2 = 0; i2 < numArr.length; i2 += 3) {
            if (numArr[i2].intValue() == i) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean isVideoHdr10ValueDefined() {
        return isTagDefined(HDR10Characteristics.SUPPORT_VIDEO_HDR10.getName());
    }

    public boolean isVideoHdrEnabled() {
        return isTagDefined(CaptureRequestVendorTags.XIAOMI_VIDEO_HDR_ENABLED.getName());
    }

    public boolean isVideoMfnrEnabled() {
        return isTagDefined(CaptureRequestVendorTags.QCOM_VIDEO_MFHDR_ENABLED.getName());
    }

    public boolean isVideoNightNeedCloseEV() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPER_NIGHT_VIDEO_NEED_CLOSE_EV;
        if (isTagDefined(vendorTag.getName())) {
            Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            return num != null && num.intValue() == 1;
        }
        Log.d(TAG, "isVideoNightNeedCloseEV not defined", new Object[0]);
        return false;
    }

    public boolean isVideoNightNeedReopenCamera() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPER_NIGHT_VIDEO_NEED_REOPEN_CAMERA;
        if (isTagDefined(vendorTag.getName())) {
            Integer num = (Integer) VendorTagHelper.getValue(this.mCharacteristics, vendorTag);
            return num != null && num.intValue() == 1;
        }
        Log.d(TAG, "isVideoNightNeedReopenCamera not defined", new Object[0]);
        return false;
    }

    public boolean isZoomRatioSupported() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_ZOOM_RATIO_TAG;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean isZoomSupported() {
        return getMaxZoomRatio() > 1.0f;
    }

    public boolean isdynamicFpsSupported() {
        Integer[] numArr;
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.DYNAMIC_FPS_SUPPORTED;
        return isTagDefined(vendorTag.getName()) && (numArr = (Integer[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && numArr.length % 2 == 0;
    }

    public boolean isdynamicFpsSupportedByCameraIds(int i) {
        Integer[] numArr;
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.DYNAMIC_FPS_SUPPORTED;
        if (isTagDefined(vendorTag.getName()) && (numArr = (Integer[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && numArr.length > 0 && numArr.length % 2 == 0) {
            for (int i2 = 0; i2 < numArr.length; i2 += 2) {
                if (numArr[i2].intValue() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isdynamicFpsSupportedByCameraIdsAndFps(int i, int i2) {
        Integer[] numArr;
        VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag = CameraCharacteristicsVendorTags.DYNAMIC_FPS_SUPPORTED;
        if (isTagDefined(vendorTag.getName()) && (numArr = (Integer[]) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && numArr.length > 0 && numArr.length % 2 == 0) {
            for (int i3 = 0; i3 < numArr.length; i3 += 2) {
                if (numArr[i3].intValue() == i && numArr[i3 + 1].intValue() == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean proPhotoMfnrAlgoSupported() {
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.MFNR_ALGO_SUPPORTED_MODULE;
        if (!isTagDefined(vendorTag.getName())) {
            Log.i(TAG, "MFNR_ALGO: MFNR_ALGO_SUPPORTED_MODULE not defined", new Object[0]);
            return false;
        }
        Integer num = (Integer) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        Log.i(TAG, "MFNR_ALGO: " + num, new Object[0]);
        return (num == null || (num.intValue() & 1) == 0) ? false : true;
    }

    public void setOperatingMode(int i) {
        this.mOperatingMode = i;
    }

    @Deprecated
    public boolean supportAiEnhancedVideo() {
        return getAiVideoColorCorrectionVersion() >= 1;
    }

    public boolean supportHalJsonBeautyItem() {
        Integer num;
        VendorTag<CameraCharacteristics.Key<Integer>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_BEAUTY_OPTIONS;
        return (!isTagDefined(vendorTag.getName()) || (num = (Integer) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) == null || num.intValue() == 0) ? false : true;
    }

    public List<Integer> supportMasterFilterQuality() {
        return supportVideoQuality(CameraCharacteristicsVendorTags.MASTER_FILTER_QUALITY_SUPPORTED);
    }

    public boolean supportMoonAutoFocus() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_MOON_AUTO_FOCUS;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Boolean bool = (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        if (bool == null) {
            Log.e(TAG, "supportMoonAutoFocus tag value:null", new Object[0]);
            return false;
        }
        Log.e(TAG, "supportMoonAutoFocus:" + bool.booleanValue(), new Object[0]);
        return bool.booleanValue();
    }

    public boolean supportNearRangeMode() {
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_NEAR_RANGE_MODE;
        if (!isTagDefined(vendorTag.getName())) {
            return false;
        }
        Boolean bool = (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (isSatFallbackDisable() && isSupportFallbackRoleId()) {
            return zBooleanValue;
        }
        return false;
    }

    public boolean supportPhysicCameraId() {
        Boolean bool;
        VendorTag<CameraCharacteristics.Key<Boolean>> vendorTag = CameraCharacteristicsVendorTags.SUPPORT_PHYSIC_CAMERA_ID;
        return isTagDefined(vendorTag.getName()) && (bool = (Boolean) VendorTagHelper.getValueQuietly(this.mCharacteristics, vendorTag)) != null && bool.booleanValue();
    }

    public boolean supportSATUltraWideLDCEnable() {
        return isTagDefined(CaptureRequestVendorTags.SAT_ULTRA_WIDE_LENS_DISTORTION_CORRECTION_ENABLE.getName());
    }

    public List<Integer> supportSuperNightVideoQuality() {
        return supportVideoQuality(CameraCharacteristicsVendorTags.SUPER_NIGHT_VIDEO_QUALITY_SUPPORTED);
    }

    public List<Integer> supportVhdrQuality() {
        return supportVideoQuality(CameraCharacteristicsVendorTags.VHDR_QUALITY_SUPPORTED);
    }

    public List<Integer> supportVideoQuality(VendorTag<CameraCharacteristics.Key<Integer[]>> vendorTag) {
        ArrayList arrayList = new ArrayList();
        String name = vendorTag.getName();
        if (!isTagDefined(name)) {
            Log.w(TAG, name + " is not defined", new Object[0]);
            return arrayList;
        }
        Integer[] numArr = (Integer[]) VendorTagHelper.getValueSafely(this.mCharacteristics, vendorTag);
        if (numArr == null || numArr.length < 1) {
            Log.w(TAG, name + ": is null or length < 1", new Object[0]);
            return arrayList;
        }
        if (numArr.length % 2 != 0) {
            Log.w(TAG, name + " support.length % 2 != 0", new Object[0]);
            return arrayList;
        }
        Log.d(TAG, name + ": " + Arrays.toString(numArr), new Object[0]);
        for (int i = 0; i < numArr.length; i += 2) {
            arrayList.add(Integer.valueOf(ComponentConfigVideoQuality.wrapQuality(numArr[i].intValue(), numArr[i + 1].intValue())));
        }
        return arrayList;
    }

    public boolean supportVideoSatQualityTag() {
        return isTagDefined(CameraCharacteristicsVendorTags.SUPPORTED_VIDEO_SAT_QUALITY_RANGE.getName());
    }

    public List<CameraSize> getSupportedOutputSizeWithAssignedMode(int i, int i2) {
        String str = i2 + "_" + i;
        if (this.mCameraBufferMap.containsKey(str)) {
            return this.mCameraBufferMap.get(str);
        }
        StreamConfigurationMap streamConfigurationMap = getStreamConfigurationMap(i2);
        if (streamConfigurationMap == null) {
            this.mCameraBufferMap.put(str, new ArrayList(0));
            return this.mCameraBufferMap.get(str);
        }
        if (!o000Oo0.OooO00o.o000o0o0().o0OOoOOO()) {
            List<CameraSize> listConvertToPictureSize = convertToPictureSize(streamConfigurationMap.getOutputSizes(i));
            this.mCameraBufferMap.put(str, listConvertToPictureSize);
            return listConvertToPictureSize;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(convertToPictureSize(streamConfigurationMap.getHighResolutionOutputSizes(i)));
        arrayList.addAll(convertToPictureSize(streamConfigurationMap.getOutputSizes(i)));
        this.mCameraBufferMap.put(str, arrayList);
        return arrayList;
    }

    private Size matchBokehSize(float f, Size[] sizeArr) {
        if (Math.abs(f - 1.3333333f) < 0.02d) {
            return sizeArr[0];
        }
        if (Math.abs(f - 1.7777777f) < 0.02d) {
            return sizeArr[1];
        }
        return sizeArr[2];
    }

    public <T> List<CameraSize> getSupportedOutputSizeWithAssignedMode(Class<T> cls) {
        return getSupportedOutputSizeWithTargetMode(cls, this.mOperatingMode);
    }
}
