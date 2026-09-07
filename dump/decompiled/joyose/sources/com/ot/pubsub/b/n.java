package com.ot.pubsub.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f445a = "ConfigProvider";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f446b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f447c = true;

    public static boolean a() {
        try {
            String[] strArrB = com.ot.pubsub.c.f.a().b();
            return (!TextUtils.isEmpty(strArrB[0]) && !TextUtils.isEmpty(strArrB[1])) && !com.ot.pubsub.util.l.c(f445a);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f445a, "ConfigProvider.available", e2);
            return false;
        }
    }

    public static synchronized boolean b() {
        return f446b;
    }

    public static boolean c() {
        return com.ot.pubsub.util.k.a();
    }

    public static int a(int i2) {
        int iIntValue;
        if (com.ot.pubsub.util.j.f801b) {
            com.ot.pubsub.util.j.a(f445a, "debug upload mode, send events immediately");
            return 0;
        }
        try {
            iIntValue = e.c().get(Integer.valueOf(i2 + 1)).intValue();
        } catch (Exception unused) {
            iIntValue = 60000;
        }
        com.ot.pubsub.util.j.a(f445a, "getUploadInterval " + iIntValue);
        return iIntValue;
    }

    public static synchronized void a(boolean z2) {
        f446b = z2;
    }
}
