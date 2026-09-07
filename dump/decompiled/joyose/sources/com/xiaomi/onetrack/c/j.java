package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2279b;

    j(String str, String str2) {
        this.f2278a = str;
        this.f2279b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.api.c.a().e();
        i.c(this.f2278a, this.f2279b);
    }
}
