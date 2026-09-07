package y0;

import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4285a = a();

    public static final boolean a() {
        try {
            Field field = Class.forName("android.os.Build").getField("IS_DEBUGGABLE");
            field.setAccessible(true);
            return ((Boolean) field.get(null)).booleanValue();
        } catch (Exception e2) {
            Log.e("SmartPhoneTag_Build", "getDebuggable e", e2);
            return false;
        }
    }
}
