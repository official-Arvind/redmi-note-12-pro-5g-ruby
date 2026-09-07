package com.xiaomi.onetrack.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2144a = "disable_log";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2145b = "event";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2146c = "events";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f2147d = "level";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2148e = "sample";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f2149f = "needIds";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f2150g = "bannedParams";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f2151h = "version";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2152i = "AppConfigUpdater";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f2153j = 172800000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2154k = "hash";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2155l = "appId";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f2156m = "apps";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f2157n = "type";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f2158o = "status";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f2159p = "deleted";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f2160q = "Android";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f2162s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f2163t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f2164u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f2165v = 100;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f2167x = 1800000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f2169z = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static AtomicBoolean f2161r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static ConcurrentHashMap<String, Long> f2166w = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static b f2168y = new b(Looper.getMainLooper(), null);
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    private static String C = "";

    /* JADX INFO: renamed from: com.xiaomi.onetrack.b.a$a, reason: collision with other inner class name */
    private static class C0016a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f2170a = new a(null);

        private C0016a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends Handler {
        /* synthetic */ b(Looper looper, com.xiaomi.onetrack.b.b bVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            q.a(a.f2152i, "ScheduleCloudHandler.handleMessage, msg.what=" + message.what);
            if (message.what == 0) {
                Object obj = message.obj;
                if (obj == null) {
                    q.a(a.f2152i, "ScheduleCloudHandler.handleMessage, msg.obj is null");
                    return;
                }
                try {
                    String str = (String) obj;
                    q.a(a.f2152i, "ScheduleCloudHandler.handleMessage, appId: " + str);
                    com.xiaomi.onetrack.util.i.a(new d(this, str));
                } catch (Exception e2) {
                    q.b(a.f2152i, "handleMessage error: " + e2.getMessage());
                }
            }
        }

        private b(Looper looper) {
            super(looper);
        }
    }

    /* synthetic */ a(com.xiaomi.onetrack.b.b bVar) {
        this();
    }

    private static void d(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            f2166w.put(list.get(i2), Long.valueOf(System.currentTimeMillis() + f2167x));
        }
    }

    private static boolean f(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = B;
        return concurrentHashMap != null && concurrentHashMap.containsKey(str) && B.get(str).booleanValue();
    }

    private boolean g(String str) {
        if (!com.xiaomi.onetrack.g.c.a()) {
            q.a(f2152i, "net is not connected!");
            return false;
        }
        l lVarF = h.a().f(str);
        if (lVarF == null) {
            return true;
        }
        long j2 = lVarF.f2208c;
        return j2 < System.currentTimeMillis() || j2 - System.currentTimeMillis() > f2153j || f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str) {
        Long l2 = f2166w.get(str);
        return l2 == null || l2.longValue() - System.currentTimeMillis() < 0 || l2.longValue() - System.currentTimeMillis() > f2167x;
    }

    private a() {
        String strC = ab.C();
        if (!TextUtils.isEmpty(strC)) {
            C = strC;
            return;
        }
        String strL = r.l();
        if (TextUtils.isEmpty(strL)) {
            return;
        }
        C = strL;
        ab.l(strL);
    }

    public static a a() {
        return C0016a.f2170a;
    }

    public void b(String str) {
        com.xiaomi.onetrack.util.i.a(new com.xiaomi.onetrack.b.b(this, str));
    }

    public void c(String str) {
        if (!g(str)) {
            q.a(f2152i, "AppConfigUpdater Does not meet prerequisites for request");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<String> list) {
        q.a(f2152i, "pullCloudData start, appIds: " + list.toString());
        if (r.a(f2152i)) {
            return;
        }
        if (f2161r.compareAndSet(false, true)) {
            HashMap map = new HashMap();
            try {
                try {
                    String strL = r.l();
                    if (!TextUtils.isEmpty(strL)) {
                        C = strL;
                        ab.l(strL);
                    }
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
                    map.put("re", strL);
                    map.put("ail", c(list));
                    map.put("sender", com.xiaomi.onetrack.f.a.e());
                    map.put("platform", f2160q);
                    map.put("supTip", "1");
                    String strC = y.a().c();
                    q.a(f2152i, "pullData:" + strC);
                    String strB = com.xiaomi.onetrack.g.b.b(strC, map, true);
                    q.a(f2152i, "response:" + strB);
                    a(strB, list);
                } catch (Exception e2) {
                    q.b(f2152i, "pullCloudData error: " + e2.getMessage());
                }
            } finally {
                f2161r.set(false);
            }
        }
    }

    public void a(String str) {
        B.put(str, Boolean.FALSE);
    }

    public static void a(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("code") == 0) {
                d(list);
                a(jSONObject.optJSONObject("data").optJSONArray(f2156m), list);
            }
        } catch (Exception e2) {
            q.a(f2152i, "saveAppCloudData: " + e2.toString());
        }
    }

    public void d(String str) {
        if (TextUtils.isEmpty(C) || TextUtils.isEmpty(str) || TextUtils.equals(C, str)) {
            return;
        }
        Iterator<Map.Entry<String, Boolean>> it = B.entrySet().iterator();
        while (it.hasNext()) {
            it.next().setValue(Boolean.TRUE);
        }
    }

    private static String c(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = list.get(i2);
                jSONObject.put("appId", str);
                if (f(str)) {
                    jSONObject.put("hash", "");
                } else {
                    jSONObject.put("hash", h.a().d(str));
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray.toString();
    }

    private static void a(JSONArray jSONArray, List<String> list) throws JSONException {
        q.a(f2152i, "updateDataToDb start");
        long jCurrentTimeMillis = System.currentTimeMillis() + v.f901b + ((long) new Random().nextInt(ad.f2510b));
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                q.a(f2152i, "appId: " + strOptString);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(strOptString);
                    a(strOptString, jSONObjectOptJSONObject, jCurrentTimeMillis);
                }
            }
            a(list, jCurrentTimeMillis, arrayList);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                B.put(it.next(), Boolean.FALSE);
            }
            return;
        }
        a(list, jCurrentTimeMillis);
    }

    private static void a(String str, JSONObject jSONObject, long j2) throws JSONException {
        int iOptInt = jSONObject == null ? 0 : jSONObject.optInt("version");
        int iE = h.a().e(str);
        q.a(f2152i, "local version: " + iE + ", server version: " + iOptInt);
        if (iE > 0 && iOptInt < iE && !f(str)) {
            a(jSONObject, j2);
            return;
        }
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("type") : -1;
        q.a(f2152i, "type: " + iOptInt2);
        if (iOptInt2 == 0 || iOptInt2 == 1 || f(str)) {
            a(jSONObject, j2, iOptInt);
        } else if (iOptInt2 == 2) {
            b(jSONObject, j2);
        } else {
            q.a(f2152i, "handleData do nothing!");
        }
    }

    private static void b(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null && jSONObject.has("events")) {
            l lVar = new l();
            lVar.f2209d = jSONObject.optString("hash");
            String strOptString = jSONObject.optString("appId");
            lVar.f2206a = strOptString;
            lVar.f2207b = b(jSONObject);
            lVar.f2208c = j2;
            lVar.f2210e = a(strOptString, jSONObject);
            arrayList.add(lVar);
        } else {
            q.a(f2152i, "handleIncrementalUpdate config is not change!");
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            q.a(f2152i, "handleIncrementalUpdate no configuration can be updated!");
        }
    }

    private static void a(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.f2206a = jSONObject.optString("appId");
            lVar.f2208c = j2;
            arrayList.add(lVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            q.a(f2152i, "updateMinVersionData no timestamp can be updated!");
        }
    }

    private static void a(JSONObject jSONObject, long j2, int i2) throws JSONException {
        l lVarF;
        JSONObject jSONObject2;
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.f2209d = jSONObject.optString("hash");
            lVar.f2206a = jSONObject.optString("appId");
            lVar.f2207b = b(jSONObject);
            lVar.f2208c = j2;
            if (!jSONObject.has("events") && (lVarF = h.a().f(lVar.f2206a)) != null && (jSONObject2 = lVarF.f2210e) != null && jSONObject2.optJSONArray("events") != null) {
                jSONObject.put("events", lVarF.f2210e.optJSONArray("events"));
            }
            lVar.f2210e = jSONObject;
            arrayList.add(lVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            q.a(f2152i, "handleFullOrNoNewData no configuration can be updated!");
        }
    }

    private static int b(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("sample", f2165v);
            return (iOptInt < 0 || iOptInt > f2165v) ? f2165v : iOptInt;
        } catch (Exception e2) {
            q.a(f2152i, "getCommonSample Exception:" + e2.getMessage());
            return f2165v;
        }
    }

    private static JSONObject a(String str, JSONObject jSONObject) {
        try {
            l lVarF = h.a().f(str);
            jSONObject.put("events", a(lVarF != null ? lVarF.f2210e.optJSONArray("events") : null, jSONObject.optJSONArray("events")));
            return jSONObject;
        } catch (Exception e2) {
            q.b(f2152i, "mergeConfig: " + e2.toString());
            return null;
        }
    }

    private static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        int i2 = 0;
        while (jSONArray2 != null) {
            try {
                if (i2 >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject.optString("event");
                for (int i3 = 0; jSONArray != null && i3 < jSONArray.length(); i3++) {
                    if (TextUtils.equals(strOptString, jSONArray.optJSONObject(i3).optString("event"))) {
                        jSONArray.remove(i3);
                        break;
                    }
                }
                if (!jSONObjectOptJSONObject.has("status") || (jSONObjectOptJSONObject.has("status") && !TextUtils.equals(jSONObjectOptJSONObject.optString("status"), f2159p))) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    jSONArray.put(jSONObjectOptJSONObject);
                }
                i2++;
            } catch (Exception e2) {
                q.b(f2152i, "mergeEventsElement error:" + e2.toString());
            }
        }
        return jSONArray;
    }

    private static void a(List<String> list, long j2, List<String> list2) {
        try {
            if (list.size() != list2.size()) {
                list.removeAll(list2);
                a(list, j2);
            }
        } catch (Exception e2) {
            q.b(f2152i, "handleInvalidAppIds error:" + e2.toString());
        }
    }

    private static void a(List<String> list, long j2) {
        try {
            ArrayList<l> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < list.size(); i2++) {
                l lVar = new l();
                lVar.f2206a = list.get(i2);
                lVar.f2207b = 100L;
                lVar.f2208c = j2;
                arrayList.add(lVar);
            }
            h.a().a(arrayList);
        } catch (Exception e2) {
            q.b(f2152i, "handleError" + e2.toString());
        }
    }

    public void a(JSONObject jSONObject) {
        com.xiaomi.onetrack.util.i.a(new c(this, jSONObject));
    }
}
