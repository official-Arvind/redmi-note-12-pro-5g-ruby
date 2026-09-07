package com.ot.pubsub.b;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a.b f396b;

    d(a.b bVar, String str) {
        this.f396b = bVar;
        this.f395a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.b((List<String>) Arrays.asList(this.f395a));
        a.A.put(this.f395a, Boolean.FALSE);
    }
}
