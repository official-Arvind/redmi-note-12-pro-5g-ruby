package k;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.utils.k;
import com.xiaomi.joyose.utils.q;
import j0.h;
import p0.o;
import p0.t;
import q.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements a, j0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile b f3084d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3086b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3087c = -1;

    private b(Context context) {
        this.f3085a = context;
    }

    private void j(String str) {
        if (b0.r2(this.f3085a).f4() && j.b.p(this.f3085a).q()) {
            v0.b.a("DisplayMiGLFIStrategy", "small window, but call to do enhance, ignore");
            v0.b.f("DisplayMiGLFIStrategy", "small window, but call to do enhance, ignore");
            return;
        }
        j.a aVarE = j.e.j(this.f3085a).e(str);
        if (aVarE == null) {
            return;
        }
        if (b0.r2(this.f3085a).k2().contains(str) && (!k(aVarE) || !j0.b.a(this.f3085a).b())) {
            v0.b.a("DisplayMiGLFIStrategy", "not in playing");
            v0.b.f("DisplayMiGLFIStrategy", "not in playing");
            b(str);
            return;
        }
        int iH = i.h(this.f3085a, str);
        int iK = j.e.j(this.f3085a).k(str);
        int iM = m(str, iH, iK);
        if (iM == -1) {
            v0.b.f("DisplayMiGLFIStrategy", "invaild targetFps " + iH + " and render " + iK);
            v0.b.a("DisplayMiGLFIStrategy", "invaild targetFps " + iH + " and render " + iK);
            b(str);
            return;
        }
        int i2 = Settings.Secure.getInt(this.f3085a.getContentResolver(), "user_refresh_rate", 120);
        if (i2 < iM && i2 != 120) {
            v0.b.a("DisplayMiGLFIStrategy", "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + iM);
            v0.b.f("DisplayMiGLFIStrategy", "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + iM);
            b(str);
            return;
        }
        if (this.f3087c == iM) {
            v0.b.a("DisplayMiGLFIStrategy", "Current game： " + str + ", the same refreshrate , ignore " + iK + " " + iH + " " + iM);
            v0.b.f("DisplayMiGLFIStrategy", "Current game： " + str + ", the same refreshrate , ignore " + iK + " " + iH + " " + iM);
            return;
        }
        this.f3087c = iM;
        v0.b.a("DisplayMiGLFIStrategy", "Current game： " + str + ", set frameInsert config " + iK + " " + iH + " " + iM);
        v0.b.f("DisplayMiGLFIStrategy", "Current game： " + str + ", set frameInsert config " + iK + " " + iH + " " + iM);
        aVarE.i(1);
        this.f3086b = 1;
        t.k(this.f3085a).u(str);
        o.i(this.f3085a).m(str);
        q.e();
        q.g(this.f3085a, null, -1, 5);
        k.d(this.f3085a, str);
        k.g(this.f3085a, str, iM, iH);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3085a).b0(str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3085a).y(1004, str);
        j.e.j(this.f3085a).y(6, 1, iM);
    }

    private boolean k(j.a aVar) {
        if (aVar == null || aVar.c() == null || !(aVar.c().a() == 1 || aVar.c().a() == 4)) {
            h.PLAYING.i(this);
            return false;
        }
        h.PLAYING.f(this);
        return true;
    }

    public static b l(Context context) {
        if (f3084d == null) {
            synchronized (b.class) {
                if (f3084d == null) {
                    f3084d = new b(context);
                }
            }
        }
        return f3084d;
    }

    private int m(String str, int i2, int i3) {
        j.a aVarE = j.e.j(this.f3085a).e(str);
        if (aVarE == null) {
            return -1;
        }
        try {
            for (String str2 : aVarE.a(1).i().split(";")) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length == 2) {
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    int i5 = Integer.parseInt(strArrSplit[1]);
                    if (i2 == i4) {
                        return i5;
                    }
                } else if (strArrSplit.length == 3) {
                    int i6 = Integer.parseInt(strArrSplit[0]);
                    int i7 = Integer.parseInt(strArrSplit[1]);
                    int i8 = Integer.parseInt(strArrSplit[2]);
                    if (i2 == i7 && i3 == i6) {
                        return i8;
                    }
                } else {
                    continue;
                }
            }
        } catch (Exception unused) {
            v0.b.c("DisplayMiGLFIStrategy", "parse params error ");
        }
        return -1;
    }

    @Override // k.a
    public int a() {
        return 1;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        j.a aVarE;
        if (this.f3086b == 2 || (aVarE = j.e.j(this.f3085a).e(str)) == null) {
            return;
        }
        v0.b.a("DisplayMiGLFIStrategy", "Current game： " + str + ", set frameInsert to the end ");
        v0.b.f("DisplayMiGLFIStrategy", "Current game： " + str + ", set frameInsert to the end ");
        aVarE.i(0);
        this.f3086b = 2;
        this.f3087c = -1;
        if (!com.xiaomi.joyose.enhance.a.p(this.f3085a).s(str)) {
            h.PLAYING.i(this);
        }
        q.g(this.f3085a, null, -1, 5);
        k.j(this.f3085a, str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3085a).b0(str);
        if (j.e.j(this.f3085a).c(0, str)) {
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3085a).o();
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3085a).p();
        }
        j.e.j(this.f3085a).y(6, 0, -1);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3086b == 1) {
            return;
        }
        j(str);
    }

    @Override // k.a
    public void d(String str, String str2, Object obj) {
        j(str);
    }

    @Override // k.a
    public boolean e() {
        return this.f3086b == 1;
    }

    @Override // k.a
    public void g(String str, boolean z2) {
        if (z2) {
            v0.b.a("DisplayMiGLFIStrategy", "small window, stop enhance");
            v0.b.f("DisplayMiGLFIStrategy", "small window, stop enhance");
            b(str);
        } else {
            v0.b.a("DisplayMiGLFIStrategy", "sm closed, try to restore enhance");
            v0.b.f("DisplayMiGLFIStrategy", "sm closed, try to restore enhance");
            c(str);
        }
    }

    @Override // j0.a
    public void onScenarioChanged(String str, boolean z2) {
        j(str);
    }
}
