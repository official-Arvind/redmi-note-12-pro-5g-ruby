package y0;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HandlerThread f4283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f4284b;

    public static Handler a() {
        try {
            return (Handler) Class.forName("com.android.internal.os.BackgroundThread").getMethod("getHandler", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_BackgroundThread", "getHandler", e2);
            if (f4283a == null) {
                HandlerThread handlerThread = new HandlerThread("joyoseBackgroundThread");
                f4283a = handlerThread;
                handlerThread.start();
            }
            if (f4284b == null) {
                f4284b = new Handler(f4283a.getLooper());
            }
            return f4284b;
        }
    }
}
