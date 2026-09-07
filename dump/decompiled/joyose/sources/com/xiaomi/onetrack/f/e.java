package com.xiaomi.onetrack.f;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f2404d;

    e(String str, String str2, String str3, String str4) {
        this.f2401a = str;
        this.f2402b = str2;
        this.f2403c = str3;
        this.f2404d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.c.a().a(com.xiaomi.onetrack.e.b.a(this.f2401a, this.f2402b, this.f2403c, this.f2404d));
    }
}
