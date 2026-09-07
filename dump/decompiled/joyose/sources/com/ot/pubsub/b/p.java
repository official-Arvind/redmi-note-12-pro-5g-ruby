package com.ot.pubsub.b;

import android.text.TextUtils;
import com.ot.pubsub.Configuration;
import com.ot.pubsub.util.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Configuration f458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f460c;

    p(o oVar, Configuration configuration, String str) {
        this.f460c = oVar;
        this.f458a = configuration;
        this.f459b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strC = t.c();
            if (!TextUtils.isEmpty(strC)) {
                String str = com.ot.pubsub.c.a.f461a;
                String strC2 = com.ot.pubsub.c.a.c(strC, str);
                if (!TextUtils.isEmpty(strC2)) {
                    JSONObject jSONObject = new JSONObject(strC2);
                    jSONObject.put(this.f459b, this.f460c.b(this.f458a));
                    t.b(com.ot.pubsub.c.a.a(jSONObject.toString(), str));
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f459b, this.f460c.b(this.f458a));
            t.b(com.ot.pubsub.c.a.a(jSONObject2.toString(), com.ot.pubsub.c.a.f461a));
        } catch (Throwable th) {
            com.ot.pubsub.util.j.a("ConfigEntityManager", "putProjectIdConfigBySP Throwable:" + th.getMessage());
        }
    }
}
