package com.xiaomi.onetrack.util;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2698a = "PermissionUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2699b = "android.permission.READ_PRIVILEGED_PHONE_STATE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set<String> f2700c;

    static {
        try {
            HashSet hashSet = new HashSet();
            f2700c = hashSet;
            hashSet.add("android");
            f2700c.add("com.miui.analytics");
            f2700c.add("com.miui.cit");
            f2700c.add("com.xiaomi.finddevice");
            f2700c.add("com.miui.securitycenter");
            f2700c.add("com.android.settings");
            f2700c.add("com.android.vending");
            f2700c.add("com.google.android.gms");
            f2700c.add("com.xiaomi.factory.mmi");
            f2700c.add("com.miui.qr");
            f2700c.add("com.android.contacts");
            f2700c.add("com.qualcomm.qti.autoregistration");
            f2700c.add("com.miui.tsmclient");
            f2700c.add("com.miui.sekeytool");
            f2700c.add("com.android.updater");
            if ("cn_chinamobile".equals(ac.a("ro.miui.cust_variant")) || "cn_chinatelecom".equals(ac.a("ro.miui.cust_variant"))) {
                f2700c.add("com.mobiletools.systemhelper");
                f2700c.add("com.miui.dmregservice");
            }
        } catch (Exception e2) {
            Log.e(f2698a, "static initializer: " + e2.toString());
        }
    }

    public static boolean a(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            return a(context, "android.permission.READ_PHONE_STATE");
        }
        if (a()) {
            return a(com.xiaomi.onetrack.f.a.e()) && a(context, f2699b);
        }
        return a(context, f2699b);
    }

    public static boolean b(Context context) {
        return Build.VERSION.SDK_INT < 29 ? a(context, "android.permission.READ_PHONE_STATE") : a(context, f2699b);
    }

    private static boolean a() {
        try {
            return r.b() && !r.k() && "1".equals(ac.a("ro.miui.restrict_imei"));
        } catch (Exception e2) {
            q.b(f2698a, "isRestrictIMEI " + e2.toString());
            return false;
        }
    }

    private static boolean a(String str) {
        Set<String> set;
        return (TextUtils.isEmpty(str) || (set = f2700c) == null || !set.contains(str)) ? false : true;
    }

    private static boolean a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
