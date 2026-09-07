package k0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f3110x = "b";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static b f3111y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Object f3112z = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3113a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3114b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f3115c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3116d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3117e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3118f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3119g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3120h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3121i = 20;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3122j = 30;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3123k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f3124l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3125m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f3126n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3127o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3128p = 460;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3129q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3130r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3131s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3132t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3133u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3134v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3135w = -1;

    private b() {
    }

    public static b c() {
        if (f3111y == null) {
            synchronized (f3112z) {
                if (f3111y == null) {
                    f3111y = new b();
                }
            }
        }
        return f3111y;
    }

    public Map<String, String> a() {
        return this.f3115c;
    }

    public boolean b() {
        return this.f3113a;
    }

    public int d() {
        return this.f3116d;
    }

    public int e() {
        return this.f3117e;
    }

    public int f() {
        return this.f3121i;
    }

    public int g() {
        return this.f3119g;
    }

    public int h() {
        return this.f3123k;
    }

    public int i() {
        return this.f3118f;
    }

    public String j() {
        return this.f3124l;
    }

    public int k() {
        return this.f3122j;
    }

    public boolean l() {
        return this.f3114b;
    }

    public boolean m() {
        return this.f3120h;
    }

    public void n(JSONObject jSONObject) {
        v0.b.a(f3110x, "updateBoosterConfig: " + jSONObject);
        if (jSONObject == null) {
            return;
        }
        this.f3114b = jSONObject.optBoolean("debug_log_always_on", false);
        if (jSONObject.has("debug_log_custom_nodes")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("debug_log_custom_nodes");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject2.getString(next);
                    this.f3115c.put(next, string);
                    v0.b.a(f3110x, "custom node: " + next + "-" + string);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        this.f3120h = jSONObject.optBoolean("L3_jank_debug_log_enable", false);
        this.f3121i = jSONObject.optInt("L3_threshold_jank_percent", 20);
        this.f3122j = jSONObject.optInt("trace_rest_time_by_second", 30);
        this.f3123k = jSONObject.optInt("max_trace_file_num_per_game", -1);
        this.f3124l = jSONObject.optString("trace_events", "");
        if (!this.f3120h || this.f3123k <= 0) {
            g.l();
        } else {
            g.j();
        }
    }

    public void o(String str) {
        v0.b.a(f3110x, "updateCommonConfig: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f3113a = jSONObject.optBoolean("debug_log_switch", false);
            this.f3116d = jSONObject.optInt("L1_threshold_jank_percent", 10);
            this.f3117e = jSONObject.optInt("L2_threshold_jank_percent", 20);
            this.f3118f = jSONObject.optInt("top_process_num", 10);
            this.f3119g = jSONObject.optInt("log_keep_days", 2);
            this.f3125m = jSONObject.optBoolean("enable_abnormal_analyze", false);
            this.f3126n = jSONObject.optBoolean("is_calculate_fps", false);
            this.f3127o = jSONObject.optInt("fps_jank_threshold", 5);
            this.f3128p = jSONObject.optInt("netdelay_threshold", 460);
            this.f3129q = jSONObject.optInt("netdelay_trace_time", 1);
            this.f3130r = jSONObject.optInt("low_battery_threshold_tgame", -1);
            this.f3131s = jSONObject.optInt("avg_current_threshold_def", -1);
            this.f3132t = jSONObject.optInt("avg_current_threshold_sgame", -1);
            this.f3133u = jSONObject.optInt("avg_current_threshold_pub", -1);
            this.f3134v = jSONObject.optInt("cpu_load_threshold", -1);
            this.f3135w = jSONObject.optInt("gpu_load_threshold", -1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
