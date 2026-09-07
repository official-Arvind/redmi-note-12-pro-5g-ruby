package com.xiaomi.joyose.smartop.gamebooster.scenerecognize;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static e f1524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1525d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1527b = 1;

    private e(Context context) {
        this.f1526a = context.getApplicationContext();
    }

    public static e b(Context context) {
        if (f1524c == null) {
            synchronized (f1525d) {
                if (f1524c == null) {
                    f1524c = new e(context);
                }
            }
        }
        return f1524c;
    }

    public int a() {
        return this.f1527b;
    }

    public void c(int i2) {
        this.f1527b = i2;
    }
}
