package com.xiaomi.joyose.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1662a = "SmartPhoneTag_" + k.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f1663b = "/sys/kernel/fpsgo/fstb/fstb_self_ctrl_fps_enable";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f1664c = "sys/kernel/fpsgo/fstb/fstb_fps_list";

    private static void a(Context context, String str) {
        k0.c.n(context).e(new String[]{"sh", "-c", "echo " + str + " 0 > " + f1664c});
    }

    private static String b(String str) {
        return "com.tencent.tmgp.pubgmhd".equals(str) ? "MainThread-UE4" : str.length() > 15 ? str.substring(str.length() - 15) : str;
    }

    public static void c(Context context, String str) {
        if (e(context, str)) {
            k(context, 0);
        }
    }

    public static void d(Context context, String str) {
        if (v.a() == 1) {
            k(context, 0);
        }
    }

    private static boolean e(Context context, String str) {
        return c0.b0.r2(context).F3().contains(str);
    }

    public static void f(Context context, String str, int i2, int i3) {
        if (e(context, str)) {
            if (i2 == 0 || i2 == -1) {
                i2 = i3;
            }
            h(context, b(str), i2);
            v0.b.a(f1662a, "processName: " + b(str) + "fps: " + i2);
        }
    }

    public static void g(Context context, String str, int i2, int i3) {
        if (v.a() == 1) {
            if (i2 == 0 || i2 == -1) {
                i2 = i3;
            }
            h(context, b(str), i2);
            v0.b.a(f1662a, "processName: " + b(str) + "fps: " + i2);
        }
    }

    private static void h(Context context, String str, int i2) {
        k0.c.n(context).e(new String[]{"sh", "-c", "echo " + str + " 1 " + i2 + "-" + i2 + " > " + f1664c});
    }

    public static void i(Context context, String str) {
        if (e(context, str)) {
            a(context, b(str));
            k(context, 1);
        }
    }

    public static void j(Context context, String str) {
        if (v.a() == 1) {
            a(context, b(str));
            k(context, 1);
        }
    }

    private static void k(Context context, int i2) {
        k0.c.n(context).e(new String[]{"sh", "-c", "echo " + i2 + " > " + f1663b});
    }
}
