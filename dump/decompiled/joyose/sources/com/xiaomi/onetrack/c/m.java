package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ l f2292d;

    m(l lVar, String str, String str2, String str3) {
        this.f2292d = lVar;
        this.f2289a = str;
        this.f2290b = str2;
        this.f2291c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2292d.b(this.f2289a, this.f2290b, this.f2291c);
    }
}
