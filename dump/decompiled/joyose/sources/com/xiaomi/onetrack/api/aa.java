package com.xiaomi.onetrack.api;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f1915b;

    aa(m mVar, String str) {
        this.f1915b = mVar;
        this.f1914a = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        try {
            String strA = com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f1915b.f2105f));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strA);
            jSONObject.remove(this.f1914a);
            com.xiaomi.onetrack.util.l.a(com.xiaomi.onetrack.util.s.a(this.f1915b.f2105f), jSONObject.toString());
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b("OneTrackImp", "removeCommonProperty error:" + e2.toString());
        }
    }
}
