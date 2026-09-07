package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class ao implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f1956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ an f1957b;

    ao(an anVar, int i2) {
        this.f1957b = anVar;
        this.f1956a = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.i.b() && this.f1956a == 2) {
            com.xiaomi.onetrack.c.s.a().a(0, true);
            com.xiaomi.onetrack.c.s.a().a(1, true);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
