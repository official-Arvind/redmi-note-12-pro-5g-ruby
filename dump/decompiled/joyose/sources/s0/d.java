package s0;

import android.content.Context;
import com.xiaomi.joyose.securitycenter.XGamingPlusClient;
import com.xiaomi.joyose.utils.x;
import java.util.HashMap;
import java.util.Map;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, Integer> f4105c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4107b = -1;

    public d(Context context) {
        this.f4106a = context;
    }

    private int a(boolean z2, int i2, int i3, int i4, int i5, int i6) {
        if (z2 && i2 > 0) {
            return i2;
        }
        if (i3 > 0) {
            i2 = i3;
        } else if (i2 <= 0) {
            i2 = 60;
        }
        if (i6 <= 0) {
            i6 = i2;
        }
        if (i5 <= 0) {
            i5 = i6;
        }
        return i4 >= 60 ? Math.min(i5, i4) : i5;
    }

    private int b(String str) {
        Integer num;
        if (str == null || (num = f4105c.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public static void d(String str, int i2) {
        f4105c.put(str, Integer.valueOf(i2));
    }

    public int c(Context context, String str) {
        return Integer.parseInt(x.h(context, "TARGET_FPS_" + str, "0"));
    }

    public int e(String str, int i2) {
        int iJ = 0;
        boolean zBooleanValue = f.c("persist.sys.adaptive.targetfps.algorithm", false).booleanValue();
        int iM = (int) k0.c.n(this.f4106a).m(this.f4106a);
        int iB = b(str);
        int iC = c(this.f4106a, str);
        int iL = a.e(this.f4106a).l(i2);
        if (com.xiaomi.joyose.enhance.a.p(this.f4106a).t(str) && XGamingPlusClient.d().g(str)) {
            iJ = o.d.g(this.f4106a).j();
        }
        int iA = a(zBooleanValue, iL, iC, iM, iB, iJ);
        if (iA != this.f4107b) {
            v0.b.a("SmartGamingGameTargetFpsMonitor", "smartTargetFps packageName: " + str + ", sdkTargetFps: " + iC + ", displayRefreshRate: " + iM + ", limitFps: " + iB + ", afmeTargetFps:" + iJ + ", calTargetFps: " + iL + ", isAdaptive: " + zBooleanValue + ", smartTargetFps: " + iA);
            this.f4107b = iA;
        }
        return iA;
    }
}
