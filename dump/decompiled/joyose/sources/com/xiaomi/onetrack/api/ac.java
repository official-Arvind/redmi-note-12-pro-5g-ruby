package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.ServiceQualityEvent;

/* JADX INFO: loaded from: classes.dex */
class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ServiceQualityEvent f1918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1919b;

    ac(m mVar, ServiceQualityEvent serviceQualityEvent) {
        this.f1919b = mVar;
        this.f1918a = serviceQualityEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f1919b.f()) {
                return;
            }
            this.f1919b.f2102b.a("ot_service_quality", h.a(this.f1918a, this.f1919b.f2105f, this.f1919b.f2107h, this.f1919b.f2108i, this.f1919b.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "trackNetAvailableEvent error: " + e2.toString());
        }
    }
}
