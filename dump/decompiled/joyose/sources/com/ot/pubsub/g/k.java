package com.ot.pubsub.g;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.ot.pubsub.a.c f615a;

    k(com.ot.pubsub.a.c cVar) {
        this.f615a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> listB = i.b();
            com.ot.pubsub.util.j.a("NetworkAccessManager", "jsonData :" + listB);
            if (listB != null && listB.size() > 0) {
                for (JSONObject jSONObject : listB) {
                    String strOptString = jSONObject.optString("projectid");
                    String strOptString2 = jSONObject.optString("topic");
                    String strOptString3 = jSONObject.optString("eventName");
                    String strOptString4 = jSONObject.optString("data");
                    Map<String, String> mapA = com.ot.pubsub.util.c.a(jSONObject.optString(i.f600h));
                    com.ot.pubsub.util.j.a("NetworkAccessManager", "attributes values : " + mapA.toString());
                    boolean zOptBoolean = jSONObject.optBoolean(i.f601i, false);
                    if (TextUtils.isEmpty(strOptString3)) {
                        this.f615a.a(strOptString, strOptString2, strOptString4, mapA, zOptBoolean);
                    } else {
                        this.f615a.a(strOptString, strOptString2, strOptString3, strOptString4, mapA);
                    }
                }
            }
            i.b(true);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("NetworkAccessManager", "cta event error: " + e2.toString());
        }
        boolean unused = i.f607o = false;
    }
}
