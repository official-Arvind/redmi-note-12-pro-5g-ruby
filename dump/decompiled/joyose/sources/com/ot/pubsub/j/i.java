package com.ot.pubsub.j;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f762a;

    i(d dVar) {
        this.f762a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.ot.pubsub.b.e.b();
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a("UploaderEngine", "handleNetChange: " + e2);
        }
    }
}
