package com.xiaomi.teg.config;

/* JADX INFO: loaded from: classes.dex */
final class d implements Runnable {
    d() {
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (CloudConfig.f2743d) {
            for (int size = CloudConfig.f2743d.size() - 1; size >= 0; size--) {
                ((CloudConfig.ConfigObserver) CloudConfig.f2743d.get(size)).onChanged();
            }
        }
    }
}
