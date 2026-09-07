package com.xiaomi.joyose.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Point;
import android.os.Handler;
import android.provider.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f1702a = Arrays.asList("unknown", "yuanshen", "pubg");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, Boolean> f1703b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f1704c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f1705d = -1;

    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1706a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Context context) {
            super(str);
            this.f1706a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Map<String, ?> all = this.f1706a.getSharedPreferences("GPUTUNER_MIGL_STATUS", 0).getAll();
                HashMap map = new HashMap();
                if (all != null) {
                    for (String str : all.keySet()) {
                        try {
                            map.put(str, Boolean.valueOf(((Boolean) all.get(str)).booleanValue()));
                        } catch (ClassCastException unused) {
                            v0.b.c("SmartPhoneTag_MiGLUtil", "error value in tuner-migl sp!");
                        }
                    }
                }
                r.f1703b = map;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    class b extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1707a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Handler handler, Context context) {
            super(handler);
            this.f1707a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            int i2 = Settings.Global.getInt(this.f1707a.getContentResolver(), "device_posture", 0);
            if (r.f1704c != i2) {
                r.f1704c = i2;
                r.o(this.f1707a);
            }
        }
    }

    public static int e(int i2) {
        if (i2 <= 0) {
            return -1;
        }
        if (i2 < 1 || i2 > 3) {
            return i2 >= 4 ? -2 : 0;
        }
        return i2;
    }

    public static int f(Context context, int i2) {
        if (i2 <= 10000) {
            v0.b.a("SmartPhoneTag_MiGLUtil", "uid less than 10000 disable MiGL");
            return 0;
        }
        if (!c0.b0.r2(context).v2()) {
            v0.b.a("SmartPhoneTag_MiGLUtil", "cloud control disable MiGL");
            return 0;
        }
        f1705d = i2;
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
        Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
        Map<String, String> mapW2 = c0.b0.r2(context).w2();
        for (int i3 = 0; i3 < Math.min(packagesForUid.length, 5); i3++) {
            String str = packagesForUid[i3];
            for (String str2 : mapU2.keySet()) {
                n0.q qVar = mapU2.get(str2);
                if (qVar != null && qVar.F().contains(str)) {
                    if (f1703b.containsKey(str) && !f1703b.get(str).booleanValue()) {
                        v0.b.a("SmartPhoneTag_MiGLUtil", "GPUTuner disable MiGL");
                        v0.b.f("SmartPhoneTag_MiGLUtil", "GPUTuner disable gtr");
                        return 0;
                    }
                    if (mapW2.containsKey(str)) {
                        try {
                            int iC = c.c(context, str);
                            int i4 = Integer.parseInt(mapW2.get(str));
                            v0.b.a("SmartPhoneTag_MiGLUtil", "APP Cloud Version Is :" + i4 + ", APP Now Version Is :" + iC);
                            if (iC > i4) {
                                v0.b.a("SmartPhoneTag_MiGLUtil", "MIGL verison protection, feature disable");
                                v0.b.f("SmartPhoneTag_MiGLUtil", "verison protection disable gtr");
                                return 0;
                            }
                        } catch (Exception unused) {
                            v0.b.c("SmartPhoneTag_MiGLUtil", "ParseInt Error");
                        }
                    }
                    return f1702a.indexOf(str2);
                }
            }
        }
        return 0;
    }

    private static Map<Integer, Map<Point, Integer>> g(String str) {
        v0.b.a("SmartPhoneTag_MiGLUtil", "parseYSSceneRecognizeConfig: " + str);
        HashMap map = new HashMap();
        String[] strArrSplit = str.trim().split("#");
        int length = strArrSplit.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            String str2 = strArrSplit[i3];
            if (str2 == null) {
                v0.b.c("SmartPhoneTag_MiGLUtil", "parse ys_scene_recognize param error1!");
                break;
            }
            String[] strArrSplit2 = str2.trim().split(":");
            if (strArrSplit2.length != 2) {
                v0.b.c("SmartPhoneTag_MiGLUtil", "parse ys_scene_recognize param error2!");
                break;
            }
            String str3 = strArrSplit2[i2];
            String str4 = strArrSplit2[1];
            int i4 = Integer.parseInt(str3);
            HashMap map2 = new HashMap();
            String[] strArrSplit3 = str4.trim().split(";");
            int length2 = strArrSplit3.length;
            int i5 = i2;
            while (i5 < length2) {
                String[] strArrSplit4 = strArrSplit3[i5].split(",");
                if (strArrSplit4.length != 3) {
                    v0.b.c("SmartPhoneTag_MiGLUtil", "parse ys_scene_recognize error");
                    break;
                }
                map2.put(new Point(Integer.parseInt(strArrSplit4[i2].trim()), Integer.parseInt(strArrSplit4[1].trim())), Integer.valueOf(Integer.parseInt(strArrSplit4[2].trim())));
                i5++;
                i2 = 0;
            }
            if (map2.size() > 0 && map2.size() == strArrSplit3.length) {
                map.put(Integer.valueOf(i4), map2);
            }
            i3++;
            i2 = 0;
        }
        return map;
    }

    @Deprecated
    public static String h(Context context, int i2) {
        v0.b.a("SmartPhoneTag_MiGLUtil", "queryConfigs() uid = " + i2);
        if (i2 <= 10000 || !c0.b0.r2(context).v2()) {
            StringBuilder sb = new StringBuilder();
            sb.append("the uid = ");
            sb.append(i2);
            sb.append("MiGLEnable = ");
            sb.append(!c0.b0.r2(context).v2());
            v0.b.c("SmartPhoneTag_MiGLUtil", sb.toString());
            return null;
        }
        f1705d = i2;
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i2);
        Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
        Map<String, String> mapW2 = c0.b0.r2(context).w2();
        for (int i3 = 0; i3 < Math.min(packagesForUid.length, 5); i3++) {
            String str = packagesForUid[i3];
            v0.b.a("SmartPhoneTag_MiGLUtil", "[" + i3 + "] currentPackageName = " + str);
            Iterator<String> it = mapU2.keySet().iterator();
            while (it.hasNext()) {
                n0.q qVar = mapU2.get(it.next());
                if (qVar != null && qVar.F().contains(str)) {
                    if (f1703b.containsKey(str) && !f1703b.get(str).booleanValue()) {
                        v0.b.a("SmartPhoneTag_MiGLUtil", "GPUTuner disable MiGL");
                        v0.b.f("SmartPhoneTag_MiGLUtil", "GPUTuner disable gtr");
                        return null;
                    }
                    if (mapW2.containsKey(str)) {
                        try {
                            int iC = c.c(context, str);
                            int i4 = Integer.parseInt(mapW2.get(str));
                            v0.b.a("SmartPhoneTag_MiGLUtil", "APP Cloud Version Is :" + i4 + ", APP Now Version Is :" + iC);
                            if (iC > i4) {
                                v0.b.a("SmartPhoneTag_MiGLUtil", "MIGL verison protection, feature disable");
                                v0.b.f("SmartPhoneTag_MiGLUtil", "verison protection disable gtr");
                                return null;
                            }
                        } catch (Exception unused) {
                            v0.b.c("SmartPhoneTag_MiGLUtil", "ParseInt Error");
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("version", 2);
                        jSONObject.put("configs", qVar.f3407t0);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    return jSONObject.toString();
                }
            }
        }
        return null;
    }

    public static String i(Context context, String str, int i2) {
        String str2;
        String str3;
        v0.b.a("SmartPhoneTag_MiGLUtil", "queryForceBuffersUserDimensionsConfig, game: " + str + ", uid: " + i2);
        String str4 = "";
        if (!c0.b0.r2(context).v2()) {
            v0.b.a("SmartPhoneTag_MiGLUtil", "cloud control disable MiGL");
            return "";
        }
        Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
        Iterator<String> it = mapU2.keySet().iterator();
        while (it.hasNext()) {
            n0.q qVar = mapU2.get(it.next());
            if (qVar != null && qVar.F().contains(str)) {
                int i3 = context.getResources().getDisplayMetrics().densityDpi;
                String strH = x.h(context, "GPU_TUNER_MODE_" + str, "STANDARD");
                com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).i(str, strH);
                Map<String, String> mapB = qVar.B(i3);
                if (mapB != null) {
                    str2 = mapB.get(strH);
                } else {
                    Map<String, String> mapB2 = qVar.B(0);
                    str2 = mapB2 != null ? mapB2.get(strH) : "";
                }
                v0.b.a("SmartPhoneTag_MiGLUtil", "queryForceBuffersUserDimensionsConfig, ret1: " + str2);
                int iH = com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).h(str, i2);
                com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).j(str, iH);
                Map<Integer, String> mapG = qVar.G();
                if (mapG != null && mapG.containsKey(Integer.valueOf(iH)) && (str3 = mapG.get(Integer.valueOf(iH))) != null) {
                    str2 = str3;
                }
                v0.b.a("SmartPhoneTag_MiGLUtil", "queryForceBuffersUserDimensionsConfig, ret2: " + str2);
                if (str2 != null && !str2.equals("ignore")) {
                    str4 = str2;
                }
                v0.b.a("SmartPhoneTag_MiGLUtil", "queryForceBuffersUserDimensionsConfig ret: " + str4);
                break;
            }
        }
        return str4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x0192  */
    public static String j(Context context, String str, int i2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        byte b2;
        if (!c0.b0.r2(context).v2()) {
            v0.b.a("SmartPhoneTag_MiGLUtil", "cloud control disable MiGL");
            return null;
        }
        f1705d = i2;
        Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
        Map<String, String> mapW2 = c0.b0.r2(context).w2();
        String strH = Utils.h();
        JSONObject jSONObject4 = new JSONObject();
        Iterator<String> it = mapU2.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                jSONObject = jSONObject4;
                break;
            }
            n0.q qVar = mapU2.get(it.next());
            if (qVar == null || !qVar.F().contains(str)) {
                jSONObject4 = jSONObject4;
            } else {
                int i3 = context.getResources().getDisplayMetrics().densityDpi;
                String strH2 = x.h(context, "GPU_TUNER_MODE_" + str, "STANDARD");
                qVar.f1(strH2);
                com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).i(str, strH2);
                Map<String, String> mapN = qVar.N();
                Map<Integer, String> mapL = qVar.L();
                Map<String, String> mapO = qVar.O(i3);
                v0.b.a("SmartPhoneTag_MiGLUtil", "querySettingsByAPPName, density: " + i3 + ", texSizeMapByDensity: " + mapO);
                if (mapO != null && !mapO.isEmpty()) {
                    mapN = mapO;
                }
                v0.b.a("SmartPhoneTag_MiGLUtil", "gamePackageName = " + str);
                v0.b.a("SmartPhoneTag_MiGLUtil", "texSizeMap size = " + mapN.isEmpty());
                v0.b.a("SmartPhoneTag_MiGLUtil", "texSizeByREModeMap size = " + mapL.isEmpty());
                v0.b.a("SmartPhoneTag_MiGLUtil", "config.getXrenderEnable() = " + qVar.S());
                if (mapN.isEmpty() && mapL.isEmpty() && !qVar.S()) {
                    if (f1703b.containsKey(str)) {
                        Boolean bool = f1703b.get(str);
                        if (bool == null || !bool.booleanValue()) {
                            v0.b.a("SmartPhoneTag_MiGLUtil", "GPUTuner disable MiGL");
                            v0.b.f("SmartPhoneTag_MiGLUtil", "GPUTuner disable gtr");
                            qVar.u0();
                        } else {
                            qVar.W0();
                        }
                    }
                    jSONObject3 = jSONObject4;
                } else {
                    try {
                        jSONObject3 = jSONObject4;
                        try {
                            switch (strH2) {
                                case "POWERSAVE":
                                    b2 = 3;
                                    break;
                                case "HIGH_QUALITY":
                                    b2 = 4;
                                    break;
                                case "CUSTOMIZE":
                                    b2 = 2;
                                    break;
                                case "BALANCE":
                                    b2 = 1;
                                    break;
                                case "STANDARD":
                                    b2 = 0;
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            String orDefault = "0x0";
                            if (b2 == 0 || b2 == 1 || b2 == 2) {
                                orDefault = mapN.getOrDefault("BALANCE", "0x0");
                            } else if (b2 == 3) {
                                orDefault = mapN.getOrDefault("POWERSAVE", "0x0");
                            } else if (b2 == 4) {
                                orDefault = mapN.getOrDefault("HIGH_QUALITY", "0x0");
                            }
                            int iH = com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).h(str, i2);
                            com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).j(str, iH);
                            if (mapL.containsKey(Integer.valueOf(iH))) {
                                orDefault = mapL.get(Integer.valueOf(iH));
                            }
                            qVar.f3407t0.put("tex_size", orDefault);
                            qVar.f3407t0.put("remode", iH);
                            qVar.f3407t0.put("display_resolution_mode", strH);
                            v0.b.a("SmartPhoneTag_MiGLUtil", "params: " + qVar.f3407t0);
                            v0.b.f("SmartPhoneTag_MiGLUtil", "gtr: " + orDefault);
                        } catch (JSONException e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    } catch (JSONException e3) {
                        e = e3;
                        jSONObject3 = jSONObject4;
                    }
                }
                int iH2 = com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).h(str, i2);
                com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).j(str, iH2);
                qVar.B1(Settings.Global.getInt(context.getContentResolver(), "device_posture", 0), iH2, l0.a.h(context).g(), Utils.r(context, str, i2));
                Boolean bool2 = Boolean.TRUE;
                boolean zEquals = bool2.equals(f1703b.getOrDefault(str, bool2));
                qVar.u0();
                if (zEquals) {
                    qVar.W0();
                }
                qVar.v0();
                qVar.X0();
                if (mapW2.containsKey(str)) {
                    try {
                        int iC = c.c(context, str);
                        int i4 = Integer.parseInt(mapW2.get(str));
                        v0.b.a("SmartPhoneTag_MiGLUtil", "APP Cloud Version Is :" + i4 + ", APP Now Version Is :" + iC);
                        if (iC > i4) {
                            v0.b.a("SmartPhoneTag_MiGLUtil", "MIGL verison protection, feature disable");
                            v0.b.f("SmartPhoneTag_MiGLUtil", "verison protection disable gtr");
                            return null;
                        }
                    } catch (Exception unused) {
                        v0.b.c("SmartPhoneTag_MiGLUtil", "ParseInt Error");
                    }
                }
                try {
                    jSONObject = jSONObject3;
                    try {
                        jSONObject.put("configs", qVar.f3407t0);
                    } catch (JSONException e4) {
                        e = e4;
                        e.printStackTrace();
                    }
                } catch (JSONException e5) {
                    e = e5;
                    jSONObject = jSONObject3;
                }
                v0.b.a("SmartPhoneTag_MiGLUtil", "querySettingsByAppName: " + jSONObject.toString());
            }
        }
        try {
            boolean zH4 = c0.b0.r2(context).h4();
            int iZ2 = c0.b0.r2(context).z2(str);
            if (zH4 && iZ2 > 0) {
                if (jSONObject.has("configs")) {
                    jSONObject2 = jSONObject.getJSONObject("configs");
                } else {
                    jSONObject2 = new JSONObject();
                    jSONObject.put("configs", jSONObject2);
                }
                jSONObject2.put("mift_enable", 1);
                jSONObject2.put("mift_app_fps", iZ2);
            }
        } catch (JSONException e6) {
            e6.printStackTrace();
        }
        if (jSONObject.has("configs")) {
            try {
                jSONObject.put("version", 2);
                return jSONObject.toString();
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
        }
        v0.b.a("SmartPhoneTag_MiGLUtil", "No configs for this application");
        return null;
    }

    private static void k(Context context) {
        new a("read-tuner-migl-sp", context).start();
    }

    public static void l(Context context) {
        if (y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) {
            context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("device_posture"), true, new b(null, context));
        }
    }

    private static void m(Context context, String str, boolean z2) {
        x.m(context, "GPUTUNER_MIGL_STATUS", str, z2);
    }

    public static String n(Context context, String str, boolean z2) {
        v0.b.a("SmartPhoneTag_MiGLUtil", "AdaptiveVRS updateAppAdaptiveVrsStatus() gamePackageName=" + str + " status=" + z2);
        try {
            Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
            Iterator<String> it = mapU2.keySet().iterator();
            while (it.hasNext()) {
                n0.q qVar = mapU2.get(it.next());
                if (qVar != null && qVar.F().contains(str)) {
                    v0.b.a("SmartPhoneTag_MiGLUtil", "AdaptiveVRS updateAppAdaptiveVrsStatus() before: " + qVar.R());
                    qVar.x1(z2);
                    v0.b.a("SmartPhoneTag_MiGLUtil", "AdaptiveVRS updateAppAdaptiveVrsStatus() after: " + qVar.R());
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void o(Context context) {
        String str;
        String str2;
        String str3 = "#";
        String str4 = "&";
        String str5 = "device_posture";
        v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig()");
        try {
            c0.b0 b0VarR2 = c0.b0.r2(context);
            Map<String, n0.q> mapU2 = b0VarR2.u2();
            for (String str6 : mapU2.keySet()) {
                v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig() game=" + str6);
                n0.q qVar = mapU2.get(str6);
                int i2 = Settings.Global.getInt(context.getContentResolver(), str5, 0);
                List<Map<String, String>> listM = qVar.M();
                if (listM.size() == 1) {
                    v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig() single screen");
                    qVar.g1(listM.get(0));
                } else if (listM.size() >= 2) {
                    v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig() multiple screens");
                    for (Map<String, String> map : listM) {
                        if (map.containsKey(str5) && Integer.valueOf(map.get(str5)).intValue() == i2) {
                            qVar.g1(map);
                            break;
                        }
                    }
                }
                String str7 = qVar.y().get("tex_size_config");
                v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig() tex_size_config=" + str7);
                qVar.s0(str7, qVar);
                String str8 = qVar.y().get("tex_size_config_density");
                v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig() tex_size_config_density=" + str8);
                if (str8 != null && str8.contains(str4) && str8.contains(str3)) {
                    String[] strArrSplit = str8.split(str4);
                    if (strArrSplit.length == 2) {
                        int i3 = 0;
                        while (i3 < strArrSplit.length) {
                            HashMap map2 = new HashMap();
                            String[] strArrSplit2 = strArrSplit[i3].split(str3);
                            String str9 = str3;
                            if (strArrSplit2.length == 2) {
                                try {
                                    int i4 = Integer.parseInt(strArrSplit2[0]);
                                    String[] strArrSplit3 = strArrSplit2[1].trim().split(";");
                                    str = str4;
                                    if (strArrSplit3.length == 3) {
                                        str2 = str5;
                                        try {
                                            map2.put("POWERSAVE", strArrSplit3[0]);
                                            map2.put("BALANCE", strArrSplit3[1]);
                                            map2.put("HIGH_QUALITY", strArrSplit3[2]);
                                        } catch (NumberFormatException e2) {
                                            e = e2;
                                            e.printStackTrace();
                                        }
                                    } else {
                                        str2 = str5;
                                    }
                                    qVar.o0(i4, map2);
                                    v0.b.a("SmartPhoneTag_MiGLUtil", "putDensityTexSizeMap: " + i4 + " -> " + map2);
                                } catch (NumberFormatException e3) {
                                    e = e3;
                                    str = str4;
                                    str2 = str5;
                                }
                            } else {
                                str = str4;
                                str2 = str5;
                            }
                            i3++;
                            str3 = str9;
                            str4 = str;
                            str5 = str2;
                        }
                    }
                }
                String str10 = str3;
                String str11 = str4;
                String str12 = str5;
                String str13 = qVar.y().get("tex_size_config_re");
                if (str13 != null && !str13.isEmpty()) {
                    for (String str14 : str13.split(";")) {
                        String[] strArrSplit4 = str14.split(":");
                        if (strArrSplit4.length == 2) {
                            qVar.q0(com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).d(strArrSplit4[0]), strArrSplit4[1]);
                        }
                    }
                }
                if (f1705d != -1) {
                    qVar.B1(i2, com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).h(str6, f1705d), l0.a.h(context).g(), Utils.r(context, str6, f1705d));
                }
                b0VarR2.A4(str6, qVar);
                v0.b.a("SmartPhoneTag_MiGLUtil", "updateCurrentTexSizeConfig, params: " + qVar.f3407t0);
                str3 = str10;
                str4 = str11;
                str5 = str12;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void p(Context context, String str, String str2, String str3) {
        v0.b.a("SmartPhoneTag_MiGLUtil", "updateGPUTunerConfig, packageName: " + str + ", GPUTunerMode: " + str2 + ", GPUTunerGDPVO: " + str3);
        boolean z2 = ("HIGH_QUALITY".equals(str2) || ("CUSTOMIZE".equals(str2) && "FALSE".equals(str3))) ? false : true;
        f1703b.put(str, Boolean.valueOf(z2));
        m(context, str, z2);
    }

    @Deprecated
    public static void q(Context context, boolean z2, JSONArray jSONArray, JSONArray jSONArray2, c0.b0 b0Var) {
        b0Var.O0();
        if (!z2) {
            b0Var.O0();
            j.c(new File("/data/system/mcd/migl"));
            v0.b.d("SmartPhoneTag_MiGLUtil", "migl-1.0 disable");
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                String[] strArrSplit = ((String) jSONArray.get(i2)).trim().split(":");
                if (strArrSplit == null || strArrSplit.length != 2) {
                    v0.b.c("SmartPhoneTag_MiGLUtil", "parse migl config error");
                } else {
                    String str = strArrSplit[0];
                    String[] strArrSplit2 = strArrSplit[1].split(";");
                    if (strArrSplit2 == null || strArrSplit2.length != 4) {
                        v0.b.c("SmartPhoneTag_MiGLUtil", "parse migl config error");
                    } else {
                        try {
                            b0Var.A4(str, new n0.q(Arrays.asList(strArrSplit2[0].split("#")), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]), Integer.parseInt(strArrSplit2[3])));
                        } catch (NumberFormatException unused) {
                            v0.b.c("SmartPhoneTag_MiGLUtil", "parse migl config error");
                        }
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
            try {
                String[] strArrSplit3 = ((String) jSONArray2.get(i3)).trim().split(":");
                if (strArrSplit3 == null || strArrSplit3.length != 2) {
                    v0.b.c("SmartPhoneTag_MiGLUtil", "parse migl support app version error");
                } else {
                    b0Var.B4(strArrSplit3[0], strArrSplit3[1]);
                }
            } catch (JSONException unused2) {
                v0.b.c("SmartPhoneTag_MiGLUtil", "parse migl support app version error");
            }
        }
        s(context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void r(Context context, boolean z2, JSONArray jSONArray, c0.b0 b0Var) {
        int i2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i3;
        int i4;
        int i5;
        JSONObject jSONObject;
        int i6;
        JSONArray jSONArray2 = jSONArray;
        String str11 = "xrender_config";
        String str12 = "force_source_crop_re";
        String str13 = "ys_scene_recognize_unfold";
        String str14 = "ys_scene_recognize";
        String str15 = "x";
        String str16 = "params";
        String str17 = "game_cmdlines";
        String str18 = "vrs";
        String str19 = "";
        String str20 = "mrp";
        StringBuilder sb = new StringBuilder();
        String str21 = "irr";
        sb.append("updateMiGLSettings, enable: ");
        sb.append(z2);
        sb.append(", miglSettings: ");
        sb.append(jSONArray2);
        v0.b.a("SmartPhoneTag_MiGLUtil", sb.toString());
        b0Var.O0();
        if (!z2) {
            b0Var.O0();
            v0.b.d("SmartPhoneTag_MiGLUtil", "migl-1.1 disable");
            return;
        }
        v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings miglSettings length: " + jSONArray.length());
        int i7 = 0;
        while (i7 < jSONArray.length()) {
            String str22 = str11;
            try {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i7);
                String string = jSONObject2.getString("game");
                JSONArray jSONArray3 = jSONObject2.getJSONArray(str17);
                String str23 = str17;
                try {
                    StringBuilder sb2 = new StringBuilder();
                    str = str12;
                    try {
                        sb2.append("updateMiGLSettings() miglSettings[");
                        sb2.append(i7);
                        sb2.append("] : ");
                        sb2.append(string);
                        v0.b.a("SmartPhoneTag_MiGLUtil", sb2.toString());
                        String[] strArr = new String[jSONArray3.length()];
                        i2 = i7;
                        for (int i8 = 0; i8 < jSONArray3.length(); i8++) {
                            try {
                                strArr[i8] = ((String) jSONArray3.get(i8)).trim();
                            } catch (JSONException e2) {
                                e = e2;
                                str2 = str13;
                                str3 = str14;
                                str4 = str15;
                                str5 = str16;
                                str18 = str18;
                                str7 = str20;
                                str8 = str21;
                                str9 = str22;
                                str6 = str23;
                                str10 = str19;
                                e.printStackTrace();
                                jSONArray2 = jSONArray;
                                str11 = str9;
                                str21 = str8;
                                str20 = str7;
                                str17 = str6;
                                str19 = str10;
                                str12 = str;
                                str15 = str4;
                                str16 = str5;
                                str13 = str2;
                                i7 = i2 + 1;
                                str18 = str18;
                                str14 = str3;
                            }
                        }
                        List listAsList = Arrays.asList(strArr);
                        JSONObject jSONObject3 = new JSONObject();
                        if (jSONObject2.has(str16)) {
                            try {
                                JSONObject jSONObject4 = jSONObject2.getJSONObject(str16);
                                str5 = str16;
                                try {
                                    String[] strArrSplit = jSONObject4.optString("tex_size", "0x0").split(str15);
                                    i3 = Integer.parseInt(strArrSplit[0]);
                                    i4 = Integer.parseInt(strArrSplit[1]);
                                    int i9 = Integer.parseInt(jSONObject4.optString("tex_param_anisotropy", "0"));
                                    v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() tex_size_v1 = " + i3 + str15 + i4);
                                    i5 = i9;
                                    jSONObject = jSONObject4;
                                } catch (JSONException e3) {
                                    e = e3;
                                    str2 = str13;
                                    str3 = str14;
                                    str4 = str15;
                                    str18 = str18;
                                    str7 = str20;
                                    str8 = str21;
                                    str9 = str22;
                                    str6 = str23;
                                    str10 = str19;
                                    e.printStackTrace();
                                    jSONArray2 = jSONArray;
                                    str11 = str9;
                                    str21 = str8;
                                    str20 = str7;
                                    str17 = str6;
                                    str19 = str10;
                                    str12 = str;
                                    str15 = str4;
                                    str16 = str5;
                                    str13 = str2;
                                    i7 = i2 + 1;
                                    str18 = str18;
                                    str14 = str3;
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                str5 = str16;
                            }
                        } else {
                            str5 = str16;
                            jSONObject = jSONObject3;
                            i5 = 0;
                            i4 = 0;
                            i3 = 0;
                        }
                        str4 = str15;
                        try {
                            n0.q qVar = new n0.q(listAsList, i3, i4, i5);
                            qVar.t1(Integer.parseInt(jSONObject.optString("shader_rate", "0")));
                            qVar.s1(e(Integer.parseInt(jSONObject.optString("shader_replace_config", "0"))));
                            qVar.l1(jSONObject.has("migl_sr_config"));
                            try {
                                if (jSONObject.has(str14)) {
                                    String strOptString = jSONObject.optString(str14, str19);
                                    Map<Integer, Map<Point, Integer>> mapG = g(strOptString);
                                    if (mapG.size() <= 0 || mapG.size() != strOptString.trim().split("#").length) {
                                        qVar.k1(false);
                                        qVar.o();
                                    } else {
                                        qVar.k1(true);
                                        qVar.z1(mapG);
                                    }
                                }
                                if (jSONObject.has(str13)) {
                                    String strOptString2 = jSONObject.optString(str13, str19);
                                    Map<Integer, Map<Point, Integer>> mapG2 = g(strOptString2);
                                    if (mapG2.size() <= 0 || mapG2.size() != strOptString2.trim().split("#").length) {
                                        qVar.k1(false);
                                        qVar.o();
                                    } else {
                                        qVar.k1(true);
                                        qVar.A1(mapG2);
                                    }
                                }
                            } catch (Exception e5) {
                                v0.b.c("SmartPhoneTag_MiGLUtil", "parse ys scene recognize params error!");
                                e5.printStackTrace();
                            }
                            qVar.n();
                            qVar.l();
                            qVar.i();
                            if (jSONObject.has("tex_size_v2")) {
                                String strOptString3 = jSONObject.optString("tex_size_v2", str19);
                                v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() tex_size_v2 = " + strOptString3);
                                jSONObject.remove("tex_size_v2");
                                qVar.s0(strOptString3, qVar);
                            }
                            qVar.m();
                            if (jSONObject.has("tex_size_v3") && !jSONObject.has("drr_instead_of_mrp")) {
                                jSONObject.remove("tex_size_v3");
                                int i10 = 0;
                                for (JSONArray jSONArray4 = jSONObject.getJSONArray("tex_size_v3"); i10 < jSONArray4.length(); jSONArray4 = jSONArray4) {
                                    String string2 = jSONArray4.getString(i10);
                                    v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() tex_size_v3[" + i10 + "] = " + string2);
                                    qVar.g(p.a(string2));
                                    i10++;
                                }
                            }
                            qVar.j();
                            if (jSONObject.has("migl_drr")) {
                                JSONArray jSONArray5 = jSONObject.getJSONArray("migl_drr");
                                jSONObject.remove("migl_drr");
                                qVar.k0(jSONArray5);
                            }
                            if (jSONObject.has("drr_instead_of_mrp")) {
                                JSONArray jSONArray6 = jSONObject.getJSONArray("drr_instead_of_mrp");
                                jSONObject.remove("drr_instead_of_mrp");
                                qVar.k0(jSONArray6);
                            }
                            qVar.f3407t0 = jSONObject;
                            qVar.h();
                            String strOptString4 = jSONObject2.optString("force_source_crop", str19);
                            v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() force_source_crop = " + strOptString4);
                            if (!strOptString4.isEmpty()) {
                                try {
                                    String[] strArrSplit2 = strOptString4.split("&");
                                    int length = strArrSplit2.length;
                                    int i11 = 0;
                                    while (i11 < length) {
                                        String[] strArrSplit3 = strArrSplit2[i11].split("#");
                                        String[] strArr2 = strArrSplit2;
                                        if (strArrSplit3.length == 2) {
                                            try {
                                                HashMap map = new HashMap();
                                                int i12 = Integer.parseInt(strArrSplit3[0].trim());
                                                String[] strArrSplit4 = strArrSplit3[1].trim().split(";");
                                                str2 = str13;
                                                try {
                                                    str3 = str14;
                                                    if (strArrSplit4.length == 3) {
                                                        i6 = length;
                                                        try {
                                                            try {
                                                                map.put("POWERSAVE", strArrSplit4[0]);
                                                                map.put("STANDARD", strArrSplit4[1]);
                                                                map.put("CUSTOMIZE", strArrSplit4[1]);
                                                                map.put("BALANCE", strArrSplit4[1]);
                                                                map.put("HIGH_QUALITY", strArrSplit4[2]);
                                                                qVar.n0(i12, map);
                                                            } catch (NumberFormatException e6) {
                                                                e = e6;
                                                                e.printStackTrace();
                                                            }
                                                        } catch (JSONException e7) {
                                                            e = e7;
                                                            str18 = str18;
                                                            str7 = str20;
                                                            str8 = str21;
                                                            str9 = str22;
                                                            str6 = str23;
                                                            str10 = str19;
                                                            e.printStackTrace();
                                                            jSONArray2 = jSONArray;
                                                            str11 = str9;
                                                            str21 = str8;
                                                            str20 = str7;
                                                            str17 = str6;
                                                            str19 = str10;
                                                            str12 = str;
                                                            str15 = str4;
                                                            str16 = str5;
                                                            str13 = str2;
                                                            i7 = i2 + 1;
                                                            str18 = str18;
                                                            str14 = str3;
                                                        }
                                                    }
                                                } catch (NumberFormatException e8) {
                                                    e = e8;
                                                    str3 = str14;
                                                    i6 = length;
                                                    e.printStackTrace();
                                                    i11++;
                                                    strArrSplit2 = strArr2;
                                                    str13 = str2;
                                                    str14 = str3;
                                                    length = i6;
                                                } catch (JSONException e9) {
                                                    e = e9;
                                                    str3 = str14;
                                                    str18 = str18;
                                                    str7 = str20;
                                                    str8 = str21;
                                                    str9 = str22;
                                                    str6 = str23;
                                                    str10 = str19;
                                                    e.printStackTrace();
                                                    jSONArray2 = jSONArray;
                                                    str11 = str9;
                                                    str21 = str8;
                                                    str20 = str7;
                                                    str17 = str6;
                                                    str19 = str10;
                                                    str12 = str;
                                                    str15 = str4;
                                                    str16 = str5;
                                                    str13 = str2;
                                                    i7 = i2 + 1;
                                                    str18 = str18;
                                                    str14 = str3;
                                                }
                                            } catch (NumberFormatException e10) {
                                                e = e10;
                                                str2 = str13;
                                            }
                                            i11++;
                                            strArrSplit2 = strArr2;
                                            str13 = str2;
                                            str14 = str3;
                                            length = i6;
                                        } else {
                                            str2 = str13;
                                            str3 = str14;
                                        }
                                        i6 = length;
                                        i11++;
                                        strArrSplit2 = strArr2;
                                        str13 = str2;
                                        str14 = str3;
                                        length = i6;
                                    }
                                } catch (JSONException e11) {
                                    e = e11;
                                    str2 = str13;
                                }
                            }
                            str2 = str13;
                            str3 = str14;
                            qVar.k();
                            str = str;
                            try {
                                if (jSONObject2.has(str)) {
                                    String strOptString5 = jSONObject2.optString(str, str19);
                                    v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() force_source_crop_re = " + strOptString5);
                                    if (!strOptString5.isEmpty()) {
                                        for (String str24 : strOptString5.split(";")) {
                                            String[] strArrSplit5 = str24.split(":");
                                            if (strArrSplit5.length == 2) {
                                                String str25 = strArrSplit5[0];
                                                String str26 = strArrSplit5[1];
                                                int iD = com.xiaomi.joyose.smartop.gamebooster.control.u.b(context).d(str25);
                                                v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() current reMode= " + iD + " forceSCConfig=" + str26);
                                                qVar.p0(Integer.valueOf(iD), str26);
                                            }
                                        }
                                    }
                                }
                                v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiGLSettings() -> resetXrenderConfig();");
                                v0.b.a("SmartPhoneTag_MiGLUtil", "idex = " + jSONObject2);
                                qVar.I0();
                                str9 = str22;
                                try {
                                    if (jSONObject2.has(str9)) {
                                        qVar.T0(jSONObject2.getJSONObject(str9));
                                        p0.s.w(context).d0();
                                    }
                                    str8 = str21;
                                    try {
                                        if (jSONObject2.has(str8)) {
                                            qVar.O0(jSONObject2.getJSONObject(str8));
                                        }
                                        str7 = str20;
                                        try {
                                            if (jSONObject2.has(str7)) {
                                                qVar.Q0(jSONObject2.getJSONObject(str7));
                                            }
                                            str18 = str18;
                                            try {
                                                if (jSONObject2.has(str18)) {
                                                    qVar.S0(jSONObject2.getJSONObject(str18));
                                                }
                                                if (jSONObject2.has("drr")) {
                                                    qVar.M0(jSONObject2.getJSONObject("drr"));
                                                }
                                                if (jSONObject2.has("effect")) {
                                                    ArrayList<String> arrayList = new ArrayList<>();
                                                    str6 = str23;
                                                    try {
                                                        if (jSONObject2.has(str6)) {
                                                            JSONArray jSONArray7 = jSONObject2.getJSONArray(str6);
                                                            str = str;
                                                            str10 = str19;
                                                            for (int i13 = 0; i13 < jSONArray7.length(); i13++) {
                                                                try {
                                                                    arrayList.add(jSONArray7.getString(i13));
                                                                } catch (JSONException e12) {
                                                                    e = e12;
                                                                    e.printStackTrace();
                                                                    jSONArray2 = jSONArray;
                                                                    str11 = str9;
                                                                    str21 = str8;
                                                                    str20 = str7;
                                                                    str17 = str6;
                                                                    str19 = str10;
                                                                    str12 = str;
                                                                    str15 = str4;
                                                                    str16 = str5;
                                                                    str13 = str2;
                                                                    i7 = i2 + 1;
                                                                    str18 = str18;
                                                                    str14 = str3;
                                                                }
                                                            }
                                                        } else {
                                                            str = str;
                                                            str10 = str19;
                                                        }
                                                        JSONObject jSONObject5 = jSONObject2.getJSONObject("effect");
                                                        qVar.N0(jSONObject5);
                                                        u.a.k(context).q(arrayList, jSONObject5);
                                                    } catch (JSONException e13) {
                                                        e = e13;
                                                        str = str;
                                                        str10 = str19;
                                                    }
                                                } else {
                                                    str = str;
                                                    str10 = str19;
                                                    str6 = str23;
                                                }
                                                if (jSONObject2.has("mifi")) {
                                                    qVar.P0(jSONObject2.getJSONObject("mifi"));
                                                }
                                                Iterator<String> itKeys = jSONObject2.keys();
                                                while (itKeys.hasNext()) {
                                                    String next = itKeys.next();
                                                    if (next.contains("apt")) {
                                                        qVar.L0(jSONObject2.getJSONObject(next), next);
                                                    }
                                                }
                                                if (jSONObject2.has("abr")) {
                                                    qVar.J0(jSONObject2.getJSONObject("abr"));
                                                }
                                                if (jSONObject2.has("alr")) {
                                                    qVar.K0(jSONObject2.getJSONObject("alr"));
                                                }
                                                if (jSONObject2.has("sr")) {
                                                    qVar.R0(jSONObject2.getJSONObject("sr"));
                                                }
                                                try {
                                                    b0Var.A4(string, qVar);
                                                } catch (JSONException e14) {
                                                    e = e14;
                                                    e.printStackTrace();
                                                }
                                            } catch (JSONException e15) {
                                                e = e15;
                                                str = str;
                                                str10 = str19;
                                                str6 = str23;
                                            }
                                        } catch (JSONException e16) {
                                            e = e16;
                                            str6 = str23;
                                            str10 = str19;
                                            e.printStackTrace();
                                            jSONArray2 = jSONArray;
                                            str11 = str9;
                                            str21 = str8;
                                            str20 = str7;
                                            str17 = str6;
                                            str19 = str10;
                                            str12 = str;
                                            str15 = str4;
                                            str16 = str5;
                                            str13 = str2;
                                            i7 = i2 + 1;
                                            str18 = str18;
                                            str14 = str3;
                                        }
                                    } catch (JSONException e17) {
                                        e = e17;
                                        str7 = str20;
                                    }
                                } catch (JSONException e18) {
                                    e = e18;
                                    str7 = str20;
                                    str8 = str21;
                                }
                            } catch (JSONException e19) {
                                e = e19;
                                str7 = str20;
                                str8 = str21;
                                str9 = str22;
                            }
                        } catch (JSONException e20) {
                            e = e20;
                            str2 = str13;
                            str3 = str14;
                            str18 = str18;
                            str7 = str20;
                            str8 = str21;
                            str9 = str22;
                            str6 = str23;
                            str10 = str19;
                            e.printStackTrace();
                            jSONArray2 = jSONArray;
                            str11 = str9;
                            str21 = str8;
                            str20 = str7;
                            str17 = str6;
                            str19 = str10;
                            str12 = str;
                            str15 = str4;
                            str16 = str5;
                            str13 = str2;
                            i7 = i2 + 1;
                            str18 = str18;
                            str14 = str3;
                        }
                    } catch (JSONException e21) {
                        e = e21;
                        i2 = i7;
                    }
                } catch (JSONException e22) {
                    e = e22;
                    i2 = i7;
                    str = str12;
                }
            } catch (JSONException e23) {
                e = e23;
                i2 = i7;
                str = str12;
                str2 = str13;
                str3 = str14;
                str4 = str15;
                str5 = str16;
                str6 = str17;
                str18 = str18;
                str7 = str20;
                str8 = str21;
                str9 = str22;
            }
            jSONArray2 = jSONArray;
            str11 = str9;
            str21 = str8;
            str20 = str7;
            str17 = str6;
            str19 = str10;
            str12 = str;
            str15 = str4;
            str16 = str5;
            str13 = str2;
            i7 = i2 + 1;
            str18 = str18;
            str14 = str3;
        }
        s(context);
        o(context);
    }

    private static void s(Context context) throws Throwable {
        v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiglConfig");
        StringBuilder sb = new StringBuilder();
        Map<String, n0.q> mapU2 = c0.b0.r2(context).u2();
        for (String str : mapU2.keySet()) {
            n0.q qVar = mapU2.get(str);
            sb.append(str);
            sb.append(" ");
            sb.append(qVar.P());
            sb.append(" ");
            sb.append(qVar.K());
            sb.append(" ");
            sb.append(qVar.r());
            sb.append(qVar.H());
            sb.append("\n");
            v0.b.a("SmartPhoneTag_MiGLUtil", "updateMiglConfig() write migl_config(" + str + "): " + sb.toString());
        }
        j.l("/data/system/mcd/migl", new String[]{sb.toString()}, false);
        k(context);
    }
}
