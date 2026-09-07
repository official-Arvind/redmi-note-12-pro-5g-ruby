package c0;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.xiaomi.joyose.utils.Utils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b0 {
    private static b0 J1;
    private a0 D1;
    private float[] F0;
    private z.k F1;
    private long H1;
    private long I1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f94c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f96d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f98e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f100f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map<String, Integer> f101f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f102g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private q.b f103g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f108j;
    private f0 j1;
    private f0 k1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f110k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f112l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f114m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f116n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f118o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f120p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f122q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f124r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f126s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f128t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f130u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f132v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f134w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f136x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f138y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f140z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = true;
    private boolean E = false;
    private boolean F = false;
    private boolean G = false;
    private boolean H = false;
    private boolean I = false;
    private int J = -1;
    private Set<String> K = new HashSet();
    private boolean L = false;
    private boolean M = false;
    private boolean N = false;
    private boolean O = true;
    private boolean P = false;
    private boolean Q = false;
    private Map<String, Map<Integer, TreeMap<Float, Integer>>> R = new HashMap();
    private boolean S = false;
    private boolean T = false;
    private Map<String, Set<String>> U = new HashMap();
    private final ConcurrentHashMap<String, Set<String>> V = new ConcurrentHashMap<>();
    private boolean W = false;
    private Map<String, l.b> X = new HashMap();
    private Map<String, q.b> Y = new HashMap();
    private Set<String> Z = new HashSet();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Map<String, q.b> f89a0 = new HashMap();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Map<String, q.b> f92b0 = new HashMap();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f95c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f97d0 = -1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f99e0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f105h0 = 5;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final List<o.b> f107i0 = new ArrayList();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f109j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f111k0 = true;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f113l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Map<String, n0.q> f115m0 = new HashMap();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private Map<String, o0.f> f117n0 = new HashMap();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Map<String, String> f119o0 = new HashMap();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Map<String, Boolean> f121p0 = new HashMap();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f123q0 = false;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f125r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f127s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f129t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f131u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int[] f133v0 = {-1, -1};

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int[] f135w0 = {0, 4, 7};

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Map<String, List<com.xiaomi.joyose.smartop.gamebooster.scenerecognize.d>> f137x0 = new HashMap();

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private String f139y0 = "";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private String f141z0 = "";
    private Map<String, Integer> A0 = new HashMap();
    private Map<String, List<Integer>> B0 = new HashMap();
    private final Map<String, Object> C0 = new HashMap();
    private Map<String, Set<String>> D0 = new HashMap();
    private String E0 = "";
    private boolean G0 = false;
    private boolean H0 = false;
    private String[] I0 = new String[0];
    private List<String> J0 = new ArrayList();
    private Set<String> K0 = new HashSet();
    private List<String> L0 = new ArrayList();
    private List<String> M0 = new ArrayList();
    private List<String> N0 = new ArrayList();
    private List<String> O0 = new ArrayList();
    private List<String> P0 = new ArrayList();
    private List<String> Q0 = new ArrayList();
    private List<String> R0 = new ArrayList();
    private HashMap<String, Boolean> S0 = new HashMap<>();
    private List<String> T0 = new ArrayList();
    private Map<String, String[]> U0 = new HashMap();
    private Map<String, String> V0 = new HashMap();
    private Map<String, Map<Integer, Float>> W0 = new HashMap();
    private Map<String, String[]> X0 = new HashMap();
    private Map<String, Integer> Y0 = new HashMap();
    private List<Integer> Z0 = new ArrayList();

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private List<Integer> f90a1 = new ArrayList();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private List<String> f93b1 = new ArrayList();
    private List<String> c1 = new ArrayList();
    private List<String> d1 = new ArrayList();
    private List<String> e1 = new ArrayList();
    private List<String> f1 = new ArrayList();
    private List<String> g1 = new ArrayList();
    private TreeMap<Float, Integer> h1 = new TreeMap<>();
    private TreeMap<Float, Integer> i1 = new TreeMap<>();
    private List<String> l1 = new ArrayList();
    private List<String> m1 = new ArrayList();
    private List<String> n1 = new ArrayList();
    private List<String> o1 = new ArrayList();
    private List<String> p1 = new ArrayList();
    private List<String> q1 = new ArrayList();
    private List<String> r1 = new ArrayList();
    private Map<String, Set<com.xiaomi.joyose.securitycenter.d>> s1 = new HashMap();
    private Map<String, com.xiaomi.joyose.enhance.iris.a> t1 = new HashMap();
    private Map<String, String[]> u1 = new HashMap();
    private Set<String> v1 = new HashSet();
    private Map<String, String> w1 = new LinkedHashMap();
    private List<String> x1 = new ArrayList();
    private List<String> y1 = new ArrayList();
    private Map<String, List<vendor.xring.hardware.gamingplus.a>> z1 = new HashMap();
    private List<String> A1 = new ArrayList();
    private boolean B1 = false;
    private Map<String, Integer> C1 = new HashMap();
    private Map<String, Pair<String, Integer>> G1 = new HashMap();
    private c0 E1 = new c0();

    private b0(Context context) {
        this.f88a = context;
        this.D1 = new a0(context);
        this.F1 = z.k.j(this.f88a);
    }

    private q.b e1(String str) throws Throwable {
        if (TextUtils.isEmpty(str) || this.Z.contains(str)) {
            return null;
        }
        q.b bVar = this.Y.get(str);
        if (bVar == null && (bVar = this.Y.get("OTHER")) != null) {
            if (!v.d.u(this.f88a).p(str)) {
                return null;
            }
            this.Y.put(str, bVar);
            if (o0(str)) {
                com.xiaomi.joyose.utils.j.m("/data/system/migt/migt", new String[]{str}, true, true);
            }
        }
        return bVar;
    }

    public static b0 r2(Context context) {
        if (J1 == null) {
            J1 = new b0(context);
        }
        return J1;
    }

    private void z4() {
        if (this.f103g0 == null) {
            this.f103g0 = e1(com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f88a).q());
        }
        this.Y.clear();
        this.Z.clear();
        this.f89a0.clear();
        this.f92b0.clear();
        this.f95c0 = false;
        this.f97d0 = -1;
        this.f99e0 = -1;
        Map<String, Integer> map = this.f101f0;
        if (map != null) {
            map.clear();
            this.f101f0 = null;
        }
        j.e.j(this.f88a).v();
    }

    public void A(int i2) {
        this.f90a1.add(Integer.valueOf(i2));
    }

    public boolean A0(String str, int i2) {
        return this.D1.n(str, i2);
    }

    public boolean A1() {
        return this.f130u;
    }

    public TreeMap<Float, String> A2(String str) {
        return this.D1.Y(str);
    }

    public List<String> A3() {
        return this.J0;
    }

    public void A4(String str, n0.q qVar) {
        this.f115m0.put(str, qVar);
    }

    public void A5(boolean z2) {
        this.A = z2;
    }

    public void B(String str, int i2) {
        this.C1.put(str, Integer.valueOf(i2));
    }

    public boolean B0(String str) {
        return this.W0.containsKey(str) || this.T0.contains(str);
    }

    public TreeMap<Float, Integer> B1(String str) {
        return this.D1.F(str);
    }

    public boolean B2() {
        return this.f126s;
    }

    public List<String> B3() {
        return this.d1;
    }

    public void B4(String str, String str2) {
        this.f119o0.put(str, str2);
    }

    public void B5(boolean z2) {
        this.f104h = z2;
    }

    public void C(String str, b bVar) {
        this.D1.e(str, bVar);
    }

    public boolean C0(String str) {
        if (str == null || this.v1.isEmpty()) {
            return false;
        }
        return this.v1.contains(str);
    }

    public TreeMap<Integer, String> C1(String str) {
        return this.D1.G(str);
    }

    public boolean C2() {
        return this.W;
    }

    public List<Integer> C3() {
        return this.Z0;
    }

    public void C4(String str, o0.f fVar) {
        this.f117n0.put(str, fVar);
    }

    public void C5(int i2) {
        this.f127s0 = i2;
    }

    public void D(String str, String str2, String str3) {
        this.Y.put(str, new q.b(str2, str3));
    }

    public boolean D0(String str) {
        return this.l1.size() != 0 && this.l1.contains(str);
    }

    public TreeMap<Integer, String> D1(String str) {
        return this.D1.H(str);
    }

    public boolean D2() {
        return this.D;
    }

    public List<String> D3() {
        return this.f93b1;
    }

    public void D4(String str, List<com.xiaomi.joyose.smartop.gamebooster.scenerecognize.d> list) {
        this.f137x0.put(str, list);
    }

    public void D5(int i2) {
        this.f125r0 = i2;
    }

    public void E(String str, String str2, String str3, String str4) {
        this.Y.put(str, new q.j(str2, str3, str4));
    }

    public boolean E0(String str) {
        List<String> list = this.N0;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Float, Integer> E1() {
        return this.i1;
    }

    public q.b E2(String str) throws Throwable {
        q.b bVarE1 = this.f103g0;
        if (bVarE1 == null) {
            bVarE1 = e1(str);
        }
        if (bVarE1 == null) {
            v0.b.a("SmartPhoneTag_GameBoosterModule", str + " is not be supported enhance");
        }
        return bVarE1;
    }

    public List<String> E3() {
        return this.m1;
    }

    public void E4(String str, Object obj) {
        this.C0.put(str, obj);
    }

    public void E5(String str, Context context) {
        Intent intent = new Intent("intent.action.TOP_GAME_LIST");
        intent.putExtra("gameList", str);
        intent.putExtra("isAppend", true);
        intent.setPackage("com.miui.powerkeeper");
        context.sendBroadcast(intent);
    }

    public void F(String str) {
        this.Z.add(str);
    }

    public boolean F0(String str) {
        Iterator<String> it = this.R0.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Float, Integer> F1() {
        return this.h1;
    }

    public Map<String, q.b> F2() {
        return this.Y;
    }

    public List<String> F3() {
        return this.f1;
    }

    public void F4(String str) {
        List<String> list = this.J0;
        if (list == null || !list.contains(str)) {
            return;
        }
        this.J0.remove(str);
    }

    public void F5(String str) {
        this.f139y0 = str;
    }

    public void G(String str, String str2) {
        if (this.f101f0 == null) {
            this.f101f0 = new HashMap();
        }
        this.f101f0.put(str, Integer.valueOf(Integer.parseInt(str2)));
    }

    public boolean G0(String str) {
        Boolean bool;
        return this.S0.containsKey(str) && (bool = this.S0.get(str)) != null && bool.booleanValue();
    }

    public TreeMap<Float, Integer> G1(String str) {
        return this.D1.I(str);
    }

    public int G2() {
        return this.f99e0;
    }

    public List<String> G3() {
        return this.p1;
    }

    public void G4() {
        this.M0.clear();
        this.N0.clear();
        this.O0.clear();
        this.P0.clear();
        this.Q0.clear();
        this.R0.clear();
        this.S0.clear();
        this.T0.clear();
        this.U0.clear();
        this.V0.clear();
        this.W0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.f90a1.clear();
        this.f93b1.clear();
        this.c1.clear();
        this.d1.clear();
        this.e1.clear();
        this.f1.clear();
        this.f119o0.clear();
        this.l1.clear();
        this.m1.clear();
        this.g1.clear();
        this.f121p0.clear();
        this.D1.E0();
        this.f98e = false;
        this.f100f = false;
        this.f104h = false;
        this.E = false;
        g5(false);
        c6(false);
        b5(false);
        I5(false);
        A5(false);
        M4(false);
        this.k1 = null;
        this.j1 = null;
        this.f125r0 = -1;
        this.f127s0 = -1;
        O4(false);
        P4(new String[0]);
        i6(false);
        this.n1.clear();
        this.o1.clear();
        this.q1.clear();
        this.s1.clear();
        this.G1.clear();
        s5(true);
        this.p1.clear();
        this.t1.clear();
        this.u1.clear();
        j6(false);
        g6(new int[]{0, 4, 7});
        this.F = false;
        this.I = false;
        this.R.clear();
        h6(false);
        this.w1.clear();
        this.S = false;
        this.T = false;
        this.U.clear();
        this.X.clear();
        F5("");
        T5("");
        this.B0.clear();
        z4();
        this.A0.clear();
        this.f105h0 = 5;
        this.M = false;
        this.J = -1;
        this.K.clear();
        this.B1 = false;
        this.C1.clear();
        this.r1.clear();
        this.h1.clear();
        this.i1.clear();
        this.f107i0.clear();
        this.C0.clear();
        this.x1.clear();
        this.y1.clear();
        this.P = false;
        this.Q = false;
        N5(false);
        Q5(false);
        this.N = false;
        this.D0.clear();
        this.V.clear();
        this.W = false;
        this.z1.clear();
        this.O = true;
        P5("");
        O5(null);
        this.f128t = false;
        this.A1.clear();
        this.f113l0 = false;
        this.v1.clear();
    }

    public void G5(boolean z2) {
        this.f108j = z2;
    }

    public void H(String str, String str2, String str3) {
        this.f89a0.put(str, new q.b(str2, str3));
    }

    public boolean H0(String str) {
        Iterator<String> it = this.P0.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Integer, String> H1(String str) {
        return this.D1.J(str);
    }

    public boolean H2() {
        return this.f95c0;
    }

    public List<String> H3() {
        return this.l1;
    }

    public void H4() {
        this.J0.clear();
    }

    public void H5(boolean z2) {
        this.S = z2;
    }

    public void I(String str, String str2, String str3) {
        this.f92b0.put(str, new q.b(str3, str2));
    }

    public boolean I0(String str) {
        List<String> list = this.Q0;
        if (list == null) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Integer, String> I1(String str) {
        return this.D1.K(str);
    }

    public int I2(String str) {
        Map<String, Integer> map = this.f101f0;
        if (map == null || map.isEmpty() || !this.f101f0.containsKey(str)) {
            return -1;
        }
        return this.f101f0.get(str).intValue();
    }

    public String[] I3(String str) {
        return str != null ? this.U0.get(str) : new String[0];
    }

    public void I4() {
        this.K0.clear();
    }

    public void I5(boolean z2) {
        this.f123q0 = z2;
    }

    public void J(String str, Map<String, c> map) {
        this.D1.f(str, map);
    }

    public boolean J0(String str) {
        Iterator<String> it = this.O0.iterator();
        while (it.hasNext()) {
            if (it.next().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Integer, String> J1(String str) {
        return this.D1.L(str);
    }

    public q.b J2(String str) {
        return this.f89a0.get(str);
    }

    public List<String> J3() {
        return this.T0;
    }

    public void J4() {
        this.f103g0 = null;
    }

    public void J5(long j2) {
        this.I1 = j2;
    }

    public void K(String str) {
        this.q1.add(str);
    }

    public boolean K0(String str) {
        List<String> list = this.L0;
        return list != null && list.contains(str);
    }

    public TreeMap<Integer, String> K1(String str) {
        return this.D1.M(str);
    }

    public q.b K2(String str) {
        q.b bVar = this.f92b0.get(str);
        return bVar == null ? this.f92b0.get("OTHER") : bVar;
    }

    public String K3(String str) {
        return this.D1.w0(str);
    }

    public void K4() {
        this.I1 = -1L;
        this.f129t0 = false;
        this.f131u0 = -1;
        int[] iArr = this.f133v0;
        iArr[0] = -1;
        iArr[1] = -1;
        this.f137x0.clear();
    }

    public void K5(boolean z2) {
        this.f110k = z2;
    }

    public void L(String str) {
        this.v1.add(str);
    }

    public void L0() {
        this.W0.clear();
    }

    public TreeMap<Integer, String> L1(String str) {
        return this.D1.N(str);
    }

    public int L2() {
        return this.f131u0;
    }

    public List<String> L3() {
        return this.e1;
    }

    public void L4(boolean z2) {
        this.E = z2;
    }

    public void L5(int i2) {
        this.J = i2;
        if (i2 != -1) {
            j0.h.REPLAY.f(j0.e.a(this.f88a));
        } else {
            j0.h.REPLAY.i(j0.e.a(this.f88a));
        }
    }

    public void M(String str) {
        this.y1.add(str);
    }

    public void M0() {
        this.f107i0.clear();
    }

    public TreeMap<Integer, String> M1(String str) {
        return this.D1.O(str);
    }

    public int[] M2() {
        return this.f133v0;
    }

    public String M3() {
        return this.f141z0;
    }

    public void M4(boolean z2) {
        this.B = z2;
    }

    public void M5(boolean z2) {
        this.I = z2;
    }

    public void N(e0 e0Var) {
        this.D1.g(e0Var);
    }

    public void N0() {
        this.n1.clear();
    }

    public TreeMap<Integer, String> N1(String str) {
        return this.D1.P(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> N2(String str) {
        return this.D1.Z(str);
    }

    public int N3(String str) {
        return this.A0.getOrDefault(str, 0).intValue();
    }

    public void N4(boolean z2) {
        this.P = z2;
    }

    public void N5(boolean z2) {
        this.f134w = z2;
    }

    public void O(String str, Set<String> set) {
        this.D0.put(str, set);
    }

    public void O0() {
        this.f115m0.clear();
    }

    public TreeMap<Integer, String> O1(String str) {
        return this.D1.Q(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> O2(String str) {
        return this.D1.a0(str);
    }

    public boolean O3() {
        return this.f118o;
    }

    public void O4(boolean z2) {
        this.H0 = z2;
    }

    public void O5(float[] fArr) {
        this.F0 = fArr;
    }

    public void P(String str) {
        List<String> list = this.L0;
        if (list == null || list.contains(str)) {
            return;
        }
        this.L0.add(str);
    }

    public void P0() {
        this.f117n0.clear();
    }

    public Map<String, List<a>> P1(String str, int i2) {
        return this.S ? this.D1.S(str, i2) : this.D1.R(str, i2);
    }

    public TreeMap<Integer, TreeMap<Float, String>> P2(String str) {
        return this.D1.b0(str);
    }

    public f0 P3(String str, String str2) {
        f0 f0VarX0 = this.D1.x0(str, str2);
        if (f0VarX0 != null && !f0VarX0.b()) {
            return f0VarX0;
        }
        if ("TGAME".equals(str2)) {
            return this.j1;
        }
        return "MGAME".equals(str2) ? this.k1 : f0VarX0;
    }

    public void P4(String[] strArr) {
        this.I0 = strArr;
    }

    public void P5(String str) {
        this.E0 = str;
    }

    public void Q(String str, Set<String> set) {
        this.V.put(str, set);
    }

    public void Q0() {
        this.C1.clear();
    }

    public List<Integer> Q1(String str) {
        return this.B0.getOrDefault(str, null);
    }

    public TreeMap<Integer, TreeMap<Float, String>> Q2(String str) {
        return this.D1.c0(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> Q3(String str, String str2) {
        return this.D1.y0(str, str2);
    }

    public void Q4(long j2) {
        this.f94c = j2;
    }

    public void Q5(boolean z2) {
        this.f136x = z2;
    }

    public void R(String str) {
        this.g1.add(str);
    }

    public void R0() {
        this.p1.clear();
    }

    public Pair<String, Integer> R1(String str) {
        if (str != null) {
            return this.G1.get(str);
        }
        return null;
    }

    public TreeMap<Integer, TreeMap<Float, String>> R2(String str) {
        return this.D1.d0(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> R3(String str, String str2) {
        return this.D1.z0(str, str2);
    }

    public void R4(boolean z2) {
        this.F = z2;
    }

    public void R5(boolean z2) {
        this.f102g = z2;
    }

    public void S(String str) {
        this.J0.add(str);
    }

    public void S0() {
        this.l1.clear();
        this.m1.clear();
    }

    public Map<String, Map<Integer, Float>> S1() {
        return this.W0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> S2(String str) {
        return this.D1.e0(str);
    }

    public float[] S3() {
        return this.F0;
    }

    public void S4(boolean z2) {
        this.f106i = z2;
    }

    public void S5(String str, boolean z2) {
        this.f121p0.put(str, Boolean.valueOf(z2));
    }

    public void T(String str) {
        this.d1.add(str);
    }

    public void T0() {
        this.T0.clear();
    }

    public Map<String, String> T1() {
        return this.V0;
    }

    public int T2(String str) {
        return this.D1.f0(str);
    }

    public String T3() {
        return this.E0;
    }

    public void T4(String str) {
        this.f91b = str;
    }

    public void T5(String str) {
        this.f141z0 = str;
    }

    public void U(String str) {
        this.N0.add(str);
    }

    public void U0(String str) {
        this.D1.o(str);
    }

    public boolean U1() {
        return this.M;
    }

    public TreeMap<Integer, TreeMap<Float, String>> U2(String str, int i2) {
        return this.D1.g0(str, i2);
    }

    public boolean U3() {
        return this.f120p;
    }

    public void U4(long j2) {
        this.H1 = j2;
    }

    public void U5(boolean z2) {
        this.f114m = z2;
        com.xiaomi.joyose.utils.a0.a(this.f88a).e(z2);
    }

    public void V(int i2) {
        this.Z0.add(Integer.valueOf(i2));
    }

    public void V0(String str) {
        if (this.S0.containsKey(str)) {
            this.S0.put(str, Boolean.FALSE);
        }
    }

    public int V1() {
        return this.f105h0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> V2(String str, int i2) {
        return this.D1.h0(str, i2);
    }

    public String V3() {
        return Settings.Global.getString(this.f88a.getContentResolver(), "VRS_SOC");
    }

    public void V4(boolean z2) {
        this.f109j0 = z2;
    }

    public void V5(boolean z2) {
        if (z2) {
            f0.b.d(this.f88a).f();
        } else {
            f0.b.d(this.f88a).g();
        }
    }

    public void W(String str) {
        this.f93b1.add(str);
    }

    public void W0(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump JoyoseGameBoosterModule info======================");
        printWriter.println("dump JoyoseGameBoosterModule:");
        printWriter.println("the device model is " + Utils.m() + ", cloud device model is " + this.f96d);
        StringBuilder sb = new StringBuilder();
        sb.append("the Cloud Version is ");
        sb.append(this.f91b);
        printWriter.print(sb.toString());
        if (this.G0) {
            printWriter.println(", BoosterConfigLazyLoad is enabled, isAnyGameAppInstalled: " + Utils.s(this.f88a, this) + ", isInstalledBenchmarkApps: " + Utils.f1636j + ", installed games: " + com.xiaomi.joyose.utils.x.g(this.f88a, "INSTALLED_GAMES", new HashSet()));
        } else {
            printWriter.println();
        }
        printWriter.println("the BoosterCloud HeaderVersionCode is " + this.f94c);
        printWriter.println("the common_config Version is " + this.H1);
        printWriter.println("the scene_recognize_config Version is " + this.I1);
        printWriter.println("rt enable: " + this.f108j);
        printWriter.println("support wifi ant swap feature: " + this.f114m);
        printWriter.println("TLC enable: " + this.f132v);
        printWriter.println("mSceneIdSenderEnable: " + this.f123q0);
        printWriter.println("mIdentifyGameEnable: " + this.C);
        printWriter.println("mRecommendPerfThresh: " + this.f125r0 + "#" + this.f127s0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("mSmartGamingEnable");
        sb2.append(this.f134w);
        printWriter.println(sb2.toString());
        printWriter.println("mSmartGamingSendBinderTidEnable" + this.f136x);
        printWriter.println("gtr: " + this.f138y);
        for (n0.q qVar : this.f115m0.values()) {
            printWriter.print(qVar.P() + " " + qVar.K() + " " + qVar.r() + " " + qVar.T(this.f88a));
        }
        printWriter.println();
        printWriter.println("preDownloadEnable: " + this.A);
        printWriter.println("bf1: " + this.H0);
        printWriter.println("bf2: " + Arrays.toString(this.I0));
        printWriter.println("fcConfig: " + this.G1);
        printWriter.println("networkBoostEnable: " + this.D);
        printWriter.println("actionKeyOptimized: " + this.E);
        printWriter.println("recognize enable: " + this.f129t0);
        printWriter.println("recognize thresh: " + this.f131u0);
        printWriter.println("recognize resolution: " + Arrays.toString(this.f133v0));
        printWriter.println("recognize info: " + this.f137x0);
        printWriter.println("GameSight： " + this.G);
        printWriter.println("HeroDie： " + this.H);
        printWriter.println("dynamicRefreshRateByLimitFpsEnable： " + this.L);
        printWriter.println("support dynamic performance: " + y0.f.c("persist.sys.smartop.support_dynamic_performance", false));
        printWriter.println("dynamic performance ui status: " + Settings.Global.getInt(this.f88a.getContentResolver(), "DYNAMIC_PERFORMANCE_DEFAULT_STATUS", 0));
        boolean zBooleanValue = y0.f.c("persist.sys.smartop.debug", false).booleanValue();
        printWriter.println("MP-C Enable: " + com.xiaomi.joyose.utils.x.b(this.f88a, "mpam_enable", false) + ", MP-F Enable: " + com.xiaomi.joyose.smartop.gamebooster.control.n.c(this.f88a).f1449c);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("heavyPackageSet: ");
        sb3.append(this.K0);
        printWriter.println(sb3.toString());
        if (com.xiaomi.joyose.utils.v.e()) {
            printWriter.println("XGameStatusNotifierEnable: " + this.O);
        }
        Iterator<String> it = com.xiaomi.joyose.utils.x.g(this.f88a, "INSTALLED_GAMES", new HashSet()).iterator();
        while (it.hasNext()) {
            String strJ = Utils.j(this.f88a, it.next());
            if (strJ != null) {
                printWriter.println("game mode: " + strJ);
            }
        }
        if (zBooleanValue) {
            printWriter.println("the gamebooster switch is " + this.f98e);
            printWriter.println("the GPUTuner switch is " + Y1());
            printWriter.println("support UGD: " + q4());
            printWriter.println("the cpuset switch is " + this.f100f);
            printWriter.println("the speedmode switch is " + x3());
            printWriter.println("the Qsync switch are: " + d3());
            printWriter.println("the charge switch is " + i1());
            Iterator<String> it2 = this.J0.iterator();
            while (it2.hasNext()) {
                printWriter.println("the support game booster app name is " + it2.next());
            }
            Iterator<String> it3 = this.M0.iterator();
            while (it3.hasNext()) {
                printWriter.println("the support foreground game is " + it3.next());
            }
            Iterator<String> it4 = this.L0.iterator();
            while (it4.hasNext()) {
                printWriter.println("the integrated app is " + it4.next());
            }
            Iterator<String> it5 = this.N0.iterator();
            while (it5.hasNext()) {
                printWriter.println("the support data game is " + it5.next());
            }
            Iterator<String> it6 = this.O0.iterator();
            while (it6.hasNext()) {
                printWriter.println("the support third game is " + it6.next());
            }
            Iterator<String> it7 = this.P0.iterator();
            while (it7.hasNext()) {
                printWriter.println("the support migt game is " + it7.next());
            }
            Iterator<String> it8 = this.Q0.iterator();
            while (it8.hasNext()) {
                printWriter.println("the support motor game is " + it8.next());
            }
            Iterator<String> it9 = this.R0.iterator();
            while (it9.hasNext()) {
                printWriter.println("the support GDPVO game is " + it9.next());
            }
            printWriter.println("the support GT game is " + this.S0.toString());
            Iterator<String> it10 = this.T0.iterator();
            while (it10.hasNext()) {
                printWriter.println("the support resolution scale game config is: " + it10.next());
            }
            for (Map.Entry<String, Map<Integer, Float>> entry : this.W0.entrySet()) {
                printWriter.println("the force resolution scale game config is: " + entry.getKey() + " - " + entry.getValue() + " activityWhitelist: " + Arrays.toString(this.X0.get(entry.getKey())) + " precondition: " + this.V0.get(entry.getKey()));
            }
            printWriter.println("the support preDownload game is : " + this.l1.toString());
            printWriter.println("the support modify preDownload game is: " + this.m1.toString());
            printWriter.println("this support networkBoost game list: " + this.p1.toString());
            printWriter.println("the support high fps game map is: " + this.Y0);
            printWriter.println("the support display refresh list is: " + this.Z0);
            printWriter.println("the low display refresh scene list is: " + this.f90a1);
            printWriter.println("the support dynamic refresh rate games are: " + this.f93b1);
            printWriter.print("the invalid low display refresh rate scenes games are: " + this.c1);
            printWriter.println("the support calculate target fps games are: " + this.d1);
            printWriter.println("the support speed mode games are: " + this.e1);
            printWriter.println("the support mtk targetfps v1 are: " + this.f1);
            printWriter.println("the third config enable is " + this.E1.a());
            printWriter.println("the third config monitor is" + this.E1.b());
            printWriter.println("the third index enable is " + this.f116n);
            printWriter.println("the mqs enable is " + this.f126s);
            printWriter.println("the dgsi enable is" + this.f130u);
            printWriter.println("the third tencent index is" + this.f118o);
            printWriter.println("the third third index is" + this.f120p);
            printWriter.println("mTempCmdConfigMgameGlobal: " + this.k1);
            printWriter.println("mTempCmdConfigTgameGlobal: " + this.j1);
            Iterator<String> it11 = this.n1.iterator();
            while (it11.hasNext()) {
                printWriter.println("Game Identify white list is :" + it11.next());
            }
            Iterator<String> it12 = this.o1.iterator();
            while (it12.hasNext()) {
                printWriter.println("Game Identify Succeed list is :" + it12.next());
            }
            for (Map.Entry<String, String[]> entry2 : this.u1.entrySet()) {
                printWriter.println("MQSEnhance GAME is " + entry2.getKey() + " HighestFPS: " + entry2.getValue()[0] + " activity name: " + entry2.getValue()[1]);
            }
            printWriter.println("the support MiFT app list is: ");
            for (Map.Entry<String, Integer> entry3 : this.C1.entrySet()) {
                printWriter.println("    pkg: " + entry3.getKey() + " fps: " + entry3.getValue());
            }
            printWriter.println("Enhance config: " + Arrays.toString(this.f107i0.toArray()));
            printWriter.println("Enhance config: composite_scene_force_disable : " + this.f109j0);
            printWriter.println("Enhance config: mOrientationChangeTempShutdownFRC : " + this.f111k0);
            this.D1.p(fileDescriptor, printWriter, strArr);
        }
        printWriter.println("dump JoyoseGameBoosterModule end!");
    }

    public Map<String, l.b> W1() {
        return this.X;
    }

    public TreeMap<Integer, TreeMap<Float, String>> W2(String str) {
        return this.D1.i0(str);
    }

    public boolean W3(String str) {
        return this.D1.A0(str);
    }

    public void W4(boolean z2) {
        this.f100f = z2;
    }

    public void W5(boolean z2) {
        this.f118o = z2;
    }

    public void X(String str) {
        this.M0.add(str);
    }

    public void X0(String str) {
        if (this.S0.containsKey(str)) {
            this.S0.put(str, Boolean.TRUE);
        }
    }

    public g0.c X1(String str) {
        return this.D1.T(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> X2(String str) {
        return this.D1.i0(str);
    }

    public boolean X3(String str) {
        return this.D1.B0(str);
    }

    public void X4() {
        this.f122q = true;
    }

    public void X5(f0 f0Var) {
        this.k1 = f0Var;
    }

    public void Y(String str) {
        this.R0.add(str);
    }

    public Map<String, String[]> Y0() {
        return this.X0;
    }

    public boolean Y1() {
        String string = Settings.Global.getString(this.f88a.getContentResolver(), "GPUTUNER_SWITCH");
        if (string != null) {
            return Boolean.parseBoolean(string);
        }
        return false;
    }

    public int Y2(String str) {
        return this.D1.j0(str);
    }

    public long Y3() {
        return this.H1;
    }

    public void Y4(boolean z2) {
        this.f130u = z2;
    }

    public void Y5(f0 f0Var) {
        this.j1 = f0Var;
    }

    public void Z(String str) {
        this.S0.put(str, Boolean.FALSE);
    }

    public boolean Z0() {
        return this.B;
    }

    public int Z1(String str) {
        return this.D1.U(str);
    }

    public TreeMap<Integer, TreeMap<Float, String>> Z2(String str) {
        return this.D1.k0(str);
    }

    public int[] Z3() {
        return this.f135w0;
    }

    public void Z4(TreeMap<Float, Integer> treeMap) {
        this.i1 = treeMap;
    }

    public void Z5(boolean z2, boolean z3) {
        this.E1.c(z2);
        this.E1.d(z3);
    }

    public void a() {
        this.u1.clear();
    }

    public void a0(String str) {
        this.m1.add(str);
    }

    public Object a1(String str) {
        return this.C0.get(str);
    }

    public int a2(String str, int i2) {
        return this.D1.q(str, i2);
    }

    public TreeMap<Integer, TreeMap<Float, String>> a3(String str) {
        return this.D1.l0(str);
    }

    public List<vendor.xring.hardware.gamingplus.a> a4(String str) {
        return this.z1.getOrDefault(str, new ArrayList());
    }

    public void a5(TreeMap<Float, Integer> treeMap) {
        this.h1 = treeMap;
    }

    public void a6(boolean z2) {
        this.f132v = z2;
    }

    public int b(String str, int i2) {
        return this.D1.a(str, i2);
    }

    public void b0(String str) {
        this.P0.add(str);
    }

    public List<String> b1() {
        return this.x1;
    }

    public int b2(String str, int i2) {
        return this.D1.r(str, i2);
    }

    public TreeMap<Integer, TreeMap<Float, String>> b3(String str) {
        return this.D1.m0(str);
    }

    public Map<String, String[]> b4() {
        return this.u1;
    }

    public void b5(boolean z2) {
        this.L = z2;
    }

    public void b6(boolean z2) {
        this.f120p = z2;
    }

    public void c(String str) {
        this.x1.add(str);
    }

    public void c0(String str) {
        this.Q0.add(str);
    }

    public List<String> c1() {
        return this.A1;
    }

    public boolean c2() {
        return this.f98e;
    }

    public boolean c3() {
        return this.A;
    }

    public boolean c4(String str) {
        if (this.D1.C0(str)) {
            return true;
        }
        f0 f0Var = this.j1;
        if (f0Var != null && !f0Var.b()) {
            return true;
        }
        f0 f0Var2 = this.k1;
        return (f0Var2 == null || f0Var2.b()) ? false : true;
    }

    public void c5(boolean z2) {
        this.G0 = z2;
    }

    public void c6(boolean z2) {
        Settings.Global.putString(this.f88a.getContentResolver(), "SUPPORT_UGD", String.valueOf(z2));
    }

    public void d(String str) {
        this.A1.add(str);
    }

    public void d0(String str) {
        this.f1.add(str);
    }

    public String[] d1() {
        return this.I0;
    }

    public List<o.b> d2() {
        return this.f107i0;
    }

    public boolean d3() {
        return this.f104h;
    }

    public boolean d4() {
        return this.E;
    }

    public void d5(boolean z2) {
        this.N = z2;
    }

    public void d6(String str) {
        Settings.Global.putString(this.f88a.getContentResolver(), "VRS_SOC", str);
    }

    public void e(String str, Map<Integer, TreeMap<Float, Integer>> map) {
        this.R.put(str, map);
    }

    public void e0(String str) {
        this.p1.add(str);
    }

    public Map<String, Set<String>> e2() {
        return this.U;
    }

    public int e3() {
        return this.f127s0;
    }

    public boolean e4() {
        return this.H0;
    }

    public void e5(boolean z2) {
        this.M = z2;
    }

    public void e6(boolean z2) {
        this.O = z2;
    }

    public void f(String str, String str2) {
        this.w1.put(str, str2);
    }

    public void f0(String str) {
        this.l1.add(str);
    }

    long f1() {
        return this.f94c;
    }

    public boolean f2() {
        return this.T;
    }

    public int f3() {
        return this.f125r0;
    }

    public boolean f4() {
        return this.f109j0;
    }

    public void f5(int i2) {
        this.f105h0 = i2;
    }

    public void f6(boolean z2) {
        this.f113l0 = z2;
    }

    public void g(String str) {
        this.r1.add(str);
    }

    public void g0(String str, String[] strArr) {
        if (str == null || strArr == null || strArr.length == 0) {
            return;
        }
        this.U0.put(str, strArr);
    }

    public Map<String, Map<Integer, TreeMap<Float, Integer>>> g1() {
        return this.R;
    }

    public boolean g2() {
        return this.f116n;
    }

    public List<String> g3() {
        return this.q1;
    }

    public boolean g4() {
        return this.L;
    }

    public void g5(boolean z2) {
        Settings.Global.putString(this.f88a.getContentResolver(), "GPUTUNER_SWITCH", String.valueOf(z2));
    }

    public void g6(int[] iArr) {
        this.f135w0 = iArr;
    }

    public void h(String str, List<Integer> list) {
        this.B0.put(str, list);
    }

    public void h0(String str) {
        this.T0.add(str);
    }

    public boolean h1() {
        return this.F;
    }

    public Map<String, com.xiaomi.joyose.enhance.iris.a> h2() {
        return this.t1;
    }

    public String h3() {
        return this.f139y0;
    }

    public boolean h4() {
        return this.B1;
    }

    public void h5(boolean z2) {
        this.f98e = z2;
    }

    public void h6(boolean z2) {
        this.H = z2;
    }

    public void i(String str, String str2, Integer num) {
        this.G1.put(str, new Pair<>(str2, num));
    }

    public void i0(String str) {
        this.e1.add(str);
    }

    public boolean i1() {
        return this.f106i;
    }

    public List<String> i2() {
        return this.Q0;
    }

    public e0 i3(String str, int i2) {
        return this.S ? this.D1.o0(str, i2) : this.D1.n0(str, i2);
    }

    public boolean i4() {
        return this.f128t;
    }

    public void i5(boolean z2) {
        this.T = z2;
    }

    public void i6(boolean z2) {
        this.C = z2;
    }

    public void j(String str, Map<Integer, Float> map, String[] strArr) {
        this.W0.put(str, map);
        this.X0.put(str, strArr);
    }

    public void j0(String str) {
        this.O0.add(str);
    }

    public String j1() {
        return this.f91b;
    }

    public boolean j2() {
        return this.f112l;
    }

    public List<String> j3() {
        return this.y1;
    }

    public boolean j4() {
        return this.f111k0;
    }

    public void j5(boolean z2) {
        this.f116n = z2;
    }

    public void j6(boolean z2) {
        this.G = z2;
    }

    public void k(String str, String str2) {
        this.V0.put(str, str2);
    }

    public void k0(String str, int i2) {
        this.A0.put(str, Integer.valueOf(i2));
    }

    public Map<String, String> k1() {
        return this.w1;
    }

    public Set<String> k2() {
        return this.K;
    }

    public float k3(String str, int i2, int i3) {
        return this.D1.p0(str, i2, i3);
    }

    public boolean k4() {
        return this.f129t0;
    }

    public void k5(boolean z2) {
        this.f112l = z2;
    }

    public void k6(boolean z2) {
        this.Q = z2;
    }

    public void l(String str, int i2, int i3, int i4, int i5, float f2, float f3, float f4, float f5, String str2) {
        this.X.put(str, new l.b.a().u(str).m(i2).n(i3).o(i4).p(i5).x(f2).w(f3).t(f4).s(f5).v(str2).q());
    }

    public void l0(String str, String[] strArr) {
        this.u1.put(str, strArr);
    }

    public int l1(String str) {
        return this.D1.t(str);
    }

    public List<a> l2() {
        return this.D1.V();
    }

    public float l3(String str, int i2) {
        return this.D1.q0(str, i2);
    }

    public boolean l4(String str) {
        return this.D1.D0(str);
    }

    public void l5(boolean z2) {
        if (z2) {
            j0.h.PLAYING.f(j0.c.a());
        } else {
            j0.h.PLAYING.i(j0.c.a());
        }
    }

    public void l6() {
        Collections.sort(this.Z0);
    }

    public void m(String str, int i2, int i3, int i4, int i5, float f2, float f3, float f4, float f5, String str2, String str3, String str4) {
        this.X.put(str, new l.b.a().u(str).m(i2).n(i3).o(i4).p(i5).x(f2).w(f3).t(f4).s(f5).v(str2).y(str4).r(str3).q());
    }

    public void m0(String str) {
        this.D1.h(str);
    }

    public int m1(String str) {
        return this.D1.u(str);
    }

    public List<a> m2() {
        return this.D1.W();
    }

    public Map<String, Set<String>> m3() {
        return this.D0;
    }

    public boolean m4() {
        return this.Q;
    }

    public void m5(boolean z2) {
        this.f138y = z2;
    }

    public int m6(String str, int i2, int i3) {
        e0 e0VarN0 = this.D1.n0(str, i2);
        if (e0VarN0 != null) {
            return e0VarN0.i(i3);
        }
        return -1;
    }

    public void n(String str, String str2) {
        this.D1.b(new a(str, str2));
    }

    public boolean n0(String str) {
        return this.C0.containsKey(str);
    }

    public String n1(String str) {
        return this.D1.v(str);
    }

    public Map<String, Set<com.xiaomi.joyose.securitycenter.d>> n2() {
        return this.s1;
    }

    public List<com.xiaomi.joyose.smartop.gamebooster.scenerecognize.d> n3(String str) {
        return this.f137x0.get(str);
    }

    public boolean n4() {
        return this.f123q0;
    }

    public void n5(boolean z2) {
        this.f140z = z2;
    }

    public void o(String str, String str2) {
        this.D1.c(new a(str, str2));
    }

    public boolean o0(String str) {
        boolean z2 = false;
        if (this.J0 != null && (!this.f121p0.containsKey(str) || !Boolean.FALSE.equals(this.f121p0.get(str)))) {
            if (this.f121p0.containsKey(str) && Boolean.TRUE.equals(this.f121p0.get(str))) {
                z2 = true;
            } else {
                if (this.J0.contains(str) || K0(str) || com.xiaomi.joyose.utils.z.p(this.f88a).r(str)) {
                    this.f121p0.put(str, Boolean.TRUE);
                } else if (str == null || str.length() == 0 || !x4() || this.n1.contains(str)) {
                    this.f121p0.put(str, Boolean.FALSE);
                } else {
                    boolean zB = this.F1.b(str);
                    v0.b.d("GID", "PKG: " + str + " IG ? " + zB);
                    if (zB) {
                        S(str);
                        this.f121p0.put(str, Boolean.TRUE);
                        this.o1.add(str);
                        E5(str, this.f88a);
                    }
                }
                z2 = true;
            }
            if (z2 && Utils.t(this.f88a, str)) {
                HashSet hashSet = new HashSet(com.xiaomi.joyose.utils.x.g(this.f88a, "INSTALLED_GAMES", new HashSet()));
                if (hashSet.isEmpty()) {
                    v0.b.d("SmartPhoneTag_GameBoosterModule", "new recognized game: " + str + ", load booster_config");
                    e.f fVarK = e.f.k(this.f88a);
                    if (fVarK != null) {
                        fVarK.u();
                    }
                }
                hashSet.add(str);
                com.xiaomi.joyose.utils.x.s(this.f88a, "INSTALLED_GAMES", hashSet);
            }
        }
        return z2;
    }

    public String o1(String str) {
        return this.D1.w(str);
    }

    public int o2(String str) {
        return this.D1.X(str);
    }

    public boolean o3() {
        return this.f110k;
    }

    public boolean o4() {
        return this.N;
    }

    public void o5(boolean z2) {
        this.B1 = z2;
    }

    public void p(String str, String str2) {
        this.D1.d(new a(str, str2));
    }

    public boolean p0(String str, int i2) {
        return this.D1.i(str, i2);
    }

    public String p1(String str) {
        return this.D1.x(str);
    }

    public Set<String> p2() {
        return this.K0;
    }

    public int p3() {
        return this.J;
    }

    public boolean p4() {
        return !this.V.isEmpty();
    }

    public void p5(boolean z2) {
        this.f128t = z2;
    }

    public void q(o.b bVar) {
        this.f107i0.add(bVar);
    }

    public boolean q0(String str, int i2) {
        return this.D1.j(str, i2);
    }

    public boolean q1() {
        return this.f100f;
    }

    public int q2(String str) {
        Integer num;
        if (str == null || str.isEmpty() || (num = this.Y0.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public boolean q3() {
        return this.I;
    }

    public boolean q4() {
        String string = Settings.Global.getString(this.f88a.getContentResolver(), "SUPPORT_UGD");
        if (string != null) {
            return Boolean.parseBoolean(string);
        }
        return false;
    }

    public void q5(boolean z2) {
        this.f126s = z2;
    }

    public void r(String str, Set<String> set) {
        this.U.put(str, set);
    }

    public boolean r0(String str) {
        return this.D1.k(str);
    }

    public TreeMap<String, TreeMap<String, String>> r1(String str) {
        return this.D1.y(str);
    }

    public float r3(String str) {
        return this.D1.s0(str);
    }

    public boolean r4() {
        return this.f114m;
    }

    public void r5(boolean z2) {
        this.W = z2;
    }

    public void s(String str) {
        this.n1.add(str);
    }

    public boolean s0(String str) {
        return this.D1.l(str);
    }

    public TreeMap<Float, String> s1(String str, String str2) {
        return this.D1.z(str, str2);
    }

    public List<String> s2() {
        return this.c1;
    }

    public float s3(String str) {
        return this.D1.t0(str);
    }

    public boolean s4() {
        return this.f132v;
    }

    public void s5(boolean z2) {
        this.D = z2;
    }

    public void t(String str, int i2, int i3, int i4, int i5, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, float f2, float f3, float f4, float f5) {
        this.t1.put(str, new com.xiaomi.joyose.enhance.iris.a.C0011a().s(str).p(i2).q(i4).z(i3).A(i5).x(iArr).t(iArr2).u(iArr3).r(iArr4).y(iArr5).C(f2).B(f3).w(f4).v(f5).o());
    }

    public boolean t0(String str) {
        return this.t1.containsKey(str);
    }

    public List<a> t1() {
        return this.D1.A();
    }

    public List<Integer> t2() {
        return this.f90a1;
    }

    public String t3(String str) {
        return this.D1.u0(str);
    }

    public boolean t4() {
        return this.O;
    }

    public void t5(int i2) {
        this.f99e0 = i2;
    }

    public void u(String str) {
        this.K.add(str);
    }

    public boolean u0(String str) {
        return this.q1.contains(str);
    }

    public boolean u1() {
        return this.f122q;
    }

    public Map<String, n0.q> u2() {
        return this.f115m0;
    }

    public ConcurrentHashMap<String, Set<String>> u3() {
        return this.V;
    }

    public boolean u4() {
        return this.P;
    }

    public void u5(boolean z2) {
        if (z2 != this.f95c0) {
            if (z2) {
                com.xiaomi.joyose.smartop.gamebooster.control.r.d().e(this.f97d0, 3);
                com.xiaomi.joyose.smartop.gamebooster.control.r.d().e(this.f97d0 / 3, 1004);
            } else {
                com.xiaomi.joyose.smartop.gamebooster.control.r.d().c(3);
                com.xiaomi.joyose.smartop.gamebooster.control.r.d().c(1004);
            }
        }
        this.f95c0 = z2;
    }

    public void v(String str, List<vendor.xring.hardware.gamingplus.a> list) {
        this.z1.put(str, list);
    }

    public boolean v0(String str) {
        return this.D1.n0(str, 10001) != null;
    }

    public List<String> v1() {
        return this.r1;
    }

    public boolean v2() {
        return this.f138y;
    }

    public boolean v3() {
        return this.f134w;
    }

    public boolean v4() {
        return this.f113l0;
    }

    public void v5(int i2) {
        this.f97d0 = i2;
    }

    public void w(String str, com.xiaomi.joyose.securitycenter.d dVar) {
        Set<com.xiaomi.joyose.securitycenter.d> orDefault = this.s1.getOrDefault(str, new HashSet());
        if (orDefault != null) {
            orDefault.add(dVar);
            this.s1.put(str, orDefault);
        }
    }

    public boolean w0(String str) {
        return this.D1.n0(str, 1001) != null;
    }

    public l0.c w1(String str, String str2, int i2) {
        return this.D1.B(str, str2, i2);
    }

    public Map<String, String> w2() {
        return this.f119o0;
    }

    public boolean w3() {
        return this.f136x;
    }

    public boolean w4() {
        return this.H;
    }

    public void w5(boolean z2) {
        this.f111k0 = z2;
    }

    public void x(String str) {
        this.K0.add(str);
    }

    public boolean x0(String str) {
        return this.D1.n0(str, 1002) != null;
    }

    public l0.c x1(String str, String str2, int i2) {
        return this.D1.C(str, str2, i2);
    }

    public Map<String, o0.f> x2() {
        return this.f117n0;
    }

    public boolean x3() {
        return this.f102g;
    }

    public boolean x4() {
        return this.C;
    }

    public void x5(boolean z2) {
        this.f129t0 = z2;
    }

    public void y(String str, int i2) {
        this.Y0.put(str, Integer.valueOf(i2));
    }

    public boolean y0(String str, int i2) {
        return this.D1.n0(str, i2) != null;
    }

    public l0.b y1(String str, String str2) {
        return this.D1.D(str, str2);
    }

    public boolean y2() {
        return this.f140z;
    }

    public int y3(String str, int i2) {
        return this.D1.v0(str, i2);
    }

    public boolean y4() {
        return this.G;
    }

    public void y5(int i2) {
        this.f131u0 = i2;
    }

    public void z(String str) {
        this.c1.add(str);
    }

    public boolean z0(String str, int i2) {
        return this.D1.m(str, i2);
    }

    public l0.c z1(String str, String str2, int i2) {
        return this.D1.E(str, str2, i2);
    }

    public int z2(String str) {
        if (this.B1 && !TextUtils.isEmpty(str)) {
            try {
                return this.C1.get(str).intValue();
            } catch (NullPointerException unused) {
            }
        }
        return 0;
    }

    public List<String> z3() {
        return this.g1;
    }

    public void z5(int[] iArr) {
        this.f133v0 = iArr;
    }
}
