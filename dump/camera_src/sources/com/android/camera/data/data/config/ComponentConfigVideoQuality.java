package com.android.camera.data.data.config;

import android.graphics.SurfaceTexture;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import com.android.camera.CameraAppImpl;
import com.android.camera.CameraSettings;
import com.android.camera.CameraSize;
import com.android.camera.R;
import com.android.camera.data.data.ComponentData;
import com.android.camera.data.data.ComponentDataItem;
import com.android.camera.data.provider.DataProvider;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.loader.camera2.Camera2DataContainer;
import com.android.camera2.CameraCapabilities;
import com.android.camera2.CameraCapabilitiesUtil;
import com.android.camera2.MiCustomFpsRange;
import com.ot.pubsub.util.t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o000Oo0.OooO00o;
import o000Oo0.OooO0O0;

/* JADX INFO: loaded from: classes.dex */
public class ComponentConfigVideoQuality extends ComponentData {
    public static final int FPS_120 = 120;
    public static final int FPS_24 = 24;
    public static final int FPS_30 = 30;
    public static final int FPS_60 = 60;
    public static final String QUALITY_1080P_24FPS = "6,24";
    public static final String QUALITY_1080P_30FPS = "6";
    public static final String QUALITY_1080P_60FPS = "6,60";
    public static final String QUALITY_4K_120FPS = "8,120";
    public static final String QUALITY_4K_24FPS = "8,24";
    public static final String QUALITY_4K_30FPS = "8";
    public static final String QUALITY_4K_60FPS = "8,60";
    public static final String QUALITY_720P_30FPS = "5";
    public static final String QUALITY_8K_24FPS = "3001,24";
    public static final String QUALITY_8K_30FPS = "3001";
    public static final int SIZE_1080P = 1536;
    public static final int SIZE_4K = 2048;
    public static final int SIZE_720P = 1280;
    public static final int SIZE_8K = 768256;
    public static final int SIZE_MASK = 8;
    public static final int SUPPORT_MASK = 16777216;
    private static final String TAG = "ComponentConfigVideoQuality";
    private SparseBooleanArray mAutoFitSupportBooleanArray;
    private ComponentConfigVideoSubFPS mComponentConfigVideoSubFps;
    private ComponentConfigVideoSubQuality mComponentConfigVideoSubQuality;
    private SparseBooleanArray mCurrentSupportArray;
    private int mDefaultValue;

    public static final class QualityLimitation {
        public int mMaxFPS;
        public int mMaxSize;
        public int mMinFPS;
        public int mMinSize;
        public List<Integer> mSpecifiedRange;

        private QualityLimitation() {
        }

        public static QualityLimitation createFromSupportedQualities(List<Integer> list) {
            QualityLimitation qualityLimitation = new QualityLimitation();
            qualityLimitation.judgeMaxAndMinValues(list);
            return qualityLimitation;
        }

        private void judgeMaxAndMinValues(List<Integer> list) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                int subSize = ComponentConfigVideoQuality.getSubSize(iIntValue);
                int i = iIntValue ^ subSize;
                this.mMaxSize = Math.max(this.mMaxSize, subSize);
                this.mMinSize = Math.min(this.mMinSize, subSize);
                this.mMaxFPS = Math.max(this.mMaxFPS, i);
                this.mMinFPS = Math.min(this.mMinFPS, i);
            }
        }

        public int getCurrentMaxSupportQuality() {
            return this.mMaxFPS | this.mMaxSize;
        }

        public boolean inRegion(int i) {
            int subSize = ComponentConfigVideoQuality.getSubSize(i);
            return inRegion(subSize, i ^ subSize);
        }

        public QualityLimitation(int i, int i2, int i3, int i4) {
            this.mMaxSize = i;
            this.mMinSize = i2;
            this.mMaxFPS = i3;
            this.mMinFPS = i4;
        }

        private boolean inRegion(int i, int i2) {
            List<Integer> list = this.mSpecifiedRange;
            if (list != null) {
                if (!list.isEmpty()) {
                    if (!this.mSpecifiedRange.contains(Integer.valueOf(i | i2))) {
                        return false;
                    }
                } else {
                    throw new RuntimeException("specifiedRange  empty!!");
                }
            }
            return i >= this.mMinSize && i <= this.mMaxSize && i2 >= this.mMinFPS && i2 <= this.mMaxFPS;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WrappedFPS {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WrappedSize {
    }

    public ComponentConfigVideoQuality(DataItemConfig dataItemConfig) {
        super(dataItemConfig);
        this.mDefaultValue = 1566;
        this.mComponentConfigVideoSubQuality = new ComponentConfigVideoSubQuality(dataItemConfig, this);
        this.mComponentConfigVideoSubFps = new ComponentConfigVideoSubFPS(dataItemConfig, this);
    }

    private void fillSpecifiedCameraIdQualities(int i, List<Integer> list, QualityLimitation qualityLimitation) {
        CameraCapabilities capabilities = Camera2DataContainer.getInstance().getCapabilities(i);
        if (capabilities == null) {
            return;
        }
        fillSupportedVideoQualities(list, CameraCapabilitiesUtil.getSupportedOutputSizeWithTargetMode(capabilities, MediaRecorder.class, 32772), qualityLimitation, null, i, capabilities);
    }

    private void fillSupportedVideoQualities(List<Integer> list, List<CameraSize> list2, QualityLimitation qualityLimitation, List<Integer> list3, int i, CameraCapabilities cameraCapabilities) {
        init720P(list, list2, qualityLimitation, list3, i, cameraCapabilities);
        init1080P(list, list2, qualityLimitation, list3, i, cameraCapabilities);
        init4K(list, list2, qualityLimitation, list3, i, cameraCapabilities);
        init8K(list, list2, qualityLimitation, list3, i, cameraCapabilities);
    }

    private boolean filterInByInitLimitationAndSpecifiedRange(int i, QualityLimitation qualityLimitation, List<Integer> list) {
        if (list == null || list.isEmpty()) {
            if (qualityLimitation == null) {
                return true;
            }
            return qualityLimitation.inRegion(i);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == i) {
                if (qualityLimitation == null) {
                    return true;
                }
                return qualityLimitation.inRegion(i);
            }
        }
        return false;
    }

    private boolean filterInBySpecifiedRange(int i, List<Integer> list) {
        if (list == null) {
            return false;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == i) {
                return true;
            }
        }
        return false;
    }

    private ComponentDataItem generateItemByQuality(int i, boolean z) {
        String string;
        String str;
        int i2;
        String str2;
        String str3;
        if (i == 1310) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_720p, 30);
            str = "5";
            i2 = R.drawable.ic_config_720p_30;
        } else if (i == 1560) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_1080p_24fps);
            str = QUALITY_1080P_24FPS;
            i2 = R.drawable.ic_config_1080p_24;
        } else if (i == 1566) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_1080p, 30);
            str = "6";
            i2 = R.drawable.ic_config_1080p_30;
        } else if (i == 1596) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_1080p_60fps, 60);
            str = QUALITY_1080P_60FPS;
            i2 = R.drawable.ic_config_1080p_60;
        } else if (i == 2072) {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_4kuhd_24fps);
            str = QUALITY_4K_24FPS;
            i2 = R.drawable.ic_config_4k_24;
        } else if (i != 2078) {
            i2 = R.drawable.ic_config_4k_60;
            if (i == 2108) {
                string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_4kuhd_60fps, 60);
                str = QUALITY_4K_60FPS;
            } else if (i == 2168) {
                string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_4kuhd, 120);
                str = QUALITY_4K_120FPS;
            } else {
                if (i != 768280) {
                    if (i != 768286) {
                        str3 = null;
                        i2 = -1;
                        str2 = null;
                    } else {
                        string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_8kuhd);
                        str = "3001";
                        i2 = R.drawable.ic_config_8k_30;
                    }
                    ComponentDataItem componentDataItem = new ComponentDataItem(str3, i2, i2, str2);
                    componentDataItem.mIsDisabled = !z;
                    return componentDataItem;
                }
                string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_8k_24fps_uhd);
                str = QUALITY_8K_24FPS;
                i2 = R.drawable.ic_config_8k_24;
            }
        } else {
            string = CameraAppImpl.getAndroidContext().getString(R.string.pref_video_quality_entry_4kuhd, 30);
            str = "8";
            i2 = R.drawable.ic_config_4k_30;
        }
        String str4 = str;
        str2 = string;
        str3 = str4;
        ComponentDataItem componentDataItem2 = new ComponentDataItem(str3, i2, i2, str2);
        componentDataItem2.mIsDisabled = !z;
        return componentDataItem2;
    }

    private void generateItems(List<Integer> list, List<Integer> list2, QualityLimitation qualityLimitation, QualityLimitation qualityLimitation2, int i) {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            boolean zInRegion = qualityLimitation.inRegion(iIntValue);
            sparseBooleanArray.put(iIntValue, zInRegion);
            sparseBooleanArray2.put(iIntValue, zInRegion);
        }
        this.mCurrentSupportArray = sparseBooleanArray2;
        if (list2.isEmpty()) {
            sparseBooleanArray = sparseBooleanArray2;
        } else {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = it2.next().intValue();
                sparseBooleanArray.put(iIntValue2, qualityLimitation2.inRegion(iIntValue2));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iKeyAt = sparseBooleanArray.keyAt(i2);
            arrayList.add(generateItemByQuality(iKeyAt, sparseBooleanArray.get(iKeyAt)));
        }
        this.mAutoFitSupportBooleanArray = sparseBooleanArray2;
        this.mItems = arrayList;
        if (isTwoComponent()) {
            int iTransToQualityInteger = transToQualityInteger(getPreferComponentValue(i));
            int subSize = getSubSize(iTransToQualityInteger);
            this.mComponentConfigVideoSubQuality.generateQualityItems(sparseBooleanArray, iTransToQualityInteger ^ subSize);
            this.mComponentConfigVideoSubFps.generateFPSItems(sparseBooleanArray, qualityLimitation, subSize);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportVideoSAT", type = 0)
    public static int getMappedVideoQualityFlag(String str, boolean z) {
        str.hashCode();
        switch (str) {
            case "3001,24":
                return z ? 8192 : 32;
            case "5":
                return z ? 256 : 1;
            case "6":
                return z ? 512 : 2;
            case "8":
                return z ? 2048 : 8;
            case "3001":
                return z ? 16384 : 64;
            case "6,60":
                return z ? 1024 : 4;
            case "8,24":
                return z ? 32768 : 128;
            case "8,60":
                return z ? 4096 : 16;
            default:
                return 0;
        }
    }

    private String getMaxSizeWithSameFPS(int i, SparseBooleanArray sparseBooleanArray) {
        if (sparseBooleanArray == null) {
            return null;
        }
        int subSize = i ^ getSubSize(i);
        int iMax = 0;
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iKeyAt = sparseBooleanArray.keyAt(i2);
            if (sparseBooleanArray.get(iKeyAt)) {
                int subSize2 = getSubSize(iKeyAt);
                if (subSize == (iKeyAt ^ subSize2)) {
                    iMax = iMax == 0 ? subSize2 : Math.max(iMax, subSize2);
                }
            }
        }
        if (iMax != 0) {
            return transToQualityString(iMax, subSize);
        }
        return null;
    }

    private String getMinFPSWithSameSize(int i, SparseBooleanArray sparseBooleanArray) {
        int subSize;
        if (sparseBooleanArray == null) {
            return null;
        }
        int subSize2 = getSubSize(i);
        int iMin = 0;
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            int iKeyAt = sparseBooleanArray.keyAt(i2);
            if (sparseBooleanArray.get(iKeyAt) && subSize2 == (subSize = getSubSize(iKeyAt))) {
                int i3 = iKeyAt ^ subSize;
                iMin = iMin == 0 ? i3 : Math.min(iMin, i3);
            }
        }
        if (iMin != 0) {
            return transToQualityString(subSize2, iMin);
        }
        return null;
    }

    public static int getSubSize(int i) {
        return (i >> 8) << 8;
    }

    private void init1080P(List<Integer> list, List<CameraSize> list2, QualityLimitation qualityLimitation, List<Integer> list3, int i, CameraCapabilities cameraCapabilities) {
        if (list2.contains(new CameraSize(1920, 1080)) && CamcorderProfile.hasProfile(i, 6)) {
            if (filterInBySpecifiedRange(1560, list3)) {
                list.add(1560);
            }
            if (filterInByInitLimitationAndSpecifiedRange(1566, qualityLimitation, list3)) {
                list.add(1566);
            }
            if (filterInByInitLimitationAndSpecifiedRange(1596, qualityLimitation, list3) && isSupport60FPS(1920, 1080, cameraCapabilities)) {
                list.add(1596);
            }
        }
    }

    private void init4K(List<Integer> list, List<CameraSize> list2, QualityLimitation qualityLimitation, List<Integer> list3, int i, CameraCapabilities cameraCapabilities) {
        if (OooO00o.o000o0o0().oo0oO0() && list2.contains(new CameraSize(3840, 2160)) && CamcorderProfile.hasProfile(i, CameraSettings.get4kProfile())) {
            if (filterInBySpecifiedRange(2072, list3) || (CameraCapabilitiesUtil.isSupport4K24Fps(cameraCapabilities) && filterInByInitLimitationAndSpecifiedRange(2072, qualityLimitation, list3))) {
                list.add(2072);
            }
            if (filterInByInitLimitationAndSpecifiedRange(2078, qualityLimitation, list3)) {
                list.add(2078);
            }
            if (filterInByInitLimitationAndSpecifiedRange(2108, qualityLimitation, list3) && isSupport60FPS(3840, 2160, cameraCapabilities)) {
                list.add(2108);
            }
            if (filterInByInitLimitationAndSpecifiedRange(2168, qualityLimitation, list3) && CameraCapabilitiesUtil.isSupported4K120Fps(cameraCapabilities)) {
                list.add(2168);
            }
        }
    }

    private void init720P(List<Integer> list, List<CameraSize> list2, QualityLimitation qualityLimitation, List<Integer> list3, int i, CameraCapabilities cameraCapabilities) {
        if (list2.contains(new CameraSize(SIZE_720P, 720)) && CamcorderProfile.hasProfile(i, 5) && filterInByInitLimitationAndSpecifiedRange(1310, qualityLimitation, list3)) {
            list.add(1310);
        }
    }

    private void init8K(List<Integer> list, List<CameraSize> list2, QualityLimitation qualityLimitation, List<Integer> list3, int i, CameraCapabilities cameraCapabilities) {
        if (is8KCamcorderSupported(list2, i)) {
            if (!OooO00o.o000o0o0().o0o0Oo() && filterInByInitLimitationAndSpecifiedRange(768280, qualityLimitation, list3)) {
                list.add(768280);
            }
            if (OooO00o.o000o0o0().o00OOO() || CameraCapabilitiesUtil.get8KMaxFpsSupported(cameraCapabilities) <= 24 || !filterInByInitLimitationAndSpecifiedRange(768286, qualityLimitation, list3)) {
                return;
            }
            list.add(768286);
        }
    }

    private void initUsageLimitationAndDefaultValue(QualityLimitation qualityLimitation, List<Integer> list, int i, CameraCapabilities cameraCapabilities, int i2, int i3) {
        this.mDefaultValue = 0;
        if (CameraSettings.isAutoZoomEnabled(i3)) {
            qualityLimitation.mMinSize = 1536;
            qualityLimitation.mMaxSize = 1536;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
        }
        if (CameraSettings.isAiEnhancedVideoEnabled(i3)) {
            List<Integer> listTransToSpecifiedRange = transToSpecifiedRange(OooO00o.o000o0o0().Oooo0());
            qualityLimitation.mSpecifiedRange = listTransToSpecifiedRange;
            this.mDefaultValue = listTransToSpecifiedRange.contains(1566) ? 1566 : 1310;
        }
        if (CameraSettings.isVhdrOn(cameraCapabilities, i3)) {
            List<Integer> listSupportVhdrQuality = CameraCapabilitiesUtil.supportVhdrQuality(cameraCapabilities);
            if (listSupportVhdrQuality.isEmpty()) {
                qualityLimitation.mMaxSize = 2048;
                qualityLimitation.mMinFPS = 30;
                qualityLimitation.mMaxFPS = 30;
            } else {
                qualityLimitation.mSpecifiedRange = listSupportVhdrQuality;
            }
            this.mDefaultValue = 1566;
        }
        if (CameraSettings.isSuperEISEnabled(i3)) {
            qualityLimitation.mMinSize = 1536;
            qualityLimitation.mMaxSize = 1536;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
            this.mDefaultValue = 1566;
        }
        if (CameraSettings.getFlashMode(i3) == ComponentConfigFlash.FLASH_VALUE_SCREEN_HALO) {
            qualityLimitation.mMaxSize = 1536;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
            this.mDefaultValue = 1566;
        }
        if (CameraSettings.isMasterFilterOn(i3)) {
            qualityLimitation.mMinSize = SIZE_720P;
            qualityLimitation.mMaxSize = SIZE_720P;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
            this.mDefaultValue = 1310;
            if (CameraSettings.getVideoMasterFilter() != 200) {
                List<Integer> listSupportMasterFilterQuality = CameraCapabilitiesUtil.supportMasterFilterQuality(cameraCapabilities);
                if (listSupportMasterFilterQuality.isEmpty()) {
                    qualityLimitation.mMaxSize = 1536;
                    this.mDefaultValue = 1566;
                } else {
                    qualityLimitation.mSpecifiedRange = listSupportMasterFilterQuality;
                }
            }
        }
        if (cameraCapabilities != null && (CameraSettings.isFaceBeautyOn(i3, null) || CameraSettings.isVideoBokehProOn())) {
            qualityLimitation.mMinSize = SIZE_720P;
            qualityLimitation.mMaxSize = SIZE_720P;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
            this.mDefaultValue = 1310;
            String[] supportVideoBokehQualities = CameraCapabilitiesUtil.getSupportVideoBokehQualities(cameraCapabilities);
            if (supportVideoBokehQualities != null) {
                for (String str : supportVideoBokehQualities) {
                    int i4 = Integer.parseInt(str);
                    if (5 < i4) {
                        qualityLimitation.mMaxSize = i4 << 8;
                    }
                }
                if (qualityLimitation.mMaxSize >= 1536) {
                    this.mDefaultValue = 1566;
                }
                qualityLimitation.mSpecifiedRange = transToSpecifiedRange(supportVideoBokehQualities);
            } else if (OooO00o.o000o0o0().o0O0o0OO() && ((CameraCapabilitiesUtil.isSupportVideoBokeh1080P(cameraCapabilities) || CameraSettings.isFaceBeautyOn(i3, null)) && (!CameraSettings.isFaceBeautyOn(i3, null) || !CameraSettings.isVideoBokehProOn()))) {
                qualityLimitation.mMaxSize = 1536;
                this.mDefaultValue = 1566;
            }
        }
        if (CameraSettings.isProVideoLogOpen(i3)) {
            qualityLimitation.mMinSize = 2048;
            qualityLimitation.mMaxSize = 2048;
            qualityLimitation.mMinFPS = 30;
            qualityLimitation.mMaxFPS = 30;
            this.mDefaultValue = 2078;
        }
        if (this.mDefaultValue == 0) {
            if (i3 != 161) {
                if (i3 != 214) {
                    if (i == 1) {
                        this.mDefaultValue = 1566;
                    } else if (i == 0) {
                        this.mDefaultValue = transToQualityInteger(CameraSettings.getDefaultValueByKey("pref_video_quality_key"));
                    }
                } else if (CameraSettings.isSuperNightVideo4kSupported() && list.contains(1560)) {
                    this.mDefaultValue = 1560;
                } else if (i == 1) {
                    this.mDefaultValue = 1566;
                } else if (i == 0) {
                    this.mDefaultValue = transToQualityInteger(CameraSettings.getDefaultValueByKey("pref_video_quality_key"));
                }
            } else if (OooO00o.o000o0o0().o000ooO0()) {
                this.mDefaultValue = 1310;
            } else {
                this.mDefaultValue = 1566;
            }
            if (qualityLimitation.inRegion(this.mDefaultValue)) {
                return;
            }
            this.mDefaultValue = qualityLimitation.getCurrentMaxSupportQuality();
        }
    }

    private boolean is8KCamcorderSupported(List<CameraSize> list, int i) {
        return OooO00o.o000o0o0().oo0oO0() && list.contains(new CameraSize(7680, 4320)) && CamcorderProfile.hasProfile(i, CameraSettings.get8kProfile());
    }

    private boolean isSupport60FPS(int i, int i2, CameraCapabilities cameraCapabilities) {
        List<MiCustomFpsRange> supportedCustomFpsRange = CameraCapabilitiesUtil.getSupportedCustomFpsRange(cameraCapabilities);
        if (supportedCustomFpsRange != null && !supportedCustomFpsRange.isEmpty()) {
            for (MiCustomFpsRange miCustomFpsRange : supportedCustomFpsRange) {
                if (miCustomFpsRange.getWidth() == i && miCustomFpsRange.getHeight() == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int transToQualityInteger(String str) {
        String[] strArrSplit = str.split(t.b);
        return strArrSplit.length == 1 ? wrapQuality(Integer.valueOf(strArrSplit[0]).intValue(), 30) : wrapQuality(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
    }

    private String transToQualityString(int i) {
        int subSize = getSubSize(i);
        return transToQualityString(subSize, i ^ subSize);
    }

    private List<Integer> transToSpecifiedRange(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Integer.valueOf(transToQualityInteger(str)));
        }
        return arrayList;
    }

    public static int wrapQuality(int i, int i2) {
        return (i << 8) | i2;
    }

    @Override // com.android.camera.data.data.ComponentData
    public boolean checkValueValid(int i, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(TAG, "checkValueValid: invalid value: " + str, new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.ComponentData
    public boolean disableUpdate() {
        return this.mItems == null || this.mItems.size() == 1 || supprotedItemsSize(this.mItems) <= 1;
    }

    public ComponentConfigVideoSubFPS getComponentConfigVideoSubFps() {
        return this.mComponentConfigVideoSubFps;
    }

    public ComponentConfigVideoSubQuality getComponentConfigVideoSubQuality() {
        return this.mComponentConfigVideoSubQuality;
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getComponentValue(int i) {
        return getPreferComponentValue(i, "");
    }

    public String getComponentValueDivideFPS(int i) {
        String[] strArrSplit = getComponentValue(i).split(t.b);
        return strArrSplit.length == 1 ? "" : strArrSplit[1];
    }

    public String getComponentValueDivideSize(int i) {
        String componentValue = getComponentValue(i);
        String[] strArrSplit = componentValue.split(t.b);
        return strArrSplit.length == 1 ? componentValue : strArrSplit[0];
    }

    @Override // com.android.camera.data.data.ComponentData
    @NonNull
    public String getDefaultValue(int i) {
        int i2 = this.mDefaultValue;
        return i2 == 0 ? "6" : transToQualityString(i2);
    }

    @Override // com.android.camera.data.data.ComponentData
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return R.string.pref_video_quality_title;
    }

    @Override // com.android.camera.data.data.ComponentData
    @NonNull
    @JacocoForceIgnore
    public List<ComponentDataItem> getItems() {
        if (this.mItems == null) {
            Log.e(TAG, "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getKey(int i) {
        if (i == 161) {
            return CameraSettings.KEY_CAMERA_FUN_VIDEO_QUALITY;
        }
        if (i == 169) {
            return CameraSettings.KEY_CAMERA_FASTMOTION_QUALITY;
        }
        if (i != 180) {
            return (i == 214 && CameraSettings.isSuperNightVideo4kSupported()) ? CameraSettings.KEY_CAMERA_SUPER_NIGHT_VIDEO_QUALITY : "pref_video_quality_key";
        }
        return CameraSettings.KEY_CAMERA_PRO_VIDEO_QUALITY;
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getPersistValue(int i) {
        return super.getComponentValue(i);
    }

    @Override // com.android.camera.data.data.ComponentData
    public String getPreferComponentValue(int i) {
        return getPreferComponentValue(i, "");
    }

    public boolean isSupportSpecifiedVideoQuality(int i, int i2, String str) {
        if (str == null) {
            throw new RuntimeException("unknown quality");
        }
        ArrayList arrayList = new ArrayList();
        fillSpecifiedCameraIdQualities(i2, arrayList, null);
        if (arrayList.isEmpty()) {
            return false;
        }
        int iTransToQualityInteger = transToQualityInteger(str);
        Iterator<Integer> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == iTransToQualityInteger) {
                return true;
            }
        }
        return false;
    }

    public boolean isTwoComponent() {
        if (this.mItems != null && !this.mItems.isEmpty()) {
            Iterator<ComponentDataItem> it = this.mItems.iterator();
            while (it.hasNext()) {
                if (it.next().mValue.startsWith("3001")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    public void reInit(int i, int i2, CameraCapabilities cameraCapabilities, int i3) {
        List<CameraSize> supportedOutputSizeWithAssignedMode;
        QualityLimitation qualityLimitation;
        ArrayList arrayList = new ArrayList();
        List<Integer> arrayList2 = new ArrayList<>();
        QualityLimitation qualityLimitation2 = new QualityLimitation(SIZE_8K, SIZE_720P, 120, 24);
        if (i3 != 0) {
            qualityLimitation2.mMaxSize = 2048;
            qualityLimitation2.mMaxFPS = 30;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        if (i != 161) {
            supportedOutputSizeWithAssignedMode = null;
            if (i != 162) {
                if (i == 169) {
                    qualityLimitation2.mMaxSize = 2048;
                    qualityLimitation2.mMaxFPS = 30;
                    qualityLimitation2.mMinFPS = 30;
                    if (i2 == 0) {
                        fillSpecifiedCameraIdQualities(0, arrayList3, qualityLimitation2);
                    }
                } else if (i != 180) {
                    if (i == 204) {
                        arrayList2.add(1566);
                    } else if (i != 214) {
                        if (i == 217) {
                            arrayList2.add(1566);
                        } else if (i != 218) {
                            switch (i) {
                                case 207:
                                    arrayList2.add(1566);
                                    break;
                                case 208:
                                    arrayList2.add(2078);
                                    break;
                                case 209:
                                case 210:
                                case 211:
                                    supportedOutputSizeWithAssignedMode = CameraCapabilitiesUtil.getSupportedOutputSizeWithAssignedMode(cameraCapabilities, SurfaceTexture.class);
                                    arrayList2.add(1310);
                                    if (!OooO0O0.f10406OooOoOO && !OooO0O0.f10408OooOoo0 && !OooO00o.o000o0o0().o000ooO0()) {
                                        arrayList2.add(1566);
                                    }
                                    break;
                                default:
                                    return;
                            }
                        } else {
                            supportedOutputSizeWithAssignedMode = CameraCapabilitiesUtil.getSupportedOutputSizeWithAssignedMode(cameraCapabilities, SurfaceTexture.class);
                            arrayList2.add(1310);
                            if (!OooO0O0.f10406OooOoOO) {
                                arrayList2.add(1566);
                            }
                        }
                    } else if (CameraSettings.isSuperNightVideo4kSupported()) {
                        arrayList2 = CameraCapabilitiesUtil.supportSuperNightVideoQuality(cameraCapabilities);
                    } else {
                        qualityLimitation2.mMaxSize = 1536;
                        qualityLimitation2.mMaxFPS = 30;
                    }
                } else if (i2 == 0) {
                    fillSpecifiedCameraIdQualities(0, arrayList3, qualityLimitation2);
                }
            } else if (i2 == 0) {
                fillSpecifiedCameraIdQualities(0, arrayList3, qualityLimitation2);
                if (OooO00o.o000o0o0().o0OoO0oo() && Camera2DataContainer.getInstance().getVideoSATCameraId() != -1 && CameraCapabilitiesUtil.getCameraId(cameraCapabilities) != Camera2DataContainer.getInstance().getStandaloneMacroCameraId() && !CameraSettings.isTeleMacro(i)) {
                    z = true;
                }
            }
        } else {
            supportedOutputSizeWithAssignedMode = CameraCapabilitiesUtil.getSupportedOutputSizeWithAssignedMode(cameraCapabilities, SurfaceTexture.class);
            arrayList2.add(1310);
            if (!OooO0O0.f10406OooOoOO) {
                arrayList2.add(1566);
            }
        }
        boolean z2 = z;
        fillSupportedVideoQualities(arrayList, supportedOutputSizeWithAssignedMode == null ? CameraCapabilitiesUtil.getSupportedOutputSizeWithTargetMode(cameraCapabilities, MediaRecorder.class, 32772) : supportedOutputSizeWithAssignedMode, qualityLimitation2, arrayList2, i2, cameraCapabilities);
        QualityLimitation qualityLimitationCreateFromSupportedQualities = QualityLimitation.createFromSupportedQualities(arrayList);
        initUsageLimitationAndDefaultValue(qualityLimitationCreateFromSupportedQualities, arrayList, i2, cameraCapabilities, i3, i);
        if (z2) {
            initUsageLimitationAndDefaultValue(qualityLimitation2, arrayList, i2, cameraCapabilities, i3, i);
            qualityLimitation = qualityLimitation2;
        } else {
            if (qualityLimitationCreateFromSupportedQualities.mSpecifiedRange == null) {
                qualityLimitationCreateFromSupportedQualities.mSpecifiedRange = arrayList;
            }
            qualityLimitation = qualityLimitationCreateFromSupportedQualities;
        }
        generateItems(arrayList, arrayList3, qualityLimitationCreateFromSupportedQualities, qualityLimitation, i);
    }

    public void resetIfNeed(String str, DataProvider.ProviderEditor providerEditor) {
        providerEditor.remove(str);
    }

    @Override // com.android.camera.data.data.ComponentData
    public void setComponentValue(int i, String str) {
        super.setComponentValue(i, str);
    }

    public void setComponentValueDivideFPS(int i, String str) {
        String componentValueDivideSize = getComponentValueDivideSize(i);
        if (!TextUtils.isEmpty(str)) {
            componentValueDivideSize = componentValueDivideSize + t.b + str;
        }
        setComponentValue(i, componentValueDivideSize);
    }

    public void setComponentValueDivideSize(int i, String str) {
        String componentValueDivideFPS = getComponentValueDivideFPS(i);
        if (!TextUtils.isEmpty(componentValueDivideFPS)) {
            str = str + t.b + componentValueDivideFPS;
        }
        setComponentValue(i, str);
    }

    public String getPreferComponentValue(int i, String str) {
        if (!TextUtils.isEmpty(str) && checkValueValid(i, str)) {
            return str;
        }
        String persistValue = getPersistValue(i);
        int iTransToQualityInteger = transToQualityInteger(persistValue);
        SparseBooleanArray sparseBooleanArray = this.mCurrentSupportArray;
        if (sparseBooleanArray == null || sparseBooleanArray.get(iTransToQualityInteger)) {
            return persistValue;
        }
        String minFPSWithSameSize = getMinFPSWithSameSize(iTransToQualityInteger, this.mAutoFitSupportBooleanArray);
        if (minFPSWithSameSize != null) {
            return minFPSWithSameSize;
        }
        String maxSizeWithSameFPS = getMaxSizeWithSameFPS(iTransToQualityInteger, this.mAutoFitSupportBooleanArray);
        return maxSizeWithSameFPS != null ? maxSizeWithSameFPS : getDefaultValue(i);
    }

    private String transToQualityString(int i, int i2) {
        if (i2 == 30) {
            return (i >> 8) + "";
        }
        return (i >> 8) + t.b + i2;
    }
}
