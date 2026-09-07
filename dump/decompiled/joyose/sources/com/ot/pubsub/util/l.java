package com.ot.pubsub.util;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f837a = 29;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f838b = 25;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f839c = 24;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f840d = 23;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f841e = 22;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f842f = 21;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f843g = 19;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f844h = 17;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f845i = "OsUtil";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Class f846j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f847k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Boolean f848l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f849m = 1024;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f850n = 1024;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f851o = 1048576;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f852p = 1073741824;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f853q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f854r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f855s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f856t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f857u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static boolean f858v = false;

    static {
        try {
            f846j = Class.forName("miui.os.Build");
        } catch (Throwable th) {
            j.b(f845i, "sMiuiBuild init failed ex: " + th.getMessage());
        }
        try {
            Method declaredMethod = Class.forName("android.provider.MiuiSettings$Secure").getDeclaredMethod("isUserExperienceProgramEnable", ContentResolver.class);
            f847k = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th2) {
            j.b(f845i, "sMiuiUEPMethod init failed ex: " + th2.getMessage());
        }
    }

    public static boolean a() {
        Boolean bool = f848l;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (TextUtils.isEmpty(u.a("ro.miui.ui.version.code"))) {
            f848l = Boolean.FALSE;
        } else {
            f848l = Boolean.TRUE;
        }
        return f848l.booleanValue();
    }

    public static String b() {
        return a(TimeZone.getDefault().getRawOffset());
    }

    public static String c() {
        Class cls = f846j;
        if (cls == null) {
            return "";
        }
        try {
            if (((Boolean) cls.getField("IS_ALPHA_BUILD").get(null)).booleanValue()) {
                return "A";
            }
            if (((Boolean) f846j.getField("IS_DEVELOPMENT_VERSION").get(null)).booleanValue()) {
                return "D";
            }
            return ((Boolean) f846j.getField("IS_STABLE_VERSION").get(null)).booleanValue() ? "S" : "";
        } catch (Exception e2) {
            Log.e(f845i, "getRomBuildCode failed: " + e2.toString());
            return "";
        }
    }

    public static String d() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String e() {
        return Build.VERSION.RELEASE;
    }

    public static int f() {
        Integer num;
        Throwable th;
        try {
            Method declaredMethod = Class.forName("android.os.UserHandle").getDeclaredMethod("getUserId", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int iMyUid = Process.myUid();
            num = (Integer) declaredMethod.invoke(null, Integer.valueOf(iMyUid));
            try {
                j.a(f845i, String.format("getUserId, uid:%d, userId:%d", Integer.valueOf(iMyUid), num));
            } catch (Throwable th2) {
                th = th2;
                Log.e(j.a(f845i), "getUserId exception: " + th.getMessage());
            }
        } catch (Throwable th3) {
            num = null;
            th = th3;
        }
        if (num == null) {
            num = 0;
        }
        return num.intValue();
    }

    public static boolean g() {
        try {
            return Settings.Global.getInt(b.b().getContentResolver(), "device_provisioned", 0) != 0;
        } catch (Exception e2) {
            j.b(f845i, "isDeviceProvisioned exception：", e2);
            return true;
        }
    }

    public static boolean h() {
        return (!a() || f858v) ? f856t : k();
    }

    public static String i() {
        if (!a() || f858v) {
            return !TextUtils.isEmpty(f857u) ? f857u : j();
        }
        return j();
    }

    private static String j() {
        try {
            String strA = u.a("ro.miui.region", "");
            if (TextUtils.isEmpty(strA)) {
                strA = u.a("ro.product.locale.region", "");
            }
            if (TextUtils.isEmpty(strA)) {
                Object objInvoke = Class.forName("android.os.LocaleList").getMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
                Object objInvoke2 = objInvoke.getClass().getMethod("size", new Class[0]).invoke(objInvoke, new Object[0]);
                if ((objInvoke2 instanceof Integer) && ((Integer) objInvoke2).intValue() > 0) {
                    Object objInvoke3 = objInvoke.getClass().getMethod("get", Integer.TYPE).invoke(objInvoke, 0);
                    Object objInvoke4 = objInvoke3.getClass().getMethod("getCountry", new Class[0]).invoke(objInvoke3, new Object[0]);
                    if (objInvoke4 instanceof String) {
                        strA = (String) objInvoke4;
                    }
                }
            }
            if (TextUtils.isEmpty(strA)) {
                strA = Locale.getDefault().getCountry();
            }
            if (!TextUtils.isEmpty(strA)) {
                return strA.trim();
            }
        } catch (Throwable th) {
            j.b(f845i, "getRegion Exception: " + th.getMessage());
        }
        return "";
    }

    private static boolean k() {
        Class cls = f846j;
        if (cls != null) {
            try {
                return ((Boolean) cls.getField("IS_INTERNATIONAL_BUILD").get(null)).booleanValue();
            } catch (Exception unused) {
            }
        }
        String strJ = j();
        if (TextUtils.isEmpty(strJ)) {
            return false;
        }
        return !TextUtils.equals(com.ot.pubsub.g.l.f616a, strJ.toUpperCase());
    }

    public static boolean b(String str) {
        try {
            return ((Boolean) Class.forName("miui.os.MiuiInit").getMethod("isPreinstalledPAIPackage", String.class).invoke(null, str)).booleanValue();
        } catch (Throwable th) {
            Log.e(j.a(f845i), "isPreinstalledPAIPackage failed:" + th.getMessage());
            return false;
        }
    }

    public static boolean c(String str) {
        if (g()) {
            return false;
        }
        j.c(str, "should not access network or location, not provisioned");
        return true;
    }

    public static String a(int i2) {
        try {
            int i3 = i2 / 60000;
            char c2 = '+';
            if (i3 < 0) {
                c2 = '-';
                i3 = -i3;
            }
            StringBuilder sb = new StringBuilder(9);
            sb.append("GMT");
            sb.append(c2);
            a(sb, i3 / 60);
            sb.append(':');
            a(sb, i3 % 60);
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static void a(StringBuilder sb, int i2) {
        String string = Integer.toString(i2);
        for (int i3 = 0; i3 < 2 - string.length(); i3++) {
            sb.append('0');
        }
        sb.append(string);
    }

    public static boolean a(Context context) {
        Method method = f847k;
        if (method == null) {
            return true;
        }
        try {
            return ((Boolean) method.invoke(null, context.getContentResolver())).booleanValue();
        } catch (Exception e2) {
            Log.e(f845i, "isUserExperiencePlanEnabled failed: " + e2.toString());
            return true;
        }
    }

    public static boolean a(String str) {
        try {
            return ((Boolean) Class.forName("miui.os.MiuiInit").getMethod("isPreinstalledPackage", String.class).invoke(null, str)).booleanValue();
        } catch (ClassNotFoundException e2) {
            if (a()) {
                Log.e(j.a(f845i), "checkPreinstallApp failed:" + e2.getMessage());
            }
            return false;
        } catch (Throwable th) {
            Log.e(j.a(f845i), "checkPreinstallApp failed:" + th.getMessage());
            return false;
        }
    }

    public static void a(boolean z2, String str) {
        f856t = z2;
        f857u = str;
    }

    public static void a(boolean z2) {
        f858v = z2;
    }
}
