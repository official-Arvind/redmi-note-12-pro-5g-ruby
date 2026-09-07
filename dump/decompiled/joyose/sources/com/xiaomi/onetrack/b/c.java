package com.xiaomi.onetrack.b;

import android.os.Message;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f2173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f2174b;

    c(a aVar, JSONObject jSONObject) {
        this.f2174b = aVar;
        this.f2173a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        q.a("AppConfigUpdater", "checkAppConfigVersion start");
        JSONArray jSONArrayOptJSONArray = this.f2173a.optJSONArray("config");
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                q.a("AppConfigUpdater", "appId: " + strOptString);
                if (!TextUtils.isEmpty(strOptString)) {
                    int iOptInt = jSONObjectOptJSONObject == null ? 0 : jSONObjectOptJSONObject.optInt("version");
                    int iE = h.a().e(strOptString);
                    boolean zH = a.h(strOptString);
                    boolean z2 = a.A.containsKey(strOptString) && ((Boolean) a.A.get(strOptString)).booleanValue();
                    q.a("AppConfigUpdater", "local version: " + iE + ", server version: " + iOptInt + ", canUpdate: " + zH + ", isScheduling: " + z2);
                    if (iOptInt > 0 && iOptInt > iE && zH && !z2) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 0;
                        messageObtain.obj = strOptString;
                        long jRandom = (long) (Math.random() * 1800000.0d);
                        q.a("AppConfigUpdater", "the message will be handled after " + jRandom + " ms");
                        a.f2168y.sendMessageDelayed(messageObtain, jRandom);
                        a.A.put(strOptString, Boolean.TRUE);
                    }
                }
            }
        }
    }
}
