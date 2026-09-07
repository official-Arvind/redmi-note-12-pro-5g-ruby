package com.ot.pubsub.a;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f354b;

    n(d dVar, Map map) {
        this.f354b = dVar;
        this.f353a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            JSONObject jSONObjectA = com.ot.pubsub.util.m.a((Map<String, Object>) this.f353a, true);
            String strA = com.ot.pubsub.util.g.a(com.ot.pubsub.util.m.a(this.f354b.f326h));
            com.ot.pubsub.util.g.a(com.ot.pubsub.util.m.a(this.f354b.f326h), com.ot.pubsub.util.m.a(jSONObjectA, TextUtils.isEmpty(strA) ? null : new JSONObject(strA)).toString());
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("PubSubTrackImp", " " + e2.toString());
        }
    }
}
