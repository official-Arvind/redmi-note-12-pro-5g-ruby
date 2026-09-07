package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.OneTrack;

/* JADX INFO: loaded from: classes.dex */
class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f1966a;

    aq(ap apVar) {
        this.f1966a = apVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (OneTrack.isRestrictGetNetworkInfo()) {
            c.a().f();
        }
    }
}
