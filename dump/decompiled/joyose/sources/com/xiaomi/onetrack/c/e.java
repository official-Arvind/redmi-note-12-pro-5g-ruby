package com.xiaomi.onetrack.c;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f2256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f2257b;

    e(d dVar, Intent intent) {
        this.f2257b = dVar;
        this.f2256a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String action = this.f2256a.getAction();
        if (action.equals("android.intent.action.SCREEN_OFF") || action.equals("android.intent.action.SCREEN_ON")) {
            com.xiaomi.onetrack.util.q.a("EventManager", "screen on/off");
            s.a().a(action.equals("android.intent.action.SCREEN_ON") ? 0 : 2, false);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
