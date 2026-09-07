package com.xiaomi.onetrack.f;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.onetrack.BuildConfig;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.i;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ad;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f2356a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2357b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2358c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2359d = "Event";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private JSONObject f2365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2366k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f2367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f2369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f2370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JSONObject f2372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f2373g;

        public a a(long j2) {
            this.f2367a = this.f2367a;
            return this;
        }

        public a b(String str) {
            this.f2369c = str;
            return this;
        }

        public a c(String str) {
            this.f2370d = str;
            return this;
        }

        public a a(String str) {
            this.f2368b = str;
            return this;
        }

        public a b(long j2) {
            this.f2373g = j2;
            return this;
        }

        public a a(int i2) {
            this.f2371e = i2;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.f2372f = jSONObject;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.onetrack.f.b$b, reason: collision with other inner class name */
    public static class C0017b {
        public static String A = "sdk_mode";
        public static String B = "ot_first_day";
        public static String C = "ot_test_env";
        public static String D = "ot_privacy_policy";
        public static String E = "market_name";
        public static String F = "ot_ad";
        public static String G = "ot_basic_mode";
        public static String H = "ot_ad_monitor";
        public static String I = "ot_hybrid_type";
        public static String J = "ot_mi_os";
        public static String K = "ot_device_type";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f2374a = "event";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static String f2375b = "imei";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static String f2376c = "oaid";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static String f2377d = "sn";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static String f2378e = "gaid";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static String f2379f = "android_id";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static String f2380g = "instance_id";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static String f2381h = "mfrs";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static String f2382i = "model";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static String f2383j = "platform";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static String f2384k = "miui";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static String f2385l = "build";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static String f2386m = "os_ver";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static String f2387n = "app_id";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static String f2388o = "app_ver";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static String f2389p = "pkg";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static String f2390q = "channel";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static String f2391r = "e_ts";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static String f2392s = "tz";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static String f2393t = "net";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static String f2394u = "region";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static String f2395v = "plugin_id";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static String f2396w = "sdk_ver";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static String f2397x = "uid";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static String f2398y = "uid_type";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static String f2399z = "sid";
    }

    public void a(long j2) {
        this.f2360e = j2;
    }

    public long b() {
        return this.f2360e;
    }

    public String c() {
        return this.f2361f;
    }

    public String d() {
        return this.f2362g;
    }

    public String e() {
        return this.f2363h;
    }

    public int f() {
        return this.f2364i;
    }

    public JSONObject g() {
        return this.f2365j;
    }

    public long h() {
        return this.f2366k;
    }

    public boolean i() {
        try {
            JSONObject jSONObject = this.f2365j;
            return (jSONObject == null || !jSONObject.has("H") || !this.f2365j.has("B") || TextUtils.isEmpty(this.f2361f) || TextUtils.isEmpty(this.f2362g)) ? false : true;
        } catch (Exception e2) {
            q.b(f2359d, "check event isValid error, ", e2);
            return false;
        }
    }

    public b() {
    }

    public void a(String str) {
        this.f2361f = str;
    }

    public void b(String str) {
        this.f2362g = str;
    }

    public void c(String str) {
        this.f2363h = str;
    }

    private b(a aVar) {
        this.f2360e = aVar.f2367a;
        this.f2361f = aVar.f2368b;
        this.f2362g = aVar.f2369c;
        this.f2363h = aVar.f2370d;
        this.f2364i = aVar.f2371e;
        this.f2365j = aVar.f2372f;
        this.f2366k = aVar.f2373g;
    }

    public void a(int i2) {
        this.f2364i = i2;
    }

    public void b(JSONObject jSONObject) {
        this.f2365j = jSONObject;
    }

    public static JSONObject a(String str, Configuration configuration, OneTrack.IEventHook iEventHook, w wVar, boolean z2, boolean z3) {
        return a(str, configuration, iEventHook, "", wVar, z2, z3);
    }

    public void b(long j2) {
        this.f2366k = j2;
    }

    public static JSONObject a(String str, Configuration configuration, OneTrack.IEventHook iEventHook, String str2, w wVar, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C0017b.f2374a, str);
        boolean zA = a(z2);
        if (!zA) {
            if (r.b() ? r.k() : configuration.isInternational()) {
                if (iEventHook != null && iEventHook.isRecommendEvent(str)) {
                    String strE = DeviceUtil.e(contextB);
                    if (!TextUtils.isEmpty(strE)) {
                        jSONObject.put(C0017b.f2378e, strE);
                    }
                }
            } else {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(contextB);
                jSONObject.put(C0017b.f2376c, strA);
                if (!aa.b(strA)) {
                    jSONObject.put(C0017b.f2379f, DeviceUtil.k(contextB));
                }
            }
            jSONObject.put(C0017b.f2380g, p.a().b());
            a(jSONObject, configuration, str2);
            a(jSONObject, contextB);
            jSONObject.put(C0017b.f2399z, r.h());
        }
        jSONObject.put(C0017b.f2381h, DeviceUtil.d());
        jSONObject.put(C0017b.f2382i, DeviceUtil.b());
        jSONObject.put(C0017b.f2383j, "Android");
        jSONObject.put(C0017b.K, DeviceUtil.g());
        jSONObject.put(C0017b.f2384k, r.e());
        jSONObject.put(C0017b.J, r.f());
        jSONObject.put(C0017b.f2385l, r.d());
        jSONObject.put(C0017b.f2386m, r.g());
        jSONObject.put(C0017b.f2388o, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C0017b.f2391r, System.currentTimeMillis());
        jSONObject.put(C0017b.f2392s, r.c());
        jSONObject.put(C0017b.f2393t, com.xiaomi.onetrack.g.c.a(contextB).toString());
        String strL = r.l();
        com.xiaomi.onetrack.b.a.a().d(strL);
        jSONObject.put(C0017b.f2394u, strL);
        jSONObject.put(C0017b.f2396w, BuildConfig.SDK_VERSION);
        if (z3) {
            jSONObject.put(C0017b.f2387n, configuration.getAdEventAppId());
        } else {
            jSONObject.put(C0017b.f2387n, configuration.getAppId());
        }
        jSONObject.put(C0017b.F, z3);
        jSONObject.put(C0017b.f2389p, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C0017b.f2390q, !TextUtils.isEmpty(configuration.getChannel()) ? configuration.getChannel() : "default");
        jSONObject.put(C0017b.A, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C0017b.B, ad.d(ab.B()));
        if (q.f2659c) {
            jSONObject.put(C0017b.C, true);
        }
        jSONObject.put(C0017b.D, wVar.a());
        jSONObject.put(C0017b.E, DeviceUtil.c());
        jSONObject.put(C0017b.G, zA);
        return jSONObject;
    }

    public static JSONObject a(i iVar, Configuration configuration, OneTrack.IEventHook iEventHook, w wVar, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context contextB = com.xiaomi.onetrack.f.a.b();
        jSONObject.put(C0017b.f2374a, iVar.a());
        boolean zA = a(z2);
        if (!zA) {
            if (r.b() ? r.k() : configuration.isInternational()) {
                if (iEventHook != null && iEventHook.isRecommendEvent(iVar.a())) {
                    String strE = DeviceUtil.e(contextB);
                    if (!TextUtils.isEmpty(strE)) {
                        jSONObject.put(C0017b.f2378e, strE);
                    }
                }
            } else {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(contextB);
                jSONObject.put(C0017b.f2376c, strA);
                if (!aa.b(strA)) {
                    jSONObject.put(C0017b.f2379f, DeviceUtil.k(contextB));
                }
            }
            jSONObject.put(C0017b.f2380g, p.a().b());
            jSONObject.put(C0017b.f2395v, configuration.getPluginId());
            if (!TextUtils.isEmpty(iVar.e()) && !TextUtils.isEmpty(iVar.f())) {
                jSONObject.put(C0017b.f2397x, iVar.e());
                jSONObject.put(C0017b.f2398y, iVar.f());
            }
            jSONObject.put(C0017b.f2399z, r.h());
        }
        jSONObject.put(C0017b.F, z3);
        jSONObject.put(C0017b.f2381h, DeviceUtil.d());
        jSONObject.put(C0017b.f2382i, DeviceUtil.b());
        jSONObject.put(C0017b.f2383j, "Android");
        jSONObject.put(C0017b.K, DeviceUtil.g());
        jSONObject.put(C0017b.f2384k, r.e());
        jSONObject.put(C0017b.J, r.f());
        jSONObject.put(C0017b.f2385l, r.d());
        jSONObject.put(C0017b.f2386m, r.g());
        jSONObject.put(C0017b.f2388o, com.xiaomi.onetrack.f.a.c());
        jSONObject.put(C0017b.f2391r, iVar.b());
        jSONObject.put(C0017b.f2392s, r.c());
        jSONObject.put(C0017b.f2393t, com.xiaomi.onetrack.g.c.a(contextB).toString());
        jSONObject.put(C0017b.f2394u, r.l());
        jSONObject.put(C0017b.f2396w, BuildConfig.SDK_VERSION);
        jSONObject.put(C0017b.f2387n, iVar.c());
        jSONObject.put(C0017b.f2389p, com.xiaomi.onetrack.f.a.e());
        jSONObject.put(C0017b.f2390q, !TextUtils.isEmpty(iVar.d()) ? iVar.d() : "default");
        jSONObject.put(C0017b.A, (configuration.getMode() != null ? configuration.getMode() : OneTrack.Mode.APP).getType());
        jSONObject.put(C0017b.B, ad.d(ab.B()));
        if (q.f2659c) {
            jSONObject.put(C0017b.C, true);
        }
        jSONObject.put(C0017b.D, wVar.a());
        jSONObject.put(C0017b.E, DeviceUtil.c());
        jSONObject.put(C0017b.G, zA);
        jSONObject.put(C0017b.I, "JS");
        return jSONObject;
    }

    private static void a(JSONObject jSONObject, Context context) throws JSONException {
        String strU = ab.u();
        String strW = ab.w();
        if (TextUtils.isEmpty(strU) || TextUtils.isEmpty(strW)) {
            return;
        }
        jSONObject.put(C0017b.f2397x, strU);
        jSONObject.put(C0017b.f2398y, strW);
    }

    private static void a(JSONObject jSONObject, Configuration configuration, String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put(C0017b.f2395v, str);
        } else {
            jSONObject.put(C0017b.f2395v, configuration.getPluginId());
        }
    }

    public static boolean a(boolean z2) {
        if (OneTrack.getGlobalBasicModeEnable() == 0) {
            return z2;
        }
        return OneTrack.getGlobalBasicModeEnable() != 1 && OneTrack.getGlobalBasicModeEnable() == 2;
    }
}
