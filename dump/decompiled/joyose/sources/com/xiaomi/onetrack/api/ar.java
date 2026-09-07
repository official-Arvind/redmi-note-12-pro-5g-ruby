package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class ar implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f1967a;

    ar(ap apVar) {
        this.f1967a = apVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.i.b()) {
            this.f1967a.b();
        }
    }
}
