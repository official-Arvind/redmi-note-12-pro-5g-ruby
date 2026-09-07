package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2231a = "DbExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2232b = "onetrack_db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f2233c;

    private static void a() {
        if (f2233c == null) {
            synchronized (b.class) {
                if (f2233c == null) {
                    HandlerThread handlerThread = new HandlerThread(f2232b);
                    handlerThread.start();
                    f2233c = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        try {
            a();
            f2233c.post(runnable);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b(f2231a, th.getMessage());
        }
    }

    public static void a(Runnable runnable, long j2) {
        try {
            a();
            f2233c.postDelayed(runnable, j2);
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.q.b(f2231a, th.getMessage());
        }
    }
}
