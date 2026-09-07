package com.xiaomi.joyose.utils;

import android.os.Build;
import miui.util.FeatureParser;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1708a = "SmartPhoneTag_" + v.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1709b = null;

    @Deprecated
    public static int a() {
        String str = Build.HARDWARE;
        String str2 = f1708a;
        v0.b.a(str2, "hardware: " + str);
        if (str.matches("qcom")) {
            v0.b.a(str2, "platform: qcom");
            return 0;
        }
        if (str.matches("mt[0-9]*")) {
            v0.b.a(str2, "platform: mtk");
            return 1;
        }
        if (e()) {
            v0.b.a(str2, "platform: x");
            return 2;
        }
        v0.b.c(str2, "platform: unknown");
        return -1;
    }

    public static String b() {
        if (f1709b == null) {
            String string = FeatureParser.getString("vendor");
            if (string != null) {
                f1709b = g.b(string);
            } else {
                v0.b.c(f1708a, "PlatformUtils getVendor is null");
                f1709b = "unknown";
            }
        }
        return f1709b;
    }

    public static boolean c() {
        return "bWVkaWF0ZWs=".equals(b());
    }

    public static boolean d() {
        return "cWNvbQ==".equals(b());
    }

    public static boolean e() {
        return "eHJpbmc=".equals(b());
    }
}
