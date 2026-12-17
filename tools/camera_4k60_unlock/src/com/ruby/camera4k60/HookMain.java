/*
 * Ruby Camera 4K 60FPS Unlock Hook (Xposed / Vector / LSPosed)
 * Verified against live MiuiCamera.apk DEX bytecode on HyperOS 2.0 (OS2.0.18.0.UMOIDXM, 2026-10-01):
 *   - ComponentConfigVideoQuality.isSupport60FPS(int, int, CameraCapabilities) -> Z
 *   - ComponentConfigVideoQuality.filterInByInitLimitationAndSpecifiedRange(int, QualityLimitation, List) -> Z
 *   - ComponentConfigVideoQuality$QualityLimitation.inRegion(int) -> Z & inRegion(int, int) -> Z
 *   - ComponentConfigVideoQuality.init4K(List, List, QualityLimitation, List, int, CameraCapabilities) -> V
 *   - ComponentConfigVideoSubFPS.generateFPSItems(SparseBooleanArray, QualityLimitation, int) -> V
 *   - ComponentConfigVideoQuality.checkValueValid(int, String) -> Z
 *   - ComponentConfigVideoQuality.isSupportSpecifiedVideoQuality(int, int, String) -> Z
 *   - o000Oo0.OooO00o.oo0oO0() -> Z (DataItemFeature 4K60 gate)
 */
package com.ruby.camera4k60;

import android.util.SparseBooleanArray;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.List;

public class HookMain implements IXposedHookLoadPackage {
    private static final String TAG = "[RubyCamera4K60] ";
    private static final int QUALITY_4K_60FPS_KEY = 2108;
    private static final int SUBSIZE_4K = 2048;

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (!"com.android.camera".equals(lpparam.packageName)) {
            return;
        }

        XposedBridge.log(TAG + "Loaded into com.android.camera (process: " + lpparam.processName + ")");

        // 1. Hook ComponentConfigVideoQuality.isSupport60FPS(int, int, CameraCapabilities)
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality",
                lpparam.classLoader,
                "isSupport60FPS",
                int.class,
                int.class,
                "com.android.camera2.CameraCapabilities",
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        int w = (Integer) param.args[0];
                        int h = (Integer) param.args[1];
                        if (w == 3840 && h == 2160) {
                            param.setResult(true);
                            XposedBridge.log(TAG + "isSupport60FPS(3840, 2160) -> forced true");
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked ComponentConfigVideoQuality.isSupport60FPS");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook isSupport60FPS: " + t.getMessage());
        }

        // 2. Hook ComponentConfigVideoQuality.filterInByInitLimitationAndSpecifiedRange
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality",
                lpparam.classLoader,
                "filterInByInitLimitationAndSpecifiedRange",
                int.class,
                "com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation",
                List.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        int quality = (Integer) param.args[0];
                        if (quality == QUALITY_4K_60FPS_KEY) {
                            param.setResult(true);
                            XposedBridge.log(TAG + "filterInByInitLimitationAndSpecifiedRange(2108) -> forced true");
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked filterInByInitLimitationAndSpecifiedRange");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook filterInByInitLimitationAndSpecifiedRange: " + t.getMessage());
        }

        // 3. Hook QualityLimitation.inRegion(int)
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation",
                lpparam.classLoader,
                "inRegion",
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        int key = (Integer) param.args[0];
                        if (key == QUALITY_4K_60FPS_KEY) {
                            param.setResult(true);
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked QualityLimitation.inRegion(int)");
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation",
                lpparam.classLoader,
                "inRegion",
                int.class,
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        int key = (Integer) param.args[0];
                        if (key == QUALITY_4K_60FPS_KEY) {
                            param.setResult(true);
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked QualityLimitation.inRegion(int, int)");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook QualityLimitation.inRegion: " + t.getMessage());
        }

        // 4. Hook ComponentConfigVideoQuality.init4K - guarantee 2108 is added
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality",
                lpparam.classLoader,
                "init4K",
                List.class,
                List.class,
                "com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation",
                List.class,
                int.class,
                "com.android.camera2.CameraCapabilities",
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        @SuppressWarnings("unchecked")
                        List<Integer> list = (List<Integer>) param.args[0];
                        if (list != null && !list.contains(QUALITY_4K_60FPS_KEY)) {
                            list.add(QUALITY_4K_60FPS_KEY);
                            XposedBridge.log(TAG + "init4K: Added 2108 to supported qualities list");
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked ComponentConfigVideoQuality.init4K");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook init4K: " + t.getMessage());
        }

        // 5. Hook ComponentConfigVideoSubFPS.generateFPSItems
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoSubFPS",
                lpparam.classLoader,
                "generateFPSItems",
                SparseBooleanArray.class,
                "com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation",
                int.class,
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                        SparseBooleanArray sba = (SparseBooleanArray) param.args[0];
                        int subSize = (Integer) param.args[2];
                        if (subSize == SUBSIZE_4K && sba != null) {
                            sba.put(QUALITY_4K_60FPS_KEY, true);
                            XposedBridge.log(TAG + "generateFPSItems (before): sba.put(2108, true) for 4K UHD");
                        }
                    }

                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        int subSize = (Integer) param.args[2];
                        if (subSize == SUBSIZE_4K) {
                            Object fpsObj = param.thisObject;
                            @SuppressWarnings("unchecked")
                            List<Object> items = (List<Object>) XposedHelpers.getObjectField(fpsObj, "mItems");
                            if (items != null) {
                                boolean has60 = false;
                                for (Object item : items) {
                                    String val = (String) XposedHelpers.getObjectField(item, "mValue");
                                    if ("60".equals(val)) {
                                        XposedHelpers.setObjectField(item, "mIsDisabled", false);
                                        has60 = true;
                                        XposedBridge.log(TAG + "generateFPSItems (after): enabled existing 60fps item for 4K");
                                        break;
                                    }
                                }
                                if (!has60) {
                                    Object item60 = XposedHelpers.callMethod(fpsObj, "generateItemBySize", 60, true);
                                    if (item60 != null) {
                                        XposedHelpers.setObjectField(item60, "mIsDisabled", false);
                                        items.add(item60);
                                        XposedBridge.log(TAG + "generateFPSItems (after): generated and appended 60fps item for 4K");
                                    }
                                }
                            }
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked ComponentConfigVideoSubFPS.generateFPSItems");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook generateFPSItems: " + t.getMessage());
        }

        // 6. Hook checkValueValid
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality",
                lpparam.classLoader,
                "checkValueValid",
                int.class,
                String.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        String val = (String) param.args[1];
                        if ("8,60".equals(val)) {
                            param.setResult(true);
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked ComponentConfigVideoQuality.checkValueValid");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook checkValueValid: " + t.getMessage());
        }

        // 7. Hook isSupportSpecifiedVideoQuality
        try {
            XposedHelpers.findAndHookMethod(
                "com.android.camera.data.data.config.ComponentConfigVideoQuality",
                lpparam.classLoader,
                "isSupportSpecifiedVideoQuality",
                int.class,
                int.class,
                String.class,
                new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        String str = (String) param.args[2];
                        if ("8,60".equals(str)) {
                            param.setResult(true);
                        }
                    }
                }
            );
            XposedBridge.log(TAG + "Hooked ComponentConfigVideoQuality.isSupportSpecifiedVideoQuality");
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook isSupportSpecifiedVideoQuality: " + t.getMessage());
        }

        // 8. Hook DataItemFeature (o000Oo0.OooO00o)
        try {
            Class<?> featureClass = XposedHelpers.findClass("o000Oo0.OooO00o", lpparam.classLoader);
            if (featureClass != null) {
                XposedHelpers.findAndHookMethod(featureClass, "oo0oO0", new XC_MethodHook() {
                    @Override
                    protected void afterHookedMethod(MethodHookParam param) throws Throwable {
                        param.setResult(true);
                    }
                });
                XposedBridge.log(TAG + "Hooked o000Oo0.OooO00o.oo0oO0");
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + "Failed to hook o000Oo0.OooO00o: " + t.getMessage());
        }
    }
}