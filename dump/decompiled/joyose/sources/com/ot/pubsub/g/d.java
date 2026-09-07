package com.ot.pubsub.g;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ c f559f;

    d(c cVar, Map map, String str, String str2, String str3, boolean z2) {
        this.f559f = cVar;
        this.f554a = map;
        this.f555b = str;
        this.f556c = str2;
        this.f557d = str3;
        this.f558e = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f554a != null) {
                String strI = com.ot.pubsub.util.l.i();
                if (this.f554a.get("region") == null) {
                    this.f554a.put("region", strI);
                }
                if (this.f554a.get(com.ot.pubsub.util.a.f777e) == null && !TextUtils.isEmpty(strI) && com.ot.pubsub.util.a.f780h.contains(strI.toUpperCase())) {
                    this.f554a.put(com.ot.pubsub.util.a.f777e, com.ot.pubsub.util.a.f778f);
                }
            }
            this.f559f.b(this.f555b, this.f556c, this.f557d, this.f554a, this.f558e);
            com.ot.pubsub.j.d.a().a(false);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("MessageManager", "EventManager.addTrackMessage exception: ", e2);
        }
    }
}
