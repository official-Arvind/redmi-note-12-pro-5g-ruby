package com.xiaomi.onetrack.a.a;

import android.os.Handler;
import android.os.HandlerThread;
import com.xiaomi.onetrack.util.q;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1869a = "AdMonitorDbExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1870b = "onetrack_ad_monitor_db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f1871c;

    private static void a() {
        if (f1871c == null) {
            synchronized (a.class) {
                if (f1871c == null) {
                    HandlerThread handlerThread = new HandlerThread(f1870b);
                    handlerThread.start();
                    f1871c = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        a();
        f1871c.post(runnable);
    }

    public static void a(Runnable runnable, long j2) {
        try {
            a();
            f1871c.postDelayed(runnable, j2);
        } catch (Throwable th) {
            q.b(f1869a, th.getMessage());
        }
    }
}
