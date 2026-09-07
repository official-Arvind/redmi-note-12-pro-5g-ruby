package com.ot.pubsub.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k f351b;

    l(k kVar, String str) {
        this.f351b = kVar;
        this.f350a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TextUtils.equals(this.f350a, "android.intent.action.SCREEN_OFF") || TextUtils.equals(this.f350a, "android.intent.action.SCREEN_ON")) {
            this.f351b.f349a.e();
        }
    }
}
