package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.media.AudioManager;
import c0.b0;
import com.xiaomi.joyose.utils.v;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f1352s0 = "SmartPhoneTag_" + i.class.getSimpleName();
    private b R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1353a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1357c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1377m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f1385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f1387r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1355b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1359d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1361e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1363f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1365g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1367h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1369i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1371j = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1389s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f1390t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f1391u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1392v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1393w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f1394x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f1395y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f1396z = 0;
    private long A = 0;
    private long B = 0;
    private int C = -1;
    private int D = 0;
    private int E = 0;
    private int F = 0;
    private int G = 0;
    private int H = 0;
    private int I = 0;
    private int J = -1;
    private int K = -1;
    private int L = 0;
    private int M = 0;
    private int N = 0;
    private int O = 0;
    private int P = 0;
    private int Q = 0;
    public double S = 0.0d;
    public double T = 0.0d;
    public double U = 0.0d;
    public int V = 0;
    public int W = 0;
    public double X = 0.0d;
    public double Y = 0.0d;
    public double Z = 0.0d;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public double f1354a0 = 0.0d;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1356b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f1358c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f1360d0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f1362e0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f1364f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f1366g0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private long f1368h0 = -1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f1370i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1372j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int[] f1374k0 = new int[12];

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f1376l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public List<e> f1378m0 = new ArrayList();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private List<d> f1380n0 = new ArrayList();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private List<a> f1382o0 = new ArrayList();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private List<c> f1384p0 = new ArrayList();

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List<f> f1386q0 = new ArrayList();

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private List<f> f1388r0 = new ArrayList();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1399c;

        public a(long j2, int i2, int i3) {
            this.f1397a = j2;
            this.f1398b = i2;
            this.f1399c = i3;
        }
    }

    static class b extends HashMap<String, Object> {
        public b() {
            a();
        }

        public void a() {
            clear();
            put("thermalSwitch", null);
            put("targetFpsSwitch", null);
        }

        public void b(String str) {
            put(str, null);
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1403c;

        public c(long j2, int i2, int i3) {
            this.f1401a = j2;
            this.f1402b = i2;
            this.f1403c = i3;
        }
    }

    class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1408d;

        public d(long j2, int i2, int i3, int i4) {
            this.f1405a = j2;
            this.f1406b = i2;
            this.f1407c = i3;
            this.f1408d = i4;
        }
    }

    class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1413d;

        public e(long j2, int i2) {
            this.f1410a = j2;
            this.f1412c = i2;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1416b;

        public f(long j2, int i2) {
            this.f1415a = j2;
            this.f1416b = i2;
        }
    }

    public i(String str) {
        this.f1353a = str;
    }

    private String a(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (i2 < iArr.length - 1) {
                stringBuffer.append(iArr[i2] + ",");
            } else {
                stringBuffer.append(iArr[i2]);
            }
        }
        return stringBuffer.toString();
    }

    private boolean h(int i2, int i3) {
        return i2 > 0 && i2 >= i3;
    }

    private int r0(int i2) {
        if (i2 <= 0) {
            return 0;
        }
        int i3 = i2 / 60;
        if (i3 > 5) {
            return 5;
        }
        return i3;
    }

    public int A() {
        return this.f1362e0;
    }

    public int B() {
        return this.D;
    }

    public long C() {
        return this.A;
    }

    public String D() {
        return this.f1355b;
    }

    public boolean E() {
        return this.f1360d0;
    }

    public boolean F() {
        return this.f1361e;
    }

    public int G() {
        return this.f1373k;
    }

    public int H() {
        return this.f1381o;
    }

    public int I() {
        return this.f1377m;
    }

    public int J() {
        return this.f1379n;
    }

    public float K(int i2) {
        if (this.f1384p0.size() <= 0) {
            return 0.0f;
        }
        int i3 = 0;
        c cVar = null;
        float f2 = 0.0f;
        for (c cVar2 : this.f1384p0) {
            if (cVar2.f1402b == i2) {
                if (f2 != 0.0f) {
                    long j2 = (cVar2.f1401a - cVar.f1401a) / 1000;
                    if (j2 > 1) {
                        long j3 = j2 - 1;
                        f2 += ((long) cVar.f1403c) * j3;
                        i3 = (int) (((long) i3) + j3);
                    }
                }
                f2 += cVar2.f1403c;
                i3++;
                cVar = cVar2;
            }
        }
        return f2 / i3;
    }

    public int L() {
        return this.f1375l;
    }

    public int M() {
        return this.N;
    }

    public int N(Context context) {
        int streamVolume = ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
        return v.a() == 0 ? (streamVolume + 5) / 10 : streamVolume;
    }

    public int O() {
        return this.f1365g;
    }

    public int P() {
        return this.K;
    }

    public int Q() {
        return this.M;
    }

    public int R() {
        return this.Q;
    }

    public int S() {
        return this.P;
    }

    public int T() {
        return this.J;
    }

    public int U() {
        return this.L;
    }

    public void V() {
        if (X()) {
            return;
        }
        this.R.b("targetFpsSwitch");
        this.R.b("thermalSwitch");
        if (this.f1365g > 0) {
            f("targetFpsSwitch", this.f1365g + "," + this.A);
        }
    }

    public void W() {
        d0(-1);
        f0(-1);
        h0(-1);
        a0(-1);
    }

    public boolean X() {
        b bVar = this.R;
        return bVar == null || bVar.isEmpty();
    }

    public void Y(long j2, int i2) {
        if (this.f1366g0 <= 0) {
            this.f1366g0 = j2;
            this.f1362e0 = i2;
        }
        this.f1368h0 = j2;
        this.f1364f0 = i2;
    }

    public void Z(int i2, int i3, int i4) {
        String str;
        v0.b.a(f1352s0, "restoreRecordGameInfo");
        this.A = System.currentTimeMillis();
        this.D = q0.i.c();
        this.H = y.d.a();
        this.f1361e = true;
        this.f1366g0 = -1L;
        this.f1368h0 = -1L;
        this.f1370i0 = q0.b.e();
        this.V = i4;
        this.f1363f = false;
        int i5 = this.f1365g;
        if (i5 > 0 && (str = this.f1359d) != null) {
            q0.h.s(str, i5, i2, i3);
        }
        V();
    }

    public void a0(int i2) {
        this.f1383p = i2;
    }

    public void b(int i2) {
        if (this.f1382o0.size() >= 100) {
            v0.b.a(f1352s0, "the appear player buffer is full to clear");
            this.f1382o0.clear();
        }
        this.f1382o0.add(new a(System.currentTimeMillis(), this.f1390t, i2));
        this.f1393w = i2;
        v0.b.a(f1352s0, "The current appear player is " + i2);
    }

    public void b0(int i2) {
        this.C = i2;
    }

    public void c(int i2) {
        if (this.f1384p0.size() >= 5000) {
            v0.b.a(f1352s0, "the fps history buffer is full to clear");
            this.f1384p0.clear();
        }
        this.f1384p0.add(new c(System.currentTimeMillis(), this.f1390t, i2));
        this.f1391u = i2;
        v0.b.a(f1352s0, "The fps is " + i2);
    }

    public void c0(boolean z2) {
        this.f1360d0 = z2;
    }

    public void d(int i2) {
        if (this.f1386q0.size() >= 500) {
            v0.b.a(f1352s0, "the heavy tid history buffer is full to clear");
            this.f1386q0.clear();
        }
        this.f1386q0.add(new f(System.currentTimeMillis(), i2));
        v0.b.a(f1352s0, "The heavy tid is " + i2);
    }

    public void d0(int i2) {
        this.f1373k = i2;
    }

    public void e(int i2, int i3) {
        if (this.f1380n0.size() >= 1000) {
            v0.b.a(f1352s0, "the net delay history buffer is full to clear");
            this.f1380n0.clear();
        }
        this.f1380n0.add(new d(System.currentTimeMillis(), i2, this.f1390t, i3));
        this.f1392v = i2;
        v0.b.a(f1352s0, "The net delay is " + i2);
    }

    public void e0(int i2) {
        this.f1381o = i2;
    }

    public void f(String str, Object obj) {
        String str2;
        if (X() || obj == null) {
            return;
        }
        Object obj2 = this.R.get(str);
        str.hashCode();
        if (str.equals("thermalSwitch") || str.equals("targetFpsSwitch")) {
            if (obj2 == null) {
                str2 = (String) obj;
            } else {
                str2 = obj2 + ";" + obj;
            }
            this.R.put(str, str2);
        }
    }

    public void f0(int i2) {
        this.f1377m = i2;
    }

    public void g(int i2) {
        if (this.f1378m0.size() >= 500) {
            v0.b.a(f1352s0, "the scene id history buffer is full to clear");
            this.f1378m0.clear();
        }
        this.f1378m0.add(new e(System.currentTimeMillis(), i2));
        this.f1389s = this.f1390t;
        this.f1390t = i2;
        v0.b.a(f1352s0, "The scene id is " + this.f1390t);
    }

    public void g0(int i2) {
        this.f1379n = i2;
    }

    public void h0(int i2) {
        this.f1375l = i2;
    }

    public boolean i() {
        Iterator<d> it = this.f1380n0.iterator();
        while (it.hasNext()) {
            if (it.next().f1408d == y.d.f4280h) {
                return true;
            }
        }
        return false;
    }

    public void i0(int i2) {
        v0.b.a(f1352s0, "game set tFps is: " + i2);
        this.f1365g = i2;
    }

    public void j() {
        this.A = 0L;
        this.D = 0;
        this.H = 0;
        this.F = 0;
        this.G = 0;
        this.B = 0L;
        this.E = 0;
        this.I = 0;
        this.C = 0;
        this.f1360d0 = false;
        this.f1355b = null;
        this.f1359d = null;
        this.f1361e = false;
        this.f1363f = false;
        this.f1362e0 = 0;
        this.f1364f0 = 0;
        this.f1366g0 = -1L;
        this.f1368h0 = -1L;
        this.f1370i0 = 0;
        this.f1372j0 = false;
        this.f1367h = 0;
        this.V = 0;
        this.W = 0;
        this.S = 0.0d;
        this.T = 0.0d;
        this.U = 0.0d;
        this.f1392v = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1374k0;
            if (i2 >= iArr.length) {
                break;
            }
            iArr[i2] = 0;
            i2++;
        }
        this.f1376l0 = false;
        this.f1378m0.clear();
        this.f1380n0.clear();
        this.f1382o0.clear();
        this.f1384p0.clear();
        this.f1386q0.clear();
        this.f1388r0.clear();
        this.J = -1;
        this.K = -1;
        this.L = 0;
        this.M = 0;
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        b bVar = this.R;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void j0(int i2) {
        this.K = i2;
    }

    public void k(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("The GameBoosterRecord packageName is " + this.f1353a);
        printWriter.println("The last update time is " + this.f1385q);
        printWriter.println("The current update time is " + this.f1387r);
        printWriter.println("The mLastSceneId = " + this.f1389s + " mCurrentSceneId = " + this.f1390t);
        StringBuilder sb = new StringBuilder();
        sb.append("The current update time is ");
        sb.append(this.f1387r);
        printWriter.println(sb.toString());
    }

    public void k0(int i2) {
        this.M = i2;
    }

    public void l(boolean z2) {
        b bVar;
        if (z2 && this.R == null) {
            this.R = new b();
        } else {
            if (z2 || (bVar = this.R) == null) {
                return;
            }
            bVar.clear();
            this.R = null;
        }
    }

    public void l0(int i2) {
        this.Q = i2;
    }

    public int m() {
        return this.f1383p;
    }

    public void m0(int i2) {
        this.P = i2;
    }

    public int n() {
        return this.f1370i0;
    }

    public void n0(int i2) {
        this.J = i2;
    }

    public long o() {
        return this.f1368h0;
    }

    public void o0(int i2) {
        this.L = i2;
    }

    public long p() {
        return this.f1366g0;
    }

    public void p0(String str, int i2, int i3, int i4) {
        this.f1361e = true;
        this.f1363f = false;
        this.A = System.currentTimeMillis();
        this.D = q0.i.c();
        this.H = y.d.a();
        this.f1370i0 = q0.b.e();
        this.N = y.d.a();
        this.V = i4;
        this.f1359d = str;
        int i5 = this.f1365g;
        if (i5 > 0 && str != null) {
            q0.h.s(str, i5, i2, i3);
        }
        V();
    }

    public int q() {
        return this.O;
    }

    public void q0(int i2) {
        this.B = System.currentTimeMillis();
        this.E = q0.i.c();
        this.I = y.d.a();
        this.W = i2;
        this.O = y.d.a();
        String str = this.f1359d;
        if (str != null) {
            q0.h.u(this, str);
        }
        v0.b.a(f1352s0, "mAvageFpsRate = " + this.S + " mLowFpsRate = " + this.T + " mSlewRate = " + this.U);
        this.f1361e = false;
    }

    public Map<String, Object> r() {
        return this.R;
    }

    public float s(b0 b0Var) {
        if (b0Var == null) {
            return 0.0f;
        }
        d dVar = null;
        if (this.f1380n0.size() <= 0) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = 0;
        for (d dVar2 : this.f1380n0) {
            if (!b0Var.q0(this.f1353a, dVar2.f1407c)) {
                v0.b.a("GameBoosterController", "the sceneId " + dVar2.f1407c + " not belong to start scene");
            } else if (dVar2.f1408d == y.d.f4280h) {
                if (dVar != null) {
                    long j2 = (dVar2.f1405a - dVar.f1405a) / 1000;
                    if (j2 > 1) {
                        long j3 = j2 - 1;
                        i2 = (int) (((long) i2) + (((long) dVar.f1406b) * j3));
                        i3 = (int) (((long) i3) + j3);
                    }
                }
                i3++;
                i2 += dVar2.f1406b;
                dVar = dVar2;
            }
        }
        if (dVar != null) {
            long j4 = (this.B - dVar.f1405a) / 1000;
            if (j4 > 1) {
                long j5 = j4 - 1;
                i2 = (int) (((long) i2) + (((long) dVar.f1406b) * j5));
                i3 = (int) (((long) i3) + j5);
            }
        }
        return i2 / i3;
    }

    public void s0(String str, String str2) {
        this.f1355b = str;
        this.f1357c = str2;
    }

    public int t() {
        return this.f1364f0;
    }

    public int u() {
        return this.E;
    }

    public long v() {
        return this.B;
    }

    public String w() {
        int[] iArr = new int[6];
        d dVar = null;
        if (this.f1380n0.size() <= 0) {
            return null;
        }
        for (d dVar2 : this.f1380n0) {
            if (dVar != null) {
                long j2 = (dVar2.f1405a - dVar.f1405a) / 1000;
                if (j2 > 1) {
                    int iR0 = r0(dVar.f1406b);
                    iArr[iR0] = (int) (((long) iArr[iR0]) + (j2 - 1));
                }
            }
            int iR1 = r0(dVar2.f1406b);
            iArr[iR1] = iArr[iR1] + 1;
            dVar = dVar2;
        }
        if (dVar != null) {
            long j3 = (this.B - dVar.f1405a) / 1000;
            if (j3 > 1) {
                int iR2 = r0(dVar.f1406b);
                iArr[iR2] = (int) (((long) iArr[iR2]) + (j3 - 1));
            }
        }
        return a(iArr);
    }

    public String x(b0 b0Var) {
        d dVar = null;
        if (b0Var == null) {
            return null;
        }
        int[] iArr = new int[6];
        if (this.f1380n0.size() <= 0) {
            return null;
        }
        for (d dVar2 : this.f1380n0) {
            if (!b0Var.q0(this.f1353a, dVar2.f1407c)) {
                v0.b.a("GameBoosterController", "the sceneId " + dVar2.f1407c + " not belong to start scene");
            } else if (dVar2.f1408d == y.d.f4280h) {
                if (dVar != null) {
                    long j2 = (dVar2.f1405a - dVar.f1405a) / 1000;
                    if (j2 > 1) {
                        int iR0 = r0(dVar.f1406b);
                        iArr[iR0] = (int) (((long) iArr[iR0]) + (j2 - 1));
                    }
                }
                int iR1 = r0(dVar2.f1406b);
                iArr[iR1] = iArr[iR1] + 1;
                dVar = dVar2;
            }
        }
        if (dVar != null) {
            long j3 = (this.B - dVar.f1405a) / 1000;
            if (j3 > 1) {
                int iR2 = r0(dVar.f1406b);
                iArr[iR2] = (int) (((long) iArr[iR2]) + (j3 - 1));
            }
        }
        return a(iArr);
    }

    public int y(int i2) {
        int i3 = 0;
        if (this.f1380n0.size() <= 0) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f1380n0) {
            if (dVar != null) {
                long j2 = (dVar2.f1405a - dVar.f1405a) / 1000;
                if (j2 > 1 && h(dVar.f1406b, i2)) {
                    i3 = (int) (((long) i3) + (j2 - 1));
                }
            }
            if (h(dVar2.f1406b, i2)) {
                i3++;
            }
            dVar = dVar2;
        }
        if (dVar == null) {
            return i3;
        }
        long j3 = (this.B - dVar.f1405a) / 1000;
        return (j3 <= 1 || !h(dVar.f1406b, i2)) ? i3 : (int) (((long) i3) + (j3 - 1));
    }

    public int z() {
        return this.C;
    }
}
