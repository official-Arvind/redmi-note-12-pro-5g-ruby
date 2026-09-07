package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.xiaomi.onetrack.f.b f2258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f2259b;

    f(c cVar, com.xiaomi.onetrack.f.b bVar) {
        this.f2259b = cVar;
        this.f2258a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f2259b.b(this.f2258a);
            com.xiaomi.onetrack.a.a.a().a(this.f2258a);
            com.xiaomi.onetrack.util.q.a("EventManager", "addEvent: " + this.f2258a.e() + ", data: " + this.f2258a.g().toString());
            s.a().a(this.f2258a.f(), false);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("EventManager", "EventManager.addEvent exception: ", e2);
        }
    }
}
