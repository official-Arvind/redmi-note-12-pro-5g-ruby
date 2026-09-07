package com.ot.pubsub.e;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f507a = "BroadcastExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f508b = "pub_broadcast";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f509c;

    public static void a() {
        if (f509c == null) {
            synchronized (a.class) {
                if (f509c == null) {
                    Log.d(f507a, "initIfNeeded : " + Thread.currentThread().getId());
                    HandlerThread handlerThread = new HandlerThread(f508b);
                    handlerThread.start();
                    f509c = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        Log.d(f507a, "BroadcastExecutor : " + Thread.currentThread().getId());
        a();
        f509c.post(runnable);
    }
}
