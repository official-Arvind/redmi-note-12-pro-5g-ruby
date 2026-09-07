package com.xiaomi.onetrack.b;

import android.text.TextUtils;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2225a = "ConfigProvider";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f2226b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f2227c = true;

    public static boolean a() {
        try {
            String[] strArrB = com.xiaomi.onetrack.d.f.a().b();
            return (!TextUtils.isEmpty(strArrB[0]) && !TextUtils.isEmpty(strArrB[1])) && !r.a(f2225a);
        } catch (Exception e2) {
            q.a(f2225a, "ConfigProvider.available", e2);
            return false;
        }
    }

    public static synchronized boolean b() {
        return f2226b;
    }

    public static boolean c() {
        return f2227c;
    }

    public static void b(boolean z2) {
        f2227c = z2;
    }

    public static int a(int i2) {
        int iIntValue;
        if (q.f2658b) {
            q.a(f2225a, "debug upload mode, send events immediately");
            return 0;
        }
        try {
            iIntValue = e.c().get(Integer.valueOf(i2 + 1)).intValue();
        } catch (Exception unused) {
            iIntValue = 60000;
        }
        q.a(f2225a, "getUploadInterval " + iIntValue);
        return iIntValue;
    }

    public static synchronized void a(boolean z2) {
        f2226b = z2;
    }
}
