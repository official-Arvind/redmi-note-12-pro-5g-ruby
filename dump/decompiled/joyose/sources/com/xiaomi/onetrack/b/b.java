package com.xiaomi.onetrack.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f2172b;

    b(a aVar, String str) {
        this.f2172b = aVar;
        this.f2171a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.isEmpty(this.f2171a)) {
            return;
        }
        this.f2172b.c(this.f2171a);
    }
}
