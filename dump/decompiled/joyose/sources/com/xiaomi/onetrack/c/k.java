package com.xiaomi.onetrack.c;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.xiaomi.onetrack.api.j f2280a;

    k(com.xiaomi.onetrack.api.j jVar) {
        this.f2280a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> listC = i.c();
            if (listC != null && listC.size() > 0) {
                com.xiaomi.onetrack.util.q.a("NetworkAccessManager", "cache file has " + listC.size() + " events, start to upload");
                for (JSONObject jSONObject : listC) {
                    this.f2280a.a(jSONObject.optString("eventName"), jSONObject.optString("data"));
                }
            }
            i.c(true);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("NetworkAccessManager", "cta event error: " + e2.toString());
        }
        boolean unused = i.f2277m = false;
    }
}
