package p0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import com.xiaomi.joyose.utils.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static a f3552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f3553o = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f3555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f3556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerThread f3557d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n0.q f3560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o0.f f3561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Float, Integer> f3562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, Integer> f3563j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3558e = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3564k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3565l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f3566m = true;

    /* JADX INFO: renamed from: p0.a$a, reason: collision with other inner class name */
    class HandlerC0039a extends Handler {
        public HandlerC0039a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            synchronized (a.f3553o) {
                a.this.k();
                a.this.f3556c.sendEmptyMessageDelayed(0, ((long) a.this.f3558e) * 1000);
            }
        }
    }

    private a(Context context) {
        this.f3556c = null;
        this.f3557d = null;
        this.f3554a = context;
        this.f3555b = b0.r2(context);
        HandlerThread handlerThread = new HandlerThread("gameALR_monitor_thread");
        this.f3557d = handlerThread;
        handlerThread.start();
        this.f3556c = new HandlerC0039a(this.f3557d.getLooper());
        this.f3563j = new HashMap();
    }

    public static a e(Context context) {
        if (f3552n == null) {
            f3552n = new a(context);
        }
        return f3552n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        String str;
        n0.q qVar;
        o0.f fVar;
        this.f3562i = null;
        String strQ = z.p(this.f3554a).q();
        int iIntValue = this.f3563j.getOrDefault(this.f3559f, 0).intValue();
        if (iIntValue == 10005 && (fVar = this.f3561h) != null && fVar.e()) {
            this.f3562i = this.f3561h.d(strQ);
            str = "VK-Mode";
        } else if (iIntValue == 10006 && (qVar = this.f3560g) != null && qVar.t()) {
            this.f3562i = this.f3560g.s(strQ);
            str = "GL-Mode";
        } else {
            o0.f fVar2 = this.f3561h;
            if (fVar2 == null || !fVar2.e()) {
                n0.q qVar2 = this.f3560g;
                if (qVar2 == null || !qVar2.t()) {
                    str = "";
                } else {
                    this.f3562i = this.f3560g.s(strQ);
                    str = "GL-Default";
                }
            } else {
                this.f3562i = this.f3561h.d(strQ);
                str = "VK-Default";
            }
        }
        Map<Float, Integer> map = this.f3562i;
        if (map == null || map.isEmpty()) {
            return;
        }
        Float fValueOf = Float.valueOf(0.0f);
        Iterator<Float> it = this.f3562i.keySet().iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (x.d(this.f3554a).e() < fFloatValue) {
                break;
            } else {
                fValueOf = Float.valueOf(fFloatValue);
            }
        }
        if (this.f3562i.get(fValueOf) != null) {
            this.f3564k = this.f3562i.get(fValueOf).intValue();
        } else {
            this.f3564k = 0;
        }
        v0.b.a("SmartPhoneTag_GameALRMonitor", "ALR updateLevel temp: " + x.d(this.f3554a).e() + ", level: " + this.f3564k + ", lastLvel: " + this.f3565l + ", switch: " + this.f3566m + ", config: " + str);
        s.w(this.f3554a).C(this.f3559f, this.f3566m ? this.f3564k : 0);
        this.f3565l = this.f3564k;
    }

    public boolean f(String str) {
        return com.xiaomi.joyose.utils.x.b(this.f3554a, "alr_status_" + str, false);
    }

    public boolean g(String str) {
        boolean zT;
        for (n0.q qVar : this.f3555b.u2().values()) {
            if (qVar.F().contains(str)) {
                zT = qVar.t();
                v0.b.d("SmartPhoneTag_GameALRMonitor", "isSupportALR: " + zT);
                return zT;
            }
        }
        zT = false;
        v0.b.d("SmartPhoneTag_GameALRMonitor", "isSupportALR: " + zT);
        return zT;
    }

    public void h(String str, int i2) {
        if (i2 == 10005 || i2 == 10006) {
            this.f3563j.put(str, Integer.valueOf(i2));
            v0.b.a("SmartPhoneTag_GameALRMonitor", "setConfigMode " + str + " " + i2);
        }
    }

    public void i(String str, boolean z2) {
        boolean z3;
        com.xiaomi.joyose.utils.x.n(this.f3554a, "alr_status_" + str, z2);
        if (str != this.f3559f || z2 == (z3 = this.f3566m)) {
            return;
        }
        if (z3) {
            s.w(this.f3554a).C(this.f3559f, 0);
        } else {
            s.w(this.f3554a).C(this.f3559f, this.f3564k);
            this.f3565l = this.f3564k;
        }
        this.f3566m = z2;
    }

    public void j(String str) {
        n0.q qVar;
        v0.b.a("SmartPhoneTag_GameALRMonitor", "ALR startALRMonitor: " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f3561h = null;
        for (o0.f fVar : this.f3555b.x2().values()) {
            if (fVar.f().contains(str)) {
                this.f3561h = fVar;
            }
        }
        this.f3560g = null;
        for (n0.q qVar2 : this.f3555b.u2().values()) {
            if (qVar2.F().contains(str)) {
                this.f3560g = qVar2;
                break;
            }
        }
        o0.f fVar2 = this.f3561h;
        if ((fVar2 != null && fVar2.e()) || ((qVar = this.f3560g) != null && qVar.t())) {
            this.f3559f = str;
            if (!this.f3557d.isAlive()) {
                v0.b.a("SmartPhoneTag_GameALRMonitor", "work thread is not alive");
                return;
            }
            if (this.f3556c.hasMessages(0)) {
                this.f3556c.removeMessages(0);
            }
            boolean zG = l0.a.h(this.f3554a).g();
            this.f3566m = zG;
            if (zG) {
                this.f3556c.sendEmptyMessage(0);
                return;
            } else {
                s.w(this.f3554a).C(this.f3559f, 0);
                v0.b.a("SmartPhoneTag_GameALRMonitor", "ALR is not switched on");
                return;
            }
        }
        String str2 = this.f3561h != null ? "vk: " + this.f3561h.e() : "";
        if (this.f3560g != null) {
            str2 = str2 + " gl: " + this.f3560g.t();
        }
        v0.b.a("SmartPhoneTag_GameALRMonitor", "ALR is not supportted " + str2);
        if (this.f3556c.hasMessages(0)) {
            this.f3556c.removeMessages(0);
        }
    }
}
