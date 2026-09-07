package com.xiaomi.onetrack.util;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.onetrack.OneTrack;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2671a = 33;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2672b = 29;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2673c = 25;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f2674d = 24;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f2675e = 23;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f2676f = 22;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f2677g = 21;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f2678h = 19;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2679i = 17;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f2680j = 28;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f2681k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f2682l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2683m = "OsUtil";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Class f2684n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f2685o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Boolean f2686p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f2687q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Method f2688r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f2689s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static String f2690t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f2691u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f2692v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static boolean f2693w = false;

    static {
        try {
            f2688r = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Throwable th) {
            q.b(f2683m, "sGetProp init failed ex: " + th.getMessage());
        }
    }

    public static void a() {
        if (f2693w) {
            return;
        }
        f2693w = true;
        try {
            f2684n = Class.forName("miui.os.Build");
        } catch (Throwable th) {
            q.b(f2683m, "sMiuiBuild init failed ex: " + th.getMessage());
        }
        try {
            Method declaredMethod = Class.forName("android.provider.MiuiSettings$Secure").getDeclaredMethod("isUserExperienceProgramEnable", ContentResolver.class);
            f2685o = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th2) {
            q.b(f2683m, "sMiuiUEPMethod init failed ex: " + th2.getMessage());
        }
    }

    private static String b(String str) {
        try {
            Method method = f2688r;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            q.b(f2683m, "getProp failed ex: " + e2.getMessage());
        }
        return null;
    }

    public static String c() {
        return a(TimeZone.getDefault().getRawOffset());
    }

    public static String d() {
        Class cls = f2684n;
        if (cls == null) {
            return "";
        }
        try {
            if (((Boolean) cls.getField("IS_ALPHA_BUILD").get(null)).booleanValue()) {
                return "A";
            }
            if (((Boolean) f2684n.getField("IS_STABLE_VERSION").get(null)).booleanValue()) {
                return "S";
            }
            boolean zContains = Build.VERSION.INCREMENTAL.contains(".DEV");
            boolean zBooleanValue = ((Boolean) f2684n.getField("IS_DEVELOPMENT_VERSION").get(null)).booleanValue();
            if (!zBooleanValue || zContains) {
                return (zBooleanValue && zContains) ? "X" : "";
            }
            return "D";
        } catch (Exception e2) {
            Log.e(f2683m, "getRomBuildCode failed: " + e2.toString());
            return "";
        }
    }

    public static String e() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String f() {
        return ac.a("ro.mi.os.version.incremental", "");
    }

    public static String g() {
        return Build.VERSION.RELEASE;
    }

    public static int h() {
        Integer num;
        Throwable th;
        try {
            Method declaredMethod = Class.forName("android.os.UserHandle").getDeclaredMethod("getUserId", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int iMyUid = Process.myUid();
            num = (Integer) declaredMethod.invoke(null, Integer.valueOf(iMyUid));
            try {
                q.a(f2683m, String.format("getUserId, uid:%d, userId:%d", Integer.valueOf(iMyUid), num));
            } catch (Throwable th2) {
                th = th2;
                Log.e(q.a(f2683m), "getUserId exception: " + th.getMessage());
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

    public static boolean i() {
        try {
            boolean z2 = Settings.Global.getInt(com.xiaomi.onetrack.f.a.b().getContentResolver(), "device_provisioned", 0) != 0;
            if (!z2) {
                q.c(f2683m, "Provisioned: " + z2);
            }
            return z2;
        } catch (Exception e2) {
            q.b(f2683m, "isDeviceProvisioned exception", e2);
            return true;
        }
    }

    public static boolean j() {
        Class cls = f2684n;
        if (cls != null) {
            try {
                return ((Boolean) cls.getField("IS_INTERNATIONAL_BUILD").get(null)).booleanValue();
            } catch (Exception unused) {
            }
        }
        String strN = n();
        if (TextUtils.isEmpty(strN)) {
            return false;
        }
        return !TextUtils.equals(com.ot.pubsub.g.l.f616a, strN.toUpperCase());
    }

    public static boolean k() {
        return (!b() || f2691u) ? f2689s : j();
    }

    public static String l() {
        if (!b() || f2691u) {
            return !TextUtils.isEmpty(f2690t) ? f2690t : n();
        }
        return n();
    }

    public static String m() {
        return n();
    }

    private static String n() {
        try {
            String strA = ac.a("ro.miui.region", "");
            if (TextUtils.isEmpty(strA)) {
                strA = ac.a("ro.product.locale.region", "");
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
            q.b(f2683m, "getRegion Exception: " + th.getMessage());
        }
        return "";
    }

    public static boolean b() {
        Boolean bool = f2686p;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!TextUtils.isEmpty(b("ro.miui.ui.version.code"))) {
            f2686p = Boolean.TRUE;
        } else {
            f2686p = Boolean.FALSE;
        }
        return f2686p.booleanValue();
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
        if (f2685o == null) {
            try {
                if (b()) {
                    int i2 = Settings.Secure.getInt(context.getContentResolver(), "upload_log_pref", -1);
                    q.a(f2683m, "isUserExperiencePlanEnabled upload_log_value: " + i2);
                    if (i2 != 1 && i2 == 0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                q.a(f2683m, "Settings failed: " + th.toString());
            }
        }
        try {
            return ((Boolean) f2685o.invoke(null, context.getContentResolver())).booleanValue();
        } catch (Throwable th2) {
            Log.d(f2683m, "isUserExperiencePlanEnabled failed: " + th2.getMessage());
            return true;
        }
    }

    public static boolean a(String str) {
        if (!OneTrack.isDisable() && !OneTrack.isUseSystemNetTrafficOnly()) {
            if (!i()) {
                q.c(str, "should not access network or location, not provisioned");
                return true;
            }
            if (com.xiaomi.onetrack.c.i.b()) {
                return false;
            }
            q.c(str, "should not access network or location, cta");
            return true;
        }
        q.c(str, "should not access network or location, cta");
        return true;
    }

    public static void a(boolean z2, String str, OneTrack.Mode mode) {
        int i2;
        if (mode == OneTrack.Mode.APP) {
            i2 = 3;
        } else if (mode == OneTrack.Mode.PLUGIN) {
            i2 = 2;
        } else {
            i2 = mode == OneTrack.Mode.SDK ? 1 : 0;
        }
        if (f2692v <= i2) {
            f2689s = z2;
            f2690t = str;
            f2692v = i2;
        }
    }

    public static void a(boolean z2) {
        f2691u = z2;
    }
}
