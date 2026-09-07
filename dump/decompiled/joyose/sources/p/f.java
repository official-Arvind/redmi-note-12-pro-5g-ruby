package p;

import android.content.Context;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3537b = "Enhance_" + f.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f3538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static f f3539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static o.d f3540e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3541a = 2;

    public f(Context context) {
        f3538c = context;
        f3540e = o.d.g(context);
    }

    public static f j(Context context) {
        f3538c = context;
        if (f3539d == null) {
            f3539d = new f(context);
        }
        return f3539d;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3541a == 2) {
            v0.b.a(f3537b, "already stop");
            return;
        }
        this.f3541a = 2;
        t.e.h(str, 0);
        s.w(f3538c).F(str, 0);
        String str2 = f3537b;
        v0.b.a(str2, "Current game: " + str + ", stopping strategy is sr ");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is sr ");
        int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3538c).K(str);
        if (y.d.f(f3538c) && com.xiaomi.joyose.smartop.gamebooster.control.f.v(f3538c).q().equals(str) && iK != -1) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3538c).y(iK, str);
            v0.b.a(str2, "stopEnhanceWay doAction sceneId: " + iK);
        }
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3541a == 1) {
            v0.b.h(f3537b, "already enhance way");
            return;
        }
        String str2 = f3537b;
        v0.b.a(str2, "SuperResolutionStrategy enhanceWay");
        int iK = f3540e.k();
        if (iK != -1) {
            this.f3541a = 2;
            v0.b.h(str2, "RE mode " + iK + ", disable sr");
            v0.b.f(str2, "RE mode " + iK + ", disable sr");
            return;
        }
        this.f3541a = 1;
        t.e.h(str, 1);
        s.w(f3538c).F(str, 2);
        int iK2 = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3538c).K(str);
        if (iK2 != -1) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3538c).y(iK2, str);
        }
        v0.b.a(str2, "Current game: " + str + ", running strategy is sr, doAction: " + iK2);
        StringBuilder sb = new StringBuilder();
        sb.append("Current game: ");
        sb.append(str);
        sb.append(", running strategy is sr ");
        v0.b.f(str2, sb.toString());
    }
}
