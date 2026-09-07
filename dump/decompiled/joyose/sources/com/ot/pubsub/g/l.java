package com.ot.pubsub.g;

import android.text.TextUtils;
import com.ot.pubsub.util.t;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f616a = "CN";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f617b = "RU";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f618c = "RegionDomainManager";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f619d = "INTL";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f620e = "IN";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f621f = "http://";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f622g = "https://";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f623h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f624i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f625j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f626k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f627l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f628m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f629n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f630o = "/api/v1/token";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f631p = "/track/key_get";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f632q = "/api/v4/detail/config_common";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f633r = "/api/v4/detail/config_p";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f634s = {116, 114, 97, 99, 107, 105, 110, 103, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f635t = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 116, 108, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f636u = {116, 114, 97, 99, 107, 105, 110, 103, 46, 114, 117, 115, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f637v = {116, 114, 97, 99, 107, 105, 110, 103, 46, 105, 110, 100, 105, 97, 46, 109, 105, 117, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f638w = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 116, 108, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte[] f639x = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 105, 110, 100, 105, 97, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final byte[] f640y = {115, 100, 107, 99, 111, 110, 102, 105, 103, 46, 97, 100, 46, 114, 117, 115, 46, 120, 105, 97, 111, 109, 105, 46, 99, 111, 109};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f641z = new ConcurrentHashMap<>();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f642a = new l();

        private a() {
        }
    }

    public static l a() {
        return a.f642a;
    }

    private void f() {
        f626k = a(f634s);
        f627l = a(f635t);
        f628m = a(f636u);
        f629n = a(f637v);
        f623h = a(f638w);
        f624i = a(f639x);
        f625j = a(f640y);
    }

    private String g() {
        return f622g;
    }

    private String h() {
        boolean zH = com.ot.pubsub.util.l.h();
        String strI = com.ot.pubsub.util.l.i();
        if (!zH) {
            return f623h;
        }
        if (TextUtils.equals(strI, f620e)) {
            return f624i;
        }
        return TextUtils.equals(strI, f617b) ? f625j : f623h;
    }

    private String i() {
        return a(com.ot.pubsub.util.l.h(), com.ot.pubsub.util.l.i());
    }

    public String b() {
        return a(g(), h(), f630o);
    }

    public String c() {
        return a(g(), i(), f631p);
    }

    public String d() {
        return a(g(), h(), f632q);
    }

    public String e() {
        return a(g(), h(), f633r);
    }

    private l() {
        f();
        f641z.put(f620e, f629n);
        f641z.put(f617b, f628m);
    }

    private String a(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f618c, e2.getMessage());
            return "";
        }
    }

    public String a(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    private String a(boolean z2, String str) {
        if (!z2) {
            return f626k;
        }
        String str2 = f641z.get(str);
        return TextUtils.isEmpty(str2) ? f627l : str2;
    }

    public synchronized void a(JSONObject jSONObject) {
        com.ot.pubsub.util.j.a(f618c, "updateHostMap:" + jSONObject.toString());
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    f641z.put(next, strOptString);
                }
            }
            t.g(new JSONObject(f641z).toString());
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f618c, "updateHostMap: " + e2.toString());
        }
        com.ot.pubsub.util.j.a(f618c, "merge config:" + new JSONObject(f641z).toString());
    }
}
