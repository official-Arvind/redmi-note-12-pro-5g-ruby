package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f2133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f2134c;

    u(m mVar, String str, boolean z2) {
        this.f2134c = mVar;
        this.f2132a = str;
        this.f2133b = z2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2134c.f()) {
                return;
            }
            if (!this.f2134c.f2105f.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.q.a("OneTrackImp", "config.autoTrackActivityAction is false, ignore onetrack_pa resume event");
                return;
            }
            this.f2134c.f2102b.a("onetrack_pa", h.a(this.f2132a, "onetrack_pa", this.f2134c.f2105f, this.f2134c.f2107h, this.f2134c.f("onetrack_pa"), this.f2133b, this.f2134c.f2108i, this.f2134c.f2109j));
            if (com.xiaomi.onetrack.util.q.f2657a) {
                com.xiaomi.onetrack.util.q.a("OneTrackImp", "trackPageStartAuto");
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "auto trackPageStartAuto error: " + e2.toString());
        }
    }
}
