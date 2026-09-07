package com.xiaomi.onetrack.a.b;

import android.text.TextUtils;
import com.xiaomi.onetrack.b.h;
import com.xiaomi.onetrack.util.q;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b extends com.xiaomi.onetrack.f.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f1885d = "OTAdEvent";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<a> f1886e = null;

    public b(String str, String str2, String str3, String str4) {
        try {
            a(str);
            c(str3);
            b(str2);
            b(System.currentTimeMillis());
            JSONObject jSONObject = new JSONObject(str4);
            JSONObject jSONObject2 = jSONObject.getJSONObject("H");
            b(jSONObject);
            a(h.a().a(str, str3, "level", 0));
            a(jSONObject2);
            c(jSONObject2);
        } catch (Exception e2) {
            q.b(f1885d, "CustomEvent error:" + e2.toString());
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has(com.xiaomi.onetrack.f.b.C0017b.H)) {
            jSONObject.remove(com.xiaomi.onetrack.f.b.C0017b.H);
        }
    }

    public List<a> a() {
        return this.f1886e;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(com.xiaomi.onetrack.f.b.C0017b.H);
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray.optString(i2);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (strOptString.contains("api.ad.xiaomi.com") && !strOptString.contains("_sn_")) {
                        strOptString = strOptString.contains("?") ? strOptString + "&_sn_=" + UUID.randomUUID().toString() : strOptString + "?_sn_=" + UUID.randomUUID().toString();
                    }
                    a aVar = new a();
                    aVar.c(c());
                    aVar.a(e());
                    aVar.a(h());
                    aVar.d(d());
                    aVar.b(strOptString);
                    arrayList.add(aVar);
                }
            }
            this.f1886e = arrayList;
        } catch (Throwable th) {
            q.a(f1885d, "parseAdMonitor Throwable:" + th.getMessage());
        }
    }
}
