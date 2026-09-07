package p;

import android.content.Context;
import com.xiaomi.joyose.utils.i;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3520c = "Enhance_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f3521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f3522e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.d f3523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3524b = 2;

    private a(Context context) {
        f3521d = context;
        this.f3523a = o.d.g(context);
    }

    public static a j(Context context) {
        if (f3522e == null) {
            f3522e = new a(context);
        }
        return f3522e;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3524b == 2) {
            v0.b.d(f3520c, "already stop");
            return;
        }
        this.f3524b = 2;
        s.w(f3521d).E(str, 0);
        s.w(f3521d).F(str, 0);
        String str2 = f3520c;
        v0.b.a(str2, "Current game: " + str + ", stopping strategy is fi ");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is fi ");
        Context context = f3521d;
        i.p(context, str, i.c(str, context));
        q.i.s(f3521d, str);
        int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3521d).K(str);
        if (y.d.f(f3521d) && com.xiaomi.joyose.smartop.gamebooster.control.f.v(f3521d).q().equals(str) && iK != -1) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3521d).y(iK, str);
            v0.b.a(str2, "stopEnhanceWay doAction sceneId: " + iK);
        }
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3524b == 1) {
            v0.b.h(f3520c, "already enhance way");
            return;
        }
        int iC = this.f3523a.c(str);
        int iM = this.f3523a.m();
        if (iM < iC) {
            String str2 = f3520c;
            v0.b.d(str2, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
            v0.b.f(str2, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
            this.f3524b = 2;
            return;
        }
        this.f3524b = 1;
        this.f3523a.y(str);
        s.w(f3521d).E(str, 1);
        s.w(f3521d).F(str, 1);
        int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3521d).K(str);
        if (iK != -1) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3521d).y(iK, str);
        }
        String str3 = f3520c;
        v0.b.a(str3, "Current game: " + str + ", running strategy is fi, doAction: " + iK);
        StringBuilder sb = new StringBuilder();
        sb.append("Current game: ");
        sb.append(str);
        sb.append(", running strategy is fi ");
        v0.b.f(str3, sb.toString());
    }

    public boolean k() {
        return this.f3524b == 1;
    }
}
