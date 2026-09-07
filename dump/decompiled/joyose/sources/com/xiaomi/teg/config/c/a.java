package com.xiaomi.teg.config.c;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ot.pubsub.g.l;
import com.xiaomi.onetrack.api.at;
import com.xiaomi.teg.config.g;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2771a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2772b = 15;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2773c = 14;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f2774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class f2775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f2776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f2777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f2778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f2779i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f2780j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f2781k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f2782l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Method f2783m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Object f2784n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f2785o;

    static {
        try {
            f2774d = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Exception unused) {
        }
        try {
            f2775e = Class.forName("miui.os.Build");
        } catch (Exception unused2) {
        }
        try {
            Method declaredMethod = Class.forName("android.provider.MiuiSettings$Secure").getDeclaredMethod("isUserExperienceProgramEnable", ContentResolver.class);
            f2776f = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Exception unused3) {
        }
        try {
            f2785o = Class.forName("android.telephony.TelephonyManager").getMethod("getImei", Integer.TYPE);
        } catch (Exception unused4) {
        }
        try {
            Class<?> cls = Class.forName("miui.telephony.TelephonyManagerEx");
            f2784n = cls.getMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
            f2783m = cls.getMethod("getImeiList", new Class[0]);
        } catch (Exception unused5) {
        }
    }

    public static String a() {
        return "android";
    }

    private static String a(String str) {
        try {
            Method method = f2774d;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            e.b("getProp failed ex: " + e2.getMessage());
        }
        return null;
    }

    public static String b() {
        return Build.VERSION.RELEASE;
    }

    public static String c() {
        String strA = a("ro.miui.region");
        if (TextUtils.isEmpty(strA)) {
            strA = Locale.getDefault().getCountry();
        }
        return strA == null ? "" : strA;
    }

    public static String d() {
        Locale locale = Locale.getDefault();
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    public static String e() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String f() {
        return a("ro.miui.ui.version.name");
    }

    public static boolean g() {
        Boolean bool = f2777g;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (TextUtils.isEmpty(a("ro.miui.ui.version.code"))) {
            f2777g = Boolean.FALSE;
        } else {
            f2777g = Boolean.TRUE;
        }
        return f2777g.booleanValue();
    }

    public static String h() {
        Class cls = f2775e;
        if (cls == null) {
            return "";
        }
        try {
            if (((Boolean) cls.getField("IS_ALPHA_BUILD").get(null)).booleanValue()) {
                return "alpha";
            }
            if (((Boolean) f2775e.getField("IS_DEVELOPMENT_VERSION").get(null)).booleanValue()) {
                return "development";
            }
            return ((Boolean) f2775e.getField("IS_STABLE_VERSION").get(null)).booleanValue() ? "stable" : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean i() {
        Context contextA = g.a();
        if (contextA.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) != 0) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) contextA.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.isConnected();
        }
        return false;
    }

    public static boolean j() {
        boolean zBooleanValue;
        Class cls = f2775e;
        if (cls != null) {
            try {
                zBooleanValue = ((Boolean) cls.getField("IS_INTERNATIONAL_BUILD").get(null)).booleanValue();
            } catch (Exception unused) {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return zBooleanValue;
        }
        try {
            if (TextUtils.equals(c(), l.f616a)) {
                return zBooleanValue;
            }
            return true;
        } catch (Exception unused2) {
            return zBooleanValue;
        }
    }

    public static String k() {
        if (!TextUtils.isEmpty(f2780j)) {
            return f2780j;
        }
        String strH = f.h();
        f2780j = strH;
        if (TextUtils.isEmpty(strH)) {
            if (TextUtils.isEmpty(f2778h)) {
                b(g.a());
            }
            if (!TextUtils.isEmpty(f2778h)) {
                String strC = b.c(f2778h);
                f2780j = strC;
                f.a(strC);
            }
        }
        return f2780j;
    }

    public static String l() {
        if (!TextUtils.isEmpty(f2781k)) {
            return f2781k;
        }
        String strI = f.i();
        f2781k = strI;
        if (TextUtils.isEmpty(strI)) {
            if (TextUtils.isEmpty(f2778h)) {
                b(g.a());
            }
            if (!TextUtils.isEmpty(f2778h)) {
                String strD = b.d(f2778h);
                f2781k = strD;
                f.b(strD);
            }
        }
        return f2781k;
    }

    public static String m() {
        if (!TextUtils.isEmpty(f2782l)) {
            return f2782l;
        }
        String strJ = f.j();
        f2782l = strJ;
        if (TextUtils.isEmpty(strJ)) {
            String string = UUID.randomUUID().toString();
            f2782l = string;
            f.c(string);
        }
        return f2782l;
    }

    private static List<String> n() {
        if (f2783m == null || p()) {
            return null;
        }
        try {
            List<String> list = (List) f2783m.invoke(f2784n, new Object[0]);
            if (list == null || list.size() <= 0 || a(list)) {
                return null;
            }
            return list;
        } catch (Exception e2) {
            e.b("getImeiListFromMiui failed ex: " + e2.getMessage());
            return null;
        }
    }

    private static boolean o() {
        if ("dsds".equals(a("persist.radio.multisim.config"))) {
            return true;
        }
        String str = Build.DEVICE;
        return "lcsh92_wet_jb9".equals(str) || "lcsh92_wet_tdd".equals(str) || "HM2013022".equals(str) || "HM2013023".equals(str) || "armani".equals(str) || "HM2014011".equals(str) || "HM2014012".equals(str);
    }

    private static boolean p() {
        return false;
    }

    private static List<String> b(Context context) {
        List<String> listN;
        if (a(context, "android.permission.READ_PHONE_STATE")) {
            listN = n();
            if (listN == null || listN.isEmpty()) {
                listN = c(context);
            }
        } else {
            listN = null;
        }
        if (listN != null && !listN.isEmpty()) {
            Collections.sort(listN);
            f2778h = listN.get(0);
            if (listN.size() >= 2) {
                f2779i = listN.get(1);
            }
        }
        return listN;
    }

    private static List<String> d(Context context) {
        try {
            ArrayList arrayList = new ArrayList();
            Class<?> cls = Class.forName("android.telephony.TelephonyManager");
            if (!o()) {
                String deviceId = ((TelephonyManager) cls.getMethod("getDefault", new Class[0]).invoke(null, new Object[0])).getDeviceId();
                if (b(deviceId)) {
                    arrayList.add(deviceId);
                }
                return arrayList;
            }
            Class<?> cls2 = Integer.TYPE;
            String deviceId2 = ((TelephonyManager) cls.getMethod("getDefault", cls2).invoke(null, 0)).getDeviceId();
            String deviceId3 = ((TelephonyManager) cls.getMethod("getDefault", cls2).invoke(null, 1)).getDeviceId();
            if (b(deviceId2)) {
                arrayList.add(deviceId2);
            }
            if (b(deviceId3)) {
                arrayList.add(deviceId3);
            }
            return arrayList;
        } catch (Exception e2) {
            e.b("getImeiListBelowLollipop failed ex: " + e2.getMessage());
            return null;
        }
    }

    private static boolean a(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!b(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static List<String> c(Context context) {
        if (f2785o == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(at.f1987d);
            String str = (String) f2785o.invoke(telephonyManager, 0);
            if (b(str)) {
                arrayList.add(str);
            }
            if (o()) {
                String str2 = (String) f2785o.invoke(telephonyManager, 1);
                if (b(str2)) {
                    arrayList.add(str2);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e.b("getImeiListAboveLollipop failed ex: " + e2.getMessage());
            return null;
        }
    }

    private static boolean a(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public static String a(Context context) {
        String strA = a("gsm.operator.numeric");
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(strA)) {
            for (String str : strA.split(",")) {
                if (!TextUtils.isEmpty(str) && !"00000".equals(str)) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str);
                }
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            string = ((TelephonyManager) context.getSystemService(at.f1987d)).getNetworkOperator();
        }
        return string == null ? "" : string;
    }

    private static boolean b(String str) {
        return (str == null || str.length() != 15 || str.matches("^0*$")) ? false : true;
    }

    private static boolean c(String str) {
        return (str == null || str.length() != 14 || str.matches("^0*$")) ? false : true;
    }
}
