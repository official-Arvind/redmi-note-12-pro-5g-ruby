package y0;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static void a(boolean z2) {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Class<?> clsI = d.i(systemClassLoader, "miui.process.ProcessManager");
        if (clsI != null) {
            d.c(clsI, "protectCurrentProcess", Boolean.valueOf(z2));
            return;
        }
        Class<?> clsI2 = d.i(systemClassLoader, "com.miui.whetstone.WhetstoneActivityManager");
        if (clsI2 != null) {
            if (z2) {
                d.c(clsI2, "promoteApplicationLevel", 2);
            } else {
                d.c(clsI2, "releaseApplicationPromoteLevel", new Object[0]);
            }
        }
    }
}
