package com.ot.pubsub.g;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f518a = "DbExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f519b = "ot_pubsub_db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f520c;

    public static void a() {
        if (f520c == null) {
            synchronized (a.class) {
                if (f520c == null) {
                    HandlerThread handlerThread = new HandlerThread(f519b);
                    handlerThread.start();
                    f520c = new Handler(handlerThread.getLooper());
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        a();
        f520c.post(runnable);
    }
}
