package com.ot.pubsub.a;

import com.ot.pubsub.util.t;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f332b;

    f(d dVar, boolean z2) {
        this.f332b = dVar;
        this.f331a = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f332b.f327i.a(this.f331a);
        t.a(com.ot.pubsub.util.m.a(this.f332b.f326h), this.f331a);
    }
}
