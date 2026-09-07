package com.ot.pubsub.c;

import android.content.Context;
import android.text.TextUtils;
import com.ot.pubsub.util.j;
import com.ot.pubsub.util.l;
import com.ot.pubsub.util.t;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JSONObject f483a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f484b = "SecretKeyManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f485c = "secretKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f486d = "sid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f487e = "key";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f490h;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f491a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f491a;
    }

    private void d() {
        if (j.f800a) {
            if (TextUtils.isEmpty(this.f490h[0]) || TextUtils.isEmpty(this.f490h[1])) {
                j.a(f484b, "key or sid is invalid!");
            } else {
                j.a(f484b, "key  and sid is valid! ");
            }
        }
    }

    private JSONObject e() {
        JSONObject jSONObjectF = this.f489g;
        if (jSONObjectF == null && (jSONObjectF = f()) != null) {
            this.f489g = jSONObjectF;
        }
        return jSONObjectF == null ? c() : jSONObjectF;
    }

    private JSONObject f() {
        try {
            String strD = t.d();
            if (TextUtils.isEmpty(strD)) {
                return null;
            }
            return new JSONObject(b.b(this.f488f, strD));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public synchronized String[] b() {
        JSONObject jSONObjectE = e();
        this.f490h[0] = jSONObjectE != null ? jSONObjectE.optString(f487e) : "";
        this.f490h[1] = jSONObjectE != null ? jSONObjectE.optString(f486d) : "";
        d();
        return this.f490h;
    }

    public JSONObject c() {
        try {
            if (l.c(f484b)) {
                return f483a;
            }
            byte[] bArrA = com.ot.pubsub.c.a.a();
            String strA = c.a(e.a(bArrA));
            HashMap map = new HashMap();
            map.put(f485c, strA);
            String strA2 = com.ot.pubsub.i.a.b.a(com.ot.pubsub.g.l.a().c(), (Map<String, String>) map, true);
            if (!TextUtils.isEmpty(strA2)) {
                JSONObject jSONObject = new JSONObject(strA2);
                int iOptInt = jSONObject.optInt("code");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (iOptInt == 0 && jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(f487e);
                    String strOptString2 = jSONObjectOptJSONObject.optString(f486d);
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        String strA3 = c.a(com.ot.pubsub.c.a.b(c.a(strOptString), bArrA));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(f487e, strA3);
                        jSONObject2.put(f486d, strOptString2);
                        this.f489g = jSONObject2;
                        t.c(b.a(this.f488f, jSONObject2.toString()));
                        t.b(System.currentTimeMillis());
                    }
                }
            }
            return this.f489g;
        } catch (Exception e2) {
            j.b(f484b, "requestSecretData: " + e2.toString());
        }
    }

    private f() {
        this.f489g = null;
        this.f490h = new String[2];
        this.f488f = com.ot.pubsub.util.b.a();
    }
}
