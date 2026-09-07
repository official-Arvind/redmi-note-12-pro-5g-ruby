package p0;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import c0.b0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f3739o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static p f3740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f3741q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b0 f3747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f3748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Context f3749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f3751j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3742a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f3743b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3744c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f3745d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f3746e = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3752k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f3753l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Date f3754m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SimpleDateFormat f3755n = null;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                synchronized (p.f3739o) {
                    p.this.p();
                    p.this.f3745d.sendEmptyMessageDelayed(3, 5000L);
                }
                return;
            }
            synchronized (p.f3739o) {
                p pVar = p.this;
                pVar.f3743b = pVar.m();
                p.this.j();
                p.this.h();
                p.this.f3745d.sendEmptyMessageDelayed(2, 60000L);
            }
        }
    }

    private p(Context context) {
        this.f3749h = context;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f3751j = 0.0f;
        this.f3752k = 0;
    }

    private void i() {
        int i2 = this.f3742a;
        if (i2 != this.f3744c) {
            com.xiaomi.joyose.utils.q.g(this.f3749h, this.f3748g, i2, 10);
            this.f3744c = this.f3742a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        TreeMap<Float, String> treeMapA2 = this.f3747f.A2(this.f3748g);
        f3741q = false;
        if (treeMapA2 != null) {
            Iterator<Float> it = treeMapA2.keySet().iterator();
            while (it.hasNext()) {
                float fFloatValue = it.next().floatValue();
                if (this.f3743b < fFloatValue) {
                    break;
                }
                f3741q = true;
                String[] strArrR = r(treeMapA2.get(Float.valueOf(fFloatValue)));
                if (strArrR != null) {
                    this.f3742a = Integer.valueOf(strArrR[0]).intValue();
                    this.f3753l += this.f3755n.format(this.f3754m) + " avg_power: " + this.f3743b + "\r\n";
                }
            }
        }
        i();
        v0.b.a("SmartPhoneTag_GamePowerMonitor", "avg_power: " + this.f3743b + " isPowerMonitorStart: " + f3741q);
    }

    private void k() {
        this.f3744c = -1;
        com.xiaomi.joyose.utils.q.g(this.f3749h, null, -1, 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float m() {
        int i2;
        float f2 = this.f3751j;
        if (f2 == 0.0f || (i2 = this.f3752k) == 0) {
            return 0.0f;
        }
        return f2 / i2;
    }

    public static p n(Context context) {
        if (f3740p == null) {
            f3740p = new p(context);
        }
        return f3740p;
    }

    private float o() {
        float intProperty = ((BatteryManager) this.f3749h.getSystemService("batterymanager")).getIntProperty(2) / 1000;
        if (intProperty < 0.0f) {
            intProperty = -intProperty;
        }
        float f2 = intProperty / 1000.0f;
        this.f3750i = f2;
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        this.f3751j += o();
        this.f3752k++;
    }

    private void q() {
        this.f3747f = b0.r2(this.f3749h);
        k();
        f3741q = false;
    }

    private String[] r(String str) {
        if (str != null) {
            return str.split(";");
        }
        return null;
    }

    public void l(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump Game Dynamic Fps===============");
        printWriter.println("=====Average power consumption is above the threshold====");
    }

    public void s() {
        synchronized (f3739o) {
            Handler handler = this.f3745d;
            if (handler == null) {
                return;
            }
            if (handler.hasMessages(3)) {
                this.f3745d.removeMessages(3);
            }
            this.f3745d.sendEmptyMessage(3);
        }
    }

    public void t() {
        synchronized (f3739o) {
            Handler handler = this.f3745d;
            if (handler == null) {
                return;
            }
            if (handler.hasMessages(2)) {
                this.f3745d.removeMessages(2);
            }
            this.f3745d.sendEmptyMessage(2);
        }
    }

    public void u(String str) {
        HandlerThread handlerThread = this.f3746e;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_GamePowerMonitor", "startWorkThread thread is alive, return");
            return;
        }
        f3741q = false;
        com.xiaomi.joyose.utils.q.e();
        HandlerThread handlerThread2 = new HandlerThread("gamePower_monitor_thread");
        this.f3746e = handlerThread2;
        handlerThread2.start();
        this.f3748g = str;
        this.f3745d = new a(this.f3746e.getLooper());
        this.f3754m = new Date();
        this.f3755n = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        h();
    }

    public void v(String str) {
        if (str.equals("com.lbe.security.miui")) {
            return;
        }
        if (this.f3746e != null) {
            if (this.f3745d.hasMessages(2)) {
                this.f3745d.removeMessages(2);
            }
            if (this.f3745d.hasMessages(3)) {
                this.f3745d.removeMessages(3);
            }
            this.f3746e.quit();
            this.f3746e = null;
        }
        f3741q = false;
        k();
    }
}
