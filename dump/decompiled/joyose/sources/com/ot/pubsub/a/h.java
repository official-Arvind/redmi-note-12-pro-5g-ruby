package com.ot.pubsub.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Map f338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ d f340f;

    h(d dVar, String str, String str2, String str3, Map map, boolean z2) {
        this.f340f = dVar;
        this.f335a = str;
        this.f336b = str2;
        this.f337c = str3;
        this.f338d = map;
        this.f339e = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f340f.f323d.a(this.f335a, this.f336b, this.f337c, this.f338d, this.f339e);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("PubSubTrackImp", "publish pb data error: " + e2.toString());
        }
    }
}
