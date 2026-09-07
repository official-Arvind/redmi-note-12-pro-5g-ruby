package com.xiaomi.onetrack.c;

import com.xiaomi.onetrack.api.as;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l f2294b;

    n(l lVar, String str) {
        this.f2294b = lVar;
        this.f2293a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> listB = l.b(this.f2293a);
            if (listB != null && listB.size() > 0) {
                for (JSONObject jSONObject : listB) {
                    as.a().a(this.f2293a, jSONObject.optString("eventName"), jSONObject.optString("data"));
                }
            }
            this.f2294b.a(this.f2293a);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("SystemImpCacheManager", "trackSystemImpCache event error: " + e2.toString());
        }
    }
}
