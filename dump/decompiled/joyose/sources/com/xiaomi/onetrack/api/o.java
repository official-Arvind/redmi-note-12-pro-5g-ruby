package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ OneTrack.UserIdType f2113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f2114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Map f2115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ m f2116e;

    o(m mVar, String str, OneTrack.UserIdType userIdType, boolean z2, Map map) {
        this.f2116e = mVar;
        this.f2112a = str;
        this.f2113b = userIdType;
        this.f2114c = z2;
        this.f2115d = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f2116e.f()) {
                return;
            }
            com.xiaomi.onetrack.util.ab.g(this.f2112a);
            com.xiaomi.onetrack.util.ab.h(this.f2113b.getUserIdType());
            if (this.f2114c) {
                return;
            }
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f2115d, false);
            if (!com.xiaomi.onetrack.f.b.a(this.f2116e.f2109j)) {
                jSONObjectA.put("uid", this.f2112a);
                jSONObjectA.put("uid_type", this.f2113b.getUserIdType());
            }
            this.f2116e.f2102b.a("ot_login", h.c(jSONObjectA, this.f2116e.f2105f, this.f2116e.f2107h, this.f2116e.f("ot_login"), this.f2116e.f2108i, this.f2116e.f2109j));
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "login error:" + e2.toString());
        }
    }
}
