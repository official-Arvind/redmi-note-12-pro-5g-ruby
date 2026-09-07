package com.ot.pubsub.i.b;

import android.text.TextUtils;
import com.ot.pubsub.util.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f714h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f721g;

    public static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = new a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            aVar.f715a = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("msg");
            aVar.f716b = strOptString;
            if (aVar.f715a == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("accessToken");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        aVar.f718d = com.ot.pubsub.c.a.c(strOptString2, com.ot.pubsub.c.a.f461a);
                        aVar.f719e = jSONObjectOptJSONObject.optInt("expires");
                        long jOptLong = jSONObjectOptJSONObject.optLong("local_time", 0L);
                        if (jOptLong == 0) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            aVar.f720f = jCurrentTimeMillis;
                            jSONObjectOptJSONObject.put("local_time", jCurrentTimeMillis);
                        } else {
                            aVar.f720f = jOptLong;
                        }
                    }
                }
                aVar.f721g = jSONObject.toString();
            } else if (!TextUtils.isEmpty(strOptString)) {
                j.b("TokenBean", "token exception response :" + aVar.f716b);
            }
        } catch (Exception unused) {
        }
        return aVar;
    }

    public String toString() {
        return "TokenBean{code=" + this.f715a + ", msg='" + this.f716b + "', data='" + this.f717c + "', access_token='" + this.f718d + "', expires=" + this.f719e + ", local_time=" + this.f720f + ", response='" + this.f721g + "'}";
    }
}
