package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f2310a;

    r(p pVar) {
        this.f2310a = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f2310a.f2307i.get()) {
            com.xiaomi.onetrack.b.e.b();
        }
        this.f2310a.f2307i.set(true);
    }
}
