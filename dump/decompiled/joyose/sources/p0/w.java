package p0;

import android.content.Context;
import android.os.SystemClock;
import c0.b0;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f3835a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3836b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f3837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f3838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f3841g;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3842a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3843b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3844c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3845d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3846e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f3847f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f3848g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3849h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3850i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f3851j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f3852k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f3853l = 1;

        a() {
        }

        public void a() {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (int i2 : w.this.f3841g) {
                    jSONArray.put(i2);
                }
                jSONObject.put("pids", jSONArray);
                jSONObject.put("main_version", this.f3842a);
                jSONObject.put("deputy_version", this.f3843b);
                jSONObject.put("address", this.f3845d);
                jSONObject.put("scene_id", this.f3844c);
                jSONObject.put("record", this.f3846e);
                jSONObject.put("pic_quality", this.f3847f);
                jSONObject.put("fps_level", this.f3848g);
                jSONObject.put("fps", this.f3849h);
                jSONObject.put("drop", this.f3850i);
                jSONObject.put("players", this.f3851j);
                jSONObject.put("net_delay", this.f3852k);
                jSONObject.put("alive", this.f3853l);
                com.xiaomi.joyose.utils.x.u(w.this.f3837c, "game_monitor_record", w.this.f3839e, jSONObject.toString());
            } catch (JSONException e2) {
                v0.b.c("SmartPhoneTag_MonitorDataContainer", "clearGameInfo JSONException : " + e2.getMessage());
            }
            this.f3842a = "";
            this.f3843b = "";
            this.f3844c = -1;
            this.f3845d = "";
            this.f3846e = -1;
            this.f3850i = -1;
            this.f3847f = -1;
            this.f3848g = -1;
            this.f3849h = -1;
            this.f3851j = 1;
            this.f3852k = -1;
            this.f3853l = 1;
        }

        public Object b(String str) {
            str.hashCode();
            switch (str) {
                case "1":
                    return this.f3842a;
                case "2":
                    return this.f3843b;
                case "7":
                    return Integer.valueOf(this.f3848g);
                case "8":
                case "9":
                case "10":
                    return Integer.valueOf(this.f3847f);
                case "11":
                    return Integer.valueOf(this.f3851j);
                case "12":
                    return Integer.valueOf(this.f3852k);
                case "13":
                    return Integer.valueOf(this.f3846e);
                case "15":
                    return this.f3845d;
                case "16":
                    return Integer.valueOf(this.f3853l);
                case "fps":
                    return Integer.valueOf(this.f3849h);
                case "sceneId":
                    return Integer.valueOf(this.f3844c);
                default:
                    return null;
            }
        }

        public JSONArray c() {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.f3842a).put(this.f3843b);
            v0.b.a("SmartPhoneTag_MonitorDataContainer", "getGameInfoHeader : " + jSONArray.toString());
            return jSONArray;
        }

        public void d(JSONObject jSONObject) {
            try {
                if (w.this.f3838d == null || w.this.f3838d.contains("gPic")) {
                    jSONObject.put("gPic", this.f3847f);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gFlvl")) {
                    jSONObject.put("gFlvl", this.f3848g);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gFps")) {
                    jSONObject.put("gFps", this.f3849h);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gDrop")) {
                    jSONObject.put("gDrop", this.f3850i);
                    this.f3850i = -1;
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gPlayer")) {
                    jSONObject.put("gPlayer", this.f3851j);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gDelay")) {
                    jSONObject.put("gDelay", this.f3852k);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gAlive")) {
                    jSONObject.put("gAlive", this.f3853l);
                }
                if (w.this.f3838d == null || w.this.f3838d.contains("gRcd")) {
                    jSONObject.put("gRcd", this.f3846e);
                }
            } catch (JSONException e2) {
                v0.b.c("SmartPhoneTag_MonitorDataContainer", "getGameInfoFrame e : " + e2.getMessage());
            }
        }

        public void e() {
        }

        public void f() {
            String strI;
            String str;
            JSONArray jSONArray;
            if (!com.xiaomi.joyose.utils.x.k(w.this.f3837c, "game_monitor_record", w.this.f3839e) || (strI = com.xiaomi.joyose.utils.x.i(w.this.f3837c, "game_monitor_record", w.this.f3839e, null)) == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strI);
                boolean z2 = true;
                if (jSONObject.has("pids")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("pids");
                    int i2 = 0;
                    while (true) {
                        boolean z3 = z2;
                        if (i2 >= jSONArray2.length()) {
                            break;
                        }
                        int i3 = 0;
                        while (true) {
                            if (i3 >= w.this.f3841g.length) {
                                jSONArray = jSONArray2;
                                z2 = z3;
                                break;
                            }
                            jSONArray = jSONArray2;
                            if (jSONArray2.getInt(i2) == w.this.f3841g[i3]) {
                                z2 = false;
                                break;
                            } else {
                                i3++;
                                jSONArray2 = jSONArray;
                            }
                        }
                        i2++;
                        jSONArray2 = jSONArray;
                    }
                }
                if (z2) {
                    return;
                }
                if (jSONObject.has("main_version")) {
                    this.f3842a = jSONObject.getString("main_version");
                }
                if (jSONObject.has("deputy_version")) {
                    this.f3843b = jSONObject.getString("deputy_version");
                }
                if (jSONObject.has("address")) {
                    this.f3845d = jSONObject.getString("address");
                }
                if (jSONObject.has("scene_id")) {
                    this.f3844c = jSONObject.getInt("scene_id");
                }
                if (jSONObject.has("record")) {
                    this.f3846e = jSONObject.getInt("record");
                }
                if (jSONObject.has("pic_quality")) {
                    this.f3847f = jSONObject.getInt("pic_quality");
                }
                if (jSONObject.has("fps_level")) {
                    this.f3848g = jSONObject.getInt("fps_level");
                }
                if (jSONObject.has("fps")) {
                    this.f3849h = jSONObject.getInt("fps");
                }
                if (jSONObject.has("drop")) {
                    this.f3850i = jSONObject.getInt("drop");
                }
                if (jSONObject.has("players")) {
                    this.f3851j = jSONObject.getInt("players");
                }
                if (jSONObject.has("net_delay")) {
                    this.f3852k = jSONObject.getInt("net_delay");
                }
                if (jSONObject.has("alive")) {
                    this.f3853l = jSONObject.getInt("alive");
                }
                str = "SmartPhoneTag_MonitorDataContainer";
                try {
                    v0.b.a(str, "Recovery Game Record : " + jSONObject.toString());
                    return;
                } catch (JSONException e2) {
                    e = e2;
                }
            } catch (JSONException e3) {
                e = e3;
                str = "SmartPhoneTag_MonitorDataContainer";
            }
            v0.b.c(str, "onGamePrepare JSONException : " + e.getMessage());
        }

        public void g(String str, Object obj) {
            str.hashCode();
            switch (str) {
                case "1":
                    this.f3842a = (String) obj;
                    break;
                case "2":
                    this.f3843b = (String) obj;
                    break;
                case "6":
                    this.f3850i = ((Integer) obj).intValue();
                    break;
                case "7":
                    this.f3848g = ((Integer) obj).intValue();
                    break;
                case "8":
                case "9":
                case "10":
                    this.f3847f = ((Integer) obj).intValue();
                    break;
                case "11":
                    this.f3851j = ((Integer) obj).intValue();
                    break;
                case "12":
                    this.f3852k = ((Integer) obj).intValue();
                    break;
                case "13":
                    this.f3846e = ((Integer) obj).intValue();
                    break;
                case "15":
                    this.f3845d = (String) obj;
                    break;
                case "16":
                    this.f3853l = ((Integer) obj).intValue();
                    break;
                case "fps":
                    this.f3849h = ((Integer) obj).intValue();
                    break;
                case "sceneId":
                    this.f3844c = ((Integer) obj).intValue();
                    break;
            }
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3856b;

        b() {
        }

        public void a() {
            q0.d.a();
            q0.e.a();
            q0.i.a();
            q0.h.b();
            q0.b.b();
            q0.f.a();
            q0.g.a();
        }

        public JSONArray b() throws Throwable {
            JSONArray jSONArray = new JSONArray();
            q0.d.c(jSONArray);
            q0.f.e(jSONArray);
            q0.g.b(jSONArray);
            jSONArray.put(this.f3855a).put(this.f3856b);
            v0.b.a("SmartPhoneTag_MonitorDataContainer", "getPlatformInfoHeader : " + jSONArray.toString());
            return jSONArray;
        }

        public void c(JSONObject jSONObject) throws Throwable {
            long jCurrentTimeMillis = v0.b.e() ? System.currentTimeMillis() : 0L;
            v0.b.a("SmartPhoneTag_MonitorDataContainer", "=========================================");
            if (w.this.f3838d == null || w.this.f3838d.contains("pCpu")) {
                q0.d.e(jSONObject);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pGpu")) {
                q0.e.d(jSONObject);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pThermal")) {
                q0.i.d(jSONObject);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pSurface")) {
                q0.h.n(jSONObject);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pBattery")) {
                q0.b.g(jSONObject);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pMemory")) {
                q0.f.f(jSONObject, w.this.f3837c, w.this.f3841g);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pNetwork")) {
                q0.g.c(jSONObject, w.this.f3837c, w.this.f3840f);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pBoost")) {
                q0.c.a(jSONObject);
            }
            v0.b.a("SmartPhoneTag_MonitorDataContainer", "=========================================");
            if (v0.b.e()) {
                v0.b.a("SmartPhoneTag_MonitorDataContainer", "getPlatformMonitorInfo Cost : " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }

        public void d() {
            if (w.this.f3838d == null || w.this.f3838d.contains("pNetwork")) {
                q0.g.g(w.this.f3837c);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pSurface")) {
                q0.h.t(w.this.f3837c);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pBattery")) {
                q0.b.j(w.this.f3837c);
            }
        }

        public void e() throws Throwable {
            this.f3856b = b0.r2(w.this.f3837c).j1();
            this.f3855a = SystemClock.elapsedRealtime() / 1000;
            if (w.this.f3838d == null || w.this.f3838d.contains("pCpu")) {
                q0.d.i(w.this.f3841g);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pSurface")) {
                q0.h.r(w.this.f3837c);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pBattery")) {
                q0.b.i(w.this.f3837c);
            }
            if (w.this.f3838d == null || w.this.f3838d.contains("pBoost")) {
                q0.c.c(w.this.f3837c);
            }
        }
    }

    public w(Context context) {
        this.f3837c = context;
    }

    public void f() {
        this.f3835a.a();
        this.f3836b.a();
    }

    public Object g(String str) {
        return this.f3835a.b(str);
    }

    public JSONObject h() throws Throwable {
        JSONObject jSONObject = new JSONObject();
        try {
            this.f3835a.d(jSONObject);
            this.f3836b.c(jSONObject);
            return jSONObject;
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MonitorDataContainer", "getCurrentMonitorInfo e : " + e2.getMessage());
            return new JSONObject();
        }
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ghead", this.f3835a.c());
            jSONObject.put("phead", this.f3836b.b());
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MonitorDataContainer", "getInfoHeader e : " + e2.getMessage());
        }
        return jSONObject;
    }

    public void j() {
        this.f3835a.e();
        this.f3836b.d();
    }

    public void k(String str, int i2, int[] iArr) throws Throwable {
        this.f3839e = str;
        this.f3840f = i2;
        this.f3841g = iArr;
        this.f3835a.f();
        this.f3836b.e();
    }

    public void l(List<String> list) {
        this.f3838d = list;
    }

    public void m(String str, Object obj) {
        v0.b.a("SmartPhoneTag_MonitorDataContainer", "updateCurrentGameInfo key : " + str + ", value : " + obj);
        this.f3835a.g(str, obj);
    }
}
