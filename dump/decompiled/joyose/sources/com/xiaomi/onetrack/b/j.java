package com.xiaomi.onetrack.b;

/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f2203b;

    j(h hVar, String str) {
        this.f2203b = hVar;
        this.f2202a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f2203b.f2196b.getWritableDatabase().delete("events_cloud", "app_id=?", new String[]{this.f2202a});
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
