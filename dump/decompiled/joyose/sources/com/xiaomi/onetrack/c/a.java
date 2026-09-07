package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2228a = "BroadcastExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2229b = "onetrack_broadcast";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f2230c;

    public static void a() {
        if (f2230c == null) {
            synchronized (a.class) {
                if (f2230c == null) {
                    Log.d(f2228a, "initIfNeeded : " + Thread.currentThread().getId());
                    HandlerThread handlerThread = new HandlerThread(f2229b);
                    handlerThread.start();
                    f2230c = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        Log.d(f2228a, "BroadcastExecutor : " + Thread.currentThread().getId());
        a();
        f2230c.post(runnable);
    }
}
