package z;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4370b = "SmartPhoneTag_" + g.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4371c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f4372d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f4373e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4374f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4375g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4376a;

    public g() {
        this.f4376a = null;
        f();
        try {
            Class<?> cls = f4372d;
            if (cls != null) {
                this.f4376a = cls.newInstance();
            }
        } catch (Exception e2) {
            v0.b.c(f4370b, "BoostFramework() : Exception_2 = " + e2);
        }
    }

    private void f() {
        synchronized (g.class) {
            if (!f4371c) {
                try {
                    Class<?> cls = Class.forName("com.mediatek.boostframework.Performance");
                    f4372d = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4373e = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4374f = f4372d.getMethod("perfLockRelease", cls2);
                    f4375g = f4372d.getMethod("mtkGameModeEnable", cls2, cls2);
                    f4371c = true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void g(int i2, int i3) {
        try {
            Method method = f4375g;
            if (method != null) {
                method.invoke(this.f4376a, Integer.valueOf(i2), Integer.valueOf(i3));
            }
        } catch (Exception e2) {
            v0.b.c(f4370b, "ignore: " + e2.getMessage());
        }
    }

    @Override // z.a
    public int a(String str) {
        return -1;
    }

    @Override // z.a
    public int b(int i2) {
        try {
            Method method = f4374f;
            if (method != null) {
                return ((Integer) method.invoke(this.f4376a, Integer.valueOf(i2))).intValue();
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // z.a
    public void c(int i2, int i3) {
        g(i2, i3);
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        try {
            Method method = f4373e;
            if (method != null) {
                return ((Integer) method.invoke(this.f4376a, Integer.valueOf(i2), iArr)).intValue();
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // z.a
    public int e(int i2, String str, int i3, int i4) {
        return -1;
    }
}
