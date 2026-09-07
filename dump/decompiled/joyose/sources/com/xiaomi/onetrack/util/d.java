package com.xiaomi.onetrack.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2535a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2536b = "com.xiaomi.onetrack.DEBUG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2537c = "com.xiaomi.onetrack.permissions.DEBUG_MODE";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2538d = "/api/open/device/writeBack";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2539e = "http://";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2540f = "https://";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2541g = ".mi.com";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile d f2542h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2543i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f2544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f2545k = new e(this, Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f2546l = new f(this);

    private d() {
        Context contextB = com.xiaomi.onetrack.f.a.b();
        this.f2544j = contextB;
        a(contextB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        Toast.makeText(this.f2544j, str, 1).show();
    }

    public static d a() {
        if (f2542h == null) {
            synchronized (d.class) {
                if (f2542h == null) {
                    f2542h = new d();
                }
            }
        }
        return f2542h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("result");
            boolean zOptBoolean = jSONObject.optBoolean("success");
            Message messageObtain = Message.obtain();
            messageObtain.what = f2543i;
            Bundle bundle = new Bundle();
            if (iOptInt == 0 && zOptBoolean) {
                bundle.putString("hint", strOptString2);
            } else {
                bundle.putString("hint", strOptString);
            }
            messageObtain.setData(bundle);
            this.f2545k.sendMessage(messageObtain);
        } catch (JSONException e2) {
            q.b(f2535a, e2.getMessage());
        }
    }

    private void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(f2536b);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.f2546l, intentFilter, f2537c, null, 2);
            } else {
                context.registerReceiver(this.f2546l, intentFilter, f2537c, null);
            }
        } catch (Exception e2) {
            q.a(f2535a, "registerDebugModeReceiver: " + e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.endsWith(f2541g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        i.a(new g(this, str, str2, str3));
    }
}
