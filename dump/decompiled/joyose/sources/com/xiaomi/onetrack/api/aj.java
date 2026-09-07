package com.xiaomi.onetrack.api;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class aj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1936b;

    aj(m mVar, String str) {
        this.f1936b = mVar;
        this.f1935a = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            if (this.f1936b.f()) {
                return;
            }
            JSONArray jSONArray = new JSONArray(this.f1935a);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("H") && jSONObjectOptJSONObject.has("B")) {
                    i iVar = new i(jSONObjectOptJSONObject.optJSONObject("H"));
                    if (!this.f1936b.e(iVar.a())) {
                        this.f1936b.f2102b.a(iVar.a(), h.a(iVar, jSONObjectOptJSONObject.optJSONObject("B"), this.f1936b.f2105f, this.f1936b.f2107h, this.f1936b.f(iVar.a()), this.f1936b.f2108i, this.f1936b.f2109j));
                    }
                } else {
                    com.xiaomi.onetrack.util.q.a("OneTrackImp", "h5 json is empty or has no \"H\" or \"B\" ");
                }
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "trackEventFromH5 error: " + e2.toString());
        }
    }
}
