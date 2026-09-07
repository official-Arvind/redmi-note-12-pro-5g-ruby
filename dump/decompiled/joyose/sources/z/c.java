package z;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4303c = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f4304d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<?> f4305e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4306f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4307g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f4308h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f4309i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f4310j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f4311k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Method f4312l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Method f4313m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Method f4314n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f4315o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Class<?> f4316p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Method f4317q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f4319b;

    public c() {
        this.f4318a = null;
        this.f4319b = null;
        f();
        try {
            Class<?> cls = f4305e;
            if (cls != null) {
                this.f4318a = cls.newInstance();
            }
            Class<?> cls2 = f4316p;
            if (cls2 != null) {
                this.f4319b = cls2.newInstance();
            }
        } catch (Exception e2) {
            v0.b.c(f4303c, "BoostFramework() : Exception_2 = " + e2);
        }
    }

    private void f() {
        synchronized (c.class) {
            if (!f4304d) {
                try {
                    Class<?> cls = Class.forName("com.qualcomm.qti.Performance");
                    f4305e = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4306f = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    v0.b.a(f4303c, "ACQUIRE: " + f4306f);
                    f4307g = f4305e.getMethod("perfHint", cls2, String.class, cls2, cls2);
                    f4308h = f4305e.getMethod("perfLockRelease", new Class[0]);
                    f4309i = f4305e.getDeclaredMethod("perfLockReleaseHandler", cls2);
                    f4311k = f4305e.getDeclaredMethod("perfIOPrefetchStart", cls2, String.class, String.class);
                    f4312l = f4305e.getDeclaredMethod("perfIOPrefetchStop", new Class[0]);
                    try {
                        f4313m = f4305e.getDeclaredMethod("perfUXEngine_events", cls2, cls2, String.class, cls2);
                        f4314n = f4305e.getDeclaredMethod("perfUXEngine_trigger", cls2);
                    } catch (Exception unused) {
                        v0.b.d(f4303c, "BoostFramework() : Exception_4 = PreferredApps not supported");
                    }
                    f4304d = true;
                } catch (Exception e2) {
                    v0.b.c(f4303c, "BoostFramework() : Exception_1 = " + e2);
                }
                try {
                    Class<?> cls3 = Class.forName("com.qualcomm.qti.UxPerformance");
                    f4316p = cls3;
                    f4317q = cls3.getDeclaredMethod("perfIOPrefetchStart", Integer.TYPE, String.class, String.class);
                    f4315o = true;
                } catch (Exception e3) {
                    v0.b.c(f4303c, "BoostFramework() Ux Perf: Exception = " + e3);
                }
            }
        }
    }

    @Override // z.a
    public int a(String str) {
        return -1;
    }

    @Override // z.a
    public int b(int i2) {
        try {
            Method method = f4309i;
            if (method != null) {
                return ((Integer) method.invoke(this.f4318a, Integer.valueOf(i2))).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c(f4303c, "Exception " + e2);
            return -1;
        }
    }

    @Override // z.a
    public void c(int i2, int i3) {
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        int iIntValue = -1;
        try {
            Method method = f4306f;
            if (method == null) {
                return -1;
            }
            iIntValue = ((Integer) method.invoke(this.f4318a, Integer.valueOf(i2), iArr)).intValue();
            v0.b.a(f4303c, "DEBUG: " + iIntValue);
            return iIntValue;
        } catch (Exception e2) {
            v0.b.c(f4303c, "Exception " + e2);
            return iIntValue;
        }
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        try {
            Method method = f4307g;
            if (method != null) {
                return ((Integer) method.invoke(this.f4318a, Integer.valueOf(i2), str, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
            }
            return -1;
        } catch (Exception e2) {
            v0.b.c(f4303c, "Exception " + e2);
            return -1;
        }
    }
}
