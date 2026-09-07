package com.xiaomi.onetrack.d;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.y;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JSONObject f2339a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2340b = "SecretKeyManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2341c = "secretKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2342d = "sid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2343e = "key";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f2344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f2345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f2346h;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f2347a = new f();

        private a() {
        }
    }

    public static f a() {
        return a.f2347a;
    }

    private void d() {
        if (q.f2657a) {
            if (TextUtils.isEmpty(this.f2346h[0]) || TextUtils.isEmpty(this.f2346h[1])) {
                q.a(f2340b, "key or sid is invalid!");
            } else {
                q.a(f2340b, "key  and sid is valid! ");
            }
        }
    }

    private JSONObject e() {
        JSONObject jSONObjectF = this.f2345g;
        if (jSONObjectF == null && (jSONObjectF = f()) != null) {
            this.f2345g = jSONObjectF;
        }
        return jSONObjectF == null ? c() : jSONObjectF;
    }

    private JSONObject f() {
        try {
            String strG = ab.g();
            if (TextUtils.isEmpty(strG)) {
                return null;
            }
            return new JSONObject(b.b(this.f2344f, strG));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public synchronized String[] b() {
        JSONObject jSONObjectE = e();
        this.f2346h[0] = jSONObjectE != null ? jSONObjectE.optString(f2343e) : "";
        this.f2346h[1] = jSONObjectE != null ? jSONObjectE.optString(f2342d) : "";
        d();
        return this.f2346h;
    }

    public JSONObject c() {
        try {
            if (r.a(f2340b)) {
                return f2339a;
            }
            byte[] bArrA = com.xiaomi.onetrack.d.a.a();
            String strA = c.a(e.a(bArrA));
            HashMap map = new HashMap();
            map.put(f2341c, strA);
            String strB = com.xiaomi.onetrack.g.b.b(y.a().e(), map, true);
            if (!TextUtils.isEmpty(strB)) {
                JSONObject jSONObject = new JSONObject(strB);
                int iOptInt = jSONObject.optInt("code");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (iOptInt == 0 && jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(f2343e);
                    String strOptString2 = jSONObjectOptJSONObject.optString(f2342d);
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        String strA2 = c.a(com.xiaomi.onetrack.d.a.b(c.a(strOptString), bArrA));
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(f2343e, strA2);
                        jSONObject2.put(f2342d, strOptString2);
                        this.f2345g = jSONObject2;
                        ab.a(b.a(this.f2344f, jSONObject2.toString()));
                        ab.i(System.currentTimeMillis());
                    }
                }
            }
            return this.f2345g;
        } catch (Exception e2) {
            q.b(f2340b, "requestSecretData: " + e2.toString());
        }
    }

    private f() {
        this.f2345g = null;
        this.f2346h = new String[2];
        this.f2344f = com.xiaomi.onetrack.f.a.a();
    }
}
