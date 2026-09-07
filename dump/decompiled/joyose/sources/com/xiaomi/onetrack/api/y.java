package com.xiaomi.onetrack.api;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f2142a;

    y(m mVar) {
        this.f2142a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.xiaomi.onetrack.util.r.a();
            c.a().a(this.f2142a.f2102b);
            com.xiaomi.onetrack.b.a.a().a(this.f2142a.f2105f.getAppId());
            if (com.xiaomi.onetrack.util.aa.b(this.f2142a.f2105f.getAdEventAppId())) {
                c.a().c();
                com.xiaomi.onetrack.b.a.a().a(this.f2142a.f2105f.getAdEventAppId());
            }
            if (com.xiaomi.onetrack.util.ab.B() == 0) {
                com.xiaomi.onetrack.util.ab.n(System.currentTimeMillis());
            }
            if (!TextUtils.isEmpty(this.f2142a.f2105f.getInstanceId())) {
                com.xiaomi.onetrack.util.p.a().a(this.f2142a.f2105f.getInstanceId());
            }
            this.f2142a.o();
            com.xiaomi.onetrack.util.d.a();
            com.xiaomi.onetrack.c.i.c(false);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "init WorkerExecutor execute throwable:" + th.getMessage());
        }
    }
}
