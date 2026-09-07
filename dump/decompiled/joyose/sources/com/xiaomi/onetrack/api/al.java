package com.xiaomi.onetrack.api;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class al implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f1945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1946b;

    al(m mVar, Map map) {
        this.f1946b = mVar;
        this.f1945a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f1946b.f()) {
                return;
            }
            this.f1946b.f2102b.a("ot_profile_set", h.a(com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f1945a, false), this.f1946b.f2105f, this.f1946b.f2107h, this.f1946b.f("ot_profile_set"), this.f1946b.f2108i, this.f1946b.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "setUserProfile map error:" + e2.toString());
        }
    }
}
