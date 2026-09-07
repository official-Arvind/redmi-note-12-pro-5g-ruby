package y0;

import android.os.IBinder;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static IBinder a(String str) {
        try {
            return (IBinder) Class.forName("android.os.ServiceManager").getMethod("checkService", String.class).invoke(null, str);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SM", "checkService e", e2);
            return null;
        }
    }

    public static IBinder b(String str) {
        try {
            return (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, str);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SM", "getService e: ", e2);
            return null;
        }
    }
}
