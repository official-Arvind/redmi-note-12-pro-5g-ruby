package com.xiaomi.teg.config;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f2833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2834b;

    public static void a(Context context, String str) {
        f2833a = context.getApplicationContext();
        f2834b = str;
    }

    public static String b() {
        return f2834b;
    }

    public static Context a() {
        return f2833a;
    }
}
