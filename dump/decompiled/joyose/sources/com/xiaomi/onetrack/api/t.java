package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f2131a;

    t(m mVar) {
        this.f2131a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2131a.f() || com.xiaomi.onetrack.util.ad.d(com.xiaomi.onetrack.util.ab.t())) {
                return;
            }
            com.xiaomi.onetrack.util.ab.m(System.currentTimeMillis());
            this.f2131a.f2102b.a("onetrack_dau", h.a(this.f2131a.f2105f, this.f2131a.f2107h, this.f2131a.f("onetrack_dau"), this.f2131a.f2108i, this.f2131a.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "trackDau error  e:" + e2.toString());
        }
    }
}
