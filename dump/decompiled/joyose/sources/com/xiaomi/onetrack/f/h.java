package com.xiaomi.onetrack.f;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f2411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ g f2412b;

    h(g gVar, Context context) {
        this.f2412b = gVar;
        this.f2411a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.a.a();
        com.xiaomi.onetrack.api.c.a().d();
        com.xiaomi.onetrack.api.c.a().f();
        com.xiaomi.onetrack.c.c.a(this.f2411a);
    }
}
