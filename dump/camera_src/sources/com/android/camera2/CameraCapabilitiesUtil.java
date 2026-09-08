package com.android.camera2;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import com.android.camera.CameraSize;
import com.android.camera2.vendortag.struct.BinningSrData;
import com.android.camera2.vendortag.struct.SatFusionCalibrationData;
import com.android.camera2.vendortag.struct.SatZoomSplineData;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public class CameraCapabilitiesUtil {
    public static List<CameraSize> convertToPictureSize(CameraCapabilities cameraCapabilities, Size[] sizeArr) {
        return cameraCapabilities.convertToPictureSize(sizeArr);
    }

    public static boolean disableRtStreamForSrExceptFistFrame(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.disableRtStreamForSrExceptFistFrame();
    }

    public static boolean disableRtStreamForSrRequired(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.disableRtStreamForSrRequired();
    }

    public static int get8KMaxFpsSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.get8KMaxFpsSupported();
    }

    public static Rect getActiveArraySize(final CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getActiveArraySize(cameraCapabilities.isSupportDynamicFovCrop() ? Arrays.stream(cameraCapabilities.getSupportFovCropModes()).anyMatch(new IntPredicate() { // from class: com.android.camera2.OooO0o
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return CameraCapabilitiesUtil.lambda$getActiveArraySize$0(cameraCapabilities, i);
            }
        }) : false);
    }

    public static int getAiColorCorrectionVersion(CameraCapabilities cameraCapabilities, boolean z) {
        return cameraCapabilities.getAiColorCorrectionVersion(z);
    }

    public static int getAiShutterSupport(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getAiShutterSupport();
    }

    public static int getAnchorFrameMask(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return 0;
        }
        return cameraCapabilities.getAnchorFrameMask();
    }

    public static int getBeautyAlgoType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getBeautyAlgoType();
    }

    public static int getBeautyVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getBeautyVersion();
    }

    public static int getBinningFactor(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getBinningFactor();
    }

    public static BinningSrData getBinningSrData(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getBinningSrData();
    }

    public static CameraSize getBokeBufferSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getBokeBufferSize();
    }

    public static CameraSize getBokehPreviewSize(CameraCapabilities cameraCapabilities, float f) {
        return cameraCapabilities.getBokehPreviewSize(f);
    }

    public static byte[] getCameraCalibrationData(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCameraCalibrationData();
    }

    public static CameraCharacteristics getCameraCharacteristics(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCameraCharacteristics();
    }

    public static int getCameraId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCameraId();
    }

    public static int getCameraRoleId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCameraRoleId();
    }

    public static int[] getCameraRoleIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCameraRoleIds();
    }

    public static HashSet<String> getCaptureRequestVendorKeys(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getCaptureRequestVendorKeys();
    }

    public static CameraSize getCustomManualPictureSize(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities.getCustomManualPictureSize(i);
    }

    public static int getCvLensVersion(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return 0;
        }
        return cameraCapabilities.getCvLensVersion();
    }

    public static int getDualBokehVendorId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getDualBokehVendorId();
    }

    public static int getEndOfStreamType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getEndOfStreamType();
    }

    public static Range<Integer> getExposureCompensationRange(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getExposureCompensationRange();
    }

    public static Rational getExposureCompensationRational(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getExposureCompensationRational();
    }

    public static float getExposureCompensationStep(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return 0.0f;
        }
        return cameraCapabilities.getExposureCompensationStep();
    }

    public static Range<Long> getExposureTimeRange(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getExposureTimeRange();
    }

    public static float getExtendedMaxZoomCaps(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getExtendedMaxZoomCaps();
    }

    public static int getFacing(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getFacing();
    }

    public static int[] getFusionPhysicalIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getFusionPhysicalIds();
    }

    public static byte getHDRMsnrType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getHDRMsnrType();
    }

    public static String getHalJsonBeautyOptions(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getHalJsonBeautyOptions();
    }

    public static int getHighQualityQuickShotThresholdCount(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getHighQualityQuickShotThresholdCount();
    }

    public static HighSpeedVideoConfiguration[] getHighSpeedVideoConfigs(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getHighSpeedVideoConfigs();
    }

    public static boolean getHistogramValue(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.getHistogramValue();
    }

    public static Range<Integer> getIsoRange(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getIsoRange();
    }

    public static int getLiveShotSupportedUsePreviewValue(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getLiveShotSupportedUsePreviewValue();
    }

    public static int[] getMDEVList(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getPortraitMDEVList();
    }

    public static int getMaxExposureCompensation(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMaxExposureCompensation();
    }

    public static int getMaxFaceCount(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return 0;
        }
        return cameraCapabilities.getMaxFaceCount();
    }

    public static float getMaxFocusDistance(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMaxFocusDistance();
    }

    public static int getMaxIso(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMaxIso();
    }

    public static int getMaxJpegSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMaxJpegSize();
    }

    public static float getMaxZoomRatio(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return 1.0f;
        }
        return cameraCapabilities.getMaxZoomRatio();
    }

    public static float getMiAlgoASDVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMiAlgoASDVersion();
    }

    public static int getMinIso(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMinIso();
    }

    public static float getMinZoomRatio(CameraCapabilities cameraCapabilities, float f) {
        return cameraCapabilities == null ? f : cameraCapabilities.getMinZoomRatio(f);
    }

    public static float getMinimumFocusDistance(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMinimumFocusDistance();
    }

    public static int getMiviSuperNightSupportedMask(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getMiviSuperNightSupportedMask();
    }

    public static int getOperatingMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getOperatingMode();
    }

    public static int getOptimalMasterBokeh1XId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getOptimalMasterBokeh1XId();
    }

    public static Size getOptimalMasterBokeh1XSize(CameraCapabilities cameraCapabilities, String str, int i) {
        return cameraCapabilities.getOptimalMasterBokeh1XSize(str, i);
    }

    public static int getOptimalMasterBokehId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getOptimalMasterBokehId();
    }

    public static Size getOptimalMasterBokehSize(CameraCapabilities cameraCapabilities, String str, int i) {
        return cameraCapabilities.getOptimalMasterBokehSize(str, i);
    }

    public static Size getOptimalPictureBokehSize(CameraCapabilities cameraCapabilities, String str, boolean z) {
        return cameraCapabilities.getOptimalPictureBokehSize(str, z);
    }

    public static int getOptimalSlaveBokeh1XId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getOptimalSlaveBokeh1XId();
    }

    public static Size getOptimalSlaveBokeh1XSize(CameraCapabilities cameraCapabilities, String str, int i) {
        return cameraCapabilities.getOptimalSlaveBokeh1XSize(str, i);
    }

    public static int getOptimalSlaveBokehId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getOptimalSlaveBokehId();
    }

    public static Size getOptimalSlaveBokehSize(CameraCapabilities cameraCapabilities, String str, int i) {
        return cameraCapabilities.getOptimalSlaveBokehSize(str, i);
    }

    public static Set<String> getPhysicalCameraIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getPhysicalCameraIds();
    }

    public static Size getPixelModeCustomSize(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities != null) {
            return cameraCapabilities.getPixelModeCustomSize();
        }
        return null;
    }

    public static float getPortraitBokehZoomRatio(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getPortraitBokehZoomRatio();
    }

    public static Map<Integer, Float> getPortraitBokehZoomRatioMap(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities == null ? Collections.emptyMap() : cameraCapabilities.getPortraitBokehZoomRatioMap();
    }

    public static int[] getPortraitLightingArray(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getPortraitLightingArray();
    }

    public static int getPortraitLightingVersion(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities != null) {
            return cameraCapabilities.getPortraitLightingVersion();
        }
        return 1;
    }

    public static Range<Integer> getPreferBokehFpsRange(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getPreferBokehFpsRange();
    }

    public static long getQuickShotBackBokehDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackBokehDelayTime();
    }

    public static long getQuickShotBackBokehHdrDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackBokehHdrDelayTime();
    }

    public static long getQuickShotBackHdrDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackHdrDelayTime();
    }

    public static long getQuickShotBackMacroModeDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackMacroModeDelayTime();
    }

    public static long getQuickShotBackNormalCaptureDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackNormalCaptureDelayTime();
    }

    public static long getQuickShotBackSRCaptureDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackSRCaptureDelayTime();
    }

    public static long getQuickShotBackSuperNightSeDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotBackSuperNightSeDelayTime();
    }

    public static long getQuickShotFaceBeautyDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotFaceBeautyDelayTime();
    }

    public static long getQuickShotFrontBokehDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotFrontBokehDelayTime();
    }

    public static long getQuickShotFrontHdrDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotFrontHdrDelayTime();
    }

    public static long getQuickShotFrontNormalCaptureDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotFrontNormalCaptureDelayTime();
    }

    public static long getQuickShotUWDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotUWDelayTime();
    }

    public static long getQuickShotWideDelayTime(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickShotWideDelayTime();
    }

    public static List<RoleIdAndQuickshotNoSRZoomRange> getQuickshotNoSRZoomRange(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getQuickshotNoSRZoomRange();
    }

    private static String getRearUltraPixelPhotography(CameraCapabilities cameraCapabilities) {
        int[] iArrO0000o0O = o000Oo0.OooO00o.o000o0o0().o0000o0O();
        if (cameraCapabilities != null && iArrO0000o0O != null && iArrO0000o0O.length > 0) {
            int cameraRoleId = getCameraRoleId(cameraCapabilities);
            boolean zContains = ((List) Arrays.stream(iArrO0000o0O).boxed().collect(Collectors.toList())).contains(Integer.valueOf(cameraRoleId));
            if (zContains && cameraRoleId == 0) {
                return o000Oo0.OooO00o.o000o0o0().o0000OoO();
            }
            if (zContains && cameraRoleId == 21) {
                return o000Oo0.OooO00o.o000o0o0().o0000oo0();
            }
            if (zContains && cameraRoleId == 20) {
                return o000Oo0.OooO00o.o000o0o0().o0000OOo();
            }
            if (zContains && cameraRoleId == 23) {
                return o000Oo0.OooO00o.o000o0o0().o0000o();
            }
        }
        return o000Oo0.OooO00o.o000o0o0().o0000OoO();
    }

    public static int getRearUltraPixelPhotographyIndex(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o000Oo0o(getRearUltraPixelPhotography(cameraCapabilities));
    }

    public static SatFusionCalibrationData[] getSatFusionCalibrationDataArray(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSatFusionCalibrationDataArray();
    }

    public static SatZoomSplineData[] getSatZoomSplineData(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSatZoomSplineData();
    }

    public static int getScreenLightBrightness(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getScreenLightBrightness();
    }

    public static int getSensorOrientation(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSensorOrientation();
    }

    public static int[] getSharpnessRange(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getSharpnessRange();
    }

    public static int getSoundTimeWhenAnchor(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSoundTimeWhenAnchor();
    }

    public static List<CameraSize> getSuperNightLimitSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSuperNightLimitSize();
    }

    public static int getSuperNightManualEvMappingMask(CameraCapabilities cameraCapabilities, int i) {
        if (cameraCapabilities == null) {
            return 0;
        }
        return cameraCapabilities.getSuperNightManualEvMappingMask(i);
    }

    public static float getSuperNightManualEvMappingValue(CameraCapabilities cameraCapabilities, float f, int i, boolean z) {
        return cameraCapabilities.getSuperNightManualEvMappingValue(f, i, z);
    }

    public static Range<Float> getSuperNightSEZoomRatioRange(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSuperNightSEZoomRatioRange();
    }

    public static Range<Float> getSupportAiShutterRange(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportAiShutterRange();
    }

    public static Integer[] getSupportQuickshotIsoThresholds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportQuickshotIsoThresholds();
    }

    public static String[] getSupportVideoBokehQualities(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportVideoBokehQualities();
    }

    public static int[] getSupportedAWBModes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedAWBModes();
    }

    public static int[] getSupportedAntiBandingModes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedAntiBandingModes();
    }

    public static int[] getSupportedColorEffects(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedColorEffects();
    }

    public static List<MiCustomFpsRange> getSupportedCustomFpsRange(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedCustomFpsRange();
    }

    public static List<CameraSize> getSupportedFakeSatJpegSizes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedFakeSatJpegSizes();
    }

    public static List<CameraSize> getSupportedFakeSatYuvSizes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedFakeSatYuvSizes();
    }

    public static int[] getSupportedFlashModes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedFlashModes();
    }

    public static int[] getSupportedFocusModes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedFocusModes();
    }

    public static Range<Integer>[] getSupportedFpsRange(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedFpsRange();
    }

    public static int getSupportedHardwareLevel(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedHardwareLevel();
    }

    public static int getSupportedHdrType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedHdrType();
    }

    public static List<CameraSize> getSupportedHeicOutputStreamSizes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedHeicOutputStreamSizes();
    }

    public static Range<Integer>[] getSupportedHighSpeedVideoFPSRange(CameraCapabilities cameraCapabilities, Size size) {
        return cameraCapabilities.getSupportedHighSpeedVideoFPSRange(size);
    }

    public static Size[] getSupportedHighSpeedVideoSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedHighSpeedVideoSize();
    }

    public static List<CameraSize> getSupportedOutputSizeWithAssignedMode(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities.getSupportedOutputSizeWithAssignedMode(i);
    }

    public static <T> List<CameraSize> getSupportedOutputSizeWithTargetMode(CameraCapabilities cameraCapabilities, Class<T> cls, int i) {
        return cameraCapabilities.getSupportedOutputSizeWithTargetMode(cls, i);
    }

    public static List<CameraSize> getSupportedOutputStreamSizes(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities.getSupportedOutputStreamSizes(i);
    }

    public static List<CameraSize> getSupportedThumbnailSizes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedThumbnailSizes();
    }

    public static Range<Integer> getSupportedVideoExposureDelay(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedVideoExposureDelay();
    }

    public static Range<Integer> getSupportedVideoTimelapseVideo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getSupportedVideoTimelapseVideo();
    }

    public static int getThresholdForLimitNightTip(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities != null) {
            return cameraCapabilities.getThresholdForLimitNightTip();
        }
        return 0;
    }

    public static HashMap<Integer, Float> getThresholdZoomValue(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.getThresholdZoomValue();
    }

    public static CameraSize getTuningBufferSize(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities.getTuningBufferSize(i);
    }

    public static Size getUltraPixelPhotographyRearSize(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o000Oo(getRearUltraPixelPhotography(cameraCapabilities));
    }

    public static int getVideoHdrSupportSetFreqValue(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getVideoHdrSupportSetFreqValue();
    }

    public static int getVideoLogFormat(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getVideoLogFormat();
    }

    public static int getVideoSatSupportedQualities(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getVideoSatSupportedQualities();
    }

    public static float getViewAngle(CameraCapabilities cameraCapabilities, boolean z) {
        return cameraCapabilities.getViewAngle(z);
    }

    public static int getXiaomiYuvFormat(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getXiaomiYuvFormat();
    }

    public static List<Size> getZoomMapSizes(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.getZoomMapSizes();
    }

    public static float[] getZoomRatiosMapForSmartFOV(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities == null ? new float[0] : cameraCapabilities.getZoomRatiosMapForSmartFOV();
    }

    public static boolean hasStandaloneHeicStreamConfigurations(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.hasStandaloneHeicStreamConfigurations();
    }

    public static boolean is1080P60FpsEISSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.is1080P60FpsEISSupported();
    }

    public static boolean is30fpsDynamicSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.is30fpsDynamicSupported();
    }

    public static boolean is4K60FpsEISSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.is4K60FpsEISSupported();
    }

    public static boolean is60fpsDynamicSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.is60fpsDynamicSupported();
    }

    public static boolean is8KCamcorderSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.is8KCamcorderSupported();
    }

    @TargetApi(23)
    public static boolean isAELockSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAELockSupported();
    }

    public static boolean isAERegionSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAERegionSupported();
    }

    public static boolean isAFRegionSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAFRegionSupported();
    }

    public static boolean isASDSceneSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isASDSceneSupported();
    }

    @TargetApi(23)
    public static boolean isAWBLockSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAWBLockSupported();
    }

    public static boolean isAdaptiveSnapshotSizeInSatModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAdaptiveSnapshotSizeInSatModeSupported();
    }

    public static boolean isAddScanIn3ALockStatus(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAddScanIn3ALockStatus();
    }

    public static boolean isAiMoonEffectEnableSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAiMoonEffectEnableSupported();
    }

    public static boolean isAiPortraitDeblurSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAiPortraitDeblurSupported();
    }

    public static boolean isAiShutterDenoiseEnable(CameraCapabilities cameraCapabilities) {
        return isCaptureAiShutterDenoiseEnable(cameraCapabilities) || isPortraitAiShutterDenoiseEnable(cameraCapabilities);
    }

    public static boolean isAnchorFrameType(CameraCapabilities cameraCapabilities, int i, int i2) {
        return cameraCapabilities != null && cameraCapabilities.isAnchorFrameType(i, i2);
    }

    public static boolean isAsdAlgorithmEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAsdAlgorithmEnable();
    }

    public static boolean isAsdDirtyEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAsdDirtyEnable();
    }

    public static boolean isAsdEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAsdEnabled();
    }

    public static boolean isAutoFocusSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isAutoFocusSupported();
    }

    public static boolean isBackSoftLightSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBackSoftLightSupported();
    }

    public static boolean isBackwardCaptureSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBackwardCaptureSupported();
    }

    public static boolean isBeautyFrontTsBackArc(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBeautyFrontTsBackArc();
    }

    public static boolean isBeautyModeDependTsVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBeautyModeDependTsVersion();
    }

    public static boolean isBeautyModeTextureVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBeautyModeTextureVersion();
    }

    public static boolean isBeautyNewModeTsVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBeautyNewModeTsVersion();
    }

    public static boolean isBeautyTrueSightAlgo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBeautyTrueSightAlgo();
    }

    public static boolean isBokehFpsRangeDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBokehFpsRangeDefined();
    }

    public static boolean isBurstCaptureSupportRepeating(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isBurstCaptureSupportRepeating();
    }

    public static boolean isCaptureAiShutterDenoiseEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureAiShutterDenoiseEnable();
    }

    public static boolean isCaptureAiShutterEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureAiShutterEnable();
    }

    public static boolean isCaptureAiShutterHDREnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureAiShutterHDREnable();
    }

    public static boolean isCaptureExpTimeDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureExpTimeDefined();
    }

    public static boolean isCaptureModeBackSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureModeBackSupportQuickShotNextCapture();
    }

    public static boolean isCaptureModeFrontSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureModeFrontSupportQuickShotNextCapture();
    }

    public static boolean isCaptureModeMacroSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureModeMacroSupportQuickShotNextCapture();
    }

    public static boolean isCaptureModeUltraWideSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCaptureModeUltraWideSupportQuickShotNextCapture();
    }

    public static boolean isCinematicPhotoSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCinematicPhotoSupported();
    }

    public static boolean isCloneStreamOptimizationSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCloneStreamOptimizationSupported();
    }

    public static boolean isColorEnhanceEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isColorEnhanceEnabled();
    }

    public static boolean isCurrentQualitySupportEis(CameraCapabilities cameraCapabilities, int i, int i2) {
        return cameraCapabilities != null && cameraCapabilities.isCurrentQualitySupportEis(i, i2);
    }

    public static boolean isCurrentQualitySupportHdr10(CameraCapabilities cameraCapabilities, int i, int i2, int i3) {
        return cameraCapabilities != null && cameraCapabilities.isCurrentQualitySupportHdr10(i, i2, i3);
    }

    public static boolean isCyberFocusVersion2(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isCyberFocusVersion2();
    }

    public static boolean isDebugInfoAsWatermarkSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDebugInfoAsWatermarkSupported();
    }

    public static boolean isDefinedSnapshotQuickviewStreamMask(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDefinedSnapshotQuickviewStreamMask();
    }

    public static boolean isDisableHeifGpuRotationInPixelMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDisableHeifGpuRotationInPixelMode();
    }

    public static boolean isDisableMfnrForMfnrHDR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDisableMfnrForMfnrHDR();
    }

    public static boolean isDisableRtStreamForHDRAllFrame(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDisableRtStreamForHDRAllFrame();
    }

    public static boolean isDisableRtStreamForHDROnlyFistFrame(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDisableRtStreamForHDROnlyFistFrame();
    }

    public static boolean isDisableRtStreamForHDRRequired(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDisableRtStreamForHDRRequired();
    }

    public static boolean isDngPostProc(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDngPostProc();
    }

    public static boolean isDualVideoKeepCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDualVideoKeepCapture();
    }

    public static boolean isDynamicFpsConfigSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isDynamicFpsConfigSupported();
    }

    public static boolean isEISNeedReopenCamera(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isEISNeedReopenCamera();
    }

    public static boolean isEISPreviewSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isEISPreviewSupported();
    }

    public static boolean isExposureMeteringSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isExposureMeteringSupported();
    }

    public static boolean isFaceAnimationFrontDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFaceAnimationDefined();
    }

    public static boolean isFaceAnimationSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFaceAnimationSupported();
    }

    public static boolean isFakeSatEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFakeSatEnable();
    }

    public static boolean isFakeSatV1Supported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFakeSatV1Supported();
    }

    public static boolean isFakeSatV2Supported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFakeSatV2Supported();
    }

    public static boolean isFlashSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFlashSupported();
    }

    public static boolean isFlawDetectEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFlawDetectEnable();
    }

    public static boolean isForceDisableLLS(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isForceDisableLLS();
    }

    public static boolean isFovcSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFovcSupported();
    }

    public static boolean isFrameByFrameSuperNightSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFrameByFrameSuperNightSupported();
    }

    public static boolean isFusionSRZSLSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isFusionSRZSLSupported();
    }

    public static boolean isHDRModeSupportSnapshotQuickviewStream(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHDRModeSupportSnapshotQuickviewStream();
    }

    public static boolean isHdrThermalDetectionSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHdrThermalDetectionSupported();
    }

    public static boolean isHdsrZSLSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHdsrZSLSupported();
    }

    public static boolean isHeicSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHeicSupported();
    }

    public static boolean isHighPerformanceSessionKeySupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighPerformanceSessionKeySupported();
    }

    public static boolean isHighQualityQuickShotLimitMnfrInputNumFramesEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotLimitMnfrInputNumFramesEnabled();
    }

    public static boolean isHighQualityQuickShotSupportBackBokehHDR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportBackBokehHDR();
    }

    public static boolean isHighQualityQuickShotSupportBackBokehMFNR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportBackBokehMFNR();
    }

    public static boolean isHighQualityQuickShotSupportFrontBokeh(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportFrontBokeh();
    }

    public static boolean isHighQualityQuickShotSupportFrontHDR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportFrontHDR();
    }

    public static boolean isHighQualityQuickShotSupportFrontMFNR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportFrontMFNR();
    }

    public static boolean isHighQualityQuickShotSupportMacroMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportMacroMode();
    }

    public static boolean isHighQualityQuickShotSupportSatHDR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportSatHDR();
    }

    public static boolean isHighQualityQuickShotSupportSatHDRSR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportSatHDRSR();
    }

    public static boolean isHighQualityQuickShotSupportSatMFNR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportSatMFNR();
    }

    public static boolean isHighQualityQuickShotSupportSatSuperNight(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportSatSuperNight();
    }

    public static boolean isHighQualityQuickShotSupportSatSuperResolution(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isHighQualityQuickShotSupportSatSuperResolution();
    }

    public static boolean isIncomplete(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.isIncomplete();
    }

    public static boolean isLLSSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isLLSSupported();
    }

    public static boolean isLegacyBeautyVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isLegacyBeautyVersion();
    }

    public static boolean isLevelBeautyVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isLevelBeautyVersion();
    }

    public static boolean isLightingVersion1(CameraCapabilities cameraCapabilities) {
        return getPortraitLightingVersion(cameraCapabilities) <= 1 && !isSupportCvLens(cameraCapabilities);
    }

    public static boolean isLightingVersion2(CameraCapabilities cameraCapabilities) {
        return getPortraitLightingVersion(cameraCapabilities) == 2 && !isSupportCvLens(cameraCapabilities);
    }

    public static boolean isMFNRBokehSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMFNRBokehSupported();
    }

    public static boolean isMacroHdrMutex(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMacroHdrMutex();
    }

    public static boolean isMakeups2TsVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMakeups2TsVersion();
    }

    public static boolean isMfnrMacroZoomSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMfnrMacroZoomSupported();
    }

    public static boolean isMiviBokehSuperNightSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMiviBokehSuperNightSupported();
    }

    public static boolean isMiviNightModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMiviNightModeSupported();
    }

    public static boolean isMiviNightSeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMiviNightSeSupported();
    }

    public static boolean isMiviSatSuperNightSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMiviSatSuperNightSupported();
    }

    public static boolean isMixedQuickShotSupportBackPortrait(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportBackPortrait();
    }

    public static boolean isMixedQuickShotSupportFrontMFNR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportFrontMFNR();
    }

    public static boolean isMixedQuickShotSupportFrontPortrait(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportFrontPortrait();
    }

    public static boolean isMixedQuickShotSupportMacroMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportMacroMode();
    }

    public static boolean isMixedQuickShotSupportPixelMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportPixelMode();
    }

    public static boolean isMixedQuickShotSupportSatMFNR(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMixedQuickShotSupportSatMFNR();
    }

    public static boolean isMotionDetectionSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMotionDetectionSupported();
    }

    public static boolean isMtkAiShutterVersionOne(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMtkAiShutterVersionOne();
    }

    public static boolean isMtkAiShutterVersionTwo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMtkAiShutterVersionTwo();
    }

    public static boolean isMtkIsp7(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMtkIsp7();
    }

    public static boolean isNeedReplaceSrWithMfnr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isNeedReplaceSrWithMfnr();
    }

    public static boolean isNewMakeupsDependBeautyVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isNewMakeupsDependBeautyVersion();
    }

    public static boolean isNightCaptureDisabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isNightCaptureDisabled();
    }

    public static boolean isNoneBeautyModeTsVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isNoneBeautyModeTsVersion();
    }

    public static boolean isOnlySupportMasterFilter720P(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isOnlySupportMasterFilter720P();
    }

    public static boolean isOnlySupportTorchFlash(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isOnlySupportTorchFlash();
    }

    public static boolean isPartialMetadataSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPartialMetadataSupported();
    }

    public static boolean isPortraitAiShutterDenoiseEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPortraitAiShutterDenoiseEnable();
    }

    public static boolean isPortraitAiShutterEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPortraitAiShutterEnable();
    }

    public static boolean isPortraitAiShutterHDREnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPortraitAiShutterHDREnable();
    }

    public static boolean isPortraitModeSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return false;
        }
        return getFacing(cameraCapabilities) == 0 ? cameraCapabilities.isPortraitModeFrontSupportQuickShotNextCapture() : cameraCapabilities.isPortraitModeBackSupportQuickShotNextCapture();
    }

    public static boolean isPortraitRepairDefaultOn(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities != null && cameraCapabilities.isPortraitRepairDefaultOn(i);
    }

    public static boolean isPortraitSupportMFNRAlgo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPortraitSupportMFNRAlgo();
    }

    public static boolean isPreCaptureSupportAF(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isPreCaptureSupportAF();
    }

    public static boolean isProVideoLogEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isProVideoLogEnabled();
    }

    public static boolean isQuickCameraSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isQuickCameraSupported();
    }

    public static boolean isRawMutexWithUltraPixel(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().OooOOoo() && !isSupportUltraPixelRaw(cameraCapabilities);
    }

    public static boolean isReal8K(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isReal8K();
    }

    public static boolean isRemosaicDetecedSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isRemosaicDetecedSupported();
    }

    public static boolean isSFEParameterSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSFEParameterSupported();
    }

    public static boolean isSRModeSupportSnapshotQuickviewStream(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSRModeSupportSnapshotQuickviewStream();
    }

    public static boolean isSatFallbackDisable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSatFallbackDisable();
    }

    public static boolean isSatFallbackEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSatFallbackEnable();
    }

    public static boolean isSatFusionShotSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSatFusionShotSupported();
    }

    public static boolean isSatPipSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSatPipSupported();
    }

    public static boolean isScreenLightHintSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isScreenLightHintSupported();
    }

    public static boolean isScreenLightLevelSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isScreenLightLevelSupported();
    }

    public static boolean isSensorDepurpleDisable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSensorDepurpleDisable();
    }

    public static boolean isSensorHdrSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSensorHdrSupported();
    }

    public static boolean isSessionKeyDefined(CameraCapabilities cameraCapabilities, String str) {
        return cameraCapabilities != null && cameraCapabilities.isSessionKeyDefined(str);
    }

    public static boolean isShowPortraitRepairIcon(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities != null && cameraCapabilities.isShowPortraitRepairIcon(i);
    }

    public static boolean isSkipPreviewBufferSupportedForBokehNight(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSkipPreviewBufferSupportedForBokehNight();
    }

    public static boolean isSkipPreviewBufferSupportedForSE(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSkipPreviewBufferSupportedForSE();
    }

    public static boolean isSkipPreviewBufferSupportedForSuperNight(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSkipPreviewBufferSupportedForSuperNight();
    }

    public static boolean isSmoothDependBeautyVersion(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSmoothDependBeautyVersion();
    }

    public static boolean isSmoothTransitionEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSmoothTransitionEnabled();
    }

    public static boolean isSpecshotModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSpecshotModeSupported();
    }

    public static boolean isSuperNightEvMappingSupported(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities != null && cameraCapabilities.isSuperNightEvMappingSupported(i);
    }

    public static boolean isSuperNightExifTagDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSuperNightExifTagDefined();
    }

    public static boolean isSuperNightYUVReprocessSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSuperNightYUVReprocessSupported();
    }

    public static boolean isSupport3MicEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupport3MicEnable();
    }

    public static boolean isSupport4K24Fps(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupport4K24Fps();
    }

    public static boolean isSupportAIIE(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAIIE();
    }

    public static boolean isSupportAIPreviewEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAIPreviewEnabled();
    }

    public static boolean isSupportAiPortraitDeblur(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAiPortraitDeblur();
    }

    public static boolean isSupportAiShutter(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAiShutter();
    }

    public static boolean isSupportAmbientLighting(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAmbientLighting();
    }

    public static boolean isSupportAmbilightAeTarget(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAmbilightAeTarget();
    }

    public static boolean isSupportAmbilightAutoAeTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAmbilightAutoAeTag();
    }

    public static boolean isSupportAnchorFrame(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAnchorFrame();
    }

    public static boolean isSupportAutoHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportAutoHdr();
    }

    public static boolean isSupportBeautyMakeup(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportBeautyMakeup() && o000Oo0.OooO00o.o000o0o0().o0OOOooO();
    }

    public static boolean isSupportBinningSrData(CameraCapabilities cameraCapabilities) {
        BinningSrData binningSrData;
        return (cameraCapabilities == null || (binningSrData = getBinningSrData(cameraCapabilities)) == null || !binningSrData.isBinningSrEnabled()) ? false : true;
    }

    public static boolean isSupportBokehAdjust(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportBokehAdjust();
    }

    public static boolean isSupportBokehRole(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportBokehRole();
    }

    public static boolean isSupportBurstHint(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportBurstHint();
    }

    public static boolean isSupportCameraAi30(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportCameraAi30();
    }

    public static boolean isSupportCaptureRaw10(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedCaptureRaw10();
    }

    public static boolean isSupportCaptureRequestWithoutPreview(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportCaptureRequestWithoutPreview();
    }

    public static boolean isSupportColorRetentionBackRequestTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportColorRetentionBackRequestTag();
    }

    public static boolean isSupportColorRetentionFrontRequestTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportColorRetentionFrontRequestTag();
    }

    public static boolean isSupportContrast(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportContrast();
    }

    public static boolean isSupportCustomFlashCurrent(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportCustomFlashCurrent();
    }

    public static boolean isSupportCustomWatermark(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o0OoO0oO() && cameraCapabilities != null && cameraCapabilities.isSupportCustomWatermark();
    }

    public static boolean isSupportCvLens(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportCvLens();
    }

    public static boolean isSupportCvLensModeSession(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o00ooOo() && cameraCapabilities != null && cameraCapabilities.isSupportCvLensModeSession();
    }

    public static boolean isSupportCvType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportCvType();
    }

    public static boolean isSupportDepthFocus(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDepthFocus();
    }

    public static boolean isSupportDepthFocusForMTK(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDepthFocusForMTK();
    }

    public static boolean isSupportDepurple(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDepurple();
    }

    public static boolean isSupportDeviceOrientation(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDeviceOrientation();
    }

    public static boolean isSupportDoZipWithBss(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDoZipWithBss();
    }

    public static boolean isSupportDocumentsMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDocumentsMode();
    }

    public static boolean isSupportDualBokeh(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDualBokeh();
    }

    public static boolean isSupportDualVideoOpMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportDualVideoOpMode();
    }

    public static boolean isSupportEnableHighQualityQuickShotByTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportEnableHighQualityQuickShotByTag();
    }

    public static boolean isSupportExtendedMaxZoom(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportExtendedMaxZoom();
    }

    public static boolean isSupportExtraBeautyPanel(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportExtraBeautyPanel();
    }

    public static boolean isSupportExtraHighSpeedVideoConfiguration(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportExtraHighSpeedVideoConfiguration();
    }

    public static boolean isSupportExtremeDarkSeResult(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportExtremeDarkSeResult();
    }

    public static boolean isSupportFaceAgeAnalyze(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFaceAgeAnalyze();
    }

    public static boolean isSupportFacePossEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFacePossEnable();
    }

    public static boolean isSupportFlashHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFlashHdr();
    }

    public static boolean isSupportFlashMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFlashMode();
    }

    public static boolean isSupportFrameRatio(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFrameRatio();
    }

    public static boolean isSupportFrontBokehHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFrontBokehHdr();
    }

    public static boolean isSupportFrontMirror(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFrontMirror();
    }

    public static boolean isSupportFrontSoftLightAdjust(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFrontSoftLightAdjust();
    }

    public static boolean isSupportFusionPhysicalIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportFusionPhysicalIds();
    }

    public static boolean isSupportHHT(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHHT();
    }

    public static boolean isSupportHHTFrameNumber(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHHTFrameNumber();
    }

    public static boolean isSupportHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHdr();
    }

    public static boolean isSupportHdr10Video(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHdr10Video();
    }

    public static boolean isSupportHdrBokeh(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHdrBokeh();
    }

    public static boolean isSupportHdrCheckerStatus(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHdrCheckerStatus();
    }

    public static boolean isSupportHdrMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHdrMode();
    }

    public static boolean isSupportHighQualityPreferred(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHighQualityPreferred();
    }

    public static boolean isSupportHighQualityQuickShotAndQuickShotMixedUse(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHighQualityQuickShotAndQuickShotMixedUse();
    }

    public static boolean isSupportHistogram(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHistogram();
    }

    public static boolean isSupportHistogramTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportHistogramTag();
    }

    public static boolean isSupportISOGain(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportISOGain();
    }

    public static boolean isSupportInsensorZoom(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportInsensorZoom();
    }

    public static boolean isSupportIspHeif(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportIspHeif();
    }

    public static boolean isSupportLensDirtyDetect(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportLensDirtyDetect();
    }

    public static boolean isSupportLightTripartite(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportLightTripartite();
    }

    public static boolean isSupportLimitNightTip(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportLimitNightTip();
    }

    public static boolean isSupportMacroMode(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o00ooOoo() && cameraCapabilities != null && cameraCapabilities.isSupportMacroMode();
    }

    public static boolean isSupportMakeups(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMakeups();
    }

    public static boolean isSupportMakeups2(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMakeups2();
    }

    public static boolean isSupportMaleMakeupSwitch(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isMakeupSwitchSupported();
    }

    public static boolean isSupportMfnr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMfnr();
    }

    public static boolean isSupportMiBokeh(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMiBokeh();
    }

    public static boolean isSupportMiTuningMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMiTuningMode();
    }

    public static boolean isSupportMiviNightIconDisabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMiviNightIconDisabled();
    }

    public static boolean isSupportMiviNightMotionCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMiviNightMotionCapture();
    }

    public static boolean isSupportMiviSuperNightMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMiviSuperNightMode();
    }

    public static boolean isSupportMotionCaptureType(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMotionCaptureType();
    }

    public static boolean isSupportMotionDetectionArea(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMotionDetectionArea();
    }

    public static boolean isSupportMotionDetectionEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMotionDetectionEnable() && o000Oo0.OooO00o.o000o0o0().o0O0oo0o();
    }

    public static boolean isSupportMultiCameraIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportMultiCameraIds();
    }

    public static boolean isSupportNevusWipeSwitch(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportNevusSupported();
    }

    @Deprecated
    public static boolean isSupportNormalWideLDC(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o0O0000o() && cameraCapabilities != null && cameraCapabilities.isSupportNormalWideLDC();
    }

    public static boolean isSupportOIS(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportOIS();
    }

    public static boolean isSupportOfflineFlush(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportOfflineFlush();
    }

    public static boolean isSupportOptimalBokehSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportOptimalBokehSize();
    }

    public static boolean isSupportP2done(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o00oooo() && cameraCapabilities != null && cameraCapabilities.isSupportP2done();
    }

    public static boolean isSupportParallelCameraDevice(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportParallelCameraDevice();
    }

    public static boolean isSupportParallelCameraIds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportParallelCameraIds();
    }

    public static boolean isSupportParallelImageName(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportParallelImageName();
    }

    public static boolean isSupportParallelSnapshot(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportParallelSnapshot();
    }

    public static boolean isSupportPixelModeCustomSize(CameraCapabilities cameraCapabilities) {
        return (cameraCapabilities == null || getPixelModeCustomSize(cameraCapabilities) == null) ? false : true;
    }

    public static boolean isSupportPortraitBeautyItem(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportPortraitBeautyItem();
    }

    public static boolean isSupportPortraitLighting(CameraCapabilities cameraCapabilities) {
        return (cameraCapabilities == null || !cameraCapabilities.isSupportPortraitLighting() || isSupportCvLens(cameraCapabilities)) ? false : true;
    }

    public static boolean isSupportPortraitRepair(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportPortraitRepair();
    }

    public static boolean isSupportPortraitRepairByMode(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities != null && cameraCapabilities.isSupportPortraitRepairByMode(i);
    }

    public static boolean isSupportPreviewFullSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportPreviewFullSize();
    }

    public static boolean isSupportPreviewInSensorZoom(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportPreviewInSensorZoom();
    }

    public static boolean isSupportPreviewMirror(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o00oOo0O() && cameraCapabilities != null && cameraCapabilities.isSupportPreviewMirror();
    }

    public static boolean isSupportQcomVideoHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportQcomVideoHdr();
    }

    public static boolean isSupportQuickShot(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportQuickShot() && o000Oo0.OooO00o.o000o0o0().o0O0oOoo();
    }

    public static boolean isSupportQuickshotIsoThresholds(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportQuickshotIsoThresholds();
    }

    public static boolean isSupportQvgaLux(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportQvgaLux();
    }

    public static boolean isSupportRaw(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().OooOOoo() && cameraCapabilities != null && cameraCapabilities.isSupportRaw();
    }

    public static boolean isSupportRealBV(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && o000Oo0.OooO0O0.OooOOoo() && cameraCapabilities.isSupportRealBV();
    }

    public static boolean isSupportReduceBokehPreviewSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportReduceBokehPreviewSize();
    }

    public static boolean isSupportRemosaicYuvLpnr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportRemosaicYuvLpnr();
    }

    public static boolean isSupportReplaceSession(CameraCapabilities cameraCapabilities) {
        return (cameraCapabilities != null && cameraCapabilities.isSupportReplaceSession()) || o000Oo0.OooO00o.o000o0o0().o0O00o0O();
    }

    public static boolean isSupportSatFusionCalibrationData(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSatFusionCalibrationData();
    }

    public static boolean isSupportSatRawSize(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSatRawSize();
    }

    public static boolean isSupportSatZoomSplineData(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSatZoomSplineData();
    }

    public static boolean isSupportShutterTimestamp(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportShutterTimestamp();
    }

    public static boolean isSupportSkinColor(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSkinColor();
    }

    public static boolean isSupportSlowMotionVideoConfiguration(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSlowMotionVideoConfiguration();
    }

    public static boolean isSupportSnapShotTorch(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSnapShotTorch();
    }

    public static boolean isSupportSnapshotReqInfo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSnapshotReqInfo();
    }

    public static boolean isSupportSnapshotReqInfoResult(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSnapshotReqInfoResult();
    }

    public static boolean isSupportSuperNight(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSuperNight();
    }

    public static boolean isSupportSuperNightBokeh(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSuperNightBokeh();
    }

    public static boolean isSupportSuperNightLimitSize(CameraCapabilities cameraCapabilities) {
        return (cameraCapabilities == null || cameraCapabilities.getSuperNightLimitSize() == null) ? false : true;
    }

    public static boolean isSupportSuperNightMfnr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSuperNightMfnr();
    }

    public static boolean isSupportSuperResolution(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSuperResolution();
    }

    public static boolean isSupportSwMfnr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportSwMfnr();
    }

    public static boolean isSupportSwMfnrDisabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.isSupportSwMfnrDisabled();
    }

    public static boolean isSupportTargetZoom(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportTargetZoom();
    }

    public static boolean isSupportThermalAlgoDisableMask(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportThermalAlgoDisableMask();
    }

    public static boolean isSupportThermalLevel(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportThermalLevel();
    }

    public static boolean isSupportTrackEye(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportTrackEye();
    }

    public static boolean isSupportTrackFeatureEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportTrackFeatureEnable();
    }

    public static boolean isSupportTrackFocus(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportTrackFocus();
    }

    private static boolean isSupportUltraPixelRaw(CameraCapabilities cameraCapabilities) {
        Size ultraPixelPhotographyRearSize;
        if (cameraCapabilities == null || (ultraPixelPhotographyRearSize = getUltraPixelPhotographyRearSize(cameraCapabilities)) == null) {
            return false;
        }
        return isUltraPixelRawPhotographySupported(cameraCapabilities, ultraPixelPhotographyRearSize);
    }

    public static boolean isSupportUltraWideLDC(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportUltraWideLDC();
    }

    public static boolean isSupportVHdrEIS(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVHdrEIS();
    }

    public static boolean isSupportVideoBeauty(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBeauty();
    }

    public static boolean isSupportVideoBeautyScreenshot(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBeautyScreenshot();
    }

    public static boolean isSupportVideoBokeh1080P(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.isSupportVideoBokeh1080P();
    }

    public static boolean isSupportVideoBokehAdjust(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return false;
        }
        return getFacing(cameraCapabilities) == 0 ? cameraCapabilities.isSupportVideoBokehAdjustFront() : cameraCapabilities.isSupportVideoBokehAdjustBack();
    }

    public static boolean isSupportVideoBokehAdjustPro(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o0O0o0o0() && isSupportVideoBokehAdjust(cameraCapabilities);
    }

    public static boolean isSupportVideoBokehColorRetention(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBokehColorRetention();
    }

    public static boolean isSupportVideoBokehColorRetentionBack(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBokehColorRetentionBack();
    }

    public static boolean isSupportVideoBokehColorRetentionFront(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBokehColorRetentionFront();
    }

    public static boolean isSupportVideoBokehLevelBack(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBokehLevelBack();
    }

    public static boolean isSupportVideoBokehLevelFront(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoBokehLevelFront();
    }

    public static boolean isSupportVideoFilter(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoFilter();
    }

    public static boolean isSupportVideoFilterColorRetention(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return false;
        }
        return getFacing(cameraCapabilities) == 0 ? cameraCapabilities.isSupportVideoFilterColorRetentionFront() : cameraCapabilities.isSupportVideoFilterColorRetentionBack();
    }

    public static boolean isSupportVideoFilterRequestTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoFilterRequestTag();
    }

    public static boolean isSupportVideoHdr(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoHdr();
    }

    public static boolean isSupportVideoMasterFilter(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportVideoFilter() && cameraCapabilities.isSupportVideoMasterFilter();
    }

    public static boolean isSupportWatermark(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o0OoO0oO() && cameraCapabilities != null && cameraCapabilities.isSupportWatermark();
    }

    public static boolean isSupportZeroDegreeOrientationImage(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportZeroDegreeOrientationImage();
    }

    public static boolean isSupportZoomMapDisplay(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportZoomMapDisplay();
    }

    public static boolean isSupportZoomMapEis(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportZoomMapEis();
    }

    public static boolean isSupportZoomMapRect(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportZoomMapRect();
    }

    public static boolean isSupported4K120Fps(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupported4K120Fps();
    }

    public static boolean isSupportedBeautyLens(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedBeautyLens();
    }

    public static boolean isSupportedBoKehFallBackEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedBoKehFallBackEnable();
    }

    public static boolean isSupportedBokehFallback(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedBokehFallback();
    }

    public static boolean isSupportedCinematicVideo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedCinematicVideo();
    }

    @Deprecated
    public static boolean isSupportedColorEnhance(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedColorEnhance();
    }

    public static boolean isSupportedHistogramStats(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedHistogramStats();
    }

    public static boolean isSupportedQcfa(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedQcfa();
    }

    public static boolean isSupportedRealSquare(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedRealSquare();
    }

    public static boolean isSupportedUWSpecshot(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedUWSpecshot();
    }

    public static boolean isSupportedVideoLogFormat(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedVideoLogFormat();
    }

    public static boolean isSupportedVideoMiMovie(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isSupportedVideoMiMovie();
    }

    public static boolean isTagDefined(CameraCapabilities cameraCapabilities, String str) {
        return cameraCapabilities != null && cameraCapabilities.isTagDefined(str);
    }

    public static boolean isTeleOISSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isTeleOISSupported();
    }

    public static boolean isTeleX(CameraCapabilities cameraCapabilities) {
        return o000Oo0.OooO00o.o000o0o0().o0O0OOoO() && cameraCapabilities != null && cameraCapabilities.isTeleX();
    }

    public static boolean isTrackAFQualityDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isTrackAFQualityDefined();
    }

    public static boolean isUltraPixelModeSupportQuickShotNextCapture(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isUltraPixelModeSupportQuickShotNextCapture();
    }

    public static boolean isUltraPixelPhotographySupported(CameraCapabilities cameraCapabilities, Size size) {
        return cameraCapabilities != null && cameraCapabilities.isUltraPixelPhotographySupported(size);
    }

    public static boolean isUltraPixelRawPhotographySupported(CameraCapabilities cameraCapabilities, Size size) {
        return cameraCapabilities != null && cameraCapabilities.isUltraPixelRawPhotographySupported(size);
    }

    public static boolean isUltraPixelSupportMFNRAlgo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isUltraPixelSupportMFNRAlgo();
    }

    public static boolean isVideoBeautyForceEis(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoBeautyForceEis();
    }

    public static boolean isVideoHdr10ModeDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdr10ModeDefined();
    }

    public static boolean isVideoHdr10ModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdr10ModeSupported(1);
    }

    public static boolean isVideoHdr10OrPlusModeSupported(CameraCapabilities cameraCapabilities) {
        return isVideoHdr10ModeSupported(cameraCapabilities) || isVideoHdr10PlusModeSupported(cameraCapabilities);
    }

    public static boolean isVideoHdr10PlusModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdr10ModeSupported(2);
    }

    public static boolean isVideoHdr10ProModeSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdr10ModeSupported(3);
    }

    public static boolean isVideoHdr10ValueDefined(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdr10ValueDefined();
    }

    public static boolean isVideoHdrEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoHdrEnabled();
    }

    public static boolean isVideoMfnrEnabled(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoMfnrEnabled();
    }

    public static boolean isVideoNightNeedCloseEV(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoNightNeedCloseEV();
    }

    public static boolean isVideoNightNeedReopenCamera(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isVideoNightNeedReopenCamera();
    }

    public static boolean isZoomRatioSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isZoomRatioSupported();
    }

    public static boolean isZoomSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isZoomSupported();
    }

    public static boolean isdynamicFpsSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.isdynamicFpsSupported();
    }

    public static boolean isdynamicFpsSupportedByCameraIds(CameraCapabilities cameraCapabilities, int i) {
        return cameraCapabilities != null && cameraCapabilities.isdynamicFpsSupportedByCameraIds(i);
    }

    public static boolean isdynamicFpsSupportedByCameraIdsAndFps(CameraCapabilities cameraCapabilities, int i, int i2) {
        return cameraCapabilities != null && cameraCapabilities.isdynamicFpsSupportedByCameraIdsAndFps(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getActiveArraySize$0(CameraCapabilities cameraCapabilities, int i) {
        return i == cameraCapabilities.getOperatingMode();
    }

    public static boolean proPhotoMfnrAlgoSupported(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.proPhotoMfnrAlgoSupported();
    }

    public static void setOperatingMode(CameraCapabilities cameraCapabilities, int i) {
        cameraCapabilities.setOperatingMode(i);
    }

    @Deprecated
    public static boolean supportAiEnhancedVideo(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportAiEnhancedVideo();
    }

    public static boolean supportHalJsonBeautyItem(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportHalJsonBeautyItem();
    }

    public static List<Integer> supportMasterFilterQuality(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.supportMasterFilterQuality();
    }

    public static boolean supportMoonAutoFocus(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportMoonAutoFocus();
    }

    public static boolean supportNearRangeMode(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportNearRangeMode();
    }

    public static boolean supportNearRangeModeTip(CameraCapabilities cameraCapabilities) {
        return supportNearRangeMode(cameraCapabilities) && o000Oo0.OooO00o.o000o0o0().o0O0000O();
    }

    public static boolean supportPhysicCameraId(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportPhysicCameraId();
    }

    public static boolean supportSATUltraWideLDCEnable(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportSATUltraWideLDCEnable();
    }

    public static List<Integer> supportSuperNightVideoQuality(CameraCapabilities cameraCapabilities) {
        if (cameraCapabilities == null) {
            return null;
        }
        return cameraCapabilities.supportSuperNightVideoQuality();
    }

    public static List<Integer> supportVhdrQuality(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities.supportVhdrQuality();
    }

    public static boolean supportVideoSatQualityTag(CameraCapabilities cameraCapabilities) {
        return cameraCapabilities != null && cameraCapabilities.supportVideoSatQualityTag();
    }

    public static List<CameraSize> getSupportedOutputSizeWithAssignedMode(CameraCapabilities cameraCapabilities, int i, int i2) {
        return cameraCapabilities.getSupportedOutputSizeWithAssignedMode(i, i2);
    }

    public static <T> List<CameraSize> getSupportedOutputSizeWithAssignedMode(CameraCapabilities cameraCapabilities, Class<T> cls) {
        return cameraCapabilities.getSupportedOutputSizeWithAssignedMode(cls);
    }
}
