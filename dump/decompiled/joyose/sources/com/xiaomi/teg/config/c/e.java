package com.xiaomi.teg.config.c;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2797a = "TEG_CONFIG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2798b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2799c = 4000;

    public enum a {
        VERBOSE(0),
        INFO(1),
        DEBUG(2),
        WARNING(3),
        ERROR(4);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f2806f;

        a(int i2) {
            this.f2806f = i2;
        }

        public int b() {
            return this.f2806f;
        }
    }

    private static void a(a aVar, String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str)) {
            str = f2797a;
        }
        if (aVar.b() == a.VERBOSE.b()) {
            Log.v(str, str2, th);
            return;
        }
        if (aVar.b() == a.INFO.b()) {
            Log.i(str, str2, th);
            return;
        }
        if (aVar.b() == a.DEBUG.b()) {
            Log.d(str, str2, th);
        } else if (aVar.b() == a.WARNING.b()) {
            Log.w(str, str2, th);
        } else if (aVar.b() == a.ERROR.b()) {
            Log.e(str, str2, th);
        }
    }

    private static void b(a aVar, String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.length() <= f2799c) {
            a(aVar, str, str2, th);
        } else {
            a(aVar, str, str2.substring(0, f2799c), null);
            b(aVar, str, str2.substring(f2799c, str2.length()), null);
        }
    }

    public static void c(String str) {
        c(f2797a, str);
    }

    public static void d(String str) {
        d(f2797a, str);
    }

    public static void e(String str) {
        e(f2797a, str);
    }

    public static void c(String str, String str2) {
        if (f2798b) {
            b(a.INFO, str, str2, null);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        b(a.WARNING, str, str2, th);
    }

    public static void e(String str, String str2) {
        b(a.ERROR, str, str2, null);
    }

    public static void d(String str, String str2) {
        if (f2798b) {
            b(a.WARNING, str, str2, null);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        b(a.ERROR, str, str2, th);
    }

    public static void c(String str, String str2, Throwable th) {
        if (f2798b) {
            b(a.INFO, str, str2, th);
        }
    }

    public static void b(String str) {
        b(f2797a, str);
    }

    public static void b(String str, String str2) {
        if (f2798b) {
            b(a.DEBUG, str, str2, null);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f2798b) {
            b(a.DEBUG, str, str2, th);
        }
    }

    public static void a(boolean z2) {
        f2798b = z2;
    }

    public static boolean a() {
        return f2798b;
    }

    public static void a(String str) {
        a(f2797a, str);
    }

    public static void a(String str, String str2) {
        if (f2798b) {
            b(a.VERBOSE, str, str2, null);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f2798b) {
            b(a.VERBOSE, str, str2, th);
        }
    }

    public static void a(String str, Throwable th) {
        if (f2798b) {
            b(a.WARNING, str, null, th);
        }
    }

    public static String a(Throwable th) {
        return Log.getStackTraceString(th);
    }
}
