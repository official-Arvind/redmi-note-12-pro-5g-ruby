package p0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static b O;
    private static final Object P = new Object();
    private float M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f3569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TreeMap<Float, Integer> f3570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TreeMap<Float, Integer> f3571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TreeMap<Float, Integer> f3572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TreeMap<Float, Integer> f3573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TreeMap<Float, Integer> f3574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TreeMap<Float, Integer> f3575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TreeMap<Float, Integer> f3576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TreeMap<Float, Integer> f3577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<Integer> f3578k;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f3587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private n0.q f3588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private o0.f f3589v;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f3579l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<String> f3580m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<String> f3581n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f3582o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<String> f3583p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3584q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Handler f3585r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private HandlerThread f3586s = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f3590w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f3591x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3592y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f3593z = 0;
    private int A = 0;
    private int B = 0;
    private int C = 0;
    private int D = 0;
    private int E = 0;
    private int F = 0;
    private int G = 0;
    private int H = 0;
    private int I = 0;
    private int J = 0;
    private int K = 0;
    private int L = 0;
    private int N = 0;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1) {
                synchronized (b.P) {
                    b bVar = b.this;
                    bVar.m(bVar.f3588u);
                    b.this.f3585r.sendEmptyMessageDelayed(1, ((long) b.this.f3584q) * 1000);
                }
                return;
            }
            if (i2 != 2) {
                return;
            }
            synchronized (b.P) {
                b bVar2 = b.this;
                bVar2.n(bVar2.f3589v);
                b.this.f3585r.sendEmptyMessageDelayed(2, ((long) b.this.f3584q) * 1000);
            }
        }
    }

    private b(Context context) {
        this.f3568a = context;
        this.f3569b = b0.r2(context);
    }

    public static b i(Context context) {
        if (O == null) {
            O = new b(context);
        }
        return O;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(n0.q qVar) {
        String strQ = z.p(this.f3568a).q();
        this.M = x.d(this.f3568a).e();
        this.f3570c = qVar.Q(strQ);
        this.f3572e = qVar.z(strQ);
        this.f3573f = qVar.p(strQ);
        this.f3574g = qVar.v(strQ, "aptDof");
        this.f3575h = qVar.v(strQ, "aptbloom");
        this.f3576i = qVar.v(strQ, "aptssao");
        this.f3577j = qVar.I(strQ);
        TreeMap<Float, Integer> treeMap = this.f3570c;
        Float fValueOf = Float.valueOf(0.0f);
        if (treeMap != null && !treeMap.isEmpty()) {
            Iterator<Float> it = this.f3570c.keySet().iterator();
            Float fValueOf2 = fValueOf;
            while (it.hasNext()) {
                float fFloatValue = it.next().floatValue();
                if (this.M < fFloatValue) {
                    break;
                } else {
                    fValueOf2 = Float.valueOf(fFloatValue);
                }
            }
            if (this.f3570c.get(fValueOf2) != null) {
                this.f3590w = this.f3570c.get(fValueOf2).intValue();
            } else {
                this.f3590w = 0;
            }
        }
        TreeMap<Float, Integer> treeMap2 = this.f3572e;
        if (treeMap2 != null && !treeMap2.isEmpty()) {
            Iterator<Float> it2 = this.f3572e.keySet().iterator();
            Float fValueOf3 = fValueOf;
            while (it2.hasNext()) {
                float fFloatValue2 = it2.next().floatValue();
                if (this.M < fFloatValue2) {
                    break;
                } else {
                    fValueOf3 = Float.valueOf(fFloatValue2);
                }
            }
            if (this.f3572e.get(fValueOf3) != null) {
                this.A = this.f3572e.get(fValueOf3).intValue();
            } else {
                this.A = 0;
            }
        }
        TreeMap<Float, Integer> treeMap3 = this.f3573f;
        if (treeMap3 != null && !treeMap3.isEmpty()) {
            Iterator<Float> it3 = this.f3573f.keySet().iterator();
            Float fValueOf4 = fValueOf;
            while (it3.hasNext()) {
                float fFloatValue3 = it3.next().floatValue();
                if (this.M < fFloatValue3) {
                    break;
                } else {
                    fValueOf4 = Float.valueOf(fFloatValue3);
                }
            }
            if (this.f3573f.get(fValueOf4) != null) {
                this.B = this.f3573f.get(fValueOf4).intValue();
            } else {
                this.B = 0;
            }
        }
        TreeMap<Float, Integer> treeMap4 = this.f3574g;
        if (treeMap4 != null && !treeMap4.isEmpty()) {
            Iterator<Float> it4 = this.f3574g.keySet().iterator();
            Float fValueOf5 = fValueOf;
            while (it4.hasNext()) {
                float fFloatValue4 = it4.next().floatValue();
                if (this.M < fFloatValue4) {
                    break;
                } else {
                    fValueOf5 = Float.valueOf(fFloatValue4);
                }
            }
            if (this.f3574g.get(fValueOf5) != null) {
                this.E = this.f3574g.get(fValueOf5).intValue();
            } else {
                this.E = 0;
            }
        } else if (qVar.w()) {
            this.E = -1;
        } else {
            this.E = 0;
        }
        TreeMap<Float, Integer> treeMap5 = this.f3575h;
        if (treeMap5 != null && !treeMap5.isEmpty()) {
            Iterator<Float> it5 = this.f3575h.keySet().iterator();
            Float fValueOf6 = fValueOf;
            while (it5.hasNext()) {
                float fFloatValue5 = it5.next().floatValue();
                if (this.M < fFloatValue5) {
                    break;
                } else {
                    fValueOf6 = Float.valueOf(fFloatValue5);
                }
            }
            if (this.f3575h.get(fValueOf6) != null) {
                this.G = this.f3575h.get(fValueOf6).intValue();
            } else {
                this.G = 0;
            }
        } else if (qVar.u()) {
            this.G = -1;
        } else {
            this.G = 0;
        }
        TreeMap<Float, Integer> treeMap6 = this.f3576i;
        if (treeMap6 != null && !treeMap6.isEmpty()) {
            Iterator<Float> it6 = this.f3576i.keySet().iterator();
            Float fValueOf7 = fValueOf;
            while (it6.hasNext()) {
                float fFloatValue6 = it6.next().floatValue();
                if (this.M < fFloatValue6) {
                    break;
                } else {
                    fValueOf7 = Float.valueOf(fFloatValue6);
                }
            }
            if (this.f3576i.get(fValueOf7) != null) {
                this.I = this.f3576i.get(fValueOf7).intValue();
            } else {
                this.I = 0;
            }
        } else if (qVar.x()) {
            this.I = -1;
        } else {
            this.I = 0;
        }
        TreeMap<Float, Integer> treeMap7 = this.f3577j;
        if (treeMap7 != null && !treeMap7.isEmpty()) {
            Iterator<Float> it7 = this.f3577j.keySet().iterator();
            while (it7.hasNext()) {
                float fFloatValue7 = it7.next().floatValue();
                if (this.M < fFloatValue7) {
                    break;
                } else {
                    fValueOf = Float.valueOf(fFloatValue7);
                }
            }
            if (this.f3577j.get(fValueOf) != null) {
                this.K = this.f3577j.get(fValueOf).intValue();
            } else {
                this.K = 0;
            }
        }
        if (this.f3590w == this.f3591x && this.E == this.F && this.G == this.H && this.I == this.J && this.A == this.D && this.K == this.L && this.B == this.C) {
            return;
        }
        if (!qVar.w()) {
            this.E = 0;
        }
        if (!qVar.R()) {
            this.f3590w = 0;
        }
        if (!qVar.A()) {
            this.A = 0;
        }
        if (!qVar.u()) {
            this.G = 0;
        }
        if (!qVar.x()) {
            this.I = 0;
        }
        if (!qVar.q()) {
            this.B = 0;
        }
        if (!qVar.J()) {
            this.K = 0;
        }
        s.w(this.f3568a).K(this.f3587t, this.f3590w, this.E, this.G, this.I, this.A, this.K, this.B);
        this.f3591x = this.f3590w;
        this.D = this.A;
        this.F = this.E;
        this.H = this.G;
        this.J = this.I;
        this.C = this.B;
        this.L = this.K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(o0.f fVar) {
        String strQ = z.p(this.f3568a).q();
        this.M = x.d(this.f3568a).e();
        ArrayList<Integer> arrayListG = fVar.g();
        this.f3578k = arrayListG;
        if (arrayListG.size() == 2) {
            if (this.M < this.f3578k.get(0).intValue() || this.M > this.f3578k.get(1).intValue()) {
                this.f3592y = 1;
            } else {
                this.f3592y = 0;
            }
            if (this.f3592y != this.f3593z) {
                s.w(this.f3568a).X(this.f3587t, this.f3592y);
                this.f3593z = this.f3592y;
                return;
            }
            return;
        }
        TreeMap<Float, Integer> treeMapH = fVar.h(strQ);
        this.f3571d = treeMapH;
        if (treeMapH != null && !treeMapH.isEmpty()) {
            Float fValueOf = Float.valueOf(0.0f);
            Iterator<Float> it = this.f3571d.keySet().iterator();
            while (it.hasNext()) {
                float fFloatValue = it.next().floatValue();
                if (this.M < fFloatValue) {
                    break;
                } else {
                    fValueOf = Float.valueOf(fFloatValue);
                }
            }
            if (this.f3571d.get(fValueOf) != null) {
                this.f3592y = this.f3571d.get(fValueOf).intValue();
            } else {
                this.f3592y = 0;
            }
        }
        if (this.f3592y != this.f3593z) {
            if (!this.f3589v.i()) {
                this.f3592y = 0;
            }
            s.w(this.f3568a).X(this.f3587t, this.f3592y);
            this.f3593z = this.f3592y;
        }
    }

    public void h() {
        Map<String, n0.q> mapU2 = this.f3569b.u2();
        Map<String, o0.f> mapX2 = this.f3569b.x2();
        Iterator<String> it = mapU2.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n0.q qVar = mapU2.get(it.next());
            if (qVar.R()) {
                List<String> listF = qVar.F();
                for (int i2 = 0; i2 < listF.size(); i2++) {
                    if (!this.f3579l.contains(listF.get(i2))) {
                        this.f3579l.add(listF.get(i2));
                    }
                }
            }
            if (qVar.A()) {
                List<String> listF2 = qVar.F();
                for (int i3 = 0; i3 < listF2.size(); i3++) {
                    if (!this.f3580m.contains(listF2.get(i3))) {
                        this.f3580m.add(listF2.get(i3));
                    }
                }
            }
            if (qVar.q()) {
                List<String> listF3 = qVar.F();
                for (int i4 = 0; i4 < listF3.size(); i4++) {
                    if (!this.f3581n.contains(listF3.get(i4))) {
                        this.f3581n.add(listF3.get(i4));
                    }
                }
            }
            if (qVar.w() || qVar.u() || qVar.x()) {
                List<String> listF4 = qVar.F();
                for (int i5 = 0; i5 < listF4.size(); i5++) {
                    if (!this.f3582o.contains(listF4.get(i5))) {
                        this.f3582o.add(listF4.get(i5));
                    }
                }
            }
            if (qVar.J()) {
                List<String> listF5 = qVar.F();
                for (int i6 = 0; i6 < listF5.size(); i6++) {
                    if (!this.f3583p.contains(listF5.get(i6))) {
                        this.f3583p.add(listF5.get(i6));
                    }
                }
            }
        }
        Iterator<String> it2 = mapX2.keySet().iterator();
        while (it2.hasNext()) {
            o0.f fVar = mapX2.get(it2.next());
            if (fVar.i()) {
                List<String> listF6 = fVar.f();
                for (int i7 = 0; i7 < listF6.size(); i7++) {
                    if (!this.f3579l.contains(listF6.get(i7))) {
                        this.f3579l.add(listF6.get(i7));
                    }
                }
            }
        }
    }

    public void j(String str) {
        HandlerThread handlerThread;
        if (this.f3587t.equals(str) && (handlerThread = this.f3586s) != null && handlerThread.isAlive()) {
            synchronized (P) {
                Handler handler = this.f3585r;
                if (handler == null) {
                    return;
                }
                if (handler.hasMessages(1)) {
                    this.f3591x = 0;
                    this.D = 0;
                    this.C = 0;
                    this.F = -1;
                    this.H = -1;
                    this.J = -1;
                    this.L = -1;
                    this.f3585r.removeMessages(1);
                }
                if (this.f3585r.hasMessages(2)) {
                    this.f3593z = 0;
                    this.f3585r.removeMessages(2);
                }
                if (this.N == 1) {
                    this.f3585r.sendEmptyMessage(1);
                }
                if (this.N == 2) {
                    this.f3585r.sendEmptyMessage(2);
                }
            }
        }
    }

    public void k(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        HandlerThread handlerThread = this.f3586s;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_GameAdaptiveVRSMonitor", "VRSMonitor is alive");
            return;
        }
        if ("com.antutu.benchmark.full".equals(str)) {
            str = "com.antutu.benchmark.full:ue";
        }
        if (this.f3579l.contains(str) || this.f3582o.contains(str) || this.f3580m.contains(str) || this.f3583p.contains(str) || this.f3581n.contains(str)) {
            Map<String, n0.q> mapU2 = this.f3569b.u2();
            Map<String, o0.f> mapX2 = this.f3569b.x2();
            Iterator<String> it = mapU2.keySet().iterator();
            while (it.hasNext()) {
                n0.q qVar = mapU2.get(it.next());
                if (qVar != null && qVar.F().contains(str) && (qVar.w() || qVar.R() || qVar.u() || qVar.x() || qVar.A() || qVar.J() || qVar.q())) {
                    HandlerThread handlerThread2 = new HandlerThread("gameVRSAPT_monitor_thread");
                    this.f3586s = handlerThread2;
                    handlerThread2.start();
                    this.f3587t = str;
                    this.f3588u = qVar;
                    this.N = 1;
                    this.f3585r = new a(this.f3586s.getLooper());
                    HandlerThread handlerThread3 = this.f3586s;
                    if (handlerThread3 != null && handlerThread3.isAlive()) {
                        if (this.f3585r.hasMessages(1)) {
                            this.f3585r.removeMessages(1);
                        }
                        if (!qVar.R() && !qVar.w() && !qVar.u() && !qVar.x() && !qVar.A() && !qVar.J() && !qVar.q()) {
                            break;
                        }
                        this.f3585r.sendEmptyMessage(1);
                        break;
                    }
                    v0.b.a("SmartPhoneTag_GameAdaptiveVRSMonitor", "VRSAPTMonitor is not alive");
                    break;
                }
            }
            Iterator<String> it2 = mapX2.keySet().iterator();
            while (it2.hasNext()) {
                o0.f fVar = mapX2.get(it2.next());
                if (fVar != null && fVar.f().contains(str) && fVar.i()) {
                    HandlerThread handlerThread4 = new HandlerThread("gameVRS_monitor_thread");
                    this.f3586s = handlerThread4;
                    handlerThread4.start();
                    this.f3587t = str;
                    this.f3589v = fVar;
                    this.N = 2;
                    this.f3585r = new a(this.f3586s.getLooper());
                    HandlerThread handlerThread5 = this.f3586s;
                    if (handlerThread5 == null || !handlerThread5.isAlive()) {
                        v0.b.a("SmartPhoneTag_GameAdaptiveVRSMonitor", "VRSMonitor is not alive");
                        return;
                    }
                    if (this.f3585r.hasMessages(2)) {
                        this.f3585r.removeMessages(2);
                    }
                    if (fVar.i()) {
                        this.f3585r.sendEmptyMessage(2);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void l(String str) {
        if (str == null || str.isEmpty() || str.equals("com.lbe.security.miui")) {
            return;
        }
        if ("com.antutu.benchmark.full".equals(str)) {
            str = "com.antutu.benchmark.full:ue";
        }
        v0.b.a("SmartPhoneTag_GameAdaptiveVRSMonitor", "stop VMonitor: " + (this.f3586s != null));
        if (this.f3586s != null) {
            if (this.f3585r.hasMessages(1)) {
                this.f3585r.removeMessages(1);
            }
            if (this.f3585r.hasMessages(2)) {
                this.f3585r.removeMessages(2);
            }
            this.f3586s.quit();
            this.f3586s = null;
            this.f3590w = 0;
            this.f3591x = 0;
            this.f3592y = 0;
            this.f3593z = 0;
            this.A = 0;
            this.D = 0;
            this.B = 0;
            this.C = 0;
            this.E = 0;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            n0.q qVar = this.f3588u;
            if (qVar != null && ((qVar.R() || this.f3588u.w() || this.f3588u.u() || this.f3588u.x() || this.f3588u.A() || this.f3588u.J() || this.f3588u.q()) && this.N == 1)) {
                s.w(this.f3568a).K(str, this.f3590w, this.E, this.G, this.I, this.A, this.K, this.B);
            }
            o0.f fVar = this.f3589v;
            if (fVar != null && fVar.i() && this.N == 2) {
                s.w(this.f3568a).X(str, this.f3592y);
            }
            this.f3588u = null;
            this.f3589v = null;
            this.N = 0;
        }
    }
}
