package q0;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f3917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f3918b;

    public static void a(JSONObject jSONObject) {
        b();
        try {
            jSONObject.put("poBst", f3918b);
        } catch (JSONException e2) {
            v0.b.a("SmartPhoneTag_BoostMonitorHelper", "getBoostInfoValue JSONException : " + e2.getMessage());
        }
        v0.b.a("SmartPhoneTag_BoostMonitorHelper", "BoostResult  mBoosting : " + f3918b);
    }

    private static void b() {
        if (com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3917a).M()) {
            f3918b = 1;
        } else {
            f3918b = 0;
        }
    }

    public static void c(Context context) {
        f3917a = context;
    }
}
