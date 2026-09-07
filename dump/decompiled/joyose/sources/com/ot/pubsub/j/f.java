package com.ot.pubsub.j;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f759b;

    f(e eVar, String str) {
        this.f759b = eVar;
        this.f758a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.equals(this.f758a, "android.intent.action.SCREEN_OFF")) {
            this.f759b.f757a.l();
            d.a().a(false);
            d.a().a(2, false);
        } else if (TextUtils.equals(this.f758a, "android.intent.action.SCREEN_ON")) {
            this.f759b.f757a.k();
            d.a().a(false);
            d.a().a(0, false);
        }
    }
}
