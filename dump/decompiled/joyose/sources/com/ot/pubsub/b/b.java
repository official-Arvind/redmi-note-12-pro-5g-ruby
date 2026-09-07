package com.ot.pubsub.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f392b;

    b(a aVar, String str) {
        this.f392b = aVar;
        this.f391a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.isEmpty(this.f391a)) {
            return;
        }
        this.f392b.c(this.f391a);
    }
}
