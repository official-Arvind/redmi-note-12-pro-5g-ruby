package com.ot.pubsub.g;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.ot.pubsub.h.a f590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ f f591e;

    g(f fVar, Map map, String str, String str2, com.ot.pubsub.h.a aVar) {
        this.f591e = fVar;
        this.f587a = map;
        this.f588b = str;
        this.f589c = str2;
        this.f590d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f587a != null) {
                String strI = com.ot.pubsub.util.l.i();
                if (this.f587a.get("region") == null) {
                    this.f587a.put("region", strI);
                }
                if (this.f587a.get(com.ot.pubsub.util.a.f777e) == null && !TextUtils.isEmpty(strI) && com.ot.pubsub.util.a.f780h.contains(strI.toUpperCase())) {
                    this.f587a.put(com.ot.pubsub.util.a.f777e, com.ot.pubsub.util.a.f778f);
                }
            }
            this.f591e.b(this.f588b, this.f589c, this.f590d, this.f587a);
            com.ot.pubsub.j.d.a().a(this.f590d.e(), false);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("MessageOTManager", "EventManager.addTrackMessage exception: ", e2);
        }
    }
}
