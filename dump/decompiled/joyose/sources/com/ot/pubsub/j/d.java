package com.ot.pubsub.j;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.ot.pubsub.util.k;
import com.ot.pubsub.util.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f742a = "config";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f743b = "appId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f744c = "version";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f745d = "UploaderEngine";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile d f746e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f747h = 123;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f748i = 900000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.ot.pubsub.j.b f749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f750g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f751j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BroadcastReceiver f752k = new e(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f753l = new g(this);

    /* JADX INFO: Access modifiers changed from: private */
    class a extends Handler {
        /* synthetic */ a(d dVar, Looper looper, e eVar) {
            this(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == d.f747h) {
                com.ot.pubsub.util.e.a(new j(this));
            }
        }

        private a(Looper looper) {
            super(looper);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f756b;

        b(boolean z2, boolean z3) {
            this.f755a = z2;
            this.f756b = z3;
        }
    }

    private d() {
        j();
        m();
        g();
        this.f750g = new a(this, Looper.getMainLooper(), null);
    }

    private void g() {
        HandlerThread handlerThread = new HandlerThread("mi_ad_pubsub_uploader_worker");
        handlerThread.start();
        this.f749f = new com.ot.pubsub.j.b(handlerThread.getLooper());
    }

    private boolean h() {
        if (k.a() && !l.c(f745d) && !com.ot.pubsub.g.c.a().e()) {
            return true;
        }
        com.ot.pubsub.util.j.a(f745d, "not match the upload status，即将返回");
        return false;
    }

    private boolean i() {
        if (k.a() && !l.c(f745d) && !com.ot.pubsub.g.f.a().d()) {
            return true;
        }
        com.ot.pubsub.util.j.a(f745d, "hb data not match the upload status，即将返回");
        return false;
    }

    private void j() {
        try {
            Context contextB = com.ot.pubsub.util.b.b();
            if (contextB == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            contextB.registerReceiver(this.f752k, intentFilter);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.b(f745d, "registerScreenReceiver: %s", e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        a aVar = this.f750g;
        if (aVar != null) {
            aVar.sendEmptyMessageDelayed(f747h, f748i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        a aVar = this.f750g;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(Integer.valueOf(f747h));
        }
    }

    private void m() {
        try {
            Context contextB = com.ot.pubsub.util.b.b();
            if (contextB == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            contextB.registerReceiver(this.f753l, intentFilter);
        } catch (Exception e2) {
            com.ot.pubsub.util.j.a(f745d, "registerNetReceiver: " + e2);
        }
    }

    public void e() {
        com.ot.pubsub.g.a.a(new i(this));
    }

    public static void b() {
        if (f746e == null) {
            synchronized (d.class) {
                if (f746e == null) {
                    f746e = new d();
                }
            }
        }
    }

    public synchronized void c() {
        com.ot.pubsub.j.b bVar = this.f749f;
        if (bVar != null) {
            bVar.a();
        } else {
            com.ot.pubsub.util.j.b(f745d, "*** impossible, isInitCheckUpload timer should not be null");
        }
    }

    public boolean d() throws Throwable {
        ArrayList<com.ot.pubsub.d.c> arrayList;
        int i2 = 100;
        try {
            int i3 = 0;
            if (!h()) {
                return false;
            }
            while (true) {
                if (com.ot.pubsub.util.j.f800a) {
                    i2 = 1000;
                }
                if (i3 >= i2) {
                    return true;
                }
                com.ot.pubsub.j.a aVarC = com.ot.pubsub.g.c.a().c();
                if (aVarC == null || (arrayList = aVarC.f727a) == null || arrayList.size() == 0) {
                    com.ot.pubsub.util.j.a(f745d, "满足条件的记录为空，即将返回");
                } else {
                    c.a(aVarC);
                    if (aVarC.f730d) {
                        com.ot.pubsub.util.j.a(f745d, "No more records ");
                    } else {
                        i3++;
                    }
                }
                return true;
            }
        } catch (Exception unused) {
        }
    }

    public static d a() {
        if (f746e == null) {
            b();
        }
        return f746e;
    }

    public synchronized void a(boolean z2) {
        com.ot.pubsub.j.b bVar = this.f749f;
        if (bVar != null) {
            bVar.a(z2);
        } else {
            com.ot.pubsub.util.j.b(f745d, "*** impossible, upload timer should not be null");
        }
    }

    public void b(int i2) {
        com.ot.pubsub.j.b bVar = this.f749f;
        if (bVar != null) {
            bVar.a(i2);
        }
    }

    public synchronized void a(int i2, boolean z2) {
        com.ot.pubsub.j.b bVar = this.f749f;
        if (bVar != null) {
            bVar.a(i2, z2);
        } else {
            com.ot.pubsub.util.j.b(f745d, "*** impossible, upload timer should not be null");
        }
    }

    public boolean a(int i2) throws Throwable {
        ArrayList<com.ot.pubsub.d.c> arrayList;
        int i3 = 100;
        try {
            int i4 = 0;
            if (!i()) {
                return false;
            }
            while (true) {
                if (com.ot.pubsub.util.j.f800a) {
                    i3 = 1000;
                }
                if (i4 >= i3) {
                    return true;
                }
                com.ot.pubsub.j.a aVarA = com.ot.pubsub.g.f.a().a(i2);
                if (aVarA != null && (arrayList = aVarA.f727a) != null && arrayList.size() != 0) {
                    c.b(aVarA);
                    if (aVarA.f730d) {
                        com.ot.pubsub.util.j.a(f745d, "No more records ");
                    } else {
                        i4++;
                    }
                } else {
                    com.ot.pubsub.util.j.a(f745d, "满足条件的记录为空，即将返回");
                }
                return true;
            }
        } catch (Exception unused) {
        }
    }
}
