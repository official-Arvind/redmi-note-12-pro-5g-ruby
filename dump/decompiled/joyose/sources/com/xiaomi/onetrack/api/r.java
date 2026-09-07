package com.xiaomi.onetrack.api;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f2122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f2123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f2124c;

    r(m mVar, boolean z2, Map map) {
        this.f2124c = mVar;
        this.f2122a = z2;
        this.f2123b = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2124c.f()) {
                return;
            }
            if (!this.f2122a) {
                JSONObject jSONObjectA = com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f2123b, false);
                if (!com.xiaomi.onetrack.f.b.a(this.f2124c.f2109j)) {
                    String strU = com.xiaomi.onetrack.util.ab.u();
                    String strW = com.xiaomi.onetrack.util.ab.w();
                    jSONObjectA.put("uid", strU);
                    jSONObjectA.put("uid_type", strW);
                }
                this.f2124c.f2102b.a("ot_logout", h.d(jSONObjectA, this.f2124c.f2105f, this.f2124c.f2107h, this.f2124c.f("ot_logout"), this.f2124c.f2108i, this.f2124c.f2109j));
            }
            com.xiaomi.onetrack.util.ab.v();
            com.xiaomi.onetrack.util.ab.x();
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "logout error:" + e2.toString());
        }
    }
}
