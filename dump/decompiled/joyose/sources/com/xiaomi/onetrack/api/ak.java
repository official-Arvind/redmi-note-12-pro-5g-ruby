package com.xiaomi.onetrack.api;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ak implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f1940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f1941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f1942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f1943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ m f1944h;

    ak(m mVar, Map map, String str, String str2, String str3, String str4, String str5, long j2) {
        this.f1944h = mVar;
        this.f1937a = map;
        this.f1938b = str;
        this.f1939c = str2;
        this.f1940d = str3;
        this.f1941e = str4;
        this.f1942f = str5;
        this.f1943g = j2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f1944h.f()) {
                return;
            }
            this.f1944h.f2102b.a("onetrack_bug_report", h.a(this.f1938b, this.f1939c, this.f1940d, this.f1941e, this.f1942f, this.f1943g, this.f1944h.f2105f, this.f1944h.f2107h, this.f1944h.d((Map<String, Object>) this.f1937a), this.f1944h.f2108i, this.f1944h.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "trackException error: " + e2.toString());
        }
    }
}
