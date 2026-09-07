package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f2138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f2139b;

    w(m mVar, boolean z2) {
        this.f2139b = mVar;
        this.f2138a = z2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f2139b.f()) {
                return;
            }
            String strZ = com.xiaomi.onetrack.util.ab.z();
            if (TextUtils.isEmpty(strZ)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strZ);
            this.f2139b.f2102b.a("onetrack_pa", jSONObject.put("B", jSONObject.optJSONObject("B").put("app_end", this.f2138a)).toString());
            if (com.xiaomi.onetrack.util.q.f2657a) {
                com.xiaomi.onetrack.util.q.a("OneTrackImp", "trackPageEndAuto");
            }
            com.xiaomi.onetrack.util.ab.i("");
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "trackPageEndAuto error:" + e2.toString());
        }
    }
}
