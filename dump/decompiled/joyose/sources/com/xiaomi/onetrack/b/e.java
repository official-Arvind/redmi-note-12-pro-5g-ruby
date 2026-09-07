package com.xiaomi.onetrack.b;

import android.text.TextUtils;
import com.ot.pubsub.util.v;
import com.xiaomi.onetrack.BuildConfig;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.onetrack.util.ad;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.r;
import com.xiaomi.onetrack.util.y;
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
    public static final String f2177a = "l";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2178b = "CommonConfigUpdater";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2179c = "t";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2180d = "levels";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2181e = "Android";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<Integer, Integer> f2182f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f2183g = 172800000;

    public static void a() {
        com.xiaomi.onetrack.util.i.a(new f());
    }

    public static void b() {
        if (e()) {
            f();
        } else {
            q.a(f2178b, "CommonConfigUpdater Does not meet prerequisites for request");
        }
    }

    public static Map<Integer, Integer> c() {
        try {
            if (!f2182f.isEmpty()) {
                return f2182f;
            }
            String strL = ab.l();
            if (!TextUtils.isEmpty(strL)) {
                JSONArray jSONArrayOptJSONArray = new JSONObject(strL).optJSONArray(f2180d);
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i2);
                    int iOptInt = jSONObject.optInt("l");
                    int iOptInt2 = jSONObject.optInt(f2179c);
                    if (iOptInt > 0 && iOptInt2 > 0) {
                        f2182f.put(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                    }
                }
            }
            return f2182f.isEmpty() ? g() : f2182f;
        } catch (Exception e2) {
            q.a(f2178b, "getLevelIntervalConfig: " + e2.toString());
        }
    }

    private static boolean e() {
        if (!com.xiaomi.onetrack.g.c.a()) {
            q.b(f2178b, "net is not connected!");
            return false;
        }
        if (TextUtils.isEmpty(ab.l())) {
            return true;
        }
        long j2 = ab.j();
        return j2 < System.currentTimeMillis() || j2 - System.currentTimeMillis() > f2183g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        if (r.a(f2178b)) {
            return;
        }
        HashMap map = new HashMap();
        try {
            if (OneTrack.getGlobalBasicModeEnable() != 2) {
                String strA = com.xiaomi.onetrack.util.oaid.a.a().a(com.xiaomi.onetrack.f.a.b());
                if (aa.b(strA)) {
                    strA = com.xiaomi.onetrack.d.d.c(strA);
                }
                map.put("oa", strA);
            }
            map.put("ov", r.e());
            map.put("ob", r.d());
            map.put("ii", r.k() ? "1" : "0");
            map.put("sv", BuildConfig.SDK_VERSION);
            map.put("appVer", com.xiaomi.onetrack.f.a.c());
            map.put("av", r.g());
            map.put("ml", DeviceUtil.b());
            map.put("re", r.l());
            map.put("platform", f2181e);
            String strD = y.a().d();
            String strB = com.xiaomi.onetrack.g.b.b(strD, map, true);
            q.a(f2178b, "url:" + strD + " response:" + strB);
            a(strB);
        } catch (IOException e2) {
            q.a(f2178b, "requestCloudData: " + e2.toString());
        }
    }

    private static HashMap<Integer, Integer> g() {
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
                        y.a().a(jSONObjectOptJSONObject2);
                    }
                    ab.d(jSONObjectOptJSONObject.toString());
                    ab.c(strOptString);
                }
                ab.j(System.currentTimeMillis() + v.f901b + ((long) new Random().nextInt(ad.f2510b)));
            }
        } catch (JSONException e2) {
            q.a(f2178b, "saveCommonCloudData: " + e2.toString());
        }
    }
}
