package com.xiaomi.onetrack.b;

import com.xiaomi.onetrack.util.q;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrayList f2200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f2201b;

    i(h hVar, ArrayList arrayList) {
        this.f2201b = hVar;
        this.f2200a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        if (q.f2657a) {
            q.a("ConfigDbManager", "update: " + this.f2200a);
        }
        this.f2201b.b((ArrayList<l>) this.f2200a);
    }
}
