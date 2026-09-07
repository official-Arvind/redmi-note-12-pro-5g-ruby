package com.xiaomi.joyose.utils;

import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Integer> f1656a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, Integer> f1657b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, Integer> f1658c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f1659d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Map<String, Integer> f1660e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Map<String, Integer> f1661f = new HashMap();

    public static int a() {
        v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "startRefreshRate: " + f1659d);
        return f1659d;
    }

    public static int b(int i2, List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue >= i2) {
                return iIntValue;
            }
        }
        int iIntValue2 = list.get(list.size() - 1).intValue();
        if (i2 > iIntValue2) {
            return iIntValue2;
        }
        return -1;
    }

    public static int c(String str, Context context) {
        Integer num = f1658c.get(str);
        int iIntValue = num != null ? num.intValue() : Math.max(c0.b0.r2(context).q2(str), 60);
        v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "Current Game Best RefreshRate: " + iIntValue);
        return iIntValue;
    }

    public static int d(Context context) {
        int refreshRate;
        try {
            refreshRate = (int) ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRefreshRate();
        } catch (Exception e2) {
            e2.printStackTrace();
            refreshRate = 0;
        }
        v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "getRefreshRate: " + refreshRate);
        return refreshRate;
    }

    public static int e(String str) {
        return f1656a.getOrDefault(str, -1).intValue();
    }

    private static boolean f(Context context, String str) {
        return com.xiaomi.joyose.enhance.a.p(context).r(str);
    }

    private static boolean g(String str, Integer num) {
        Integer num2;
        return (str == null || num == null || (num2 = f1657b.get(str)) == null || num2.intValue() > num.intValue()) ? false : true;
    }

    public static void h(Context context, String str) {
        v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "onGameForeground, pkg: " + str);
        i(context, str);
    }

    private static void i(Context context, String str) {
        if (!com.xiaomi.joyose.enhance.a.p(context).e(str)) {
            k(context, str, false);
            return;
        }
        v0.b.d("SmartPhoneTag_DisplayRefreshRateUtil", "resetGameRefreshRate, pkg=" + str + " supportFrameInsert, do nothing.");
    }

    private static void j(Context context, String str, int i2) {
        Intent intent = new Intent("com.xiaomi.joyose.OVERRIDE_GAME_FRESHRATE");
        intent.putExtra("override_pkg_name", str);
        intent.putExtra("override_freshrate", i2);
        intent.setPackage("com.miui.powerkeeper");
        context.sendBroadcast(intent);
    }

    private static void k(Context context, String str, boolean z2) {
        List<Integer> list;
        Exception e2;
        int iB;
        Integer num;
        Integer num2;
        c0.b0 b0VarR2 = c0.b0.r2(context);
        List<String> listD3 = b0VarR2.D3();
        List<Integer> listC3 = b0VarR2.C3();
        List<Integer> listT2 = b0VarR2.t2();
        if (b0VarR2.n0("low_display_refresh_rate_scenes_by_single_game")) {
            try {
                Object objA1 = b0VarR2.a1("low_display_refresh_rate_scenes_by_single_game");
                if ((objA1 instanceof HashMap) && (list = (List) ((HashMap) objA1).get(str)) != null && !list.isEmpty()) {
                    try {
                        v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "getAttribute: PARAM_LOW_DISPLAY_REFRESH_RATE_SCENES_BY_SINGLE_GAME success: \n" + list);
                    } catch (Exception e3) {
                        e2 = e3;
                        v0.b.c("SmartPhoneTag_DisplayRefreshRateUtil", "refresh_rate_scenes_by_single_game error: " + e2.getMessage());
                    }
                    listT2 = list;
                }
            } catch (Exception e4) {
                list = listT2;
                e2 = e4;
            }
        }
        boolean zG4 = b0VarR2.g4();
        List<String> listS2 = b0VarR2.s2();
        f1659d = d(context);
        Integer num3 = c0.e.f192d.get(str);
        if (listD3.contains(str) || g(str, num3)) {
            int iIntValue = (str == null || (num2 = f1657b.get(str)) == null) ? -1 : num2.intValue();
            int iIntValue2 = (!zG4 || str == null || (num = f1660e.get(str)) == null) ? -1 : num.intValue();
            int iIntValue3 = f1656a.getOrDefault(str, -1).intValue();
            if (!listT2.contains(Integer.valueOf(iIntValue3)) || listS2.contains(str) || f(context, str)) {
                iB = (f(context, str) || !zG4 || iIntValue2 <= 0 || iIntValue2 >= iIntValue) ? b(iIntValue, listC3) : b(iIntValue2, listC3);
            } else {
                iB = 60;
            }
            if (iB == -1) {
                v0.b.c("SmartPhoneTag_DisplayRefreshRateUtil", "illegal refresh rate!");
                return;
            }
            Integer orDefault = f1661f.getOrDefault(str, -1);
            if (!z2 && listC3.contains(orDefault)) {
                v0.b.a("SmartPhoneTag_DisplayRefreshRateUtil", "maxRefreshRate has been set to " + orDefault + " , src is " + iB);
                iB = Math.min(orDefault.intValue(), iB);
            }
            if (!z2) {
                f1658c.put(str, Integer.valueOf(iB));
                if (f(context, str)) {
                    return;
                }
            }
            v0.b.d("SmartPhoneTag_DisplayRefreshRateUtil", "setDisplayRefreshRate, packageName: " + str + ", sceneId: " + iIntValue3 + ", targetFps: " + iIntValue + ", limitFps: " + iIntValue2 + ", refreshRate: " + iB);
            j(context, str, iB);
            f1659d = iB;
        }
    }

    public static void l(Context context, String str, int i2) {
        f1661f.put(str, Integer.valueOf(i2));
        k(context, str, false);
    }

    public static void m(Context context, String str, int i2) {
        f1660e.put(str, Integer.valueOf(i2));
        k(context, str, false);
    }

    public static void n(Context context, String str, int i2) {
        f1656a.put(str, Integer.valueOf(i2));
        if (f(context, str)) {
            return;
        }
        k(context, str, false);
    }

    public static void o(Context context, String str, int i2) {
        f1657b.put(str, Integer.valueOf(i2));
        k(context, str, false);
    }

    public static void p(Context context, String str, int i2) {
        f1657b.put(str, Integer.valueOf(i2));
        k(context, str, true);
    }
}
