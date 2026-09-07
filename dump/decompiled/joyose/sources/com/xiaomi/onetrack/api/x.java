package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f2140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f2141b;

    x(m mVar, Map map) {
        this.f2141b = mVar;
        this.f2140a = map;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            JSONObject jSONObjectA = com.xiaomi.onetrack.util.s.a((Map<String, Object>) this.f2140a, true);
            String strA = com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f2141b.f2105f));
            com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f2141b.f2105f), com.xiaomi.onetrack.util.s.a(jSONObjectA, TextUtils.isEmpty(strA) ? null : new JSONObject(strA)).toString());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", " " + e2.toString());
        }
    }
}
