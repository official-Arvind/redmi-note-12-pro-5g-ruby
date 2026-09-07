package d0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.k;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import java.util.Map;
import java.util.TreeMap;
import p0.o;
import p0.t;
import v0.b;
import y.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2835e = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile a f2836f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2838b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f2839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f2840d;

    /* JADX INFO: renamed from: d0.a$a, reason: collision with other inner class name */
    class HandlerC0023a extends Handler {
        public HandlerC0023a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String strQ = f.v(a.this.f2837a).q();
            if (!f.v(a.this.f2837a).l(strQ)) {
                a.this.o();
                return;
            }
            try {
                a.this.h(strQ);
            } catch (Throwable th) {
                b.c(a.f2835e, th.getMessage());
            }
            int i2 = message.what;
            if (i2 == 1) {
                a.this.f2840d.sendEmptyMessageDelayed(1, 10000L);
                return;
            }
            if (i2 != 2) {
                return;
            }
            b.a(a.f2835e, "cgame: " + strQ + " " + z.p(a.this.f2837a).m());
            b.f(a.f2835e, "cgame: " + strQ + " " + z.p(a.this.f2837a).m());
            if (b0.r2(a.this.f2837a).l4(strQ)) {
                int iK = g.J(a.this.f2837a).K(strQ);
                if (iK != -1) {
                    g.J(a.this.f2837a).y(iK, strQ);
                }
            } else {
                g.J(a.this.f2837a).b0(strQ);
                g.J(a.this.f2837a).y(1004, strQ);
            }
            if (a.this.f2838b) {
                return;
            }
            a.this.o();
        }
    }

    private a(Context context) {
        this.f2837a = context;
    }

    private void g() throws Exception {
        int i2 = Settings.System.getInt(this.f2837a.getContentResolver(), "game_iris_status", 0);
        if (i2 != 0) {
            this.f2838b = false;
            if (i2 == 2) {
                h(f.v(this.f2837a).q());
            }
            throw new Exception("cgame but enhance");
        }
        if (com.xiaomi.joyose.enhance.a.p(this.f2837a).y()) {
            com.xiaomi.joyose.enhance.a.p(this.f2837a).z(this.f2838b);
        }
        Handler handler = this.f2840d;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(2, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        Map<String, Map<Integer, TreeMap<Float, Integer>>> mapG1 = b0.r2(this.f2837a).g1();
        if (mapG1.containsKey(str)) {
            if (!this.f2838b) {
                q.g(this.f2837a, null, -1, 15);
                k.i(this.f2837a, str);
                f.v(this.f2837a).o();
                f.v(this.f2837a).p();
                return;
            }
            Map<Integer, TreeMap<Float, Integer>> map = mapG1.get(str);
            if (map == null || map.size() == 0) {
                return;
            }
            int iK = k(map.get(Integer.valueOf(Integer.parseInt(x.h(this.f2837a, "TARGET_FPS_" + str, "0")))));
            t.k(this.f2837a).u(str);
            o.i(this.f2837a).m(str);
            q.e();
            q.g(this.f2837a, str, iK, 14);
            int iB = q.b(this.f2837a, str);
            k.c(this.f2837a, str);
            k.f(this.f2837a, str, iK, iB);
        }
    }

    private int k(TreeMap<Float, Integer> treeMap) {
        int iIntValue = -1;
        if (treeMap == null) {
            return -1;
        }
        float fC = q.c(this.f2837a);
        for (Float f2 : treeMap.keySet()) {
            if (fC < f2.floatValue()) {
                break;
            }
            iIntValue = treeMap.get(f2).intValue();
        }
        return iIntValue;
    }

    public static a l(Context context) {
        if (f2836f == null) {
            synchronized (a.class) {
                if (f2836f == null) {
                    f2836f = new a(context);
                }
            }
        }
        return f2836f;
    }

    private void n() {
        HandlerThread handlerThread = this.f2839c;
        if (handlerThread == null || !handlerThread.isAlive()) {
            if (this.f2839c == null) {
                HandlerThread handlerThread2 = new HandlerThread(f2835e);
                this.f2839c = handlerThread2;
                handlerThread2.start();
            }
            if (this.f2840d == null) {
                this.f2840d = new HandlerC0023a(this.f2839c.getLooper());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f2840d == null) {
            return;
        }
        this.f2840d = null;
        HandlerThread handlerThread = this.f2839c;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        this.f2839c.quit();
        this.f2839c = null;
    }

    public void i() throws Exception {
        this.f2838b = true;
        n();
        m();
        g();
        b.d(f2835e, "enterCGame");
    }

    public void j() throws Exception {
        this.f2838b = false;
        Handler handler = this.f2840d;
        if (handler != null && handler.hasMessages(1)) {
            this.f2840d.removeMessages(1);
        }
        if (!d.f(this.f2837a)) {
            o();
        } else {
            g();
            b.d(f2835e, "exitCGame");
        }
    }

    public void m() {
        Handler handler = this.f2840d;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1)) {
            this.f2840d.removeMessages(1);
        }
        this.f2840d.sendEmptyMessageDelayed(1, 500L);
    }
}
