package z;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4320b = "SmartPhoneTag_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4321c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f4322d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f4323e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4324f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4325a;

    public d() {
        this.f4325a = null;
        f();
        try {
            Class<?> cls = f4322d;
            if (cls != null) {
                this.f4325a = cls.newInstance();
            }
        } catch (Exception e2) {
            v0.b.c(f4320b, "BoostFramework() : Exception_2 = " + e2);
        }
    }

    private void f() {
        synchronized (d.class) {
            if (!f4321c) {
                try {
                    Class<?> cls = Class.forName("com.mediatek.boostframework.Performance");
                    f4322d = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4323e = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4324f = f4322d.getMethod("perfLockRelease", cls2);
                    f4321c = true;
                } catch (Exception e2) {
                    e2.printStackTrace();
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
            Method method = f4324f;
            if (method != null) {
                return ((Integer) method.invoke(this.f4325a, Integer.valueOf(i2))).intValue();
            }
            return -1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // z.a
    public void c(int i2, int i3) {
    }

    @Override // z.a
    public int d(int i2, int... iArr) {
        try {
            Method method = f4323e;
            if (method != null) {
                return ((Integer) method.invoke(this.f4325a, Integer.valueOf(i2), iArr)).intValue();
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
