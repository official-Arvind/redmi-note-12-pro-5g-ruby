package t0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4129b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4130c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4131d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4132e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4133f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4134g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4135h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4136i = false;

    public b(JSONObject jSONObject) {
        this.f4128a = null;
        try {
            this.f4128a = jSONObject.getString("game");
            h(jSONObject);
        } catch (JSONException unused) {
            i();
        }
    }

    private void h(JSONObject jSONObject) {
        this.f4130c = jSONObject.getInt("initial_fps");
        this.f4131d = jSONObject.getInt("sustainable_fps");
        this.f4132e = jSONObject.getInt("control_temp");
        this.f4133f = jSONObject.getInt("switch_on_temp");
        this.f4134g = jSONObject.optInt("mode", 0);
        this.f4129b = jSONObject.optInt("target_fps", -1);
        this.f4135h = jSONObject.optLong("ki", -1L);
        this.f4136i = true;
    }

    private void i() {
        this.f4128a = null;
        this.f4129b = -1;
        this.f4130c = -1;
        this.f4131d = -1;
        this.f4132e = -1;
        this.f4133f = -1;
        this.f4134g = -1;
        this.f4135h = -1L;
        this.f4136i = false;
    }

    public int a() {
        return this.f4132e;
    }

    public int b() {
        return this.f4130c;
    }

    public long c() {
        return this.f4135h;
    }

    public String d() {
        return this.f4128a;
    }

    public int e() {
        return this.f4131d;
    }

    public int f() {
        return this.f4133f;
    }

    public boolean g() {
        return this.f4136i;
    }

    public b(String str, JSONObject jSONObject) {
        this.f4128a = str;
        try {
            h(jSONObject);
        } catch (JSONException unused) {
            i();
        }
    }
}
