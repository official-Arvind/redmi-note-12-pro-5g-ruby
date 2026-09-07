package k0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f3196i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static f f3197j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3198a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f3199b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3200c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3201d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f3202e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f3203f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HandlerThread f3204g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b<a> f3205h = new b<>(180);

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3209d;

        public a(long j2, int i2, int i3, int i4) {
            this.f3206a = j2;
            this.f3207b = i2;
            this.f3208c = i3;
            this.f3209d = i4;
        }

        public String toString() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            StringBuilder sb = new StringBuilder();
            sb.append("time: " + simpleDateFormat.format(Long.valueOf(this.f3206a)) + " boardTemp: " + this.f3207b + " fps: " + this.f3208c + " limitFps:" + this.f3209d);
            return sb.toString();
        }
    }

    class b<E> extends LinkedList<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3211a;

        public b(int i2) {
            this.f3211a = i2;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E e2) {
            super.add(e2);
            while (size() > this.f3211a) {
                super.remove();
            }
            return true;
        }
    }

    class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            f.this.o();
            synchronized (f.f3196i) {
                f.this.e();
                f.this.f3203f.sendEmptyMessageDelayed(1, 10000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f3205h.add(new a(this.f3201d, this.f3200c, this.f3199b, this.f3202e));
        v0.b.a("SmartPhoneTag_LastGamingSystemInfoCollecter", "addSystemInfo: LastCollectTime is " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(this.f3201d)) + " LastBoardTemp is " + this.f3200c + " LastFps is " + this.f3199b + " LastLimitFps is " + this.f3202e);
    }

    public static f g() {
        if (f3197j == null) {
            synchronized (f3196i) {
                if (f3197j == null) {
                    f3197j = new f();
                }
            }
        }
        return f3197j;
    }

    private void h() {
        v0.b.a("SmartPhoneTag_LastGamingSystemInfoCollecter", "resetGamingSystemInfo");
        this.f3198a = null;
        this.f3199b = -1;
        this.f3200c = -1;
        this.f3201d = -1L;
        this.f3202e = -1;
        this.f3205h.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        this.f3201d = System.currentTimeMillis();
    }

    public void f(PrintWriter printWriter) {
        printWriter.println("Dumping LastGamingSystemInfo Start");
        printWriter.println("game name: " + this.f3198a);
        Iterator<a> it = this.f3205h.iterator();
        while (it.hasNext()) {
            printWriter.println(it.next().toString());
        }
        printWriter.println("Dumping LastGamingSystemInfo End");
        h();
    }

    public void i() {
        v0.b.a("SmartPhoneTag_LastGamingSystemInfoCollecter", "startRecordInfo");
        synchronized (f3196i) {
            Handler handler = this.f3203f;
            if (handler == null) {
                return;
            }
            if (handler.hasMessages(1)) {
                this.f3203f.removeMessages(1);
            }
            this.f3203f.sendEmptyMessage(1);
        }
    }

    public void j(String str) {
        HandlerThread handlerThread = this.f3204g;
        if (handlerThread != null && handlerThread.isAlive()) {
            v0.b.a("SmartPhoneTag_LastGamingSystemInfoCollecter", "startWorkThread thread is alive, return");
            return;
        }
        HandlerThread handlerThread2 = new HandlerThread("gaming_SystemInfoMonitor_thread");
        this.f3204g = handlerThread2;
        handlerThread2.start();
        this.f3198a = str;
        this.f3203f = new c(this.f3204g.getLooper());
    }

    public void k() {
        if (this.f3204g != null) {
            if (this.f3203f.hasMessages(1)) {
                this.f3203f.removeMessages(1);
            }
            this.f3204g.quit();
            this.f3204g = null;
            v0.b.a("SmartPhoneTag_LastGamingSystemInfoCollecter", "stopWorkingThread");
        }
    }

    public void l(int i2) {
        this.f3200c = i2;
    }

    public void m(int i2) {
        this.f3199b = i2;
    }

    public void n(int i2) {
        this.f3202e = i2;
    }
}
