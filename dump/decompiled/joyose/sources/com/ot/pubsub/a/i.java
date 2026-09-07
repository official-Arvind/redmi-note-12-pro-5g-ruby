package com.ot.pubsub.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Map f345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ d f346f;

    i(d dVar, String str, Map map, String str2, String str3, Map map2) {
        this.f346f = dVar;
        this.f341a = str;
        this.f342b = map;
        this.f343c = str2;
        this.f344d = str3;
        this.f345e = map2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f346f.c(this.f341a)) {
                return;
            }
            this.f346f.f323d.a(this.f343c, this.f344d, this.f341a, b.a(this.f341a, com.ot.pubsub.util.m.a((Map<String, Object>) this.f342b, true), this.f346f.f326h, this.f346f.f328j, this.f346f.d(this.f341a), this.f346f.f327i), this.f345e);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("PubSubTrackImp", "track map error: " + e2.toString());
        }
    }
}
