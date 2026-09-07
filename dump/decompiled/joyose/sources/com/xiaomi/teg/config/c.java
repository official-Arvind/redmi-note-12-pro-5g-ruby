package com.xiaomi.teg.config;

/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {
    c() {
    }

    @Override // java.lang.Runnable
    public void run() {
        f.a aVarA = f.a();
        if (aVarA.f2831a) {
            com.xiaomi.teg.config.c.f.a(System.currentTimeMillis());
            if (aVarA.f2832b) {
                CloudConfig.g();
            }
        }
    }
}
