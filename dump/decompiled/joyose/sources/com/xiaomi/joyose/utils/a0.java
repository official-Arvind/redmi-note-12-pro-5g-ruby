package com.xiaomi.joyose.utils;

import android.content.Context;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static a0 f1644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f1645g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1646a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1647b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1648c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1649d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f1650e;

    private a0(Context context) {
        this.f1650e = context.getApplicationContext();
    }

    public static a0 a(Context context) {
        if (f1644f == null) {
            synchronized (f1645g) {
                if (f1644f == null) {
                    f1644f = new a0(context);
                }
            }
        }
        return f1644f;
    }

    private void b() {
        if (c0.b0.r2(this.f1650e).r4()) {
            int i2 = (this.f1646a && this.f1647b == 2) ? 1 : 0;
            if (i2 != this.f1648c) {
                v0.b.d("SmartPhoneTag_WiFiAntSwapUtil", "notifyWifiManager, isGaming: " + this.f1646a + ", orientation: " + this.f1647b + ", setAntSwap: " + i2);
                f(i2);
            }
        }
    }

    private void f(int i2) {
        try {
            if (this.f1649d == null) {
                this.f1649d = this.f1650e.getSystemService("MiuiWifiService");
            }
            Object obj = this.f1649d;
            if (obj == null) {
                v0.b.c("SmartPhoneTag_WiFiAntSwapUtil", "get MiuiWifiService failed");
            } else {
                y0.d.a(obj, "setAntSwap", new Class[]{Integer.TYPE}, Integer.valueOf(i2));
                this.f1648c = i2;
            }
        } catch (NoSuchMethodException e2) {
            v0.b.c("SmartPhoneTag_WiFiAntSwapUtil", "NoSuchMethodException happened when call setAntSwap");
            e2.printStackTrace();
        } catch (Exception unused) {
            v0.b.c("SmartPhoneTag_WiFiAntSwapUtil", "Exception happened when call setAntSwap");
        }
    }

    public void c(ForegroundInfo foregroundInfo) {
        v0.b.a("SmartPhoneTag_WiFiAntSwapUtil", "onForegroundPackageChanged: " + foregroundInfo.mForegroundPackageName);
        this.f1646a = c0.b0.r2(this.f1650e).o0(foregroundInfo.mForegroundPackageName);
        b();
    }

    public void d(int i2) {
        v0.b.a("SmartPhoneTag_WiFiAntSwapUtil", "onOrientationChanged: " + i2);
        this.f1647b = i2;
        b();
    }

    public void e(boolean z2) {
        if (z2) {
            v0.b.d("SmartPhoneTag_WiFiAntSwapUtil", "enable wifi ant swap feature");
            return;
        }
        v0.b.d("SmartPhoneTag_WiFiAntSwapUtil", "disable wifi ant swap feature");
        if (this.f1648c != 0) {
            v0.b.d("SmartPhoneTag_WiFiAntSwapUtil", "disable wifi ant swap feature, and set status to 0");
            f(0);
        }
    }
}
