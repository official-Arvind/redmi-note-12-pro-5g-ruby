package com.xiaomi.onetrack.api;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f1925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m f1927d;

    ag(m mVar, String str, Map map, String str2) {
        this.f1927d = mVar;
        this.f1924a = str;
        this.f1925b = map;
        this.f1926c = str2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (!this.f1927d.f() && !this.f1927d.d(this.f1924a)) {
                this.f1927d.f2102b.a(this.f1924a, h.a(this.f1926c, this.f1924a, com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f1925b, true), this.f1927d.f2105f, this.f1927d.f2107h, this.f1927d.f(this.f1924a), this.f1927d.f2108i, this.f1927d.f2109j));
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "track json error:" + e2.toString());
        }
    }
}
