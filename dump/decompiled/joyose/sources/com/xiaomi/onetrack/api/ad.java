package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class ad implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f1920a;

    ad(m mVar) {
        this.f1920a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f1920a.f()) {
                return;
            }
            this.f1920a.f2102b.a("onetrack_cta_status", h.a(this.f1920a.f2105f, this.f1920a.f2107h, this.f1920a.f2108i, this.f1920a.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "cta event error: " + e2.toString());
        }
    }
}
