package v0;

import android.os.Build;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f4218b;

    static {
        f4217a = !Build.TYPE.equalsIgnoreCase("user") || f.c("persist.sys.smartop.debug", false).booleanValue();
        f4218b = new a(com.ot.pubsub.i.a.f691a);
    }

    public static int a(String str, String str2) {
        if (f4217a) {
            return Log.d(str, str2);
        }
        return 0;
    }

    public static void b(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        f4218b.b(printWriter);
    }

    public static int c(String str, String str2) {
        return Log.e(str, str2);
    }

    public static int d(String str, String str2) {
        return Log.i(str, str2);
    }

    public static boolean e() {
        return f4217a;
    }

    public static void f(String str, String str2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        f4218b.d(str + ": " + str2);
    }

    public static int g(String str, String str2) {
        return Log.v(str, str2);
    }

    public static int h(String str, String str2) {
        return Log.w(str, str2);
    }
}
