package com.xiaomi.onetrack.f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.xiaomi.onetrack.util.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f2349a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f2350b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f2351c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f2352d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f2353e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f2354f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f2355g = false;

    public static void a(Context context) {
        if (f2355g) {
            return;
        }
        synchronized (a.class) {
            if (f2355g) {
                return;
            }
            f2349a = context;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(f2349a.getPackageName(), 0);
                f2351c = packageInfo.versionCode;
                f2352d = packageInfo.versionName;
                f2354f = packageInfo.lastUpdateTime;
                f2353e = f2349a.getPackageName();
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
            f2355g = true;
        }
    }

    public static boolean b(Context context, String str) {
        PackageInfo packageInfoA = a(context, str, 0);
        return (packageInfoA == null || packageInfoA.applicationInfo == null) ? false : true;
    }

    public static String c(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int d() {
        return f2351c;
    }

    public static String e() {
        return f2353e;
    }

    public static long f() {
        return f2354f;
    }

    public static Context b() {
        return f2349a;
    }

    public static String c() {
        return f2352d;
    }

    public static boolean a(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 1) != 0;
    }

    public static boolean a(Context context, String str) {
        try {
            return a(a(context, str, 0).applicationInfo);
        } catch (Exception unused) {
            return false;
        }
    }

    public static PackageInfo a(Context context, String str, int i2) {
        try {
            return context.getPackageManager().getPackageInfo(str, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Context a() {
        if (j.d(f2349a)) {
            Context context = f2350b;
            if (context != null) {
                return context;
            }
            synchronized (a.class) {
                if (f2350b == null) {
                    f2350b = j.a(f2349a);
                }
            }
            return f2350b;
        }
        return f2349a;
    }
}
