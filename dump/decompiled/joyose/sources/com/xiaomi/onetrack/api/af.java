package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class af implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f1922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1923b;

    af(m mVar, boolean z2) {
        this.f1923b = mVar;
        this.f1922a = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1923b.f2108i.a(this.f1922a);
        com.xiaomi.onetrack.util.ab.a(com.xiaomi.onetrack.util.s.a(this.f1923b.f2105f), this.f1922a);
    }
}
