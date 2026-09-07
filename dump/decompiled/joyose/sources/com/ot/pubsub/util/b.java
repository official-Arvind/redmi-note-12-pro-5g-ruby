package com.ot.pubsub.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f781a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f782b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f783c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f784d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f785e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f786f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f787g = false;

    public static void a(Context context) {
        if (f787g) {
            return;
        }
        synchronized (b.class) {
            if (f787g) {
                return;
            }
            f781a = context;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(f781a.getPackageName(), 0);
                f783c = packageInfo.versionCode;
                f784d = packageInfo.versionName;
                f786f = packageInfo.lastUpdateTime;
                f785e = f781a.getPackageName();
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
            f787g = true;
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
        return f783c;
    }

    public static String e() {
        return f785e;
    }

    public static long f() {
        return f786f;
    }

    public static Context b() {
        return f781a;
    }

    public static String c() {
        return f784d;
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
        if (f.b(f781a)) {
            Context context = f782b;
            if (context != null) {
                return context;
            }
            synchronized (b.class) {
                if (f782b == null) {
                    f782b = f.a(f781a);
                }
            }
            return f782b;
        }
        return f781a;
    }
}
