package com.xiaomi.onetrack.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.miui.analytics.ITrack;
import com.xiaomi.onetrack.Configuration;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1968a = "com.miui.analytics";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f1969b = "com.miui.analytics.onetrack.OneTrackService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1970c = "ServiceConnectManager";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f1971h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f1972i = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile as f1973k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f1974l = "onetrack_service_connect";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile ITrack f1975d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f1979j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f1976e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f1977f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AtomicBoolean f1980m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ServiceConnection f1981n = new ServiceConnection() { // from class: com.xiaomi.onetrack.api.ServiceConnectionManager$1
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            try {
                try {
                    this.f1895a.f1978g.unbindService(this.f1895a.f1981n);
                } catch (Exception e2) {
                    com.xiaomi.onetrack.util.q.a("ServiceConnectManager", "onBindingDied: " + e2.toString());
                }
                this.f1895a.c();
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", "onBindingDied throwable:" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            try {
                this.f1895a.c();
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", "onNullBinding throwable:" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f1895a.f1975d = ITrack.Stub.asInterface(iBinder);
                this.f1895a.f1977f.set(true);
                this.f1895a.f1976e.set(false);
                this.f1895a.g();
                StringBuilder sb = new StringBuilder();
                sb.append("onServiceConnected  mConnecting ");
                sb.append(this.f1895a.f1976e);
                sb.append(" mBindResult:");
                sb.append(this.f1895a.f1977f);
                sb.append(" mIOneTrackService ");
                sb.append(this.f1895a.f1975d == null ? 0 : 1);
                sb.append(" pid:");
                sb.append(Process.myPid());
                sb.append(" tid:");
                sb.append(Process.myTid());
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", sb.toString());
            } catch (Throwable th) {
                this.f1895a.c();
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", "onServiceConnected throwable:" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            try {
                this.f1895a.c();
                StringBuilder sb = new StringBuilder();
                sb.append("onServiceDisconnected:  mConnecting ");
                sb.append(this.f1895a.f1976e);
                sb.append(" mIOneTrackService ");
                sb.append(this.f1895a.f1975d == null ? 0 : 1);
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", sb.toString());
            } catch (Throwable th) {
                com.xiaomi.onetrack.util.q.a("ServiceConnectManager", "onServiceDisconnected throwable:" + th.getMessage());
            }
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CopyOnWriteArrayList<a> f1982o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f1978g = com.xiaomi.onetrack.f.a.b();

    public interface a {
        void a();
    }

    private class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 1) {
                as.this.f();
            } else if (i2 == 2) {
                as.this.d();
            }
        }
    }

    private as() {
        HandlerThread handlerThread = new HandlerThread(f1974l);
        handlerThread.start();
        b bVar = new b(handlerThread.getLooper());
        this.f1979j = bVar;
        bVar.sendEmptyMessage(2);
    }

    public static void b() {
        if (f1973k == null) {
            synchronized (as.class) {
                if (f1973k == null) {
                    f1973k = new as();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f1975d = null;
        this.f1977f.set(false);
        this.f1976e.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.f1976e.get() && !this.f1977f.get() && this.f1975d == null) {
            e();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ensureService mConnecting: ");
        sb.append(this.f1976e.get());
        sb.append(" mIsBindSuccess:");
        sb.append(this.f1977f.get());
        sb.append(" mAnalytics: ");
        sb.append(this.f1975d == null ? 0 : 1);
        com.xiaomi.onetrack.util.q.a(f1970c, sb.toString());
    }

    private void e() {
        this.f1976e.set(true);
        try {
            Intent intent = new Intent();
            intent.setClassName("com.miui.analytics", f1969b);
            boolean zBindService = this.f1978g.bindService(intent, this.f1981n, 1);
            if (zBindService) {
                this.f1977f.set(true);
            } else {
                this.f1977f.set(false);
                try {
                    this.f1978g.unbindService(this.f1981n);
                } catch (Throwable th) {
                    Log.d(f1970c, "unbindService e1: " + th.getMessage());
                }
            }
            com.xiaomi.onetrack.util.q.a(f1970c, "bindService:  mConnecting: " + this.f1976e + " bindResult:" + zBindService);
        } catch (Throwable th2) {
            try {
                this.f1977f.set(false);
                this.f1976e.set(false);
                this.f1978g.unbindService(this.f1981n);
            } catch (Throwable th3) {
                Log.d(f1970c, "bindService e1: " + th3.getMessage());
            }
            com.xiaomi.onetrack.util.q.b(f1970c, "bindService e: " + th2.getMessage());
        }
        this.f1976e.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            if (this.f1977f.get()) {
                this.f1978g.unbindService(this.f1981n);
            }
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.a(f1970c, "unBindService Throwable: " + th.getMessage());
        }
        c();
        com.xiaomi.onetrack.util.q.a(f1970c, "unBindService  mIsBindSuccess:" + this.f1977f.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Iterator<a> it = this.f1982o.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static as a() {
        if (f1973k == null) {
            b();
        }
        return f1973k;
    }

    public boolean a(String str, String str2, Configuration configuration, boolean z2) {
        if (this.f1976e.get()) {
            return false;
        }
        if (this.f1975d != null) {
            try {
                String appId = configuration.getAppId();
                if (z2) {
                    appId = configuration.getAdEventAppId();
                }
                this.f1975d.trackEvent(appId, com.xiaomi.onetrack.f.a.e(), str, str2);
                return true;
            } catch (Throwable th) {
                f();
                com.xiaomi.onetrack.util.q.a(f1970c, "track throwable: " + th.getMessage());
                return false;
            }
        }
        this.f1979j.sendEmptyMessage(2);
        return false;
    }

    public void a(String str, String str2, String str3) {
        try {
            com.xiaomi.onetrack.util.q.a(f1970c, "trackCacheData: appId:" + str + "_eventName:_data:" + str3);
            this.f1975d.trackEvent(str, com.xiaomi.onetrack.f.a.e(), str2, str3);
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.q.b(f1970c, "trackCacheData error:" + e2.toString());
        }
    }

    public void a(a aVar) {
        if (this.f1982o.contains(aVar)) {
            return;
        }
        this.f1982o.add(aVar);
    }

    public void a(int i2) {
        if (i2 == 2) {
            this.f1979j.sendEmptyMessageDelayed(1, 5000L);
        } else if (this.f1979j.hasMessages(1)) {
            this.f1979j.removeMessages(1);
        }
    }
}
