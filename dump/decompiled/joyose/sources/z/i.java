package z;

import dalvik.system.PathClassLoader;
import java.lang.reflect.Method;
import java.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class i implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f4384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f4385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f4386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f4387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Method f4390h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4391a;

    static {
        try {
            Class<?> clsLoadClass = new PathClassLoader("/system_ext/framework/PerfFlingerClient.jar", ClassLoader.getSystemClassLoader()).loadClass(new String(com.xiaomi.joyose.utils.a.b(Base64.getDecoder().decode("Px5jeVFlbvfmzlneQBBrVBrXxPov0ZoZ27es5N7I5zNpiupteoPesq2FcBjZnIcX"), com.xiaomi.joyose.utils.a.c())));
            f4384b = clsLoadClass;
            Class<?> cls = Integer.TYPE;
            f4385c = clsLoadClass.getMethod("perfLockAcquire", cls, cls, int[].class);
            f4386d = f4384b.getMethod("perfHintAcquire", cls, cls, cls, String.class);
            f4387e = f4384b.getMethod("perfRelease", cls);
            f4388f = f4384b.getMethod("setMode", cls);
            f4390h = f4384b.getMethod("setFps", cls);
            f4389g = f4384b.getMethod("setTemperature", cls);
        } catch (Exception e2) {
            v0.b.c("PerfFlinger", "PerfFlinger() : Exception_1 = " + e2);
        }
    }

    public i() {
        this.f4391a = null;
        try {
            Class<?> cls = f4384b;
            if (cls != null) {
                this.f4391a = cls.newInstance();
                v0.b.c("PerfFlinger", "BoostFrameworkX init");
            }
        } catch (Exception e2) {
            v0.b.c("PerfFlinger", "PerfFlinger() : Exception_2 = " + e2);
        }
    }

    @Override // z.a
    public int a(String str) {
        return 0;
    }

    @Override // z.a
    public int b(int i2) {
        return h(i2) ? 1 : -1;
    }

    @Override // z.a
    public void c(int i2, int i3) {
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        int iG = g(-1, i2, iArr);
        v0.b.a("PerfFlinger", "perfLockAcquire handle = " + iG);
        return iG;
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        int iF = f(-1, i2, i4, str);
        v0.b.a("PerfFlinger", "perfHintAcquire handle = " + iF);
        return iF;
    }

    public int f(int i2, int i3, int i4, String str) {
        int iIntValue = -1;
        try {
            Method method = f4386d;
            if (method != null) {
                iIntValue = ((Integer) method.invoke(this.f4391a, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), str)).intValue();
            } else {
                v0.b.c("PerfFlinger", "call perfHintAcquire error.");
            }
        } catch (Exception e2) {
            v0.b.c("PerfFlinger", "Exception " + e2);
        }
        return iIntValue;
    }

    public int g(int i2, int i3, int... iArr) {
        int iIntValue = -1;
        try {
            Method method = f4385c;
            if (method != null) {
                iIntValue = ((Integer) method.invoke(this.f4391a, Integer.valueOf(i2), Integer.valueOf(i3), iArr)).intValue();
            } else {
                v0.b.c("PerfFlinger", "call perfLockAcquire error.");
            }
        } catch (Exception e2) {
            v0.b.c("PerfFlinger", "Exception " + e2);
        }
        return iIntValue;
    }

    public boolean h(int i2) {
        boolean zBooleanValue = false;
        try {
            Method method = f4387e;
            if (method != null) {
                zBooleanValue = ((Boolean) method.invoke(this.f4391a, Integer.valueOf(i2))).booleanValue();
            } else {
                v0.b.c("PerfFlinger", "call perfRelease error.");
            }
        } catch (Exception e2) {
            v0.b.c("PerfFlinger", "Exception " + e2);
        }
        return zBooleanValue;
    }
}
