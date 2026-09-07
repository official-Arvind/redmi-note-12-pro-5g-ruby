package j0;

import android.content.Context;
import c0.b0;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f3042f = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static b f3043g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3045b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b0 f3047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3048e;

    private b(Context context) {
        this.f3044a = context;
        this.f3047d = b0.r2(context);
    }

    public static b a(Context context) {
        if (f3043g == null) {
            synchronized (b.class) {
                if (f3043g == null) {
                    f3043g = new b(context);
                }
            }
        }
        return f3043g;
    }

    public boolean b() {
        return this.f3046c && h.PLAYING.c(this.f3048e);
    }

    public void c(ForegroundInfo foregroundInfo) {
        this.f3048e = foregroundInfo.mForegroundPackageName;
        boolean z2 = this.f3045b && this.f3047d.k2().contains(this.f3048e);
        this.f3046c = z2;
        if (z2 && foregroundInfo.isColdStart()) {
            v0.b.a(f3042f, "cold start, exit all status");
            for (h hVar : h.values()) {
                hVar.g(this.f3048e, false);
            }
        }
    }

    public void d(int i2) {
        if (!this.f3046c) {
            v0.b.a(f3042f, "onRoleStrokeUpdate inVaild");
        } else if (b() && "com.tencent.tmgp.sgame".equals(this.f3048e)) {
            v0.b.h(f3042f, "should set play status to false");
            h.PLAYING.g(this.f3048e, false);
        }
    }

    public void e(int i2) {
        if (!this.f3046c) {
            v0.b.a(f3042f, "onSceneIdUpdate inVaild");
            return;
        }
        if (i2 == 4) {
            for (h hVar : h.values()) {
                hVar.g(this.f3048e, false);
            }
        }
        if (i2 == 7) {
            v0.b.a(f3042f, "enter playing");
            h.PLAYING.g(this.f3048e, true);
        }
        if (i2 == 8) {
            v0.b.a(f3042f, "enter replay");
            h.REPLAY.g(this.f3048e, true);
        }
    }

    public void f(int i2) {
        if (this.f3046c) {
            h.REPLAY.g(this.f3048e, false);
        } else {
            v0.b.a(f3042f, "onVideoRecordUpdate inVaild");
        }
    }

    public void g(boolean z2) {
        this.f3045b = z2;
    }

    public void h(String str) {
        if (!this.f3046c) {
            v0.b.a(f3042f, "updateThermalConfig inVaild");
        } else if (this.f3047d.p3() != -1) {
            h.REPLAY.h(this.f3048e);
        }
    }
}
