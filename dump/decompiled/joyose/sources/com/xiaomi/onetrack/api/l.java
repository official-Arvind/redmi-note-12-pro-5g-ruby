package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Thread f2097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Throwable f2098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f2099c;

    l(k kVar, Thread thread, Throwable th) {
        this.f2099c = kVar;
        this.f2097a = thread;
        this.f2098b = th;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f2099c.a(this.f2097a, this.f2098b);
    }
}
