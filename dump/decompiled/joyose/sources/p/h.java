package p;

import android.content.Context;
import com.xiaomi.joyose.utils.i;

/* JADX INFO: loaded from: classes.dex */
public class h implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3547c = "Enhance_" + h.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f3548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static h f3549e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.d f3550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3551b = 2;

    private h(Context context) {
        f3548d = context;
        this.f3550a = o.d.g(context);
    }

    public static h j(Context context) {
        if (f3549e == null) {
            f3549e = new h(context);
        }
        return f3549e;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3551b == 2) {
            v0.b.d(f3547c, "already stop");
            return;
        }
        this.f3551b = 2;
        com.xiaomi.joyose.securitycenter.h.e().g(str, 0);
        String str2 = f3547c;
        v0.b.a(str2, "Current game: " + str + ", stopping strategy is fi ");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is fi ");
        Context context = f3548d;
        i.p(context, str, i.c(str, context));
        q.i.s(f3548d, str);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3551b == 1) {
            v0.b.h(f3547c, "already enhance way");
            return;
        }
        if (!this.f3550a.u(str)) {
            v0.b.h(f3547c, "pkg: " + str + " not support");
            this.f3551b = 2;
            return;
        }
        int iC = this.f3550a.c(str);
        int iM = this.f3550a.m();
        if (iM >= iC) {
            this.f3551b = 1;
            this.f3550a.y(str);
            com.xiaomi.joyose.securitycenter.h.e().g(str, 1);
            String str2 = f3547c;
            v0.b.a(str2, "Current game: " + str + ", running strategy is fi");
            v0.b.f(str2, "Current game: " + str + ", running strategy is fi ");
            return;
        }
        String str3 = f3547c;
        v0.b.d(str3, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
        v0.b.f(str3, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
        this.f3551b = 2;
    }

    public boolean k() {
        return this.f3551b == 1;
    }
}
