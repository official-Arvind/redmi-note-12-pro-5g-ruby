package com.ot.pubsub.i.b;

import android.text.TextUtils;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.b.o;
import com.ot.pubsub.j.d;
import com.ot.pubsub.util.j;
import com.ot.pubsub.util.l;
import com.ot.pubsub.util.t;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f722a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f723b = "b";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile b f724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f725d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f726e = new ConcurrentHashMap<>();

    private b() {
    }

    public static b a() {
        if (f724c == null) {
            synchronized (b.class) {
                if (f724c == null) {
                    f724c = new b();
                }
            }
        }
        return f724c;
    }

    private a c(String str) {
        try {
            String strB = t.b();
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            return a.a(new JSONObject(com.ot.pubsub.c.a.c(strB, com.ot.pubsub.c.a.f461a)).optString(str));
        } catch (Exception unused) {
            return null;
        }
    }

    private a d(String str) {
        a aVarA = null;
        try {
            if (!this.f725d && !l.c(f723b)) {
                this.f725d = true;
                Configuration configurationA = o.a().a(str);
                if (configurationA != null) {
                    String privateKeyId = configurationA.getPrivateKeyId();
                    HashMap map = new HashMap();
                    map.put("timestamp", String.valueOf(System.currentTimeMillis()));
                    aVarA = a.a(com.ot.pubsub.i.a.b.a(privateKeyId, com.ot.pubsub.g.l.a().b(), map));
                }
                return aVarA;
            }
            return null;
        } catch (Exception unused) {
        } finally {
            this.f725d = false;
        }
    }

    public void b(String str) {
        try {
            this.f726e.put(str, new a());
            t.a("");
            a aVarD = d(str);
            if (a(aVarD)) {
                this.f726e.put(str, aVarD);
                a(str, aVarD.f721g);
                b(aVarD);
            }
        } catch (Exception e2) {
            j.b(f723b, "forceRefreshToken Exception：" + e2.getMessage());
        }
    }

    public String a(String str) {
        if (a(this.f726e.get(str))) {
            return this.f726e.get(str).f718d;
        }
        a aVarC = c(str);
        if (a(aVarC)) {
            this.f726e.put(str, aVarC);
            return aVarC.f718d;
        }
        a aVarD = d(str);
        if (!a(aVarD)) {
            return "";
        }
        this.f726e.put(str, aVarD);
        a(str, aVarD.f721g);
        b(aVarD);
        return aVarD.f718d;
    }

    public void b() {
        try {
            this.f726e.clear();
            t.a("");
        } catch (Exception unused) {
        }
    }

    private void b(a aVar) {
        d.a().a(false);
        d.a().a(0, false);
        d.a().a(1, false);
    }

    private void a(String str, String str2) {
        try {
            String strB = t.b();
            if (!TextUtils.isEmpty(strB)) {
                String str3 = com.ot.pubsub.c.a.f461a;
                String strC = com.ot.pubsub.c.a.c(strB, str3);
                if (!TextUtils.isEmpty(strC)) {
                    JSONObject jSONObject = new JSONObject(strC);
                    jSONObject.put(str, str2);
                    t.a(com.ot.pubsub.c.a.a(jSONObject.toString(), str3));
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, str2);
            t.a(com.ot.pubsub.c.a.a(jSONObject2.toString(), com.ot.pubsub.c.a.f461a));
        } catch (Exception e2) {
            j.a(f723b, "putProjectIdTokenBySP Exception:" + e2.getMessage());
        }
    }

    public boolean a(a aVar) {
        if (aVar == null) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(aVar.f718d)) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = aVar.f720f;
            if (jCurrentTimeMillis < j2) {
                return false;
            }
            long j3 = ((jCurrentTimeMillis - j2) / 1000) + 180;
            if (j3 < aVar.f719e) {
                return true;
            }
            j.a(f723b, "interval:" + j3 + "_expires:" + aVar.f719e + "_isValid:false");
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}
