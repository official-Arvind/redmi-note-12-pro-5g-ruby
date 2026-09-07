package com.ot.pubsub.b;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrayList f420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f421b;

    i(h hVar, ArrayList arrayList) {
        this.f421b = hVar;
        this.f420a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        if (com.ot.pubsub.util.j.f800a) {
            com.ot.pubsub.util.j.a("ConfigDbManager", "update: " + this.f420a);
        }
        this.f421b.b((ArrayList<l>) this.f420a);
    }
}
