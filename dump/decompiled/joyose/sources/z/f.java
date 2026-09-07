package z;

import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class f implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f4344e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Class<?> f4345f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4346g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f4347h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f4348i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Method f4349j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f4350k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Method f4351l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Method f4352m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Method f4353n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f4354o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Method f4355p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Method f4356q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Method f4357r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static Method f4358s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Method f4359t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static Method f4360u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Method f4361v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static Method f4362w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f4363x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static Class<?> f4364y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static Method f4365z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4366a = y0.f.d("ro.board.first_api_level", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4367b = y0.f.d("ro.board.api_level", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f4368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f4369d;

    public f() {
        this.f4368c = null;
        this.f4369d = null;
        g();
        try {
            Class<?> cls = f4345f;
            if (cls != null) {
                this.f4368c = cls.newInstance();
            }
            Class<?> cls2 = f4364y;
            if (cls2 != null) {
                this.f4369d = cls2.newInstance();
            }
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "BoostFramework() : Exception_2 = " + e2);
        }
    }

    private void f(long j2, String str) {
        long jUptimeMillis = SystemClock.uptimeMillis() - j2;
        if (jUptimeMillis > 20) {
            v0.b.h("BoostFramework", String.format("Slow Operation: BoostFramework %s took %sms", str, Long.valueOf(jUptimeMillis)));
        }
    }

    private void g() {
        synchronized (f.class) {
            if (!f4344e) {
                try {
                    Class<?> cls = Class.forName("com.qualcomm.qti.Performance");
                    f4345f = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4346g = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4347h = f4345f.getMethod("perfHint", cls2, String.class, cls2, cls2);
                    f4348i = f4345f.getMethod("perfLockRelease", new Class[0]);
                    f4349j = f4345f.getDeclaredMethod("perfLockReleaseHandler", cls2);
                    f4350k = f4345f.getMethod("perfGetFeedback", cls2, String.class);
                    f4351l = f4345f.getMethod("perfGetFeedbackExtn", cls2, String.class, cls2, int[].class);
                    f4359t = f4345f.getDeclaredMethod("perfIOPrefetchStart", cls2, String.class, String.class);
                    f4360u = f4345f.getDeclaredMethod("perfIOPrefetchStop", new Class[0]);
                    f4352m = f4345f.getMethod("perfGetProp", String.class, String.class);
                    f4353n = f4345f.getMethod("perfLockAcqAndRelease", cls2, cls2, cls2, cls2, int[].class);
                    f4356q = f4345f.getMethod("perfEvent", cls2, String.class, cls2, int[].class);
                    f4358s = f4345f.getMethod("perfSyncRequest", cls2);
                    f4354o = f4345f.getMethod("perfHintAcqRel", cls2, cls2, String.class, cls2, cls2, cls2, int[].class);
                    f4355p = f4345f.getMethod("perfHintRenew", cls2, cls2, String.class, cls2, cls2, cls2, int[].class);
                    try {
                        f4357r = f4345f.getMethod("perfGetHalVer", new Class[0]);
                    } catch (Exception unused) {
                        v0.b.d("BoostFramework", "BoostFramework() : Exception_1 = perfGetHalVer not supported");
                        f4357r = null;
                    }
                    try {
                        Class<?> cls3 = Integer.TYPE;
                        f4361v = f4345f.getDeclaredMethod("perfUXEngine_events", cls3, cls3, String.class, cls3, String.class);
                        f4362w = f4345f.getDeclaredMethod("perfUXEngine_trigger", cls3);
                    } catch (Exception unused2) {
                        v0.b.d("BoostFramework", "BoostFramework() : Exception_4 = PreferredApps not supported");
                    }
                    f4344e = true;
                } catch (Exception e2) {
                    v0.b.c("BoostFramework", "BoostFramework() : Exception_1 = " + e2);
                }
                try {
                    Class<?> cls4 = Class.forName("com.qualcomm.qti.UxPerformance");
                    f4364y = cls4;
                    f4365z = cls4.getDeclaredMethod("perfIOPrefetchStart", Integer.TYPE, String.class, String.class);
                    f4363x = true;
                } catch (Exception e3) {
                    v0.b.c("BoostFramework", "BoostFramework() Ux Perf: Exception = " + e3);
                }
            }
        }
    }

    @Override // z.a
    public int a(String str) {
        return h(5633, str);
    }

    @Override // z.a
    public int b(int i2) {
        try {
            Method method = f4349j;
            if (method != null) {
                return ((Integer) method.invoke(this.f4368c, Integer.valueOf(i2))).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }

    @Override // z.a
    public void c(int i2, int i3) {
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        try {
            Method method = f4346g;
            if (method != null) {
                return ((Integer) method.invoke(this.f4368c, Integer.valueOf(i2), iArr)).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        try {
            if (f4347h == null) {
                return -1;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object objInvoke = f4347h.invoke(this.f4368c, Integer.valueOf(i2), str, Integer.valueOf(i3), Integer.valueOf(i4));
            f(jUptimeMillis, "perfHint");
            return ((Integer) objInvoke).intValue();
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }

    public int h(int i2, String str) {
        try {
            Method method = f4350k;
            if (method != null) {
                return ((Integer) method.invoke(this.f4368c, Integer.valueOf(i2), str)).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }
}
