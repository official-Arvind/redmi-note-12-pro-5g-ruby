package n0;

import android.content.Context;
import android.graphics.Point;
import android.provider.Settings;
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
public class q {
    private JSONObject Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f3368a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3372c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3378f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3396o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3398p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3370b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3374d = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, String> f3380g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Integer, String> f3382h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<Integer, String> f3384i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<Integer, Map<String, String>> f3386j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<Integer, Map<String, String>> f3388k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, String> f3390l = new HashMap(4);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<Map<String, String>> f3392m = new ArrayList(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<r> f3394n = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3400q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3402r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map<Integer, Map<Point, Integer>> f3404s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Map<Integer, Map<Point, Integer>> f3406t = new HashMap(3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map<String, Consumer<Boolean>> f3408u = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3409v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f3410w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f3411x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3412y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3413z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private boolean F = false;
    private boolean G = false;
    private boolean H = false;
    private boolean I = false;
    private int J = 0;
    private boolean K = false;
    private boolean L = false;
    private List<String> M = new ArrayList();
    private List<String> N = new ArrayList();
    private Map<String, String> O = new HashMap(3);
    private Map<String, String> P = new HashMap(3);
    private Map<String, String> R = new HashMap();
    private Map<String, String> S = new HashMap();
    private Map<String, String> T = new HashMap();
    private Map<String, String> U = new HashMap();
    private Map<String, String> V = new HashMap();
    private Map<String, String> W = new HashMap();
    private Map<String, String> X = new HashMap(2);
    private Map<String, String> Y = new HashMap();
    private TreeMap<Float, Integer> Z = new TreeMap<>();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3369a0 = new TreeMap<>();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3371b0 = new TreeMap<>();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3373c0 = new TreeMap<>();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3375d0 = new TreeMap<>();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3377e0 = new TreeMap<>();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3379f0 = new TreeMap<>();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3381g0 = new TreeMap<>();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3383h0 = new TreeMap<>();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3385i0 = new TreeMap<>();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3387j0 = new TreeMap<>();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3389k0 = new TreeMap<>();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3391l0 = new TreeMap<>();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3393m0 = new TreeMap<>();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f3395n0 = "STANDARD";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private List<String> f3397o0 = new ArrayList();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Map<String, String> f3399p0 = new HashMap();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Map<String, String> f3401q0 = new HashMap();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3403r0 = new TreeMap<>();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private TreeMap<Float, Integer> f3405s0 = new TreeMap<>();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public JSONObject f3407t0 = new JSONObject();

    public q(List<String> list, int i2, int i3, int i4) {
        this.f3368a = new ArrayList();
        this.f3372c = -1;
        this.f3376e = -1;
        this.f3378f = -1;
        this.f3396o = false;
        this.f3398p = 0;
        this.f3368a = list;
        this.f3376e = i2;
        this.f3378f = i3;
        this.f3372c = i4;
        this.f3396o = false;
        this.f3398p = 0;
        if (this.f3376e <= 0 || this.f3378f <= 0) {
            return;
        }
        try {
            this.f3407t0.put("tex_size", this.f3376e + "x" + this.f3378f);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void A0() {
        if (this.f3407t0.has("drr_Params")) {
            this.f3407t0.remove("drr_Params");
        }
    }

    private void B0() {
        if (this.f3407t0.has("effect_Binary")) {
            this.f3407t0.remove("effect_Binary");
            this.f3407t0.remove("effect_Types");
        }
    }

    private void C0() {
        if (this.f3407t0.has("irr_Size")) {
            this.f3407t0.remove("irr_Size");
            this.f3407t0.remove("irr_DrawUbo");
            this.f3407t0.remove("irr_ViewUbo");
            this.f3407t0.remove("irr_ColorLabel");
            this.f3407t0.remove("irr_Reflection");
            this.f3407t0.remove("irr_PhotoParams");
        }
    }

    private void D0() {
        if (this.f3407t0.has("mi_enable")) {
            this.f3399p0.keySet().forEach(new Consumer() { // from class: n0.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f3352a.c0((String) obj);
                }
            });
        }
    }

    private void E0() {
        if (this.f3407t0.has("mrp")) {
            this.f3407t0.remove("mrp");
        }
    }

    private void F0() {
        if (this.f3407t0.has("sr_params")) {
            this.f3407t0.remove("sr_params");
        }
    }

    private void G0() {
        if (this.f3407t0.has("vrs_LabelLevel")) {
            this.f3407t0.remove("vrs_LabelLevel");
            this.f3407t0.remove("vrs_LabelInfo");
            this.f3407t0.remove("vrs_MVPMatrixLabel");
            this.f3407t0.remove("vrs_MapInfo");
            this.f3407t0.remove("vrs_MotionDetection");
            this.f3407t0.remove("vrs_MainPassAtt");
            this.f3407t0.remove("vrs_ResMotionParams");
            this.f3407t0.remove("vrs_RateConfigParams");
        }
    }

    private void H0() {
        if (this.f3407t0.has("xrender_BaseInfo")) {
            this.f3407t0.remove("xrender_BaseInfo");
            this.f3407t0.remove("xrender_CheckMainInfo");
            this.f3407t0.remove("xrender_PayloadData");
        }
    }

    private void U0() {
        if (!q()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "Abr disabled and return");
            return;
        }
        try {
            this.f3407t0.put("abr_Params", this.V.get("params"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setAbrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void X() {
        this.f3408u.put("irr", new Consumer() { // from class: n0.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3362a.n1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("drr", new Consumer() { // from class: n0.o
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3366a.i1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("mrp", new Consumer() { // from class: n0.p
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3367a.r1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("vrs", new Consumer() { // from class: n0.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3353a.x1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("effect", new Consumer() { // from class: n0.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3354a.a0((Boolean) obj);
            }
        });
        this.f3408u.put("mifi", new Consumer() { // from class: n0.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3365a.p1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("aptDof", new Consumer() { // from class: n0.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3355a.c1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("aptbloom", new Consumer() { // from class: n0.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3356a.a1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("aptssao", new Consumer() { // from class: n0.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3357a.e1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("alr", new Consumer() { // from class: n0.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3358a.b0((Boolean) obj);
            }
        });
        this.f3408u.put("sr", new Consumer() { // from class: n0.l
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3363a.v1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("abr", new Consumer() { // from class: n0.m
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3364a.V0(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("misr", new Consumer() { // from class: n0.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3365a.p1(((Boolean) obj).booleanValue());
            }
        });
        this.f3408u.put("afme", new Consumer() { // from class: n0.n
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f3365a.p1(((Boolean) obj).booleanValue());
            }
        });
    }

    private void Y0() {
        if (!this.H) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "ALR disabled and return");
            return;
        }
        try {
            this.f3407t0.put("smooth_interval", this.f3401q0.get("smooth_interval"));
            this.f3407t0.put("level_mask", this.f3401q0.get("level_mask"));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "set alr config err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void Z0() {
        if (!u()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "APTBLOOM disabled and return");
            return;
        }
        try {
            this.f3407t0.put("aptbloom_LabelParams", this.U.get("label_params"));
            this.f3407t0.put("aptbloom_ResParams", this.U.get("res_params"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setAptBloomConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(Boolean bool) {
        this.D = bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Boolean bool) {
        this.H = bool.booleanValue();
    }

    private void b1() {
        if (!w()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "APTDof disabled and return");
            return;
        }
        try {
            this.f3407t0.put("aptDof_LabelInfo", this.T.get("label_info"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setAptDofConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(String str) {
        this.f3407t0.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d0(String str, String str2, Consumer consumer) {
        if (!str.startsWith(str2) || str.endsWith("0")) {
            return;
        }
        consumer.accept(Boolean.TRUE);
    }

    private void d1() {
        if (!x()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "AptSSAO disable and return");
            return;
        }
        try {
            this.f3407t0.put("aptssao_LabelParams", this.W.get("label_params"));
            this.f3407t0.put("aptssao_ResParams", this.W.get("res_params"));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setAptSSAO err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(final String str) {
        this.f3408u.forEach(new BiConsumer() { // from class: n0.j
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                q.d0(str, (String) obj, (Consumer) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(String str, String str2) {
        try {
            this.f3407t0.put("mifi_" + str, str2);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setMifiConfig err: " + e2.getMessage());
            v0.b.a("SmartPhoneTag_MiGLConfig", "setMifiConfig err: k: " + str + ", v: " + str2);
            e2.printStackTrace();
        }
    }

    private void h1() {
        if (!A()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "DRR disabled and return");
            return;
        }
        try {
            this.f3407t0.put("drr_Params", this.S.get("params"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setDrrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void j1() {
        if (!this.D) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "visual effect disabled and return");
            return;
        }
        try {
            this.f3407t0.put("effect_Binary", this.X.get("binary"));
            this.f3407t0.put("effect_Types", this.X.get("types"));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setEffectConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void m1() {
        if (!this.f3411x) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "IRR disabled and return");
            return;
        }
        try {
            this.f3407t0.put("irr_Size", this.P.get("size"));
            this.f3407t0.put("irr_DrawUbo", this.P.get("drawUbo"));
            this.f3407t0.put("irr_ViewUbo", this.P.get("viewUbo"));
            this.f3407t0.put("irr_ColorLabel", this.P.get("colorLabel"));
            this.f3407t0.put("irr_Reflection", this.P.get("reflection"));
            this.f3407t0.put("irr_PhotoParams", this.P.get("photoParams"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setIrrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void o1() {
        if (this.E) {
            this.f3399p0.forEach(new BiConsumer() { // from class: n0.h
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f3359a.f0((String) obj, (String) obj2);
                }
            });
        } else {
            v0.b.a("SmartPhoneTag_MiGLConfig", "visual effect disabled and return");
        }
    }

    private void q1() {
        if (!this.f3412y) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "setMrpConfig() MRP disabled and return");
            return;
        }
        try {
            this.f3407t0.put("mrp", this.Q);
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setMrpConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void t0() {
        if (this.f3407t0.has("abr_Params")) {
            this.f3407t0.remove("abr_Params");
        }
    }

    private void u1() {
        if (!this.I) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "SR disabled and return");
            return;
        }
        try {
            this.f3407t0.put("sr_params", this.Y.get("params"));
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "set sr config err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void w0() {
        if (this.f3407t0.has("smooth_interval")) {
            this.f3407t0.remove("smooth_interval");
        }
        if (this.f3407t0.has("level_mask")) {
            this.f3407t0.remove("level_mask");
        }
    }

    private void w1() {
        if (!R()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "VRS disabled and return");
            return;
        }
        try {
            this.f3407t0.put("vrs_LabelLevel", this.R.get("label_level"));
            this.f3407t0.put("vrs_LabelInfo", this.R.get("label_info"));
            this.f3407t0.put("vrs_MVPMatrixLabel", this.R.get("MVPMatrix_label"));
            this.f3407t0.put("vrs_MapInfo", this.R.get("map_info"));
            this.f3407t0.put("vrs_MotionDetection", this.R.get("motion_detct"));
            this.f3407t0.put("vrs_MainPassAtt", this.R.get("mainPass_att"));
            this.f3407t0.put("vrs_ResMotionParams", this.R.get("res_motion_params"));
            this.f3407t0.put("vrs_RateConfigParams", this.R.get("rate_config_params"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setVrsConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void x0() {
        if (this.f3407t0.has("aptbloom_LabelParams")) {
            this.f3407t0.remove("aptbloom_LabelParams");
            this.f3407t0.remove("aptbloom_ResParams");
        }
    }

    private void y0() {
        if (this.f3407t0.has("aptDof_LabelInfo")) {
            this.f3407t0.remove("aptDof_LabelInfo");
        }
    }

    private void y1() {
        int i2;
        if (!this.f3410w) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "xRender disabled and return");
            return;
        }
        List listAsList = Arrays.asList("POWERSAVE", "BALANCE", "STANDARD", "HIGH_QUALITY", "CUSTOMIZE");
        if (this.M != null) {
            i2 = 0;
            for (int i3 = 0; i3 < this.M.size(); i3++) {
                this.f3397o0.clear();
                this.M.get(i3).split(":")[0].trim();
                int i4 = Integer.parseInt(this.M.get(i3).split(":")[1].trim());
                if (!this.M.get(i3).endsWith("0")) {
                    int i5 = 1;
                    for (int i6 = 0; i6 < 5; i6++) {
                        if ((i4 & i5) != 0) {
                            this.f3397o0.add((String) listAsList.get(i6));
                        }
                        i5 <<= 1;
                    }
                    if (this.f3397o0.contains(this.f3395n0)) {
                        i2 |= 1 << i3;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        if (this.N != null) {
            for (int i7 = 0; i7 < this.N.size(); i7++) {
                if (!this.N.get(i7).endsWith("0")) {
                    i2 |= 1 << (i7 + 18);
                }
            }
        }
        this.J = i2;
        try {
            this.f3407t0.put("xrender_BaseInfo", i2);
            if (this.J > 0) {
                if (this.O.containsKey("checkMainInfo")) {
                    this.f3407t0.put("xrender_CheckMainInfo", this.O.get("checkMainInfo"));
                }
                if (this.O.containsKey("payloadData")) {
                    this.f3407t0.put("xrender_PayloadData", this.O.get("payloadData"));
                }
                if (this.O.containsKey("checkEXT")) {
                    this.f3407t0.put("xrender_CheckEXT", this.O.get("checkEXT"));
                }
            }
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "setXrenderConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private void z0() {
        if (this.f3407t0.has("aptssao_ResParams")) {
            this.f3407t0.remove("aptssao_ResParams");
            this.f3407t0.remove("aptssao_LabelParams");
        }
    }

    public boolean A() {
        return this.A;
    }

    public void A1(Map<Integer, Map<Point, Integer>> map) {
        this.f3406t = map;
    }

    public Map<String, String> B(int i2) {
        return this.f3388k.get(Integer.valueOf(i2));
    }

    public void B1(int i2, int i3, boolean z2, boolean z3) {
        List<r> list;
        String str;
        String str2 = i3 + "";
        if (str2 == null || (list = this.f3394n) == null || list.isEmpty()) {
            return;
        }
        r rVarD = D(i2);
        if (rVarD == null) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "updateMiGLDRConfigInParams, " + i2 + "-" + str2 + ", drConfig is null");
            return;
        }
        Map<String, String> mapD = rVarD.d();
        String strC = (mapD == null || mapD.isEmpty()) ? rVarD.c() : rVarD.d().getOrDefault(str2, "");
        Map<String, String> mapB = rVarD.b();
        String strA = (mapB == null || mapB.isEmpty()) ? rVarD.a() : mapB.getOrDefault(str2, "");
        boolean zK = rVarD.k();
        v0.b.c("SmartPhoneTag_MiGLConfig", "DRR mCurrentGPUTunerMode=" + this.f3395n0);
        v0.b.c("SmartPhoneTag_MiGLConfig", "DRR reMode=" + i3);
        boolean z4 = true;
        if (!zK && ("POWERSAVE".equals(this.f3395n0) || "HIGH_QUALITY".equals(this.f3395n0) || i3 != -1)) {
            z4 = false;
        }
        if (z2 && z4 && z3) {
            v0.b.d("SmartPhoneTag_MiGLConfig", "drr on");
            str = "1";
        } else {
            v0.b.d("SmartPhoneTag_MiGLConfig", "drr off");
            str = "0";
        }
        try {
            this.f3407t0.put("drr_base_size", rVarD.e());
            this.f3407t0.put("drr_illegal_size", rVarD.i());
            this.f3407t0.put("drr_available_size", strC);
            this.f3407t0.put("drr_update_interval", rVarD.j());
            this.f3407t0.put("drr_adapt_backbuffer_config", strA);
            this.f3407t0.put("drr_enable", str);
            v0.b.d("SmartPhoneTag_MiGLConfig", "updateMiGLDRConfigInParams, " + i2 + "-" + str2 + ", drr_enable:" + str + ", drr_adapt_remode:" + rVarD.k() + ", drr_base_size:" + rVarD.e() + ", drr_illegal_size:" + rVarD.i() + ", drr_available_size:" + strC + ", drr_update_interval:" + rVarD.j() + ", drr_adapt_backbuffer_config:" + strA);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public l0.c C(Context context, String str) {
        String strG;
        r rVarD = D(Settings.Global.getInt(context.getContentResolver(), "device_posture", 0));
        if (rVarD == null) {
            strG = null;
        } else if ("TGAME".equals(str)) {
            strG = rVarD.h();
        } else if ("MGAME".equals(str)) {
            strG = rVarD.g();
        } else {
            strG = null;
        }
        return l0.c.c(strG);
    }

    public r D(int i2) {
        r rVar = null;
        try {
            if (this.f3394n.size() != 1) {
                if (this.f3394n.size() > 1) {
                    for (r rVar2 : this.f3394n) {
                        if (i2 == Integer.valueOf(rVar2.f()).intValue()) {
                            rVar = rVar2;
                            break;
                        }
                    }
                }
            } else {
                rVar = this.f3394n.get(0);
            }
        } catch (NumberFormatException unused) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "getDRConfig error! ");
        }
        return rVar;
    }

    public boolean E() {
        return this.E;
    }

    public List<String> F() {
        return this.f3368a;
    }

    public Map<Integer, String> G() {
        return this.f3384i;
    }

    public int H() {
        return this.f3409v;
    }

    public TreeMap<Float, Integer> I(String str) {
        if ("MGAME".equals(str)) {
            return this.f3391l0;
        }
        if ("TGAME".equals(str)) {
            return this.f3393m0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void I0() {
        this.f3410w = false;
        this.f3411x = false;
        this.f3412y = false;
        this.f3413z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.F = false;
        this.G = false;
        this.D = false;
        this.I = false;
        this.J = 0;
        this.O.clear();
        this.f3397o0.clear();
        this.P.clear();
        this.Z.clear();
        this.f3369a0.clear();
        this.f3371b0.clear();
        this.f3373c0.clear();
        this.f3375d0.clear();
        this.f3377e0.clear();
        this.f3379f0.clear();
        this.f3381g0.clear();
        this.f3383h0.clear();
        this.f3385i0.clear();
        this.f3387j0.clear();
        this.f3389k0.clear();
        this.M.clear();
        this.N.clear();
        this.X.clear();
        this.f3403r0.clear();
        this.f3405s0.clear();
        this.f3391l0.clear();
        this.f3393m0.clear();
    }

    public boolean J() {
        return this.I;
    }

    public void J0(JSONObject jSONObject) {
        if (!q()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "ABR disable and return");
            return;
        }
        try {
            if (jSONObject.has("abr_by_temp_M")) {
                g0(jSONObject.getString("abr_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("abr_by_temp_T")) {
                g0(jSONObject.getString("abr_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("params")) {
                this.V.put("params", jSONObject.getString("params"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveAbrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public int K() {
        return this.f3378f;
    }

    public void K0(JSONObject jSONObject) {
        if (!this.H) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "disable Alr and return");
            return;
        }
        try {
            if (jSONObject.has("alr_by_temp_M")) {
                h0(jSONObject.getString("alr_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("alr_by_temp_T")) {
                h0(jSONObject.getString("alr_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("smooth_interval")) {
                this.f3401q0.put("smooth_interval", jSONObject.getString("smooth_interval"));
            }
            if (jSONObject.has("level_mask")) {
                this.f3401q0.put("level_mask", jSONObject.getString("level_mask"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveAlrConfig error: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public Map<Integer, String> L() {
        return this.f3382h;
    }

    public void L0(JSONObject jSONObject, String str) {
        if ("aptDof".equals(str) && !w()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "APTDOF disable and return");
            return;
        }
        if ("aptbloom".equals(str) && !u()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "APTBLOOM disable and return");
            return;
        }
        if ("aptssao".equals(str) && !x()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "APTSSAO disable and return");
            return;
        }
        try {
            if (jSONObject.has("aptDof_by_temp_M")) {
                i0(jSONObject.getString("aptDof_by_temp_M"), "MGAME", str);
            }
            if (jSONObject.has("aptDof_by_temp_T")) {
                i0(jSONObject.getString("aptDof_by_temp_T"), "TGAME", str);
            }
            if (jSONObject.has("aptbloom_by_temp_M")) {
                i0(jSONObject.getString("aptbloom_by_temp_M"), "MGAME", str);
            }
            if (jSONObject.has("aptbloom_by_temp_T")) {
                i0(jSONObject.getString("aptbloom_by_temp_T"), "TGAME", str);
            }
            if (jSONObject.has("aptssao_by_temp_M")) {
                i0(jSONObject.getString("aptssao_by_temp_M"), "MGAME", str);
            }
            if (jSONObject.has("aptssao_by_temp_T")) {
                i0(jSONObject.getString("aptssao_by_temp_T"), "TGAME", str);
            }
            if (jSONObject.has("label_params")) {
                this.U.put("label_params", jSONObject.getString("label_params"));
                this.W.put("label_params", jSONObject.getString("label_params"));
            }
            if (jSONObject.has("res_params")) {
                this.U.put("res_params", jSONObject.getString("res_params"));
                this.W.put("res_params", jSONObject.getString("res_params"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveAptModeConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public List<Map<String, String>> M() {
        return this.f3392m;
    }

    public void M0(JSONObject jSONObject) {
        if (!A()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "DRR disable and return");
            return;
        }
        try {
            if (jSONObject.has("drr_by_temp_M")) {
                j0(jSONObject.getString("drr_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("drr_by_temp_T")) {
                j0(jSONObject.getString("drr_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("params")) {
                this.S.put("params", jSONObject.getString("params"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveDrrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public Map<String, String> N() {
        return this.f3380g;
    }

    public void N0(JSONObject jSONObject) {
        if (!this.D) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "visual effect disabled and return");
        }
        try {
            if (jSONObject.has("binary")) {
                this.X.put("binary", jSONObject.getString("binary"));
            }
            if (jSONObject.has("types")) {
                this.X.put("types", jSONObject.getString("types"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveEffectConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public Map<String, String> O(int i2) {
        return this.f3386j.get(Integer.valueOf(i2));
    }

    public void O0(JSONObject jSONObject) {
        if (!this.f3411x) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "IRR disabled and return");
            return;
        }
        try {
            this.P.put("size", jSONObject.getString("size"));
            this.P.put("drawUbo", jSONObject.getString("drawUbo"));
            this.P.put("viewUbo", jSONObject.getString("viewUbo"));
            this.P.put("colorLabel", jSONObject.getString("colorLabel"));
            this.P.put("reflection", jSONObject.getString("reflection"));
            this.P.put("photoParams", jSONObject.getString("photoParams"));
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveIrrConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public int P() {
        return this.f3376e;
    }

    public void P0(JSONObject jSONObject) {
        if (!this.E) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "disable mifi and return");
            return;
        }
        try {
            Map<String, String> mapA = com.xiaomi.joyose.utils.p.a(jSONObject.getString("fi_config"));
            this.f3399p0 = mapA;
            if (mapA != null) {
                if (jSONObject.has("fi_enable")) {
                    this.f3399p0.put("fi_enable", jSONObject.getInt("fi_enable") + "");
                }
                v0.b.a("SmartPhoneTag_MiGLConfig", "MIFI: " + this.f3399p0.toString());
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveMiFiConfig error: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public TreeMap<Float, Integer> Q(String str) {
        if ("MGAME".equals(str)) {
            return this.Z;
        }
        if ("TGAME".equals(str)) {
            return this.f3369a0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void Q0(JSONObject jSONObject) {
        if (this.f3412y) {
            this.Q = jSONObject;
        } else {
            v0.b.a("SmartPhoneTag_MiGLConfig", "saveMrpConfig() MRP disabled and return");
        }
    }

    public boolean R() {
        return this.f3413z;
    }

    public void R0(JSONObject jSONObject) {
        if (!this.I) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "disable SR and return");
            return;
        }
        try {
            if (jSONObject.has("sr_by_temp_M")) {
                l0(jSONObject.getString("sr_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("sr_by_temp_T")) {
                l0(jSONObject.getString("sr_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("params")) {
                this.Y.put("params", jSONObject.getString("params"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveSrConfig error: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public boolean S() {
        return this.f3410w;
    }

    public void S0(JSONObject jSONObject) {
        if (!R()) {
            v0.b.a("SmartPhoneTag_MiGLConfig", "VRS disable and return");
            return;
        }
        try {
            if (jSONObject.has("vrs_by_temp_M")) {
                m0(jSONObject.getString("vrs_by_temp_M"), "MGAME");
            }
            if (jSONObject.has("vrs_by_temp_T")) {
                m0(jSONObject.getString("vrs_by_temp_T"), "TGAME");
            }
            if (jSONObject.has("label_level")) {
                this.R.put("label_level", jSONObject.getString("label_level"));
                this.R.put("label_info", jSONObject.getString("label_info"));
            }
            if (jSONObject.has("MVPMatrix_label")) {
                this.R.put("MVPMatrix_label", jSONObject.getString("MVPMatrix_label"));
                this.R.put("map_info", jSONObject.getString("map_info"));
            }
            if (jSONObject.has("motion_detct")) {
                this.R.put("motion_detct", jSONObject.getString("motion_detct"));
            }
            if (jSONObject.has("mainPass_att")) {
                this.R.put("mainPass_att", jSONObject.getString("mainPass_att"));
            }
            if (jSONObject.has("res_motion_params")) {
                this.R.put("res_motion_params", jSONObject.getString("res_motion_params"));
            }
            if (jSONObject.has("rate_config_params")) {
                this.R.put("rate_config_params", jSONObject.getString("rate_config_params"));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveVrsConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public Map<Integer, Map<Point, Integer>> T(Context context) {
        return ((y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) && Settings.Global.getInt(context.getContentResolver(), "device_posture", 0) == 3) ? this.f3406t : this.f3404s;
    }

    public void T0(JSONObject jSONObject) {
        try {
            this.f3410w = true;
            if (jSONObject.has("checkMainInfo")) {
                this.O.put("checkMainInfo", jSONObject.getString("checkMainInfo"));
            }
            if (jSONObject.has("payloadData")) {
                this.O.put("payloadData", jSONObject.getString("payloadData"));
            }
            if (jSONObject.has("support_module")) {
                JSONArray jSONArray = jSONObject.getJSONArray("support_module");
                String[] strArr = new String[jSONArray.length()];
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    strArr[i2] = ((String) jSONArray.get(i2)).trim();
                }
                this.M = Arrays.asList(strArr);
                v0.b.a("SmartPhoneTag_MiGLConfig", "mSupportModuleList: " + this.M.toString());
                X();
            }
            if (jSONObject.has("support_common_module")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("support_common_module");
                String[] strArr2 = new String[jSONArray2.length()];
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    strArr2[i3] = ((String) jSONArray2.get(i3)).trim();
                }
                this.N = Arrays.asList(strArr2);
            }
            if (jSONObject.has("checkEXT")) {
                this.O.put("checkEXT", jSONObject.getString("checkEXT"));
            }
            this.M.forEach(new Consumer() { // from class: n0.i
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f3360a.e0((String) obj);
                }
            });
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_MiGLConfig", "saveXrenderConfig err: " + e2.getMessage());
            e2.printStackTrace();
        }
    }

    public Map<Point, Integer> U(Context context, int i2) {
        return ((y0.f.d("persist.sys.muiltdisplay_type", 0) == 2) && Settings.Global.getInt(context.getContentResolver(), "device_posture", 0) == 3) ? this.f3406t.get(Integer.valueOf(i2)) : this.f3404s.get(Integer.valueOf(i2));
    }

    public Boolean V(Context context) {
        boolean z2 = false;
        r rVarD = D(Settings.Global.getInt(context.getContentResolver(), "device_posture", 0));
        if (rVarD == null) {
            return Boolean.FALSE;
        }
        String strG = rVarD.g();
        String strH = rVarD.h();
        if ((strG != null && !strG.isEmpty()) || (strH != null && !strH.isEmpty())) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    public void V0(boolean z2) {
        this.B = z2;
    }

    public boolean W() {
        return this.K;
    }

    public void W0() {
        int i2 = this.f3372c;
        if (i2 > 0) {
            try {
                this.f3407t0.put("tex_param_anisotropy", i2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void X0() {
        y1();
        m1();
        q1();
        w1();
        h1();
        b1();
        j1();
        o1();
        Z0();
        U0();
        d1();
        Y0();
        u1();
    }

    public boolean Y() {
        return this.f3402r;
    }

    public boolean Z() {
        return !this.f3399p0.isEmpty();
    }

    public void a1(boolean z2) {
        this.F = z2;
    }

    public void c1(boolean z2) {
        this.C = z2;
    }

    public void e1(boolean z2) {
        this.G = z2;
    }

    public void f1(String str) {
        this.f3395n0 = str;
    }

    public void g(Map<String, String> map) {
        this.f3392m.add(map);
    }

    public void g0(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3377e0.containsKey(Float.valueOf(f2))) {
                this.f3377e0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3375d0.containsKey(Float.valueOf(f2))) {
                this.f3375d0.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void g1(Map<String, String> map) {
        this.f3390l = map;
        try {
            if (map.isEmpty()) {
                return;
            }
            String str = map.get("post_process_low");
            String str2 = map.get("post_process_high");
            String str3 = map.get("max_resolution");
            String str4 = map.get("max_resolution_80p");
            this.f3407t0.put("post_process_low", str);
            this.f3407t0.put("post_process_high", str2);
            this.f3407t0.put("max_resolution", str3);
            this.f3407t0.put("max_resolution_80p", str4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void h() {
        this.f3388k.clear();
    }

    public void h0(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3405s0.containsKey(Float.valueOf(f2))) {
                this.f3405s0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3403r0.containsKey(Float.valueOf(f2))) {
                this.f3403r0.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void i() {
        this.f3386j.clear();
    }

    public void i0(String str, String str2, String str3) {
        for (String str4 : str.split(";")) {
            String[] strArrSplit = str4.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("aptDof".equals(str3) && "TGAME".equals(str2) && !this.f3381g0.containsKey(Float.valueOf(f2))) {
                this.f3381g0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("aptDof".equals(str3) && "MGAME".equals(str2) && !this.f3379f0.containsKey(Float.valueOf(f2))) {
                this.f3379f0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("aptbloom".equals(str3) && "TGAME".equals(str2) && !this.f3385i0.containsKey(Float.valueOf(f2))) {
                this.f3385i0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("aptbloom".equals(str3) && "MGAME".equals(str2) && !this.f3383h0.containsKey(Float.valueOf(f2))) {
                this.f3383h0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("aptssao".equals(str3) && "TGAME".equals(str2) && !this.f3389k0.containsKey(Float.valueOf(f2))) {
                this.f3389k0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("aptssao".equals(str3) && "MGAME".equals(str2) && !this.f3387j0.containsKey(Float.valueOf(f2))) {
                this.f3387j0.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void i1(boolean z2) {
        this.A = z2;
    }

    public void j() {
        this.f3394n.clear();
    }

    public void j0(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3373c0.containsKey(Float.valueOf(f2))) {
                this.f3373c0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3371b0.containsKey(Float.valueOf(f2))) {
                this.f3371b0.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void k() {
        this.f3384i.clear();
    }

    public void k0(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String strOptString = jSONObject.optString("device_posture", "");
                boolean zOptBoolean = jSONObject.optBoolean("drr_adapt_remode", false);
                String strOptString2 = jSONObject.optString("drr_base_size", "");
                String strOptString3 = jSONObject.optString("drr_illegal_size", "");
                String strOptString4 = jSONObject.optString("drr_available_size", "");
                String strOptString5 = jSONObject.optString("drr_available_size_re", "");
                String strOptString6 = jSONObject.optString("drr_update_interval", "");
                String strOptString7 = jSONObject.optString("drr_adapt_backbuffer_config", "");
                String strOptString8 = jSONObject.optString("drr_adapt_backbuffer_config_re", "");
                String strOptString9 = jSONObject.optString("drr_strategy_temp_M", "");
                String strOptString10 = jSONObject.optString("drr_strategy_temp_T", "");
                r rVar = new r();
                rVar.n(zOptBoolean);
                rVar.r(strOptString);
                rVar.q(strOptString2);
                rVar.u(strOptString3);
                rVar.o(strOptString4);
                if (!strOptString5.isEmpty()) {
                    rVar.p(com.xiaomi.joyose.utils.p.a(strOptString5));
                }
                rVar.v(strOptString6);
                rVar.l(strOptString7);
                if (!strOptString8.isEmpty()) {
                    rVar.m(com.xiaomi.joyose.utils.p.a(strOptString8));
                }
                if (!strOptString9.isEmpty()) {
                    rVar.s(strOptString9);
                }
                if (!strOptString10.isEmpty()) {
                    rVar.t(strOptString10);
                }
                try {
                    this.f3394n.add(rVar);
                } catch (JSONException e2) {
                    e = e2;
                    e.printStackTrace();
                    return;
                }
            } catch (JSONException e3) {
                e = e3;
            }
        }
    }

    public void k1(boolean z2) {
        this.f3402r = z2;
    }

    public void l() {
        this.f3382h.clear();
    }

    public void l0(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3393m0.containsKey(Float.valueOf(f2))) {
                this.f3393m0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.f3391l0.containsKey(Float.valueOf(f2))) {
                this.f3391l0.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void l1(boolean z2) {
        this.K = z2;
    }

    public void m() {
        this.f3392m.clear();
    }

    public void m0(String str, String str2) {
        for (String str3 : str.split(";")) {
            String[] strArrSplit = str3.split(":");
            float f2 = Integer.parseInt(strArrSplit[0].trim());
            int i2 = Integer.parseInt(strArrSplit[1].trim());
            if ("TGAME".equals(str2) && !this.f3369a0.containsKey(Float.valueOf(f2))) {
                this.f3369a0.put(Float.valueOf(f2), Integer.valueOf(i2));
            } else if ("MGAME".equals(str2) && !this.Z.containsKey(Float.valueOf(f2))) {
                this.Z.put(Float.valueOf(f2), Integer.valueOf(i2));
            }
        }
    }

    public void n() {
        this.f3380g.clear();
    }

    public void n0(int i2, Map<String, String> map) {
        this.f3388k.put(Integer.valueOf(i2), map);
    }

    public void n1(boolean z2) {
        this.f3411x = z2;
    }

    public void o() {
        this.f3404s.clear();
        this.f3406t.clear();
    }

    public void o0(int i2, Map<String, String> map) {
        this.f3386j.put(Integer.valueOf(i2), map);
    }

    public TreeMap<Float, Integer> p(String str) {
        if ("MGAME".equals(str)) {
            return this.f3375d0;
        }
        if ("TGAME".equals(str)) {
            return this.f3377e0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void p0(Integer num, String str) {
        this.f3384i.put(num, str);
    }

    public void p1(boolean z2) {
        this.E = z2;
    }

    public boolean q() {
        return this.B;
    }

    public void q0(int i2, String str) {
        this.f3382h.put(Integer.valueOf(i2), str);
    }

    public int r() {
        return this.f3372c;
    }

    public void r0(String str, String str2) {
        this.f3380g.put(str, str2);
    }

    public void r1(boolean z2) {
        this.f3412y = z2;
    }

    public Map<Float, Integer> s(String str) {
        if ("MGAME".equals(str)) {
            return this.f3403r0;
        }
        if ("TGAME".equals(str)) {
            return this.f3405s0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void s0(String str, q qVar) {
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.trim().split(";");
        if (strArrSplit.length == 3) {
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            String str4 = strArrSplit[2];
            qVar.r0("POWERSAVE", str2);
            qVar.r0("BALANCE", str3);
            qVar.r0("HIGH_QUALITY", str4);
        }
    }

    public void s1(int i2) {
        this.f3409v = i2;
    }

    public boolean t() {
        return this.H;
    }

    public void t1(int i2) {
        this.f3398p = i2;
    }

    public boolean u() {
        return this.F;
    }

    public void u0() {
        if (this.f3407t0.has("tex_param_anisotropy")) {
            this.f3407t0.remove("tex_param_anisotropy");
        }
    }

    public TreeMap<Float, Integer> v(String str, String str2) {
        if ("aptDof".equals(str2) && "MGAME".equals(str)) {
            return this.f3379f0;
        }
        if ("aptDof".equals(str2) && "TGAME".equals(str)) {
            return this.f3381g0;
        }
        if ("aptbloom".equals(str2) && "MGAME".equals(str)) {
            return this.f3383h0;
        }
        if ("aptbloom".equals(str2) && "TGAME".equals(str)) {
            return this.f3385i0;
        }
        if ("aptssao".equals(str2) && "MGAME".equals(str)) {
            return this.f3387j0;
        }
        if ("aptssao".equals(str2) && "TGAME".equals(str)) {
            return this.f3389k0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void v0() {
        H0();
        C0();
        E0();
        G0();
        A0();
        t0();
        y0();
        B0();
        D0();
        x0();
        z0();
        w0();
        F0();
    }

    public void v1(boolean z2) {
        this.I = z2;
    }

    public boolean w() {
        return this.C;
    }

    public boolean x() {
        return this.G;
    }

    public void x1(boolean z2) {
        this.f3413z = z2;
    }

    public Map<String, String> y() {
        return this.f3390l;
    }

    public TreeMap<Float, Integer> z(String str) {
        if ("MGAME".equals(str)) {
            return this.f3371b0;
        }
        if ("TGAME".equals(str)) {
            return this.f3373c0;
        }
        v0.b.c("SmartPhoneTag_MiGLConfig", "WRONG THERMAL_CONFIG MODE");
        return null;
    }

    public void z1(Map<Integer, Map<Point, Integer>> map) {
        this.f3404s = map;
    }
}
