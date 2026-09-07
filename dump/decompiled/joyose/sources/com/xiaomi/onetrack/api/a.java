package com.xiaomi.onetrack.api;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1896a = "action";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1897b = "AppActiveBroadcastManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f1898c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1899d = "content://com.miui.analytics.OneTrackProvider/traceId";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f1900e = "traceId";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1901f = "pkg";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f1902g = "sign";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f1903j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1904k = "package";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f1905l = "installer";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1906m = "userId";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f1907n = "miuiActiveId";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f1908o = "miuiActiveTime";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f1909p = "activeTime";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f1910q = "queryTime";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set<String> f1911r = new HashSet(Arrays.asList("com.xiaomi.xmsf", "com.xiaomi.market", "com.miui.packageinstaller"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f1912h = com.xiaomi.onetrack.f.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f1913i = com.xiaomi.onetrack.f.a.b();

    private a() {
        f1903j = com.xiaomi.onetrack.f.a.e();
    }

    public static void b() {
        if (f1898c == null) {
            synchronized (a.class) {
                if (f1898c == null) {
                    f1898c = new a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        try {
            int i2 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo("com.miui.analytics", 0).versionCode;
            if (i2 >= 2023010300) {
                return true;
            }
            com.xiaomi.onetrack.util.q.a(f1897b, "not support getTraceId versionCode: " + i2);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b(f1897b, "isSupportEmptyEvent error:" + th.getMessage());
        }
        return false;
    }

    public boolean c() {
        return f1911r.contains(com.xiaomi.onetrack.f.a.b().getPackageName());
    }

    public static a a() {
        if (f1898c == null) {
            b();
        }
        return f1898c;
    }

    public String a(Intent intent) {
        Exception e2;
        String str;
        FutureTask futureTask = new FutureTask(new b(this, intent));
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.xiaomi.onetrack.util.i.a(futureTask);
        try {
            str = (String) futureTask.get(5L, TimeUnit.SECONDS);
            try {
                if (com.xiaomi.onetrack.util.q.f2657a) {
                    com.xiaomi.onetrack.util.q.a(f1897b, "packageName:" + f1903j + " _start ------getTraceId:" + str + "  _tid:" + Process.myTid());
                }
            } catch (Exception e3) {
                e2 = e3;
                com.xiaomi.onetrack.util.q.b(f1897b, "getTraceId error: " + e2.toString());
            }
        } catch (Exception e4) {
            e2 = e4;
            str = "";
        }
        com.xiaomi.onetrack.util.q.a(f1897b, "packageName:" + f1903j + " _end ------getTraceId:" + str + "  _tid:" + Process.myTid() + " diffTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return str;
    }
}
