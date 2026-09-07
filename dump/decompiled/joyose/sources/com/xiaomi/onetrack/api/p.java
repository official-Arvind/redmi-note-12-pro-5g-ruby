package com.xiaomi.onetrack.api;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f2118b;

    p(m mVar, Map map) {
        this.f2118b = mVar;
        this.f2117a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2118b.f()) {
                return;
            }
            this.f2118b.f2102b.a("ot_profile_increment", h.b(new JSONObject(this.f2117a), this.f2118b.f2105f, this.f2118b.f2107h, this.f2118b.f("ot_profile_increment"), this.f2118b.f2108i, this.f2118b.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "userProfileIncrement map error:" + e2.toString());
        }
    }
}
