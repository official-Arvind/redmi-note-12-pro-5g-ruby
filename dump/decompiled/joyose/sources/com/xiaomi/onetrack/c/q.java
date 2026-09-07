package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f2308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f2309b;

    q(p pVar, boolean z2) {
        this.f2309b = pVar;
        this.f2308a = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2309b.a();
        try {
            if (this.f2308a) {
                int[] iArr = {0, 1, 2};
                for (int i2 = 0; i2 < 3; i2++) {
                    int i3 = iArr[i2];
                    int iA = com.xiaomi.onetrack.b.n.a(i3);
                    if (!this.f2309b.hasMessages(i3)) {
                        this.f2309b.sendEmptyMessageDelayed(i3, iA);
                    }
                }
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.a("UploadTimer", "netReceiver error: " + e2);
        }
    }
}
