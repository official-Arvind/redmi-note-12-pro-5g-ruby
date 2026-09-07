package z;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4377b = "SmartPhoneTag_" + g.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f4378c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f4379d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f4380e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f4381f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f4382g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f4383a;

    public h() {
        this.f4383a = null;
        f();
        try {
            Class<?> cls = f4379d;
            if (cls != null) {
                this.f4383a = cls.newInstance();
            }
        } catch (Exception e2) {
            v0.b.c(f4377b, "BoostFramework() : Exception_2 = " + e2);
        }
    }

    private void f() {
        synchronized (g.class) {
            if (!f4378c) {
                try {
                    Class<?> cls = Class.forName("com.mediatek.boostframework.Performance");
                    f4379d = cls;
                    Class<?> cls2 = Integer.TYPE;
                    f4380e = cls.getMethod("perfLockAcquire", cls2, int[].class);
                    f4381f = f4379d.getMethod("perfLockRelease", cls2);
                    f4382g = f4379d.getMethod("mtkGameModeEnable", cls2, cls2);
                    f4378c = true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void g(int i2, int i3) {
        try {
            Method method = f4382g;
            if (method != null) {
                method.invoke(this.f4383a, Integer.valueOf(i2), Integer.valueOf(i3));
            }
        } catch (Exception e2) {
            v0.b.c(f4377b, "ignore: " + e2.getMessage());
        }
    }

    @Override // z.a
    public int a(String str) {
        return -1;
    }

    @Override // z.a
    public int b(int i2) {
        try {
            Method method = f4381f;
            if (method != null) {
                return ((Integer) method.invoke(this.f4383a, Integer.valueOf(i2))).intValue();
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
        int[] iArr2 = new int[iArr.length + 2];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        iArr2[iArr.length] = Integer.valueOf("2000500", 16).intValue();
        iArr2[iArr.length + 1] = com.xiaomi.joyose.smartop.gamebooster.control.f.B();
        try {
            Method method = f4380e;
            if (method != null) {
                return ((Integer) method.invoke(this.f4383a, Integer.valueOf(i2), iArr2)).intValue();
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
