package com.ot.pubsub.b;

import android.os.Message;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JSONObject f393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f394b;

    c(a aVar, JSONObject jSONObject) {
        this.f394b = aVar;
        this.f393a = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.ot.pubsub.util.j.a("AppConfigUpdater", "checkAppConfigVersion start");
        JSONArray jSONArrayOptJSONArray = this.f393a.optJSONArray("config");
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                com.ot.pubsub.util.j.a("AppConfigUpdater", "appId: " + strOptString);
                if (!TextUtils.isEmpty(strOptString)) {
                    int iOptInt = jSONObjectOptJSONObject == null ? 0 : jSONObjectOptJSONObject.optInt("version");
                    int iE = h.a().e(strOptString);
                    boolean zH = a.h(strOptString);
                    boolean z2 = a.A.containsKey(strOptString) && ((Boolean) a.A.get(strOptString)).booleanValue();
                    com.ot.pubsub.util.j.a("AppConfigUpdater", "local version: " + iE + ", server version: " + iOptInt + ", canUpdate: " + zH + ", isScheduling: " + z2);
                    if (iOptInt > 0 && iOptInt > iE && zH && !z2) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 0;
                        messageObtain.obj = strOptString;
                        long jRandom = (long) (Math.random() * 1800000.0d);
                        com.ot.pubsub.util.j.a("AppConfigUpdater", "the message will be handled after " + jRandom + " ms");
                        a.f388y.sendMessageDelayed(messageObtain, jRandom);
                        a.A.put(strOptString, Boolean.TRUE);
                    }
                }
            }
        }
    }
}
