package com.xiaomi.onetrack.b;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a.b f2176b;

    d(a.b bVar, String str) {
        this.f2176b = bVar;
        this.f2175a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.b((List<String>) Arrays.asList(this.f2175a));
        a.A.put(this.f2175a, Boolean.FALSE);
    }
}
