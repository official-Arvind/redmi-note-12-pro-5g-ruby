package com.xiaomi.onetrack.api;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Number f2120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f2121c;

    q(m mVar, String str, Number number) {
        this.f2121c = mVar;
        this.f2119a = str;
        this.f2120b = number;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2121c.f()) {
                return;
            }
            this.f2121c.f2102b.a("ot_profile_increment", h.b(new JSONObject().put(this.f2119a, this.f2120b), this.f2121c.f2105f, this.f2121c.f2107h, this.f2121c.f("ot_profile_increment"), this.f2121c.f2108i, this.f2121c.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "userProfileIncrement single error:" + e2.toString());
        }
    }
}
