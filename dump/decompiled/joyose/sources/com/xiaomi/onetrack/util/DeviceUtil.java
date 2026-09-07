package com.xiaomi.onetrack.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtil {
    private static String A = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f2440a = 15;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f2441b = 6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2442c = "DeviceUtil";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2443d = "MI_BOX";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2444e = "MI_TVBOX";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2445f = "MI_PROJECTOR";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2446g = "MI_TV";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2447h = "MI_PAD";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2448i = "MI_WIFI_SPEAKER";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f2449j = "MI_PHONE";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2450k = "OTHER";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2451l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f2452m = 15;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Method f2453n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f2454o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Object f2455p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Method f2456q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Method f2457r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile String f2458s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile String f2459t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f2460u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f2461v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f2462w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f2463x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static volatile boolean f2464y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f2465z = "0000000000000000";

    private static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String b() {
            try {
                Class<?> cls = Class.forName("mitv.common.ConfigurationManager");
                int i2 = Integer.parseInt(String.valueOf(cls.getMethod("getProductCategory", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(cls, new Object[0]), new Object[0])));
                Class<?> cls2 = Class.forName("mitv.tv.TvContext");
                if (i2 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MITV")))) {
                    return DeviceUtil.f2446g;
                }
                if (i2 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MIBOX")))) {
                    return DeviceUtil.f2443d;
                }
                if (i2 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MITVBOX")))) {
                    return DeviceUtil.f2444e;
                }
                return i2 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MIPROJECTOR"))) ? DeviceUtil.f2445f : "";
            } catch (Exception e2) {
                q.c(DeviceUtil.f2442c, "getMiTvProductCategory exception: ", e2);
                return "";
            }
        }

        private static <T> T a(Class<?> cls, String str) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return (T) declaredField.get(null);
            } catch (Exception e2) {
                q.c(DeviceUtil.f2442c, "getStaticVariableValue exception: ", e2);
                return null;
            }
        }
    }

    static {
        try {
            f2453n = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Throwable th) {
            q.b(f2442c, "sGetProp init failed ex: " + th.getMessage());
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f2458s)) {
            return f2458s;
        }
        g(context);
        return !TextUtils.isEmpty(f2458s) ? f2458s : "";
    }

    private static String[] a(Class<?> cls, Class<?> cls2, TelephonyManager telephonyManager, SubscriptionManager subscriptionManager) {
        return new String[2];
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(f2461v)) {
            return f2461v;
        }
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        String strC = com.xiaomi.onetrack.d.d.c(strA);
        f2461v = strC;
        return strC;
    }

    private static String[] b(Class<?> cls, Class<?> cls2, TelephonyManager telephonyManager, SubscriptionManager subscriptionManager) {
        return new String[2];
    }

    public static String c(Context context) {
        if (!TextUtils.isEmpty(f2459t)) {
            return f2459t;
        }
        g(context);
        return !TextUtils.isEmpty(f2459t) ? f2459t : "";
    }

    public static String d(Context context) {
        if (!TextUtils.isEmpty(f2462w)) {
            return f2462w;
        }
        String strC = c(context);
        if (TextUtils.isEmpty(strC)) {
            return "";
        }
        String strC2 = com.xiaomi.onetrack.d.d.c(strC);
        f2462w = strC2;
        return strC2;
    }

    public static String e(Context context) {
        if (!TextUtils.isEmpty(f2460u)) {
            return f2460u;
        }
        if (GAIDClient.b(context)) {
            return "";
        }
        String strA = GAIDClient.a(context);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        f2460u = strA;
        return strA;
    }

    public static List<String> f(Context context) {
        List<String> listG = g(context);
        ArrayList arrayList = new ArrayList();
        if (listG != null && !listG.isEmpty()) {
            for (int i2 = 0; i2 < listG.size(); i2++) {
                if (!TextUtils.isEmpty(listG.get(i2))) {
                    arrayList.add(i2, com.xiaomi.onetrack.d.d.c(listG.get(i2)));
                }
            }
        }
        return arrayList;
    }

    public static String g() {
        if (!TextUtils.isEmpty(A)) {
            return A;
        }
        String strB = a.b();
        A = strB;
        if (!TextUtils.isEmpty(strB)) {
            return A;
        }
        if (k()) {
            A = f2447h;
            return f2447h;
        }
        if (l()) {
            A = f2448i;
            return f2448i;
        }
        if (r.b()) {
            A = f2449j;
            return f2449j;
        }
        A = f2450k;
        return f2450k;
    }

    public static List<String> g(Context context) {
        return null;
    }

    private static List<String> h() {
        return null;
    }

    public static List<String> h(Context context) {
        return null;
    }

    private static boolean i() {
        if ("dsds".equals(a("persist.radio.multisim.config"))) {
            return true;
        }
        String str = Build.DEVICE;
        return "lcsh92_wet_jb9".equals(str) || "lcsh92_wet_tdd".equals(str) || "HM2013022".equals(str) || "HM2013023".equals(str) || "armani".equals(str) || "HM2014011".equals(str) || "HM2014012".equals(str);
    }

    public static String j(Context context) {
        return com.xiaomi.onetrack.util.oaid.a.a().a(context);
    }

    private static boolean j() {
        return false;
    }

    public static String k(Context context) {
        try {
            if (aa.b(f2463x)) {
                return f2463x;
            }
            String string = Settings.System.getString(context.getContentResolver(), "android_id");
            if (!aa.b(string) || f2465z.equals(string)) {
                return "";
            }
            f2463x = string;
            return string;
        } catch (Throwable th) {
            q.b(f2442c, "getandroid d throwable:" + th.getMessage());
            return "";
        }
    }

    private static List<String> l(Context context) {
        return null;
    }

    private static boolean l() {
        String strA = ac.a("ro.product.brand");
        return !TextUtils.isEmpty(strA) && strA.contains("XiaoAiTongXue");
    }

    private static List<String> m(Context context) {
        return null;
    }

    public static void a() {
        f2460u = null;
    }

    private static boolean b(String str) {
        return (str == null || str.length() != 15 || str.matches("^0*$")) ? false : true;
    }

    private static boolean c(String str) {
        return str != null && str.length() >= 6 && str.length() <= 15 && !str.matches("^0*$");
    }

    public static String d() {
        return Build.MANUFACTURER;
    }

    private static String a(String str) {
        try {
            Method method = f2453n;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Exception e2) {
            q.a(f2442c, "getProp failed ex: " + e2.getMessage());
        }
        return null;
    }

    public static String b() {
        return Build.MODEL;
    }

    public static String c() {
        return a("ro.product.marketname");
    }

    public static void e() {
        com.xiaomi.onetrack.util.oaid.a.a().b();
    }

    public static String i(Context context) {
        try {
            List<String> listH = h(context);
            if (listH == null) {
                return "";
            }
            for (int i2 = 0; i2 < listH.size(); i2++) {
                listH.set(i2, com.xiaomi.onetrack.d.d.h(listH.get(i2)));
            }
            return listH.toString();
        } catch (Throwable th) {
            q.b(f2442c, "getImeiListMd5 failed!", th);
            return "";
        }
    }

    private static boolean k() {
        try {
            return ((Boolean) Class.forName("miui.os.Build").getField("IS_TABLET").get(null)).booleanValue();
        } catch (Exception e2) {
            q.c(f2442c, "get IS_TABLET from miui.os.Build exception: " + e2.getMessage());
            try {
                return k.a("is_pad", false);
            } catch (Exception e3) {
                q.c(f2442c, "get is_pad from FeatureParser exception: " + e3.getMessage());
                return false;
            }
        }
    }

    public static boolean f() {
        return com.xiaomi.onetrack.util.oaid.a.a().c();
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

    private static class GAIDClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f2466a = "GAIDClient";

        private static final class AdvertisingConnection implements ServiceConnection {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final int f2467a = 30000;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f2468b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private IBinder f2469c;

            private AdvertisingConnection() {
                this.f2468b = false;
            }

            public IBinder a() {
                IBinder iBinder = this.f2469c;
                if (iBinder != null) {
                    return iBinder;
                }
                if (iBinder == null && !this.f2468b) {
                    synchronized (this) {
                        wait(30000L);
                        if (this.f2469c == null) {
                            throw new InterruptedException("Not connect or connect timeout to google play service");
                        }
                    }
                }
                return this.f2469c;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (this) {
                    this.f2469c = iBinder;
                    notifyAll();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                this.f2468b = true;
                this.f2469c = null;
            }
        }

        private GAIDClient() {
        }

        static String a(Context context) {
            if (!c(context)) {
                q.a(f2466a, "Google play service is not available");
                return "";
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a();
                    }
                } catch (Exception e2) {
                    q.a(f2466a, "Query Google ADID failed ", e2);
                }
                return "";
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        static boolean b(Context context) {
            if (!c(context)) {
                q.a(f2466a, "Google play service is not available");
                return false;
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                try {
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, advertisingConnection, 1)) {
                        return new a(advertisingConnection.a()).a(true);
                    }
                } catch (Exception e2) {
                    q.a(f2466a, "Query Google isLimitAdTrackingEnabled failed ", e2);
                }
                return false;
            } finally {
                context.unbindService(advertisingConnection);
            }
        }

        private static boolean c(Context context) {
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 16384);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }

        private static final class a implements IInterface {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f2470a;

            public a(IBinder iBinder) {
                this.f2470a = iBinder;
            }

            public String a() {
                if (this.f2470a == null) {
                    return "";
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    this.f2470a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f2470a;
            }

            public boolean a(boolean z2) {
                if (this.f2470a == null) {
                    return false;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    this.f2470a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
