package k0;

import com.xiaomi.joyose.utils.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Integer> f3161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f3165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BlockingQueue<a> f3166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f3167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3168i = false;

    public class a {
        private String A;
        private String B;
        private String C;
        private int H;
        private int I;
        private float J;
        private String U;
        private boolean V;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3174e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f3175f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3176g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f3177h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f3178i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f3179j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f3180k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f3182m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f3183n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f3184o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f3185p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f3186q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f3187r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private String f3188s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private String f3189t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private String f3190u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private float f3191v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private String f3192w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f3193x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f3195z;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<String> f3181l = new CopyOnWriteArrayList();

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<Integer> f3194y = new ArrayList();
        private int D = -1;
        private int E = -1;
        private int F = -1;
        private int G = -1;
        private String K = "-1";
        private int L = -1;
        private int M = -1;
        private int N = -1;
        private int O = -1;
        private int P = -1;
        private int Q = -1;
        private int R = -1;
        private String S = "-1";
        private int T = -1;
        private int W = -1;
        private double X = -1.0d;
        private String Y = null;
        private boolean Z = false;

        public a(String str) {
            this.f3169a = str;
        }

        public void A(String str) {
            this.f3177h = str;
        }

        public void B(String str) {
            this.f3193x = str;
        }

        public void C(int i2) {
            this.W = i2;
        }

        public void D(float f2) {
            this.f3191v = f2;
        }

        public void E(int i2) {
            this.I = i2;
        }

        public void F(String str) {
            this.f3183n = str;
        }

        public void G(String str) {
            this.f3184o = str;
        }

        public void H(String str) {
            this.f3188s = str;
        }

        public void I(int i2) {
            this.N = i2;
        }

        public void J(boolean z2) {
            this.V = z2;
        }

        public void K(String str) {
            this.f3178i = str;
        }

        public void L(float f2) {
            this.J = f2;
        }

        public void M(String str) {
            this.S = str;
        }

        public void N(String str) {
            this.K = str;
        }

        public void O(int i2) {
            this.F = i2;
        }

        public void P(int i2) {
            this.f3171b = i2;
        }

        public void Q(String str) {
            this.C = str;
        }

        public void R(String str) {
            this.A = str;
        }

        public void S(int i2) {
            this.O = i2;
        }

        public void T(String str) {
            this.f3182m = str;
        }

        public void U(int i2) {
            this.L = i2;
        }

        public void V(String str) {
            this.f3189t = str;
        }

        public void W(int i2) {
            this.R = i2;
        }

        public void X(int i2) {
            this.D = i2;
        }

        public void Y(int i2) {
            this.Q = i2;
        }

        public void Z(double d2) {
            this.X = d2;
        }

        public int a() {
            return this.P;
        }

        public void a0(String str) {
            this.f3186q = str;
        }

        public String b() {
            return this.f3169a;
        }

        public void b0(String str) {
            this.f3187r = str;
        }

        public int c() {
            return this.N;
        }

        public void c0(int i2) {
            this.M = i2;
        }

        public String d() {
            return this.S;
        }

        public void d0(String str) {
            this.B = str;
        }

        public String e() {
            return this.K;
        }

        public void e0(int i2) {
            this.E = i2;
        }

        public String f() {
            return this.C;
        }

        public void f0(String str) {
            this.f3179j = str;
        }

        public int g() {
            return this.O;
        }

        public void g0(String str) {
            this.f3190u = str;
        }

        public List<String> h() {
            return this.f3181l;
        }

        public void h0(String str) {
            this.f3195z = str;
        }

        public int i() {
            return this.L;
        }

        public void i0(int i2) {
            this.T = i2;
        }

        public int j() {
            return this.R;
        }

        public void j0(String str) {
            this.f3180k = str;
        }

        public int k() {
            return this.Q;
        }

        public void k0(String str) {
            this.f3192w = str;
        }

        public int l() {
            return this.M;
        }

        public int m() {
            return this.E;
        }

        public List<Integer> n() {
            return this.f3194y;
        }

        public int o() {
            return this.T;
        }

        public void p() {
            q.a aVarA = q.a();
            if (aVarA == null || !aVarA.f1698a.equals(this.f3169a)) {
                this.Y = null;
            } else {
                this.Y = aVarA.toString();
            }
        }

        public void q(int i2) {
            this.P = i2;
        }

        public void r(boolean z2) {
            this.Z = z2;
        }

        public void s(String str) {
            this.U = str;
        }

        public void t(String str) {
            this.f3185p = str;
        }

        public String toString() {
            String str = "time: " + this.C + " packageName: " + this.f3169a + " targetFPS: " + this.E + " limitFPS: " + this.F + " lastTargetFPS: " + this.G + " realTargetFPS: " + this.D + "  currentFPS: " + this.H + " FPSGap: " + this.I + " jankPercent: " + this.J + "%\nPaintQuality: " + this.L + " SpecialEffects: " + this.M + " HighDefinition: " + this.N + " MultiThread: " + this.O + " AntiAliasing: " + this.P + " RoleStroke: " + this.Q + " PictureStyle: " + this.R + " VideoRecord: " + this.T + "\nDPI: " + this.W + " scale: " + this.X + "\nlastSceneId: " + this.K + " lastPlayerNum: " + this.S + "\n";
            if (this.Y != null) {
                str = str + "dfps: " + this.Y + "\n";
            }
            String str2 = "L1:\nboosterPolicy: " + this.f3185p + " glkMax: " + this.f3183n + " glkMin: " + this.f3184o + "\ncurrentCPUFreq: " + this.f3172c + "\ncpu_dcvsh_freq_limit: " + this.f3173d + "\ngovernorInfo: " + this.f3188s + " cpu_scaling_max_freq: " + this.f3174e + " cpu_scaling_min_freq: " + this.f3175f + "\ncpu_online_info: " + this.f3176g + "\ndownmigrate: " + this.f3186q + " upmigrate: " + this.f3187r + "\nisolateCores: " + this.f3178i + "\ncurrentGPUFreq: " + this.f3177h + " currentDDRFreq: " + this.f3192w + "\nperfMode: " + this.f3189t + " sconfig: " + this.f3190u + "\ntemperature: " + this.f3179j + " virtual_sensor_temp: " + this.f3180k + "\ndisplayRefreshRate: " + this.f3191v + "\nbatteryLevel: " + this.U + " isCharging: " + this.V + "\ncustom node:\n" + this.f3193x + "\nnetDelay: " + this.f3182m + "\n";
            String str3 = "L2:\nIs32bitApp:" + this.Z + "\ntidCore:\n" + this.f3195z + "\nmainThreadOnBLCoreInfo: \n" + this.A + "\n";
            String str4 = "L3:\n" + this.B + "\n";
            int i2 = this.f3171b;
            if (i2 == 1) {
                return str + str2;
            }
            if (i2 == 2) {
                return str + str2 + str3;
            }
            if (i2 != 3) {
                return "error";
            }
            return str + str2 + str3 + str4;
        }

        public void u(String str) {
            this.f3173d = str;
        }

        public void v(String str) {
            this.f3176g = str;
        }

        public void w(String str) {
            this.f3174e = str;
        }

        public void x(String str) {
            this.f3175f = str;
        }

        public void y(String str) {
            this.f3172c = str;
        }

        public void z(int i2) {
            this.H = i2;
        }
    }

    public e(String str, List<Integer> list, int i2, int i3, int i4, BlockingQueue<a> blockingQueue, List<String> list2) {
        this.f3160a = str;
        this.f3161b = list;
        this.f3162c = i2;
        this.f3163d = i3;
        this.f3164e = i4;
        this.f3166g = blockingQueue;
        this.f3165f = list2;
        this.f3167h = new a(str);
    }

    public BlockingQueue<a> a() {
        return this.f3166g;
    }

    public a b() {
        return this.f3167h;
    }

    public String c() {
        return this.f3160a;
    }

    public List<Integer> d() {
        return this.f3161b;
    }

    public boolean e() {
        return this.f3168i;
    }

    public List<String> f() {
        return this.f3165f;
    }

    public int g() {
        return this.f3164e;
    }

    boolean h(int i2) {
        return this.f3163d == i2;
    }

    boolean i(int i2) {
        return this.f3162c == i2;
    }

    public void j(boolean z2) {
        this.f3168i = z2;
        v0.b.a("DLC", "gaming: " + z2);
    }
}
