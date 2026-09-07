package com.ot.pubsub.b;

/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f423b;

    j(h hVar, String str) {
        this.f423b = hVar;
        this.f422a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f423b.f416b.getWritableDatabase().delete("events_cloud", "app_id=?", new String[]{this.f422a});
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
