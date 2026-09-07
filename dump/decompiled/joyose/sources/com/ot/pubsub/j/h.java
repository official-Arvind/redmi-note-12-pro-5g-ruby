package com.ot.pubsub.j;

import com.ot.pubsub.util.k;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f761a;

    h(g gVar) {
        this.f761a = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f761a.f760a.e();
        try {
            boolean zA = k.a();
            com.ot.pubsub.util.j.a("UploaderEngine", "UploadTimer netReceiver, 网络是否可用=" + zA);
            if (zA) {
                d.a().a(false);
                d.a().a(0, false);
                d.a().a(1, false);
                d.a().a(2, false);
                this.f761a.f760a.k();
            } else {
                this.f761a.f760a.l();
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a("UploaderEngine", "netReceiver: " + e2);
        }
    }
}
