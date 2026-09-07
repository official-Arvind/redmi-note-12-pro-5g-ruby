package com.ot.pubsub.a;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f334b;

    g(d dVar, String str) {
        this.f334b = dVar;
        this.f333a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.ot.pubsub.g.b.a().a(this.f333a);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("PubSubTrackImp", "setInstanceId error: " + e2.toString());
        }
    }
}
