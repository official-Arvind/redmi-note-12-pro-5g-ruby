package com.ot.pubsub.util;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f800a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f801b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f802c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f803d = 3000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f804e = "OT-PubSub-";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f805f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f806g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f807h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f808i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f809j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f810k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f811l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f812m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f813n = false;

    public static void a() {
        try {
            String strE = b.e();
            String strA = u.a("debug.pubsub.log");
            boolean z2 = true;
            f811l = (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA)) ? false : true;
            String strA2 = u.a("debug.pubsub.upload");
            f801b = (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA2)) ? false : true;
            String strA3 = u.a("debug.pubsub.test");
            if (TextUtils.isEmpty(strA3) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA3)) {
                z2 = false;
            }
            f813n = z2;
            b();
        } catch (Exception e2) {
            Log.e("OT-PubSub-Sdk", "LogUtil static initializer: " + e2.toString());
        }
        Log.d("OT-PubSub-Sdk", "log on: " + f811l + ", quick upload on: " + f801b);
    }

    public static void b(String str, String str2, Object... objArr) {
        if (f800a) {
            a(a(str), String.format(str2, objArr), 0);
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        if (f800a) {
            a(a(str), String.format(str2, objArr), 1);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (f800a) {
            a(a(str), String.format(str2, objArr), 2);
        }
    }

    public static void b(String str, String str2) {
        if (f800a) {
            a(a(str), str2, 0);
        }
    }

    public static void c(String str, String str2) {
        if (f800a) {
            a(a(str), str2, 1);
        }
    }

    public static void d(String str, String str2) {
        if (f800a) {
            a(a(str), str2, 2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f800a) {
            Log.e(a(str), str2, th);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f800a) {
            Log.w(a(str), str2, th);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (f800a) {
            Log.i(a(str), str2, th);
        }
    }

    public static void b(boolean z2) {
        f812m = z2;
        c();
    }

    private static void c() {
        f802c = f812m || f813n;
        Log.d("OneTrackSdk", "updateTestSwitch sTestEnable: " + f802c + " sTestMode：" + f812m + " sTestProperty：" + f813n);
    }

    private static void b() {
        f800a = f810k || f811l;
        Log.d("OT-PubSub-Sdk", "updateDebugSwitch sEnable: " + f800a + " sDebugMode：" + f810k + " sDebugProperty：" + f811l);
    }

    public static void a(String str, String str2, Object... objArr) {
        if (f800a) {
            a(a(str), String.format(str2, objArr), 3);
        }
    }

    public static void a(String str, String str2) {
        if (f800a) {
            a(a(str), str2, 3);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f800a) {
            Log.d(a(str), str2, th);
        }
    }

    private static void a(String str, String str2, int i2) {
        if (str2 == null) {
            return;
        }
        int i3 = 0;
        while (i3 <= str2.length() / f803d) {
            int i4 = i3 * f803d;
            i3++;
            int iMin = Math.min(str2.length(), i3 * f803d);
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
        return f804e + str;
    }

    public static void a(boolean z2) {
        f810k = z2;
        b();
    }
}
