package o0;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f3500a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f3506g;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private JSONObject f3517r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3501b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3502c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3503d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3504e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3505f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TreeMap<Float, Integer> f3507h = new TreeMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TreeMap<Float, Integer> f3508i = new TreeMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<String> f3509j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, String> f3510k = new HashMap(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, String> f3511l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<Integer> f3512m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Map<String, String> f3513n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TreeMap<Float, Integer> f3514o = new TreeMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TreeMap<Float, Integer> f3515p = new TreeMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<String, Consumer<Boolean>> f3516q = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public JSONObject f3518s = new JSONObject();

    public f(List<String> list, Context context) {
        this.f3500a = new ArrayList();
        this.f3500a = list;
        this.f3506g = context;
    }

    private void A() {
        if (!this.f3503d) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "ALR disabled and return");
            return;
        }
        try {
            this.f3518s.put("smooth_interval", this.f3513n.get("smooth_interval"));
            this.f3518s.put("level_mask", this.f3513n.get("level_mask"));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "set alr config err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void C() {
        if (!this.f3504e) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "setMiSRConfig, MiSR disabled and return");
            return;
        }
        try {
            this.f3518s.put("misr", this.f3517r);
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "setMiSRConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void D() {
        if (!i()) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "VRS disabled and return");
            return;
        }
        try {
            this.f3518s.put("vrs_SizeRange", this.f3511l.get("RAsize_range"));
            this.f3518s.put("vrs_Params", this.f3511l.get("params"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "setVrsConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void F() {
        if (!this.f3501b) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "xRender disabled and return");
            return;
        }
        int i2 = 0;
        if (this.f3509j != null) {
            int i3 = 0;
            while (i2 < this.f3509j.size()) {
                if (!this.f3509j.get(i2).endsWith("0")) {
                    i3 |= 1 << i2;
                }
                i2++;
            }
            i2 = i3;
        }
        this.f3505f = i2;
        try {
            this.f3518s.put("xrender_BaseInfo", i2);
            if (this.f3505f > 0) {
                if (this.f3510k.containsKey("checkMainInfo")) {
                    v0.b.a("SmartPhoneTag_MiVKConfig", "mXrenderConfigMap.containsKey(\"checkMainInfo\")");
                    this.f3518s.put("xrender_CheckMainInfo", this.f3510k.get("checkMainInfo"));
                }
                if (this.f3510k.containsKey("payloadData")) {
                    this.f3518s.put("xrender_PayloadData", this.f3510k.get("payloadData"));
                }
                if (this.f3510k.containsKey("checkEXT")) {
                    this.f3518s.put("xrender_CheckEXT", this.f3510k.get("checkEXT"));
                }
            }
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "setXrenderConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void j() {
        this.f3516q.put("vrs", new Consumer() { // from class: o0.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3496a.E(((Boolean) obj).booleanValue());
            }
        });
        this.f3516q.put("alr", new Consumer() { // from class: o0.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3497a.B(((Boolean) obj).booleanValue());
            }
        });
        this.f3516q.put("misr", new Consumer() { // from class: o0.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3498a.k((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Boolean bool) {
        this.f3504e = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(String str, String str2, Consumer consumer) {
        if (!str.startsWith(str2) || str.endsWith("0")) {
            return;
        }
        consumer.accept(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(final String str) {
        this.f3516q.forEach(new BiConsumer() { // from class: o0.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                f.l(str, (String) obj, (Consumer) obj2);
            }
        });
    }

    private void q() {
        if (this.f3518s.has("smooth_interval")) {
            this.f3518s.remove("smooth_interval");
        }
        if (this.f3518s.has("level_mask")) {
            this.f3518s.remove("level_mask");
        }
    }

    private void r() {
        if (this.f3518s.has("misr")) {
            this.f3518s.remove("misr");
        }
    }

    private void s() {
        if (this.f3518s.has("vrs_SizeRange")) {
            this.f3518s.remove("vrs_SizeRange");
        }
    }

    private void t() {
        if (this.f3518s.has("xrender_BaseInfo")) {
            this.f3518s.remove("xrender_BaseInfo");
            this.f3518s.remove("xrender_CheckMainInfo");
        }
        if (this.f3518s.has("xrender_PayloadData")) {
            this.f3518s.remove("xrender_PayloadData");
        }
        if (this.f3518s.has("checkEXT")) {
            this.f3518s.remove("checkEXT");
        }
    }

    public void B(boolean z2) {
        this.f3503d = z2;
    }

    public void E(boolean z2) {
        this.f3502c = z2;
    }

    public Map<Float, Integer> d(String str) {
        if ("MGAME".equals(str)) {
            return this.f3514o;
        }
        if ("TGAME".equals(str)) {
            return this.f3515p;
        }
        v0.b.c("SmartPhoneTag_MiVKConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public boolean e() {
        return this.f3503d;
    }

    public List<String> f() {
        return this.f3500a;
    }

    public ArrayList<Integer> g() {
        return this.f3512m;
    }

    public TreeMap<Float, Integer> h(String str) {
        if ("MGAME".equals(str)) {
            return this.f3508i;
        }
        if ("TGAME".equals(str)) {
            return this.f3507h;
        }
        v0.b.c("SmartPhoneTag_MiVKConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public boolean i() {
        return this.f3502c;
    }

    public void n(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3515p.containsKey(Float.valueOf(f2))) {
                this.f3515p.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3514o.containsKey(Float.valueOf(f2))) {
                this.f3514o.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void o(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3507h.containsKey(Float.valueOf(f2))) {
                this.f3507h.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3508i.containsKey(Float.valueOf(f2))) {
                this.f3508i.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void p() {
        t();
        s();
        q();
        r();
    }

    public void u() {
        this.f3501b = false;
        this.f3505f = 0;
        this.f3502c = false;
        this.f3510k.clear();
        this.f3509j.clear();
        this.f3508i.clear();
        this.f3507h.clear();
        this.f3514o.clear();
        this.f3515p.clear();
        this.f3504e = false;
        this.f3517r = null;
    }

    public void v(JSONObject jSONObject) {
        if (!this.f3503d) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "disable Alr and return");
            return;
        }
        try {
            if (jSONObject.has("alr_by_temp_M")) {
                n(jSONObject.getString("alr_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("alr_by_temp_T")) {
                n(jSONObject.getString("alr_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("smooth_interval")) {
                this.f3513n.put("smooth_interval", jSONObject.getString("smooth_interval"));
            }
            if (jSONObject.has("level_mask")) {
                this.f3513n.put("level_mask", jSONObject.getString("level_mask"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "saveAlrConfig error: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public void w(JSONObject jSONObject) {
        if (this.f3504e) {
            this.f3517r = jSONObject;
        } else {
            v0.b.a("SmartPhoneTag_MiVKConfig", "saveMiSRConfig, MiSR disabled and return");
        }
    }

    public void x(JSONObject jSONObject) {
        if (!i()) {
            v0.b.a("SmartPhoneTag_MiVKConfig", "VRS disable and return");
            return;
        }
        try {
            if (jSONObject.has("vrs_by_temp_M")) {
                o(jSONObject.getString("vrs_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("vrs_by_temp_T")) {
                o(jSONObject.getString("vrs_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("params")) {
                this.f3511l.put("params", jSONObject.getString("params"));
            }
            if (jSONObject.has("RAsize_range")) {
                this.f3511l.put("RAsize_range", jSONObject.getString("RAsize_range"));
            }
            if (jSONObject.has("temp_thresh")) {
                for (String str : jSONObject.getString("temp_thresh").split(";")) {
                    this.f3512m.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiVKConfig", "saveVrsConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public void y(JSONObject jSONObject) {
        try {
            this.f3501b = true;
            if (jSONObject.has("checkMainInfo")) {
                v0.b.a("SmartPhoneTag_MiVKConfig", "checkmaininfo: " + jSONObject.getString("checkMainInfo"));
                this.f3510k.put("checkMainInfo", jSONObject.getString("checkMainInfo"));
            }
            if (jSONObject.has("payloadData")) {
                this.f3510k.put("payloadData", jSONObject.getString("payloadData"));
            }
            if (jSONObject.has("support_module")) {
                JSONArray jSONArray = jSONObject.getJSONArray("support_module");
                String[] strArr = new String[jSONArray.length()];
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    strArr[i2] = ((String) jSONArray.get(i2)).trim();
                }
                this.f3509j = Arrays.asList(strArr);
                v0.b.a("SmartPhoneTag_MiVKConfig", "mSupportModuleList: " + this.f3509j.toString());
                j();
            }
            if (jSONObject.has("checkEXT")) {
                this.f3510k.put("checkEXT", jSONObject.getString("checkEXT"));
            }
            this.f3509j.forEach(new Consumer() { // from class: o0.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f3495a.m((String) obj);
                }
            });
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void z() {
        F();
        D();
        A();
        C();
    }
}
