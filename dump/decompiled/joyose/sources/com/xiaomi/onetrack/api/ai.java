package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ai implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f1932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ List f1933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m f1934d;

    ai(m mVar, String str, Map map, List list) {
        this.f1934d = mVar;
        this.f1931a = str;
        this.f1932b = map;
        this.f1933c = list;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (TextUtils.isEmpty(this.f1934d.f2105f.getAdEventAppId())) {
                com.xiaomi.onetrack.util.q.a("OneTrackImp", "adEventAppId is null,Please configure,event name:" + this.f1931a);
                return;
            }
            if (!this.f1934d.f() && !this.f1934d.d(this.f1931a)) {
                this.f1934d.f2102b.a(this.f1931a, h.a(this.f1931a, com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f1932b, true), this.f1934d.f2105f, this.f1934d.f2107h, this.f1934d.f(this.f1931a), this.f1934d.f2108i, com.xiaomi.onetrack.util.s.a(this.f1933c), this.f1934d.f2109j));
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "track map error: " + e2.toString());
        }
    }
}
