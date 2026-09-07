package com.xiaomi.joyose.smartop.gamebooster.control;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1474b = "SmartPhoneTag_" + r.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static r f1475c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, a> f1476a = new HashMap();

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f1477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1478b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1480d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f1479c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f1481e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ConcurrentLinkedDeque<Runnable> f1482f = new ConcurrentLinkedDeque<>();

        public a(Looper looper, int i2, boolean z2) {
            this.f1478b = -1;
            this.f1480d = false;
            this.f1477a = r.this.new b(looper);
            this.f1478b = i2;
            this.f1480d = z2;
        }

        public void i() {
            this.f1477a = null;
            this.f1482f.clear();
            this.f1482f = null;
        }
    }

    private class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1000) {
                return;
            }
            v0.b.a(r.f1474b, "MSG_LOOP");
            int iIntValue = ((Integer) message.obj).intValue();
            if (r.this.f1476a.isEmpty() || r.this.f1476a.get(Integer.valueOf(iIntValue)) == null) {
                v0.b.c(r.f1474b, "please init first");
                return;
            }
            a aVar = (a) r.this.f1476a.get(Integer.valueOf(iIntValue));
            long jCurrentTimeMillis = System.currentTimeMillis() - aVar.f1479c;
            Message messageObtainMessage = aVar.f1477a.obtainMessage(1000, Integer.valueOf(iIntValue));
            if (jCurrentTimeMillis < aVar.f1478b) {
                aVar.f1477a.sendMessageDelayed(messageObtainMessage, ((long) aVar.f1478b) - jCurrentTimeMillis);
                return;
            }
            v0.b.a(r.f1474b, "ready for task " + aVar.f1482f.size());
            Runnable runnable = (Runnable) aVar.f1482f.pollFirst();
            if (runnable != null) {
                v0.b.a(r.f1474b, "running task ");
                runnable.run();
                aVar.f1479c = System.currentTimeMillis();
            }
            if (aVar.f1482f.isEmpty()) {
                v0.b.a(r.f1474b, "no quick other task, stop loop");
                aVar.f1481e = false;
            } else {
                v0.b.a(r.f1474b, "still has other task, loop");
                sendMessageDelayed(obtainMessage(1000, Integer.valueOf(iIntValue)), aVar.f1478b);
            }
        }
    }

    private r() {
    }

    public static r d() {
        if (f1475c == null) {
            synchronized (r.class) {
                if (f1475c == null) {
                    f1475c = new r();
                }
            }
        }
        return f1475c;
    }

    public void c(int i2) {
        if (this.f1476a.isEmpty() || this.f1476a.get(Integer.valueOf(i2)) == null) {
            return;
        }
        this.f1476a.get(Integer.valueOf(i2)).i();
        this.f1476a.remove(Integer.valueOf(i2));
    }

    public void e(int i2, int i3) {
        f(y0.a.a().getLooper(), i2, i3, true);
    }

    public void f(Looper looper, int i2, int i3, boolean z2) {
        if (this.f1476a.get(Integer.valueOf(i3)) != null) {
            v0.b.c(f1474b, "please dont multi init the same type client");
        } else {
            this.f1476a.put(Integer.valueOf(i3), new a(looper, i2, z2));
        }
    }

    public void g(int i2, Runnable runnable) {
        if (this.f1476a.isEmpty() || this.f1476a.get(Integer.valueOf(i2)) == null) {
            v0.b.c(f1474b, "please init first");
            return;
        }
        a aVar = this.f1476a.get(Integer.valueOf(i2));
        if (aVar.f1480d) {
            aVar.f1482f.clear();
        }
        aVar.f1482f.addLast(runnable);
        if (aVar.f1481e) {
            v0.b.a(f1474b, "loop is running");
        } else {
            aVar.f1481e = true;
            aVar.f1477a.obtainMessage(1000, Integer.valueOf(i2)).sendToTarget();
        }
    }
}
