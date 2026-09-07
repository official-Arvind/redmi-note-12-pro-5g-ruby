package com.ot.pubsub.a;

import android.text.TextUtils;
import com.ot.pubsub.util.t;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f330a;

    e(d dVar) {
        this.f330a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.ot.pubsub.util.j.a();
        com.ot.pubsub.e.a.a();
        com.ot.pubsub.b.a.a().a(this.f330a.f326h.getAppId());
        com.ot.pubsub.g.a.a();
        if (t.g() == 0) {
            t.c(System.currentTimeMillis());
        }
        if (!TextUtils.isEmpty(this.f330a.f326h.getInstanceId())) {
            com.ot.pubsub.g.b.a().a(this.f330a.f326h.getInstanceId());
        }
        com.ot.pubsub.j.d.a().c();
        com.ot.pubsub.g.i.b(false);
    }
}
