package z;

import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4326c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f4327d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f4328e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4329f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4330g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f4331h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f4332i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Method f4333j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f4334k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Method f4335l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Method f4336m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Method f4337n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f4338o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f4339p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Class<?> f4340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Method f4341r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f4343b;

    public e() {
        this.f4342a = null;
        this.f4343b = null;
        g();
        try {
            Class<?> cls = f4327d;
            if (cls != null) {
                this.f4342a = cls.newInstance();
            }
            Class<?> cls2 = f4340q;
            if (cls2 != null) {
                this.f4343b = cls2.newInstance();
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
        synchronized (e.class) {
            if (!f4326c) {
                try {
                    Class<?> cls = Class.forName("com.qualcomm.qti.Performance");
                    f4327d = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4328e = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4329f = f4327d.getMethod("perfHint", cls2, String.class, cls2, cls2);
                    f4330g = f4327d.getMethod("perfLockRelease", new Class[0]);
                    f4331h = f4327d.getDeclaredMethod("perfLockReleaseHandler", cls2);
                    f4332i = f4327d.getMethod("perfGetFeedback", cls2, String.class);
                    f4335l = f4327d.getDeclaredMethod("perfIOPrefetchStart", cls2, String.class, String.class);
                    f4336m = f4327d.getDeclaredMethod("perfIOPrefetchStop", new Class[0]);
                    f4333j = f4327d.getMethod("perfGetProp", String.class, String.class);
                    f4334k = f4327d.getMethod("perfLockAcqAndRelease", cls2, cls2, cls2, cls2, int[].class);
                    try {
                        f4337n = f4327d.getDeclaredMethod("perfUXEngine_events", cls2, cls2, String.class, cls2, String.class);
                        f4338o = f4327d.getDeclaredMethod("perfUXEngine_trigger", cls2);
                    } catch (Exception unused) {
                        v0.b.d("BoostFramework", "BoostFramework() : Exception_4 = PreferredApps not supported");
                    }
                    f4326c = true;
                } catch (Exception e2) {
                    v0.b.c("BoostFramework", "BoostFramework() : Exception_1 = " + e2);
                }
                try {
                    Class<?> cls3 = Class.forName("com.qualcomm.qti.UxPerformance");
                    f4340q = cls3;
                    f4341r = cls3.getDeclaredMethod("perfIOPrefetchStart", Integer.TYPE, String.class, String.class);
                    f4339p = true;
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
            Method method = f4331h;
            if (method != null) {
                return ((Integer) method.invoke(this.f4342a, Integer.valueOf(i2))).intValue();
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
            if (f4328e == null) {
                return -1;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object objInvoke = f4328e.invoke(this.f4342a, Integer.valueOf(i2), iArr);
            f(jUptimeMillis, "perfLockAcquire");
            return ((Integer) objInvoke).intValue();
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        try {
            if (f4329f == null) {
                return -1;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            Object objInvoke = f4329f.invoke(this.f4342a, Integer.valueOf(i2), str, Integer.valueOf(i3), Integer.valueOf(i4));
            f(jUptimeMillis, "perfHint");
            return ((Integer) objInvoke).intValue();
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }

    public int h(int i2, String str) {
        try {
            Method method = f4332i;
            if (method != null) {
                return ((Integer) method.invoke(this.f4342a, Integer.valueOf(i2), str)).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c("BoostFramework", "Exception " + e2);
            return -1;
        }
    }
}
