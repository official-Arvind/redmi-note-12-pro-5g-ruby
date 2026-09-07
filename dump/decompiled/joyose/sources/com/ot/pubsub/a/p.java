package com.ot.pubsub.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f357b;

    p(d dVar, String str) {
        this.f357b = dVar;
        this.f356a = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            String strA = com.ot.pubsub.util.g.a(com.ot.pubsub.util.m.a(this.f357b.f326h));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            jSONObject.remove(this.f356a);
            com.ot.pubsub.util.g.a(com.ot.pubsub.util.m.a(this.f357b.f326h), jSONObject.toString());
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b("PubSubTrackImp", "removeCommonProperty error:" + e2.toString());
        }
    }
}
