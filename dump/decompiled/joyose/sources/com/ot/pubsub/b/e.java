package com.ot.pubsub.b;

import android.text.TextUtils;
import com.ot.pubsub.BuildConfig;
import com.ot.pubsub.util.DeviceUtil;
import com.ot.pubsub.util.t;
import com.ot.pubsub.util.v;
import com.xiaomi.onetrack.util.ad;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f397a = "l";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f398b = "CommonConfigUpdater";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f399c = "t";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f400d = "levels";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f401e = "Android";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<Integer, Integer> f402f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f403g = 172800000;

    public static void a() {
        com.ot.pubsub.util.e.a(new f());
    }

    public static void b() {
        if (d()) {
            e();
        } else {
            com.ot.pubsub.util.j.a(f398b, "CommonConfigUpdater Does not meet prerequisites for request");
        }
    }

    public static Map<Integer, Integer> c() {
        try {
            if (!f402f.isEmpty()) {
                return f402f;
            }
            String strH = t.h();
            if (!TextUtils.isEmpty(strH)) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strH).optJSONArray(f400d);
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                    int iOptInt = jSONObject.optInt("l");
                    int iOptInt2 = jSONObject.optInt(f399c);
                    if (iOptInt > 0 && iOptInt2 > 0) {
                        f402f.put(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                    }
                }
            }
            return f402f.isEmpty() ? f() : f402f;
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f398b, "getLevelIntervalConfig: " + e2.toString());
        }
    }

    private static boolean d() {
        if (!com.ot.pubsub.util.k.a()) {
            com.ot.pubsub.util.j.b(f398b, "net is not connected!");
            return false;
        }
        if (TextUtils.isEmpty(t.h())) {
            return true;
        }
        long jI = t.i();
        return jI < System.currentTimeMillis() || jI - System.currentTimeMillis() > f403g;
    }

    private static void e() {
        if (com.ot.pubsub.util.l.c(f398b)) {
            return;
        }
        HashMap map = new HashMap();
        try {
            map.put("ov", com.ot.pubsub.util.l.d());
            map.put("ob", com.ot.pubsub.util.l.c());
            map.put("ii", com.ot.pubsub.util.l.h() ? "1" : "0");
            map.put("sv", BuildConfig.SDK_VERSION);
            map.put("appVer", com.ot.pubsub.util.b.c());
            map.put("av", com.ot.pubsub.util.l.e());
            map.put("ml", DeviceUtil.a());
            map.put("re", com.ot.pubsub.util.l.i());
            map.put("platform", f401e);
            String strD = com.ot.pubsub.g.l.a().d();
            String strA = com.ot.pubsub.i.a.b.a(strD, (Map<String, String>) map, true);
            com.ot.pubsub.util.j.a(f398b, "url:" + strD + " response:" + strA);
            a(strA);
        } catch (IOException e2) {
            com.ot.pubsub.util.j.a(f398b, "requestCloudData: " + e2.toString());
        }
    }

    private static HashMap<Integer, Integer> f() {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(1, 1000);
        map.put(2, 15000);
        map.put(3, 900000);
        return map;
    }

    private static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("code") == 0) {
                String strOptString = jSONObject.optString("hash");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("regionUrl");
                    if (jSONObjectOptJSONObject2 != null) {
                        com.ot.pubsub.g.l.a().a(jSONObjectOptJSONObject2);
                    }
                    t.f(jSONObjectOptJSONObject.toString());
                    t.h(strOptString);
                }
                t.d(System.currentTimeMillis() + v.f901b + ((long) new Random().nextInt(ad.f2510b)));
            }
        } catch (JSONException e2) {
            com.ot.pubsub.util.j.a(f398b, "saveCommonCloudData: " + e2.toString());
        }
    }
}
