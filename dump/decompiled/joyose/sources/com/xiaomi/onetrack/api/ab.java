package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes.dex */
class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1917b;

    ab(m mVar, String str) {
        this.f1917b = mVar;
        this.f1916a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.xiaomi.onetrack.util.p.a().a(this.f1916a);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "setInstanceId error: " + e2.toString());
        }
    }
}
