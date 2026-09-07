package p0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3858e = "x";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f3859f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static x f3860g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<v> f3861a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f3862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f3863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f3864d;

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (1 == message.what) {
                x.this.f3862b.sendEmptyMessageDelayed(1, 5000L);
                float fE = x.this.e();
                Iterator it = x.this.f3861a.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).a(fE);
                }
            }
        }
    }

    private x(Context context) {
        this.f3864d = context.getApplicationContext();
    }

    public static x d(Context context) {
        if (f3860g == null) {
            synchronized (f3859f) {
                if (f3860g == null) {
                    f3860g = new x(context);
                }
            }
        }
        return f3860g;
    }

    private void g() {
        String str = f3858e;
        v0.b.a(str, "startWorkingThread");
        HandlerThread handlerThread = this.f3863c;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a(str, "TemperatureMonitorThread is alive, return");
            return;
        }
        if (this.f3863c == null) {
            this.f3863c = new HandlerThread("TemperatureMonitorThread");
        }
        this.f3863c.start();
        if (this.f3862b == null) {
            this.f3862b = new a(this.f3863c.getLooper());
        }
        this.f3862b.sendEmptyMessage(1);
    }

    private void h() {
        v0.b.a(f3858e, "stopWorkingThread");
        if (this.f3863c != null) {
            if (this.f3862b.hasMessages(1)) {
                this.f3862b.removeMessages(1);
            }
            this.f3862b = null;
            HandlerThread handlerThread = this.f3863c;
            if (handlerThread == null || !handlerThread.isAlive()) {
                return;
            }
            this.f3863c.quit();
            this.f3863c = null;
        }
    }

    public void c(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("===================dump TemperatureMonitor start======================");
        printWriter.println("ThermalInfoListener list: " + this.f3861a);
        printWriter.println("===================dump TemperatureMonitor end======================");
    }

    public float e() {
        String strT = k0.c.n(this.f3864d).t();
        float f2 = 25.0f;
        try {
            if (strT != null) {
                f2 = Float.parseFloat(strT.trim()) / 1000.0f;
            } else {
                v0.b.c(f3858e, "get virtual-sensor temp error!");
            }
        } catch (NumberFormatException unused) {
            v0.b.c(f3858e, "parseFloat error!");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return f2;
    }

    public synchronized boolean f(v vVar) {
        try {
            if (vVar == null) {
                v0.b.c(f3858e, "registerThermalChangedCallback failed: onThermalChangedListener is null!");
                return false;
            }
            if (this.f3861a.contains(vVar)) {
                v0.b.h(f3858e, "registerThermalChangedCallback failed: the listener has been registered! listener: " + vVar);
                return false;
            }
            this.f3861a.add(vVar);
            if (!this.f3861a.isEmpty()) {
                g();
            }
            v0.b.a(f3858e, "registerThermalChangedCallback success! listener: " + vVar);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean i(v vVar) {
        try {
            if (vVar == null) {
                v0.b.h(f3858e, "unregisterThermalChangedCallback failed: onThermalChangedListener is null");
                return false;
            }
            if (!this.f3861a.contains(vVar)) {
                v0.b.h(f3858e, "unregisterThermalChangedCallback failed! the listener is not in list! listener: " + vVar);
                return false;
            }
            this.f3861a.remove(vVar);
            if (this.f3861a.isEmpty()) {
                h();
            }
            v0.b.a(f3858e, "unregisterThermalChangedCallback success! listener: " + vVar);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
