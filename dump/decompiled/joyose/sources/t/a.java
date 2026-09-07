package t;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.x;
import n0.q;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static void a(Context context, String str, boolean z2) {
        if (c(context, str)) {
            if (z2) {
                s.w(context).E(str, 1);
            } else {
                s.w(context).E(str, 0);
            }
        }
    }

    public static int b(Context context, String str) {
        String str2 = "CALCULATE_TARGET_FPS_" + str;
        try {
            if (x.j(context, "TARGET_FPS_" + str)) {
                str2 = "TARGET_FPS_" + str;
            }
            return Integer.parseInt(x.h(context, str2, "60"));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 60;
        }
    }

    public static boolean c(Context context, String str) {
        for (q qVar : b0.r2(context).u2().values()) {
            if (qVar.F().contains(str)) {
                return qVar.E();
            }
        }
        return false;
    }
}
