package z;

import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4290b = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f4291c = y0.f.d("iop.enable_uxe", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f4292d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<?> f4293e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4294f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4295g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f4296h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f4297i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Method f4298j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f4299k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Method f4300l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Method f4301m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4302a;

    public b() {
        this.f4302a = null;
        synchronized (b.class) {
            if (!f4292d) {
                try {
                    Class<?> cls = Class.forName("com.qualcomm.qti.Performance");
                    f4293e = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4294f = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4295g = f4293e.getMethod("perfHint", cls2, String.class, cls2, cls2);
                    f4296h = f4293e.getMethod("perfLockRelease", new Class[0]);
                    f4297i = f4293e.getDeclaredMethod("perfLockReleaseHandler", cls2);
                    f4298j = f4293e.getDeclaredMethod("perfIOPrefetchStart", cls2, String.class, String.class);
                    f4299k = f4293e.getDeclaredMethod("perfIOPrefetchStop", new Class[0]);
                    if (f4291c == 1) {
                        f4300l = f4293e.getDeclaredMethod("perfUXEngine_events", cls2, cls2, String.class, cls2);
                        f4301m = f4293e.getDeclaredMethod("perfUXEngine_trigger", cls2);
                    }
                    f4292d = true;
                } catch (Exception e2) {
                    v0.b.c(f4290b, "BoostFramework() : Exception_1 = " + e2);
                }
            }
        }
        try {
            Class<?> cls3 = f4293e;
            if (cls3 != null) {
                this.f4302a = cls3.newInstance();
            }
        } catch (Exception e3) {
            v0.b.c(f4290b, "BoostFramework() : Exception_2 = " + e3);
        }
    }

    private void f(long j2, String str) {
        long jUptimeMillis = SystemClock.uptimeMillis() - j2;
        if (jUptimeMillis > 20) {
            v0.b.h(f4290b, String.format("Slow Operation: BoostFrameWork %s took %sms", str, Long.valueOf(jUptimeMillis)));
        }
    }

    @Override // z.a
    public int a(String str) {
        return -1;
    }

    @Override // z.a
    public int b(int i2) {
        int iIntValue = -1;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            iIntValue = ((Integer) f4297i.invoke(this.f4302a, Integer.valueOf(i2))).intValue();
            f(jUptimeMillis, "perfLockReleaseHandler");
            return iIntValue;
        } catch (Exception e2) {
            v0.b.c(f4290b, "Exception " + e2);
            return iIntValue;
        }
    }

    @Override // z.a
    public void c(int i2, int i3) {
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        int iIntValue = -1;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            iIntValue = ((Integer) f4294f.invoke(this.f4302a, Integer.valueOf(i2), iArr)).intValue();
            f(jUptimeMillis, "perfLockAcquire");
        } catch (Exception e2) {
            v0.b.c(f4290b, "Exception " + e2);
        }
        v0.b.a(f4290b, "perfLockAcquire ret: " + iIntValue);
        return iIntValue;
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        int iIntValue = -1;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            iIntValue = ((Integer) f4295g.invoke(this.f4302a, Integer.valueOf(i2), str, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
            f(jUptimeMillis, "perfHint");
            return iIntValue;
        } catch (Exception e2) {
            v0.b.c(f4290b, "Exception " + e2);
            return iIntValue;
        }
    }
}
