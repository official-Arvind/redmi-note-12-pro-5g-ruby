package y0;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static String a(String str) {
        return b(str, "");
    }

    public static String b(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SystemProperties", "get e", e2);
            return str2;
        }
    }

    public static Boolean c(String str, boolean z2) {
        try {
            return Boolean.valueOf(((Boolean) Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.valueOf(z2))).booleanValue());
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SystemProperties", "getBoolean e", e2);
            return Boolean.valueOf(z2);
        }
    }

    public static int d(String str, int i2) {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i2))).intValue();
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SystemProperties", "getInt e", e2);
            return i2;
        }
    }

    public static void e(String str, String str2) {
        try {
            Class.forName("android.os.SystemProperties").getMethod("set", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_SystemProperties", "set e", e2);
        }
    }
}
