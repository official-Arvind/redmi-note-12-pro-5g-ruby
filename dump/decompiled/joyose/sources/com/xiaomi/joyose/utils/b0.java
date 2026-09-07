package com.xiaomi.joyose.utils;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1651c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b0 f1652d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Intent f1653a = new Intent("action_system_callback");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1654b;

    private b0(Context context) {
        this.f1654b = context.getApplicationContext();
    }

    public static b0 b(Context context) {
        if (f1652d == null) {
            synchronized (f1651c) {
                if (f1652d == null) {
                    f1652d = new b0(context);
                }
            }
        }
        return f1652d;
    }

    public synchronized void a(String str, String str2) {
        Intent intent = this.f1653a;
        if (intent != null && str != null && str2 != null) {
            intent.putExtra("system_callback_key", str);
            this.f1653a.putExtra("system_callback_value", str2);
            this.f1654b.sendBroadcast(this.f1653a);
            v0.b.a("XiaoMiSdkTGPAUtil", "send broadcast, " + str + ":" + str2);
            return;
        }
        v0.b.c("XiaoMiSdkTGPAUtil", "send system callback error!");
    }
}
