package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.utils.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f1336m = "SmartPhoneTag_" + h.class.getSimpleName();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f1337n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static h f1338o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1339a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f1345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b0 f1348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f1349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f1350l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<Integer> f1341c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1342d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1343e = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f1340b = new a(y0.a.a().getLooper());

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            synchronized (h.f1337n) {
                if (h.this.f1344f) {
                    int iJ = h.this.j();
                    if (iJ >= 0) {
                        if (iJ > 120) {
                            iJ = 120;
                        }
                        h.this.o(iJ);
                        v0.b.a(h.f1336m, "FPS iS: " + iJ);
                        try {
                            k0.d.n(h.this.f1339a).p(iJ);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            f.v(h.this.f1339a).y().d(iJ, h.this.f1347i);
                            v0.b.a(h.f1336m, "TGameModeRecommendController#onFPSUpdate, time consume: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            v0.b.c(h.f1336m, "fps error");
                        }
                    }
                    h.this.f1340b.sendEmptyMessageDelayed(1, ((long) h.this.f1342d) * 1000);
                }
            }
        }
    }

    private h(Context context) {
        this.f1350l = new ArrayList();
        this.f1339a = context;
        this.f1348j = b0.r2(context);
        this.f1349k = g.J(context);
        this.f1350l = b0.r2(context).B3();
    }

    private void i(int i2) throws Throwable {
        com.xiaomi.joyose.utils.j.l("/sys/module/migt/parameters/migt_thresh", new String[]{String.valueOf(i2)}, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() throws Throwable {
        float f2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iA = y.d.a();
        float f3 = (float) ((jCurrentTimeMillis - this.f1345g) / 1000.0d);
        if (f3 <= 0.0f || iA <= 0) {
            f2 = -1.0f;
        } else {
            f2 = (iA - this.f1346h) / f3;
            this.f1346h = iA;
            this.f1345g = jCurrentTimeMillis;
        }
        p0.g.h(this.f1339a).k(f2);
        p0.f.e(this.f1339a).h(f2);
        return Math.round(f2);
    }

    public static h k(Context context) {
        if (f1338o == null) {
            f1338o = new h(context);
        }
        return f1338o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o(int i2) throws Throwable {
        this.f1341c.add(Integer.valueOf(i2));
        if (this.f1341c.size() < 10) {
            return 1;
        }
        int iA = k0.c.a(this.f1341c);
        f.v(this.f1339a).z().e(this.f1347i, iA);
        if (iA != this.f1343e) {
            this.f1343e = iA;
            p(iA);
            if (this.f1350l.contains(this.f1347i)) {
                x.t(this.f1339a, "CALCULATE_TARGET_FPS_" + this.f1347i, String.valueOf(iA));
                if (this.f1348j.l4(this.f1347i)) {
                    int iK = this.f1349k.K(this.f1347i);
                    if (iK != -1) {
                        this.f1349k.y(iK, this.f1347i);
                    }
                } else {
                    this.f1349k.y(10001, this.f1347i);
                }
                if (y.b.f4262b.contains(this.f1347i) && com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f1339a).b(this.f1347i)) {
                    this.f1349k.y(10005, this.f1347i);
                }
            }
            f.v(this.f1339a).s().h(iA);
            k0.d.n(this.f1339a).s(iA, this.f1347i);
            v0.b.a(f1336m, "TARGET FPS CHANGE: " + iA);
        }
        this.f1341c.clear();
        return 1;
    }

    private void p(int i2) throws Throwable {
        int iB = this.f1348j.b(this.f1347i, i2);
        if (iB > 0) {
            i(iB);
        }
    }

    public boolean l() {
        return this.f1344f;
    }

    public void m(String str) {
        a aVar;
        synchronized (f1337n) {
            if (!this.f1344f && (aVar = this.f1340b) != null) {
                if (aVar.hasMessages(1)) {
                    this.f1340b.removeMessages(1);
                }
                this.f1343e = -1;
                boolean z2 = y.d.a() != -1;
                this.f1344f = z2;
                if (z2) {
                    this.f1347i = str;
                    this.f1341c.clear();
                    this.f1345g = System.currentTimeMillis();
                    this.f1346h = y.d.a();
                    this.f1340b.sendEmptyMessageDelayed(1, ((long) this.f1342d) * 1000);
                }
            }
        }
    }

    public void n() {
        synchronized (f1337n) {
            this.f1344f = false;
            if (this.f1340b.hasMessages(1)) {
                this.f1340b.removeMessages(1);
            }
            f.v(this.f1339a).y().e();
        }
    }

    public void q(int i2) {
        this.f1342d = i2;
    }
}
