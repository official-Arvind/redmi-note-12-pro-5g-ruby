package c0;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public Map<Integer, TreeMap<Integer, TreeMap<Float, String>>> A;
    public Map<Integer, TreeMap<Integer, TreeMap<Float, String>>> B;
    public TreeMap<Integer, TreeMap<Float, String>> C;
    public TreeMap<Integer, TreeMap<Float, String>> D;
    public TreeMap<Integer, TreeMap<Float, String>> E;
    public TreeMap<Integer, TreeMap<Float, String>> F;
    public TreeMap<Integer, TreeMap<Float, String>> G;
    private HashMap<Integer, Float> H;
    public TreeMap<Float, String> I;
    public HashMap<Integer, HashMap<Integer, Float>> J;
    private f0 K;
    private f0 L;
    private TreeMap<Float, String> M;
    private TreeMap<Float, String> N;
    public TreeMap<Integer, TreeMap<Float, String>> O;
    public TreeMap<Integer, TreeMap<Float, String>> P;
    public TreeMap<Integer, TreeMap<Float, String>> Q;
    public TreeMap<Integer, TreeMap<Float, String>> R;
    public TreeMap<String, TreeMap<String, String>> S;
    private String T;
    private float U;
    private float V;
    private int W;
    private int X;
    private String Y;
    private String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Integer> f142a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private String f143a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<e0> f144b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f145b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f146c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f147c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Integer> f148d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private l0.c f149d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g0.c f150e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private l0.c f151e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Integer> f152f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Map<Integer, l0.c> f153f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<Integer> f154g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private Map<Integer, l0.c> f155g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f156h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private l0.b f157h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TreeMap<Float, Integer> f158i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private l0.b f159i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TreeMap<Float, Integer> f160j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    Map<Integer, l0.c> f161j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TreeMap<Integer, String> f162k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    Map<Integer, l0.c> f163k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TreeMap<Integer, String> f164l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    Map<Integer, l0.c> f165l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TreeMap<Integer, String> f166m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    Map<Integer, l0.c> f167m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TreeMap<Integer, String> f168n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f169n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TreeMap<Integer, String> f170o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f171o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TreeMap<Integer, String> f172p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f173p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public TreeMap<Integer, String> f174q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f175q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TreeMap<Integer, String> f176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TreeMap<Integer, String> f177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TreeMap<Integer, String> f178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f183y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TreeMap<Integer, TreeMap<Float, String>> f184z;

    public c(List<Integer> list, List<e0> list2, List<Integer> list3, List<Integer> list4, g0.c cVar, List<Integer> list5, List<Integer> list6, int i2, TreeMap<Float, Integer> treeMap, TreeMap<Float, Integer> treeMap2, TreeMap<Integer, String> treeMap3, TreeMap<Integer, String> treeMap4, TreeMap<Integer, String> treeMap5, TreeMap<Integer, String> treeMap6, TreeMap<Integer, String> treeMap7, TreeMap<Integer, String> treeMap8, TreeMap<Integer, String> treeMap9, TreeMap<Integer, String> treeMap10, TreeMap<Integer, String> treeMap11, TreeMap<Integer, String> treeMap12, HashMap<Integer, Float> map, TreeMap<Float, String> treeMap13, HashMap<Integer, HashMap<Integer, Float>> map2, TreeMap<Integer, TreeMap<Float, String>> treeMap14, TreeMap<Integer, TreeMap<Float, String>> treeMap15, TreeMap<Integer, TreeMap<Float, String>> treeMap16, TreeMap<Integer, TreeMap<Float, String>> treeMap17, TreeMap<Integer, TreeMap<Float, String>> treeMap18, TreeMap<Integer, TreeMap<Float, String>> treeMap19, Map<Integer, TreeMap<Integer, TreeMap<Float, String>>> map3, Map<Integer, TreeMap<Integer, TreeMap<Float, String>>> map4, TreeMap<Integer, TreeMap<Float, String>> treeMap20, TreeMap<Integer, TreeMap<Float, String>> treeMap21, TreeMap<Integer, TreeMap<Float, String>> treeMap22, TreeMap<Integer, TreeMap<Float, String>> treeMap23, TreeMap<Integer, TreeMap<Float, String>> treeMap24, f0 f0Var, f0 f0Var2, TreeMap<String, TreeMap<String, String>> treeMap25, String str, float f2, float f3, int i3, int i4, String str2, String str3, String str4, int i5, int i6, l0.c cVar2, l0.c cVar3, Map<Integer, l0.c> map5, Map<Integer, l0.c> map6, l0.b bVar, l0.b bVar2, Map<Integer, l0.c> map7, Map<Integer, l0.c> map8, Map<Integer, l0.c> map9, Map<Integer, l0.c> map10, TreeMap<Float, String> treeMap26, TreeMap<Float, String> treeMap27, TreeMap<Integer, TreeMap<Float, String>> treeMap28, TreeMap<Integer, TreeMap<Float, String>> treeMap29, TreeMap<Integer, TreeMap<Float, String>> treeMap30, TreeMap<Integer, TreeMap<Float, String>> treeMap31, int i7, boolean z2, boolean z3, boolean z4) {
        this.f156h = com.xiaomi.joyose.smartop.gamebooster.control.f.f1269g0;
        this.K = new f0();
        this.L = new f0();
        this.M = new TreeMap<>();
        this.N = new TreeMap<>();
        this.T = "";
        this.U = -1.0f;
        this.V = -1.0f;
        this.W = -1;
        this.X = -1;
        this.Y = "";
        this.Z = "";
        this.f143a0 = "";
        this.f145b0 = -1;
        this.f147c0 = -1;
        this.f149d0 = new l0.c();
        this.f151e0 = new l0.c();
        this.f153f0 = new HashMap();
        this.f155g0 = new HashMap();
        this.f157h0 = new l0.b();
        new l0.b();
        this.f142a = list;
        this.f144b = list2;
        this.f146c = list3;
        this.f148d = list4;
        this.f150e = cVar;
        this.f152f = list5;
        this.f154g = list6;
        this.f156h = i2;
        this.f158i = treeMap;
        this.f160j = treeMap2;
        this.f162k = treeMap3;
        this.f164l = treeMap4;
        this.f166m = treeMap5;
        this.f168n = treeMap6;
        this.f170o = treeMap7;
        this.f172p = treeMap8;
        this.f174q = treeMap9;
        this.f176r = treeMap10;
        this.f177s = treeMap11;
        this.f178t = treeMap12;
        this.H = map;
        this.I = treeMap13;
        this.J = map2;
        this.f179u = treeMap14;
        this.f180v = treeMap15;
        this.f181w = treeMap16;
        this.f182x = treeMap17;
        this.f183y = treeMap18;
        this.f184z = treeMap19;
        this.A = map3;
        this.B = map4;
        this.C = treeMap20;
        this.D = treeMap21;
        this.E = treeMap22;
        this.F = treeMap23;
        this.G = treeMap24;
        this.K = f0Var;
        this.L = f0Var2;
        this.S = treeMap25;
        this.T = str;
        this.U = f2;
        this.V = f3;
        this.W = i3;
        this.X = i4;
        this.Y = str2;
        this.Z = str3;
        this.f143a0 = str4;
        this.f145b0 = i5;
        this.f147c0 = i6;
        this.f149d0 = cVar2;
        this.f151e0 = cVar3;
        this.f153f0 = map5;
        this.f155g0 = map6;
        this.f157h0 = bVar;
        this.f159i0 = bVar2;
        this.f161j0 = map7;
        this.f163k0 = map8;
        this.f165l0 = map9;
        this.f167m0 = map10;
        this.M = treeMap26;
        this.N = treeMap27;
        this.O = treeMap28;
        this.P = treeMap29;
        this.Q = treeMap30;
        this.R = treeMap31;
        this.f169n0 = i7;
        this.f171o0 = z2;
        this.f173p0 = z3;
        this.f175q0 = z4;
    }

    public TreeMap<Integer, String> A() {
        return this.f168n;
    }

    public TreeMap<Integer, String> B() {
        return this.f166m;
    }

    public TreeMap<Float, Integer> C() {
        return this.f160j;
    }

    public TreeMap<Integer, String> D() {
        return this.f162k;
    }

    public TreeMap<Integer, String> E() {
        return this.f174q;
    }

    public TreeMap<Integer, String> F() {
        return this.f176r;
    }

    public TreeMap<Integer, String> G() {
        return this.f177s;
    }

    public TreeMap<Integer, String> H() {
        return this.f178t;
    }

    public TreeMap<Integer, String> I() {
        return this.f164l;
    }

    public TreeMap<Integer, String> J() {
        return this.f170o;
    }

    public TreeMap<Integer, String> K() {
        return this.f172p;
    }

    public Map<String, List<a>> L(int i2) {
        e0 e0VarG0 = g0(i2);
        if (e0VarG0 != null) {
            return e0VarG0.b();
        }
        return null;
    }

    public g0.c M() {
        return this.f150e;
    }

    public int N() {
        return this.f169n0;
    }

    public int O() {
        return this.f156h;
    }

    public TreeMap<Float, String> P() {
        return this.I;
    }

    public TreeMap<Integer, TreeMap<Float, String>> Q() {
        return this.D;
    }

    public TreeMap<Integer, TreeMap<Float, String>> R() {
        return this.C;
    }

    public TreeMap<Integer, TreeMap<Float, String>> S() {
        return this.F;
    }

    public TreeMap<Integer, TreeMap<Float, String>> T() {
        return this.E;
    }

    public int U() {
        return this.f145b0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> V(int i2) {
        return this.B.get(Integer.valueOf(i2));
    }

    public TreeMap<Integer, TreeMap<Float, String>> W(int i2) {
        return this.A.get(Integer.valueOf(i2));
    }

    public TreeMap<Integer, TreeMap<Float, String>> X() {
        return this.f183y;
    }

    public int Y() {
        return this.f147c0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> Z() {
        return this.f180v;
    }

    public boolean a(int i2) {
        Iterator<Integer> it = this.f148d.iterator();
        while (it.hasNext()) {
            if (i2 == it.next().intValue()) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Integer, TreeMap<Float, String>> a0() {
        return this.f182x;
    }

    public boolean b(int i2) {
        Iterator<Integer> it = this.f146c.iterator();
        while (it.hasNext()) {
            if (i2 == it.next().intValue()) {
                return true;
            }
        }
        return false;
    }

    public TreeMap<Integer, TreeMap<Float, String>> b0() {
        return this.f179u;
    }

    public boolean c() {
        return !this.J.isEmpty();
    }

    public TreeMap<Integer, TreeMap<Float, String>> c0() {
        return this.f181w;
    }

    public boolean d() {
        return !this.H.isEmpty();
    }

    public TreeMap<Integer, TreeMap<Float, String>> d0() {
        return this.G;
    }

    public boolean e(int i2) {
        List<Integer> list = this.f142a;
        if (list == null) {
            return false;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (i2 == it.next().intValue()) {
                return true;
            }
        }
        return false;
    }

    public float e0(int i2, int i3) {
        HashMap<Integer, Float> map = this.J.get(Integer.valueOf(i3));
        if (map != null) {
            return map.getOrDefault(Integer.valueOf(i2), Float.valueOf(0.0f)).floatValue();
        }
        return 0.0f;
    }

    public String f(int i2) {
        e0 e0VarG0 = g0(i2);
        if (e0VarG0 != null) {
            return Boolean.toString(e0VarG0.f());
        }
        return null;
    }

    public float f0(int i2) {
        return this.H.getOrDefault(Integer.valueOf(i2), Float.valueOf(0.0f)).floatValue();
    }

    public void g(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("dump BoosterOvrrideRecord:");
        List<e0> list = this.f144b;
        if (list != null) {
            Iterator<e0> it = list.iterator();
            while (it.hasNext()) {
                printWriter.println("the scene config is " + it.next().toString());
            }
        }
        List<Integer> list2 = this.f142a;
        if (list2 != null) {
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                printWriter.println("the disable scene id is " + it2.next().intValue());
            }
        }
        List<Integer> list3 = this.f148d;
        if (list3 != null) {
            Iterator<Integer> it3 = list3.iterator();
            while (it3.hasNext()) {
                printWriter.println("the end scene id is " + it3.next().intValue());
            }
        }
        if (this.f150e != null) {
            printWriter.println("fstb rule: " + this.f150e.toString());
        }
        printWriter.println("GroupFightThresh: " + this.f156h);
        if (this.f158i != null) {
            printWriter.println("mDynamicFps: " + this.f158i);
        }
        if (this.f160j != null) {
            printWriter.println("mDynamicFps_M: " + this.f160j);
        }
        if (this.f162k != null) {
            printWriter.println("mDynamicTargetFps: " + this.f162k);
        }
        if (this.f164l != null) {
            printWriter.println("mDynamicTargetFps_M: " + this.f164l);
        }
        if (this.f174q != null) {
            printWriter.println("mDynamicTargetFpsCpu: " + this.f174q);
        }
        if (this.f176r != null) {
            printWriter.println("mDynamicTargetFpsCpu_M: " + this.f176r);
        }
        if (this.f177s != null) {
            printWriter.println("mDynamicTargetFpsCpuSpeed: " + this.f177s);
        }
        if (this.f178t != null) {
            printWriter.println("mDynamicTargetFpsCpuSpeed_M: " + this.f178t);
        }
        printWriter.println("mTempCpufreqLimitConfigT: " + this.K);
        printWriter.println("mTempCpufreqLimitConfigM: " + this.L);
        printWriter.println("mDFCpufreqLimitConfigT: " + this.M);
        printWriter.println("mDFCpufreqLimitConfigM: " + this.N);
        printWriter.println("mTempDFIIntervalConfigT: " + this.O);
        printWriter.println("mTempDFIIntervalConfigM: " + this.P);
        printWriter.println("mTempDFIIntervalSRConfigT: " + this.Q);
        printWriter.println("mTempDFIIntervalSRConfigM: " + this.R);
        printWriter.println("mDCSCmdMap: " + this.S);
        printWriter.println("mSgameThreadAbnormalGlkmax : " + this.T);
        printWriter.println("mSgameThreadAbnormalDisableTempT : " + this.U);
        printWriter.println("mSgameThreadAbnormalDisableTempM : " + this.V);
        printWriter.println("mCpuFreqAbnormalMonitorCycle : " + this.W);
        printWriter.println("mCpuFreqAbnormalMonitorTimes : " + this.X);
        printWriter.println("mCpuFreqAbnormalThreshold : " + this.Y);
        printWriter.println("mCpuFreqAbnormalRecover : " + this.Z);
        printWriter.println("mCpuFreqAbnormalOrigin : " + this.f143a0);
        printWriter.println("mPidPeriodTime: " + this.f145b0);
        printWriter.println("mPidStepSize: " + this.f147c0);
        printWriter.println("mDrTempConfigT: " + this.f149d0);
        printWriter.println("mDrTempConfigM: " + this.f151e0);
        printWriter.println("mDrTempREConfigT: " + this.f153f0);
        printWriter.println("mDrTempREConfigM: " + this.f155g0);
        printWriter.println("mDrSceneConfigT: " + this.f157h0);
        printWriter.println("mDrSceneConfigM: " + this.f159i0);
        if (this.f169n0 >= 1) {
            printWriter.println("mGSSVersion: " + this.f169n0);
        }
        if (this.f169n0 >= 2) {
            printWriter.println("mYSBigMemoryMode: " + this.f171o0);
            printWriter.println("ysFoldAdaptStat: " + this.f173p0);
        }
        printWriter.println("mResendLastSceneIdEnable: " + this.f175q0);
        printWriter.println("dump BoosterOvrrideRecord end!");
    }

    public e0 g0(int i2) {
        v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, id: " + i2);
        List<e0> list = this.f144b;
        if (list != null) {
            for (e0 e0Var : list) {
                if (i2 == e0Var.c()) {
                    v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, found: " + i2);
                    return e0Var;
                }
            }
            if (this.f169n0 >= 1) {
                if (i2 > 10000000) {
                    int i3 = i2 - (i2 % 10000);
                    for (e0 e0Var2 : this.f144b) {
                        if (i3 == e0Var2.c()) {
                            v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, found: " + i3);
                            return e0Var2;
                        }
                    }
                    i2 = i3 - (i3 % 100000);
                    for (e0 e0Var3 : this.f144b) {
                        if (i2 == e0Var3.c()) {
                            v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, found: " + i2);
                            return e0Var3;
                        }
                    }
                }
                if (i2 != 10002) {
                    for (e0 e0Var4 : this.f144b) {
                        if (10000 == e0Var4.c()) {
                            v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, found: 10000");
                            return e0Var4;
                        }
                    }
                }
            }
        }
        v0.b.a("BoosterOvrrideRecord", "getSceneRecordById, found: " + ((Object) null));
        return null;
    }

    public int h() {
        return this.W;
    }

    public float h0() {
        return this.V;
    }

    public int i() {
        return this.X;
    }

    public float i0() {
        return this.U;
    }

    public String j() {
        return this.f143a0;
    }

    public String j0() {
        return this.T;
    }

    public String k() {
        return this.Z;
    }

    public int k0(int i2) {
        e0 e0VarG0 = g0(i2);
        if (e0VarG0 != null) {
            return e0VarG0.d();
        }
        return -1;
    }

    public String l() {
        return this.Y;
    }

    public f0 l0() {
        return this.L;
    }

    public TreeMap<String, TreeMap<String, String>> m() {
        return this.S;
    }

    public f0 m0() {
        return this.K;
    }

    public TreeMap<Float, String> n() {
        return this.N;
    }

    public TreeMap<Integer, TreeMap<Float, String>> n0() {
        return this.P;
    }

    public TreeMap<Float, String> o() {
        return this.M;
    }

    public TreeMap<Integer, TreeMap<Float, String>> o0() {
        return this.O;
    }

    public Map<Integer, l0.c> p() {
        return this.f163k0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> p0() {
        return this.R;
    }

    public Map<Integer, l0.c> q() {
        return this.f161j0;
    }

    public TreeMap<Integer, TreeMap<Float, String>> q0() {
        return this.Q;
    }

    public Map<Integer, l0.c> r() {
        return this.f167m0;
    }

    public int r0(int i2) {
        int size = this.f152f.size();
        if (i2 == 60 && size > 0) {
            return this.f152f.get(0).intValue();
        }
        if (i2 == 90 && size > 1) {
            return this.f152f.get(1).intValue();
        }
        if (i2 != 120 || size <= 2) {
            return 54;
        }
        return this.f152f.get(2).intValue();
    }

    public Map<Integer, l0.c> s() {
        return this.f165l0;
    }

    public int s0(int i2) {
        int size = this.f154g.size();
        if (i2 == 60 && size > 0) {
            return this.f154g.get(0).intValue();
        }
        if (i2 == 90 && size > 1) {
            return this.f154g.get(1).intValue();
        }
        if (i2 != 120 || size <= 2) {
            return 5;
        }
        return this.f154g.get(2).intValue();
    }

    public l0.b t() {
        return this.f159i0;
    }

    public boolean t0() {
        return this.f171o0;
    }

    public l0.b u() {
        return this.f157h0;
    }

    public boolean u0() {
        return this.f173p0;
    }

    public l0.c v() {
        return this.f151e0;
    }

    public boolean v0() {
        return this.f175q0;
    }

    public l0.c w() {
        return this.f149d0;
    }

    public Map<Integer, l0.c> x() {
        return this.f155g0;
    }

    public Map<Integer, l0.c> y() {
        return this.f153f0;
    }

    public TreeMap<Float, Integer> z() {
        return this.f158i;
    }
}
