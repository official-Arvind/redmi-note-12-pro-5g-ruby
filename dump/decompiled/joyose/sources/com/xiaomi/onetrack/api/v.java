package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f2136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f2137c;

    v(m mVar, String str, long j2) {
        this.f2137c = mVar;
        this.f2135a = str;
        this.f2136b = j2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2137c.f()) {
                return;
            }
            if (!this.f2137c.f2105f.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.q.a("OneTrackImp", "config.autoTrackActivityAction is false, ignore onetrack_pa pause event");
            } else {
                com.xiaomi.onetrack.util.ab.i(h.a(this.f2135a, "onetrack_pa", this.f2136b, this.f2137c.f2105f, this.f2137c.f2107h, this.f2137c.f("onetrack_pa"), this.f2137c.f2108i, this.f2137c.f2109j));
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "savePageEndData error:" + e2.toString());
        }
    }
}
