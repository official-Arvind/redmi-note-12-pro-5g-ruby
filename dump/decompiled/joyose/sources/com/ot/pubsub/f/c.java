package com.ot.pubsub.f;

import com.ot.pubsub.g.f;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Map f517g;

    c(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        this.f511a = str;
        this.f512b = str2;
        this.f513c = str3;
        this.f514d = str4;
        this.f515e = str5;
        this.f516f = str6;
        this.f517g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        f.a().a(this.f515e, this.f516f, a.a(this.f511a, this.f512b, this.f513c, this.f514d), this.f517g);
    }
}
