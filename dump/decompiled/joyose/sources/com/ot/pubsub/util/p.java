package com.ot.pubsub.util;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f863a = "PermissionUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f864b = "android.permission.READ_PRIVILEGED_PHONE_STATE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set<String> f865c;

    static {
        try {
            HashSet hashSet = new HashSet();
            f865c = hashSet;
            hashSet.add("android");
            f865c.add("com.miui.analytics");
            f865c.add("com.miui.cit");
            f865c.add("com.xiaomi.finddevice");
            f865c.add("com.miui.securitycenter");
            f865c.add("com.android.settings");
            f865c.add("com.android.vending");
            f865c.add("com.google.android.gms");
            f865c.add("com.xiaomi.factory.mmi");
            f865c.add("com.miui.qr");
            f865c.add("com.android.contacts");
            f865c.add("com.qualcomm.qti.autoregistration");
            f865c.add("com.miui.tsmclient");
            f865c.add("com.miui.sekeytool");
            f865c.add("com.android.updater");
            if ("cn_chinamobile".equals(u.a("ro.miui.cust_variant")) || "cn_chinatelecom".equals(u.a("ro.miui.cust_variant"))) {
                f865c.add("com.mobiletools.systemhelper");
                f865c.add("com.miui.dmregservice");
            }
        } catch (Exception e2) {
            Log.e(f863a, "static initializer: " + e2.toString());
        }
    }

    public static boolean a(Context context, String str) {
        return b(context, str);
    }

    public static boolean b(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    private static boolean a(String str) {
        Set<String> set;
        return (TextUtils.isEmpty(str) || (set = f865c) == null || !set.contains(str)) ? false : true;
    }

    public static boolean b(Context context) {
        return Build.VERSION.SDK_INT < 29 ? b(context, "android.permission.READ_PHONE_STATE") : b(context, f864b);
    }

    public static boolean a(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            return b(context, "android.permission.READ_PHONE_STATE");
        }
        if (a()) {
            return a(b.e()) && b(context, f864b);
        }
        return b(context, f864b);
    }

    private static boolean a() {
        try {
            return l.a() && !l.h() && "1".equals(u.a("ro.miui.restrict_imei"));
        } catch (Exception e2) {
            j.b(f863a, "isRestrictIMEI " + e2.toString());
            return false;
        }
    }
}
