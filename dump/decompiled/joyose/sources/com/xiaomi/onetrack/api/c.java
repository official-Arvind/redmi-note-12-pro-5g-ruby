package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.xiaomi.onetrack.OneTrack;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2013a = "BroadcastManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2014b = "onetrack_broadcast_manager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f2015c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2016e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2017f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2018g = 101;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f2019h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile boolean f2020j = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f2021d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CopyOnWriteArrayList<j> f2022i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AtomicBoolean f2023k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2024l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2025m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BroadcastReceiver f2026n = new d(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BroadcastReceiver f2027o = new e(this);

    private class a extends Handler {
        /* synthetic */ a(c cVar, Looper looper, d dVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean zA;
            if (message == null) {
                return;
            }
            int i2 = message.what;
            if (i2 == c.f2017f || i2 == c.f2018g) {
                try {
                    c.this.a(i2);
                } catch (Exception e2) {
                    com.xiaomi.onetrack.util.q.a(c.f2013a, "screenReceiver exception: ", e2);
                }
            }
            if (message.what == 10) {
                if (c.this.f2023k.get()) {
                    try {
                        if (OneTrack.isRestrictGetNetworkInfo()) {
                            zA = com.xiaomi.onetrack.b.n.c();
                            com.xiaomi.onetrack.b.n.b(!zA);
                        } else {
                            zA = com.xiaomi.onetrack.g.c.a();
                            com.xiaomi.onetrack.b.n.b(zA);
                        }
                        com.xiaomi.onetrack.util.q.a(c.f2013a, "Only one of allowed NetworkInfo :" + OneTrack.isRestrictGetNetworkInfo() + " ,network status changed, isNetworkConnected: " + com.xiaomi.onetrack.b.n.c());
                        if (zA) {
                            if (c.this.f2024l) {
                                com.xiaomi.onetrack.a.c.b.a().a(com.xiaomi.onetrack.b.n.c());
                            }
                            if (c.this.f2025m) {
                                com.xiaomi.onetrack.c.s.a().a(com.xiaomi.onetrack.b.n.c());
                            }
                        }
                    } catch (Throwable th) {
                        com.xiaomi.onetrack.util.q.b(c.f2013a, "MESSAGE_BROADCAST_NET_RECEIVER throwable:" + th.getMessage());
                    }
                }
                c.this.f2023k.set(true);
            }
        }

        private a(Looper looper) {
            super(looper);
        }
    }

    private c() {
        try {
            HandlerThread handlerThread = new HandlerThread(f2014b);
            handlerThread.start();
            this.f2021d = new a(this, handlerThread.getLooper(), null);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.f2026n, intentFilter);
        Log.d(com.xiaomi.onetrack.util.q.a(f2013a), "register screen receiver");
    }

    private void h() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        com.xiaomi.onetrack.f.a.b().registerReceiver(this.f2027o, intentFilter);
        Log.d(com.xiaomi.onetrack.util.q.a(f2013a), "register net receiver");
    }

    public void e() {
        if (f2019h) {
            return;
        }
        f2019h = true;
        try {
            g();
        } catch (Throwable unused) {
            f2019h = false;
        }
    }

    public void f() {
        if (f2020j) {
            return;
        }
        f2020j = true;
        boolean zB = com.xiaomi.onetrack.g.c.b();
        com.xiaomi.onetrack.util.q.a(f2013a, "Get network status for the first time, isNetworkConnected: " + zB);
        com.xiaomi.onetrack.b.n.b(zB);
        try {
            h();
        } catch (Throwable unused) {
            f2020j = false;
        }
    }

    public static void b() {
        if (f2015c == null) {
            synchronized (c.class) {
                if (f2015c == null) {
                    f2015c = new c();
                }
            }
        }
    }

    public void c() {
        this.f2024l = true;
    }

    public void d() {
        this.f2025m = true;
    }

    public static c a() {
        if (f2015c == null) {
            b();
        }
        return f2015c;
    }

    public void a(j jVar) {
        if (this.f2022i.contains(jVar)) {
            return;
        }
        this.f2022i.add(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        for (j jVar : this.f2022i) {
            if (i2 == f2017f) {
                jVar.a(true);
            } else if (i2 == f2018g) {
                jVar.a(false);
            }
        }
    }
}
