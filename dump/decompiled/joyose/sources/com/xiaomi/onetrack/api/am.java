package com.xiaomi.onetrack.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class am implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Object f1947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f1949c;

    am(m mVar, Object obj, String str) {
        this.f1949c = mVar;
        this.f1947a = obj;
        this.f1948b = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f1949c.f()) {
                return;
            }
            if (!com.xiaomi.onetrack.util.s.b(this.f1947a)) {
                com.xiaomi.onetrack.util.s.a("OneTrackImp", this.f1948b);
                return;
            }
            this.f1949c.f2102b.a("ot_profile_set", h.a(new JSONObject().put(this.f1948b, this.f1947a), this.f1949c.f2105f, this.f1949c.f2107h, this.f1949c.f("ot_profile_set"), this.f1949c.f2108i, this.f1949c.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "setUserProfile single error:" + e2.toString());
        }
    }
}
