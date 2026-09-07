package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.content.Context;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile h f1533c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f1532b = new HashSet(Arrays.asList("com.miHoYo.Yuanshen", "com.miHoYo.GenshinImpact", "com.miHoYo.ys.mi", "com.miHoYo.ys.bilibili", "com.miHoYo.hkrpg"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1534d = new Object();

    private h(Context context) {
        this.f1535a = context.getApplicationContext();
    }

    public static h c(Context context) {
        if (f1533c == null) {
            synchronized (f1534d) {
                if (f1533c == null) {
                    f1533c = new h(context);
                }
            }
        }
        return f1533c;
    }

    public void a(String str) {
        if (f1532b.contains(str)) {
            com.xiaomi.joyose.securitycenter.h.e().f(str, "F2B");
        }
    }

    public void b(String str) {
        if (f1532b.contains(str)) {
            com.xiaomi.joyose.securitycenter.h.e().f(str, "B2F");
        }
    }

    public void d(String str) {
        if (f1532b.contains(str)) {
            com.xiaomi.joyose.securitycenter.h.e().f(str, "L2B");
        }
    }

    public void e(String str) {
        if (f1532b.contains(str)) {
            com.xiaomi.joyose.securitycenter.h.e().f(str, "B2L");
        }
    }
}
