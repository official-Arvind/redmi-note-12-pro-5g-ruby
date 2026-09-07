package com.ot.pubsub.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ot.pubsub.BuildConfig;
import com.ot.pubsub.util.DeviceUtil;
import com.ot.pubsub.util.t;
import com.ot.pubsub.util.v;
import com.xiaomi.onetrack.util.ad;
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
    public static final String f364a = "disable_log";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f365b = "event";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f366c = "events";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f367d = "level";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f368e = "sample";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f369f = "needIds";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f370g = "bannedParams";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f371h = "version";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f372i = "AppConfigUpdater";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f373j = 172800000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f374k = "hash";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f375l = "appId";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f376m = "apps";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f377n = "type";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f378o = "status";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f379p = "deleted";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f380q = "Android";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f382s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f383t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f384u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f385v = 100;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f387x = 1800000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f389z = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static AtomicBoolean f381r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static ConcurrentHashMap<String, Long> f386w = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static b f388y = new b(Looper.getMainLooper(), null);
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    private static String C = "";

    /* JADX INFO: renamed from: com.ot.pubsub.b.a$a, reason: collision with other inner class name */
    private static class C0000a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f390a = new a(null);

        private C0000a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends Handler {
        /* synthetic */ b(Looper looper, com.ot.pubsub.b.b bVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.ot.pubsub.util.j.a(a.f372i, "ScheduleCloudHandler.handleMessage, msg.what=" + message.what);
            if (message.what == 0) {
                Object obj = message.obj;
                if (obj == null) {
                    com.ot.pubsub.util.j.a(a.f372i, "ScheduleCloudHandler.handleMessage, msg.obj is null");
                    return;
                }
                try {
                    String str = (String) obj;
                    com.ot.pubsub.util.j.a(a.f372i, "ScheduleCloudHandler.handleMessage, appId: " + str);
                    com.ot.pubsub.util.e.a(new d(this, str));
                } catch (Exception e2) {
                    com.ot.pubsub.util.j.b(a.f372i, "handleMessage error: " + e2.getMessage());
                }
            }
        }

        private b(Looper looper) {
            super(looper);
        }
    }

    /* synthetic */ a(com.ot.pubsub.b.b bVar) {
        this();
    }

    private static void d(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            f386w.put(list.get(i2), Long.valueOf(System.currentTimeMillis() + f387x));
        }
    }

    private static boolean f(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = B;
        return concurrentHashMap != null && concurrentHashMap.containsKey(str) && B.get(str).booleanValue();
    }

    private boolean g(String str) {
        if (!com.ot.pubsub.util.k.a()) {
            com.ot.pubsub.util.j.a(f372i, "net is not connected!");
            return false;
        }
        l lVarF = h.a().f(str);
        if (lVarF == null) {
            return true;
        }
        long j2 = lVarF.f428c;
        return j2 < System.currentTimeMillis() || j2 - System.currentTimeMillis() > f373j || f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str) {
        Long l2 = f386w.get(str);
        return l2 == null || l2.longValue() - System.currentTimeMillis() < 0 || l2.longValue() - System.currentTimeMillis() > f387x;
    }

    private a() {
        String strL = t.l();
        if (!TextUtils.isEmpty(strL)) {
            C = strL;
            return;
        }
        String strI = com.ot.pubsub.util.l.i();
        if (TextUtils.isEmpty(strI)) {
            return;
        }
        C = strI;
        t.i(strI);
    }

    public static a a() {
        return C0000a.f390a;
    }

    public void b(String str) {
        com.ot.pubsub.util.e.a(new com.ot.pubsub.b.b(this, str));
    }

    public void c(String str) {
        if (!g(str)) {
            com.ot.pubsub.util.j.a(f372i, "AppConfigUpdater Does not meet prerequisites for request");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<String> list) {
        com.ot.pubsub.util.j.a(f372i, "pullCloudData start, appIds: " + list.toString());
        if (com.ot.pubsub.util.l.c(f372i)) {
            return;
        }
        if (f381r.compareAndSet(false, true)) {
            HashMap map = new HashMap();
            try {
                try {
                    String strI = com.ot.pubsub.util.l.i();
                    if (!TextUtils.isEmpty(strI)) {
                        C = strI;
                        t.i(strI);
                    }
                    map.put("ov", com.ot.pubsub.util.l.d());
                    map.put("ob", com.ot.pubsub.util.l.c());
                    map.put("ii", com.ot.pubsub.util.l.h() ? "1" : "0");
                    map.put("sv", BuildConfig.SDK_VERSION);
                    map.put("appVer", com.ot.pubsub.util.b.c());
                    map.put("av", com.ot.pubsub.util.l.e());
                    map.put("ml", DeviceUtil.a());
                    map.put("re", strI);
                    map.put("ail", c(list));
                    map.put("sender", com.ot.pubsub.util.b.e());
                    map.put("platform", f380q);
                    map.put("supTip", "1");
                    String strE = com.ot.pubsub.g.l.a().e();
                    com.ot.pubsub.util.j.a(f372i, "pullData:" + strE);
                    String strA = com.ot.pubsub.i.a.b.a(strE, (Map<String, String>) map, true);
                    com.ot.pubsub.util.j.a(f372i, "response:" + strA);
                    a(strA, list);
                } catch (Exception e2) {
                    com.ot.pubsub.util.j.b(f372i, "pullCloudData error: " + e2.getMessage());
                }
            } finally {
                f381r.set(false);
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        B.put(str, Boolean.FALSE);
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

    public static void a(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("code") == 0) {
                d(list);
                a(jSONObject.optJSONObject("data").optJSONArray(f376m), list);
            }
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f372i, "saveAppCloudData: " + e2.toString());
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
        com.ot.pubsub.util.j.a(f372i, "updateDataToDb start");
        long jCurrentTimeMillis = System.currentTimeMillis() + v.f901b + ((long) new Random().nextInt(ad.f2510b));
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject == null ? "" : jSONObjectOptJSONObject.optString("appId");
                com.ot.pubsub.util.j.a(f372i, "appId: " + strOptString);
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
        com.ot.pubsub.util.j.a(f372i, "local version: " + iE + ", server version: " + iOptInt);
        if (iE > 0 && iOptInt <= iE && !f(str)) {
            a(jSONObject, j2);
            return;
        }
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("type") : -1;
        com.ot.pubsub.util.j.a(f372i, "type: " + iOptInt2);
        if (iOptInt2 == 0 || iOptInt2 == 1 || f(str)) {
            a(jSONObject, j2, iOptInt);
        } else if (iOptInt2 == 2) {
            b(jSONObject, j2);
        } else {
            com.ot.pubsub.util.j.a(f372i, "handleData do nothing!");
        }
    }

    private static void b(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null && jSONObject.has("events")) {
            l lVar = new l();
            lVar.f429d = jSONObject.optString("hash");
            String strOptString = jSONObject.optString("appId");
            lVar.f426a = strOptString;
            lVar.f427b = b(jSONObject);
            lVar.f428c = j2;
            lVar.f430e = a(strOptString, jSONObject);
            arrayList.add(lVar);
        } else {
            com.ot.pubsub.util.j.a(f372i, "handleIncrementalUpdate config is not change!");
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            com.ot.pubsub.util.j.a(f372i, "handleIncrementalUpdate no configuration can be updated!");
        }
    }

    private static void a(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.f426a = jSONObject.optString("appId");
            lVar.f428c = j2;
            arrayList.add(lVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            com.ot.pubsub.util.j.a(f372i, "updateMinVersionData no timestamp can be updated!");
        }
    }

    private static int b(JSONObject jSONObject) {
        try {
            int iOptInt = jSONObject.optInt("sample", f385v);
            return (iOptInt < 0 || iOptInt > f385v) ? f385v : iOptInt;
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f372i, "getCommonSample Exception:" + e2.getMessage());
            return f385v;
        }
    }

    private static void a(JSONObject jSONObject, long j2, int i2) throws JSONException {
        l lVarF;
        JSONObject jSONObject2;
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.f429d = jSONObject.optString("hash");
            lVar.f426a = jSONObject.optString("appId");
            lVar.f427b = b(jSONObject);
            lVar.f428c = j2;
            if (!jSONObject.has("events") && (lVarF = h.a().f(lVar.f426a)) != null && (jSONObject2 = lVarF.f430e) != null && jSONObject2.optJSONArray("events") != null) {
                jSONObject.put("events", lVarF.f430e.optJSONArray("events"));
            }
            lVar.f430e = jSONObject;
            arrayList.add(lVar);
        }
        if (!arrayList.isEmpty()) {
            h.a().a(arrayList);
        } else {
            com.ot.pubsub.util.j.a(f372i, "handleFullOrNoNewData no configuration can be updated!");
        }
    }

    private static JSONObject a(String str, JSONObject jSONObject) {
        try {
            l lVarF = h.a().f(str);
            jSONObject.put("events", a(lVarF != null ? lVarF.f430e.optJSONArray("events") : null, jSONObject.optJSONArray("events")));
            return jSONObject;
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f372i, "mergeConfig: " + e2.toString());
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
                if (!jSONObjectOptJSONObject.has("status") || (jSONObjectOptJSONObject.has("status") && !TextUtils.equals(jSONObjectOptJSONObject.optString("status"), f379p))) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    jSONArray.put(jSONObjectOptJSONObject);
                }
                i2++;
            } catch (Exception e2) {
                com.ot.pubsub.util.j.b(f372i, "mergeEventsElement error:" + e2.toString());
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
            com.ot.pubsub.util.j.b(f372i, "handleInvalidAppIds error:" + e2.toString());
        }
    }

    private static void a(List<String> list, long j2) {
        try {
            ArrayList<l> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < list.size(); i2++) {
                l lVar = new l();
                lVar.f426a = list.get(i2);
                lVar.f427b = 100L;
                lVar.f428c = j2;
                arrayList.add(lVar);
            }
            h.a().a(arrayList);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f372i, "handleError" + e2.toString());
        }
    }

    public void a(JSONObject jSONObject) {
        com.ot.pubsub.util.e.a(new c(this, jSONObject));
    }
}
