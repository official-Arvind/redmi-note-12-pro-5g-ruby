package p;

import android.content.Context;
import com.xiaomi.joyose.utils.i;
import p0.s;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3525b = "Enhance_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f3526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b f3527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static o.d f3528e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3529a = 2;

    public b(Context context) {
        f3526c = context;
        f3528e = o.d.g(context);
    }

    public static b j(Context context) {
        f3526c = context;
        if (f3527d == null) {
            f3527d = new b(context);
        }
        return f3527d;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3529a == 2) {
            v0.b.a(f3525b, "already stop");
            return;
        }
        this.f3529a = 2;
        s.w(f3526c).F(str, 0);
        String str2 = f3525b;
        v0.b.d(str2, "Current game: " + str + ", stopping strategy is fisr ");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is fisr ");
        Context context = f3526c;
        i.p(context, str, i.c(str, context));
        q.i.s(f3526c, str);
        int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3526c).K(str);
        if (y.d.f(f3526c) && com.xiaomi.joyose.smartop.gamebooster.control.f.v(f3526c).q().equals(str) && iK != -1) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3526c).y(iK, str);
            v0.b.a(str2, "stopEnhanceWay doAction sceneId: " + iK);
        }
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3529a == 1) {
            v0.b.h(f3525b, "already enhance way");
            return;
        }
        int iC = f3528e.c(str);
        int iM = f3528e.m();
        if (iM >= iC) {
            this.f3529a = 1;
            f3528e.y(str);
            s.w(f3526c).F(str, 4);
            int iK = com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3526c).K(str);
            if (iK != -1) {
                com.xiaomi.joyose.smartop.gamebooster.control.g.J(f3526c).y(iK, str);
            }
            String str2 = f3525b;
            v0.b.d(str2, "Current game: " + str + ", running strategy is fisr, doAction: " + iK);
            StringBuilder sb = new StringBuilder();
            sb.append("Current game: ");
            sb.append(str);
            sb.append(", running strategy is fisr ");
            v0.b.f(str2, sb.toString());
            return;
        }
        String str3 = f3525b;
        v0.b.d(str3, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
        v0.b.f(str3, "Current game: " + str + ", userRefreshRate is too low: " + iM + ", target refresh rate is: " + iC);
        this.f3529a = 2;
    }

    public boolean k() {
        return this.f3529a == 1;
    }
}
