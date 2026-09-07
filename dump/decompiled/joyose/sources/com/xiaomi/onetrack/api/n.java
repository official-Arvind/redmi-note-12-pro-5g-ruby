package com.xiaomi.onetrack.api;

import android.content.Context;
import com.xiaomi.onetrack.CrashAnalysis;

/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f2110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f2111b;

    n(m mVar, Context context) {
        this.f2111b = mVar;
        this.f2110a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (CrashAnalysis.getInstance(this.f2110a, this.f2111b).isSupport()) {
            return;
        }
        m mVar = this.f2111b;
        mVar.f2104e = new k(mVar);
        this.f2111b.f2104e.a();
    }
}
