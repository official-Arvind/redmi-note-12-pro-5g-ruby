package com.xiaomi.onetrack.f;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f2408d;

    f(String str, String str2, String str3, String str4) {
        this.f2405a = str;
        this.f2406b = str2;
        this.f2407c = str3;
        this.f2408d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.c.a().a(com.xiaomi.onetrack.e.b.b(this.f2405a, this.f2406b, this.f2407c, this.f2408d));
    }
}
