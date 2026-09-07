package com.xiaomi.onetrack.api;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ah implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f1929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f1930c;

    ah(m mVar, String str, Map map) {
        this.f1930c = mVar;
        this.f1928a = str;
        this.f1929b = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (!this.f1930c.f() && !this.f1930c.d(this.f1928a)) {
                this.f1930c.f2102b.a(this.f1928a, h.a(this.f1928a, com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f1929b, true), this.f1930c.f2105f, this.f1930c.f2107h, this.f1930c.f(this.f1928a), this.f1930c.f2108i, this.f1930c.f2109j));
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "track map error: " + e2.toString());
        }
    }
}
