package c0;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f78a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<a> f79b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<a> f80c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a> f81d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f83f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, Map<String, c>> f84g = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<String, b> f82e = new HashMap<>();

    public a0(Context context) {
        this.f78a = context;
    }

    private e0 r0(String str, int i2) {
        e0 e0VarE = null;
        if (str == null || !b0.r2(this.f78a).o0(str)) {
            return null;
        }
        if (i2 != 10001 && i2 != 1004) {
            return n0(str, i2);
        }
        c cVarS = s(str);
        int i3 = 11005 - i2;
        if (cVarS != null && (e0VarE = cVarS.g0(i2)) == null) {
            e0VarE = cVarS.g0(i3);
        }
        if (e0VarE == null) {
            e0VarE = this.f83f.e(i2);
        }
        return e0VarE == null ? this.f83f.e(i3) : e0VarE;
    }

    private c s(String str) {
        String strH = com.xiaomi.joyose.utils.x.h(this.f78a, "TARGET_FPS_" + str, "60");
        v0.b.a("SmartPhoneTag_JoyoseGameBoosterConfig", "get Tfps from sp, Tfps: " + strH + ", packageName: " + str);
        Map<String, c> map = this.f84g.get(strH);
        c cVar = map != null ? map.get(str) : null;
        if (cVar != null) {
            return cVar;
        }
        v0.b.a("SmartPhoneTag_JoyoseGameBoosterConfig", "get overrideRecord of " + str + " in default OverrideConfig.");
        Map<String, c> map2 = this.f84g.get("60");
        if (map2 == null) {
            return cVar;
        }
        c cVar2 = map2.get(str);
        List<String> listN = e.n();
        return (cVar2 == null && listN != null && listN.contains(str)) ? map2.get("DEFAULT_COMMON_CONFIG") : cVar2;
    }

    public List<a> A() {
        return this.f79b;
    }

    public boolean A0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.t0();
    }

    public l0.c B(String str, String str2, int i2) {
        Map<Integer, l0.c> mapP;
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            Map<Integer, l0.c> mapQ = cVarS.q();
            if (mapQ == null) {
                return null;
            }
            return mapQ.get(Integer.valueOf(i2));
        }
        if (!"MGAME".equals(str2) || (mapP = cVarS.p()) == null) {
            return null;
        }
        return mapP.get(Integer.valueOf(i2));
    }

    public boolean B0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.u0();
    }

    public l0.c C(String str, String str2, int i2) {
        Map<Integer, l0.c> mapR;
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            Map<Integer, l0.c> mapS = cVarS.s();
            if (mapS == null) {
                return null;
            }
            return mapS.get(Integer.valueOf(i2));
        }
        if (!"MGAME".equals(str2) || (mapR = cVarS.r()) == null) {
            return null;
        }
        return mapR.get(Integer.valueOf(i2));
    }

    public boolean C0(String str) {
        c cVarS = s(str);
        if (cVarS == null) {
            return false;
        }
        return ((cVarS.m0() == null || cVarS.m0().b()) && (cVarS.l0() == null || cVarS.l0().b())) ? false : true;
    }

    public l0.b D(String str, String str2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            return cVarS.u();
        }
        if ("MGAME".equals(str2)) {
            return cVarS.t();
        }
        return null;
    }

    public boolean D0(String str) {
        c cVarS;
        if (str == null || str.isEmpty() || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.v0();
    }

    public l0.c E(String str, String str2, int i2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            Map<Integer, l0.c> mapY = cVarS.y();
            return (mapY == null || !mapY.containsKey(Integer.valueOf(i2))) ? cVarS.w() : mapY.get(Integer.valueOf(i2));
        }
        if (!"MGAME".equals(str2)) {
            return null;
        }
        Map<Integer, l0.c> mapX = cVarS.x();
        return (mapX == null || !mapX.containsKey(Integer.valueOf(i2))) ? cVarS.v() : mapX.get(Integer.valueOf(i2));
    }

    public void E0() {
        this.f79b.clear();
        this.f80c.clear();
        this.f81d.clear();
        this.f83f.h();
        this.f84g.clear();
        this.f82e.clear();
    }

    public TreeMap<Float, Integer> F(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.z();
    }

    public TreeMap<Integer, String> G(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.A();
    }

    public TreeMap<Integer, String> H(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.B();
    }

    public TreeMap<Float, Integer> I(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.C();
    }

    public TreeMap<Integer, String> J(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.D();
    }

    public TreeMap<Integer, String> K(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.E();
    }

    public TreeMap<Integer, String> L(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.F();
    }

    public TreeMap<Integer, String> M(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.G();
    }

    public TreeMap<Integer, String> N(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.H();
    }

    public TreeMap<Integer, String> O(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.I();
    }

    public TreeMap<Integer, String> P(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.J();
    }

    public TreeMap<Integer, String> Q(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.K();
    }

    public Map<String, List<a>> R(String str, int i2) {
        Map<String, List<a>> mapL;
        if (str == null || i2 < 0) {
            return null;
        }
        c cVarS = s(str);
        return (cVarS == null || (mapL = cVarS.L(i2)) == null) ? this.f83f.d(i2) : mapL;
    }

    public Map<String, List<a>> S(String str, int i2) {
        e0 e0VarR0 = r0(str, i2);
        if (e0VarR0 == null) {
            return null;
        }
        return e0VarR0.b();
    }

    public g0.c T(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.M();
    }

    public int U(String str) {
        c cVarS;
        if (str == null || str.isEmpty() || (cVarS = s(str)) == null) {
            return -1;
        }
        return cVarS.N();
    }

    public List<a> V() {
        return this.f81d;
    }

    public List<a> W() {
        return this.f80c;
    }

    public int X(String str) {
        c cVarS;
        int i2 = com.xiaomi.joyose.smartop.gamebooster.control.f.f1269g0;
        return (str == null || (cVarS = s(str)) == null) ? i2 : cVarS.O();
    }

    public TreeMap<Float, String> Y(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.P();
    }

    public TreeMap<Integer, TreeMap<Float, String>> Z(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.Q();
    }

    public int a(String str, int i2) {
        if (str == null || i2 < 0) {
            v0.b.c("SmartPhoneTag_JoyoseGameBoosterConfig", "MigtFps2Thresh: invalid parameter");
            return -1;
        }
        b bVar = this.f82e.get(str);
        if (bVar != null) {
            return bVar.d(i2);
        }
        return -1;
    }

    public TreeMap<Integer, TreeMap<Float, String>> a0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.R();
    }

    public void b(a aVar) {
        this.f79b.add(aVar);
    }

    public TreeMap<Integer, TreeMap<Float, String>> b0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.S();
    }

    public void c(a aVar) {
        this.f81d.add(aVar);
    }

    public TreeMap<Integer, TreeMap<Float, String>> c0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.T();
    }

    public void d(a aVar) {
        this.f80c.add(aVar);
    }

    public TreeMap<Integer, TreeMap<Float, String>> d0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.Z();
    }

    public void e(String str, b bVar) {
        if (str == null || bVar == null) {
            v0.b.c("SmartPhoneTag_JoyoseGameBoosterConfig", "addMigtRecord game or record is null");
        } else {
            this.f82e.put(str, bVar);
        }
    }

    public TreeMap<Integer, TreeMap<Float, String>> e0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.a0();
    }

    public void f(String str, Map<String, c> map) {
        if (str == null || map == null) {
            v0.b.c("SmartPhoneTag_JoyoseGameBoosterConfig", "addOverrideGameSceneInfo the game name or overrideRecord is null");
        } else {
            this.f84g.put(str, map);
        }
    }

    public int f0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1;
        }
        return cVarS.U();
    }

    public void g(e0 e0Var) {
        this.f83f.a(e0Var);
    }

    public TreeMap<Integer, TreeMap<Float, String>> g0(String str, int i2) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.V(i2);
    }

    public void h(String str) {
        if (str == null) {
            v0.b.c("SmartPhoneTag_JoyoseGameBoosterConfig", "applyParam: game is null");
            return;
        }
        b bVar = this.f82e.get(str);
        if (bVar != null) {
            bVar.b();
        }
    }

    public TreeMap<Integer, TreeMap<Float, String>> h0(String str, int i2) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.W(i2);
    }

    public boolean i(String str, int i2) {
        c cVarS;
        if (str == null || i2 < 0 || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.a(i2);
    }

    public TreeMap<Integer, TreeMap<Float, String>> i0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.X();
    }

    public boolean j(String str, int i2) {
        c cVarS;
        if (str == null || i2 < 0 || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.b(i2);
    }

    public int j0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1;
        }
        return cVarS.Y();
    }

    public boolean k(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.c();
    }

    public TreeMap<Integer, TreeMap<Float, String>> k0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.b0();
    }

    public boolean l(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return false;
        }
        return cVarS.d();
    }

    public TreeMap<Integer, TreeMap<Float, String>> l0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.c0();
    }

    public boolean m(String str, int i2) {
        if (str == null || i2 < 0) {
            return true;
        }
        c cVarS = s(str);
        if (cVarS == null) {
            return false;
        }
        return cVarS.e(i2);
    }

    public TreeMap<Integer, TreeMap<Float, String>> m0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.d0();
    }

    public boolean n(String str, int i2) {
        String strF;
        if (str == null || i2 < 0) {
            return false;
        }
        c cVarS = s(str);
        return (cVarS == null || (strF = cVarS.f(i2)) == null) ? this.f83f.b(i2) : Boolean.valueOf(strF).booleanValue();
    }

    public e0 n0(String str, int i2) {
        if (str == null || i2 < 0) {
            return null;
        }
        c cVarS = s(str);
        e0 e0VarG0 = cVarS != null ? cVarS.g0(i2) : null;
        return e0VarG0 == null ? this.f83f.e(i2) : e0VarG0;
    }

    public void o(String str) {
        if (str == null) {
            v0.b.c("SmartPhoneTag_JoyoseGameBoosterConfig", "applyParam: game is null");
            return;
        }
        b bVar = this.f82e.get(str);
        if (bVar != null) {
            bVar.c();
        }
    }

    public e0 o0(String str, int i2) {
        return r0(str, i2);
    }

    public void p(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("dump JoyoseGameBoosterConfig:");
        Iterator<a> it = this.f79b.iterator();
        while (it.hasNext()) {
            printWriter.println("the default cmd is " + it.next().toString());
        }
        this.f83f.c(fileDescriptor, printWriter, strArr);
        Iterator<Map.Entry<String, Map<String, c>>> it2 = this.f84g.entrySet().iterator();
        while (it2.hasNext()) {
            String key = it2.next().getKey();
            printWriter.println("the targetFps is " + key);
            for (Map.Entry<String, c> entry : this.f84g.get(key).entrySet()) {
                printWriter.println("the game name is " + entry.getKey());
                entry.getValue().g(fileDescriptor, printWriter, strArr);
            }
        }
        printWriter.println("dump JoyoseGameBoosterConfig end!");
    }

    public float p0(String str, int i2, int i3) {
        c cVarS;
        if (str == null || i2 < 0 || i3 < 0 || (cVarS = s(str)) == null) {
            return 0.0f;
        }
        return cVarS.e0(i2, i3);
    }

    public int q(String str, int i2) {
        c cVarS;
        if (str == null || i2 < 0 || (cVarS = s(str)) == null) {
            return 0;
        }
        return cVarS.r0(i2);
    }

    public float q0(String str, int i2) {
        c cVarS;
        if (str == null || i2 < 0 || (cVarS = s(str)) == null) {
            return 0.0f;
        }
        return cVarS.f0(i2);
    }

    public int r(String str, int i2) {
        c cVarS;
        if (str == null || i2 < 0 || (cVarS = s(str)) == null) {
            return 0;
        }
        return cVarS.s0(i2);
    }

    public float s0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1.0f;
        }
        return cVarS.h0();
    }

    public int t(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1;
        }
        return cVarS.h();
    }

    public float t0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1.0f;
        }
        return cVarS.i0();
    }

    public int u(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return -1;
        }
        return cVarS.i();
    }

    public String u0(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.j0();
    }

    public String v(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.j();
    }

    public int v0(String str, int i2) {
        int iK0;
        if (str == null || i2 < 0) {
            return -1;
        }
        c cVarS = s(str);
        return (cVarS == null || (iK0 = cVarS.k0(i2)) == -1) ? this.f83f.f(i2) : iK0;
    }

    public String w(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.k();
    }

    public String w0(String str) {
        List<e0> list;
        String strSubstring = null;
        if (str == null) {
            return null;
        }
        String strG = this.f83f.g();
        c cVarS = s(str);
        if (cVarS != null && (list = cVarS.f144b) != null && list.size() > 0) {
            int[] iArr = new int[cVarS.f144b.size()];
            for (int i2 = 0; i2 < cVarS.f144b.size(); i2++) {
                iArr[i2] = cVarS.f144b.get(i2).c();
            }
            String string = Arrays.toString(iArr);
            strSubstring = string.substring(1, string.length() - 1);
        }
        v0.b.a("SmartPhoneTag_JoyoseGameBoosterConfig", "The support scene id is " + strG + ", " + strSubstring);
        return strG + "," + strSubstring;
    }

    public String x(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.l();
    }

    public f0 x0(String str, String str2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            return cVarS.m0();
        }
        if ("MGAME".equals(str2)) {
            return cVarS.l0();
        }
        return null;
    }

    public TreeMap<String, TreeMap<String, String>> y(String str) {
        c cVarS;
        if (str == null || (cVarS = s(str)) == null) {
            return null;
        }
        return cVarS.m();
    }

    public TreeMap<Integer, TreeMap<Float, String>> y0(String str, String str2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            return cVarS.o0();
        }
        if ("MGAME".equals(str2)) {
            return cVarS.n0();
        }
        return null;
    }

    public TreeMap<Float, String> z(String str, String str2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            return cVarS.o();
        }
        if ("MGAME".equals(str2)) {
            return cVarS.n();
        }
        return null;
    }

    public TreeMap<Integer, TreeMap<Float, String>> z0(String str, String str2) {
        c cVarS = s(str);
        if (cVarS == null) {
            return null;
        }
        if ("TGAME".equals(str2)) {
            return cVarS.q0();
        }
        if ("MGAME".equals(str2)) {
            return cVarS.p0();
        }
        return null;
    }
}
