package p0;

import android.content.Context;
import c0.b0;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static r f3761g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b0 f3762a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3765d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f3767f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3763b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3764c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3766e = 60;

    private r(Context context) {
        this.f3767f = context;
        this.f3762a = b0.r2(context);
    }

    public static r b(Context context) {
        if (f3761g == null) {
            f3761g = new r(context);
        }
        return f3761g;
    }

    private void c() {
        this.f3765d = 0;
        this.f3766e = 60;
        this.f3764c = 0;
    }

    public void a(String str) {
        if (this.f3762a.m4() && this.f3762a.j3().contains(str)) {
            if (this.f3765d == com.xiaomi.joyose.utils.c.b(this.f3767f, str)) {
                d(str, this.f3766e);
            } else {
                c();
            }
        }
    }

    public void d(String str, int i2) {
        if (this.f3762a.m4() && this.f3762a.j3().contains(str)) {
            if (this.f3764c != 0) {
                v0.b.c("GameSAGTMonitor", "SAGT release handleID is " + this.f3764c);
                z.j.h(this.f3767f).i(this.f3764c);
            }
            this.f3765d = com.xiaomi.joyose.utils.c.b(this.f3767f, str);
            this.f3766e = i2;
            String str2 = String.format("perflock#5209_1_520a_" + Integer.toHexString(this.f3765d) + "_520b_" + Integer.toHexString(i2) + "#0", new Object[0]);
            this.f3764c = z.j.h(this.f3767f).b(new String[]{str2}, null);
            StringBuilder sb = new StringBuilder();
            sb.append("setSagtAutoPenity cmd:");
            sb.append(str2);
            sb.append(" handleID is ");
            sb.append(this.f3764c);
            v0.b.c("GameSAGTMonitor", sb.toString());
            if (this.f3764c == -1) {
                v0.b.c("GameSAGTMonitor", "openSagt fail");
            } else {
                v0.b.c("GameSAGTMonitor", "openSagt success");
            }
        }
    }

    public void e() {
        z.j.h(this.f3767f).i(this.f3764c);
        v0.b.d("GameSAGTMonitor", "SAGT release handleID is " + this.f3764c);
        this.f3764c = 0;
        v0.b.c("GameSAGTMonitor", "setSagtAutoPenityClose");
    }
}
