package com.xiaomi.onetrack.util;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class y {
    private static final String A = "/api/v4/detail/config_common";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2713a = "RegionDomainManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2714b = "CN";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2715c = "INTL";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2716d = "IN";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2717e = "RU";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2718f = "http://";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2719g = "https://";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f2720h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f2721i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f2722j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f2723k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f2724l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f2725m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f2726n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f2727o = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f2736x = "/track/v4";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f2737y = "/track/key_get";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f2738z = "/api/v4/detail/config";
    private Context B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f2728p = {116, 114, 97, 99, 107, 105, 110, 103, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f2729q = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 116, 108, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final byte[] f2730r = {116, 114, 97, 99, 107, 105, 110, 103, 46, 114, 117, 115, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f2731s = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 100, 105, 97, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f2732t = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f2733u = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 116, 108, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f2734v = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 100, 105, 97, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f2735w = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 114, 117, 115, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};
    private static ConcurrentHashMap<String, String> C = new ConcurrentHashMap<>();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final y f2739a = new y();

        private a() {
        }
    }

    private String a(byte[] bArr) {
        String str = "";
        try {
            String str2 = new String(bArr, "UTF-8");
            try {
                q.a(f2713a, "transmitToString host:" + str2);
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                q.b(f2713a, e.getMessage());
                return str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private void f() {
        f2720h = a(f2728p);
        f2721i = a(f2729q);
        f2722j = a(f2730r);
        f2723k = a(f2731s);
        f2724l = a(f2732t);
        f2725m = a(f2733u);
        f2726n = a(f2734v);
        f2727o = a(f2735w);
    }

    private void g() {
        try {
            String strH = ab.h();
            if (TextUtils.isEmpty(strH)) {
                return;
            }
            a(new JSONObject(strH));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private String h() {
        return f2719g;
    }

    private String i() {
        return a(r.k(), r.l());
    }

    private String j() {
        boolean zK = r.k();
        String strL = r.l();
        if (!zK) {
            return f2724l;
        }
        if (TextUtils.equals(strL, f2716d)) {
            return f2726n;
        }
        return TextUtils.equals(strL, "RU") ? f2727o : f2725m;
    }

    public String b() {
        try {
            if (TextUtils.isEmpty(ab.l())) {
                com.xiaomi.onetrack.b.e.b();
            }
        } catch (Exception e2) {
            q.a(f2713a, "getTrackingUrl: " + e2.toString());
        }
        return a(h(), i(), f2736x);
    }

    public String c() {
        return a(h(), j(), f2738z);
    }

    public String d() {
        return a(h(), j(), A);
    }

    public String e() {
        return a(h(), i(), f2737y);
    }

    private y() {
        f();
        C.put(f2716d, f2723k);
        C.put("RU", f2722j);
        g();
    }

    public static y a() {
        return a.f2739a;
    }

    public synchronized void a(JSONObject jSONObject) {
        q.a(f2713a, "updateHostMap:" + jSONObject.toString());
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    C.put(next, strOptString);
                }
            }
            ab.b(new JSONObject(C).toString());
        } catch (Exception e2) {
            q.a(f2713a, "updateHostMap: " + e2.toString());
        }
        q.a(f2713a, "merge config:" + new JSONObject(C).toString());
    }

    public String a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    private String a(boolean z2, String str) {
        if (!z2) {
            return f2720h;
        }
        String str2 = C.get(str);
        return TextUtils.isEmpty(str2) ? f2721i : str2;
    }
}
