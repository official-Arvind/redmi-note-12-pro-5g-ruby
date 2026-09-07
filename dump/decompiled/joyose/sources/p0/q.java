package p0;

import android.content.Context;
import c0.b0;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static q f3757d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f3758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3760c = true;

    private q(Context context) {
        this.f3759b = context;
        this.f3758a = b0.r2(context);
    }

    public static q a(Context context) {
        if (f3757d == null) {
            f3757d = new q(context);
        }
        return f3757d;
    }

    public void b(String str, int i2, int i3) {
        if (!this.f3758a.d3() || !"com.miHoYo.Yuanshen#com.miHoYo.GenshinImpact#com.miHoYo.ys.mi#com.miHoYo.ys.bilibili".contains(str)) {
            v0.b.a("SmartPhoneTag_GameQsyncMonitor", "qsync enable: " + this.f3758a.d3() + " contains: " + "com.miHoYo.Yuanshen#com.miHoYo.GenshinImpact#com.miHoYo.ys.mi#com.miHoYo.ys.bilibili".contains(str));
            return;
        }
        if (i3 == 1 && (i2 <= 0 || i2 >= 60 || !this.f3760c)) {
            v0.b.a("SmartPhoneTag_GameQsyncMonitor", "fps: " + i2 + " mScreenStat: " + this.f3760c);
            return;
        }
        String str2 = "service call SurfaceFlinger 31203 i32 " + i3 + " s16 " + ("\"" + str + "\"") + " i32 " + i2;
        try {
            Process processExec = Runtime.getRuntime().exec(str2);
            v0.b.a("SmartPhoneTag_GameQsyncMonitor", "Qsync cmd: " + str2);
            int iWaitFor = processExec.waitFor();
            if (iWaitFor != 0) {
                v0.b.c("SmartPhoneTag_GameQsyncMonitor", String.format("// Shell command %s status was %s", str2, Integer.valueOf(iWaitFor)));
            }
        } catch (Exception e2) {
            v0.b.c("SmartPhoneTag_GameQsyncMonitor", "// Exception from " + str2 + " : " + e2.getMessage());
        }
    }

    public void c(boolean z2) {
        this.f3760c = z2;
    }
}
