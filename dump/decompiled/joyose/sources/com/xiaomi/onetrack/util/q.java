package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f2657a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2658b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f2659c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2660d = 3000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2661e = "OneTrack-Api-";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2662f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2663g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2664h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2665i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2666j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f2667k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f2668l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f2669m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f2670n = false;

    public static void a() {
        try {
            String strE = com.xiaomi.onetrack.f.a.e();
            String strA = ac.a("debug.onetrack.log");
            boolean z2 = true;
            f2668l = (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA)) ? false : true;
            String strA2 = ac.a("debug.onetrack.upload");
            f2658b = (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA2)) ? false : true;
            String strA3 = ac.a("debug.onetrack.test");
            if (TextUtils.isEmpty(strA3) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA3)) {
                z2 = false;
            }
            f2670n = z2;
            b();
            c();
        } catch (Exception e2) {
            Log.e("OneTrackSdk", "LogUtil static initializer: " + e2.toString());
        }
        Log.d("OneTrackSdk", "log on: " + f2668l + ", quick upload on: " + f2658b);
    }

    public static void b(String str, String str2) {
        if (f2657a) {
            a(a(str), str2, 0);
        }
    }

    public static void c(String str, String str2) {
        if (f2657a) {
            a(a(str), str2, 1);
        }
    }

    public static void d(String str, String str2) {
        if (f2657a) {
            a(a(str), str2, 2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f2657a) {
            Log.e(a(str), str2, th);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f2657a) {
            Log.w(a(str), str2, th);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f2657a) {
            Log.i(a(str), str2, th);
        }
    }

    private static void b() {
        f2657a = f2667k || f2668l;
        Log.d("OneTrackSdk", "updateDebugSwitch sEnable: " + f2657a + " sDebugMode：" + f2667k + " sDebugProperty：" + f2668l);
    }

    private static void c() {
        f2659c = f2669m || f2670n;
        Log.d("OneTrackSdk", "updateTestSwitch sTestEnable: " + f2659c + " sTestMode：" + f2669m + " sTestProperty：" + f2670n);
    }

    public static void b(boolean z2) {
        f2669m = z2;
        c();
    }

    public static void a(String str, String str2) {
        if (f2657a) {
            a(a(str), str2, 3);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f2657a) {
            Log.d(a(str), str2, th);
        }
    }

    private static void a(String str, String str2, int i2) {
        if (str2 == null) {
            return;
        }
        int i3 = 0;
        while (i3 <= str2.length() / f2660d) {
            int i4 = i3 * f2660d;
            i3++;
            int iMin = Math.min(str2.length(), i3 * f2660d);
            if (i4 < iMin) {
                String strSubstring = str2.substring(i4, iMin);
                if (i2 == 0) {
                    Log.e(str, strSubstring);
                } else if (i2 == 1) {
                    Log.w(str, strSubstring);
                } else if (i2 == 2) {
                    Log.i(str, strSubstring);
                } else if (i2 == 3) {
                    Log.d(str, strSubstring);
                } else if (i2 == 4) {
                    Log.v(str, strSubstring);
                }
            }
        }
    }

    public static String a(String str) {
        return f2661e + str;
    }

    public static void a(boolean z2) {
        f2667k = z2;
        b();
    }
}
