package s;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.utils.q;
import p0.o;
import p0.t;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.xiaomi.joyose.enhance.f, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4019c = "SmartPhoneTag_" + f.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static f f4020d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4022b = 2;

    private f(Context context) {
        this.f4021a = context;
    }

    public static f n(Context context) {
        if (f4020d == null) {
            synchronized (f.class) {
                if (f4020d == null) {
                    f4020d = new f(context);
                }
            }
        }
        return f4020d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4021a).b0(str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4021a).y(1004, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4021a).b0(str);
        if (q.i.o(this.f4021a, str)) {
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f4021a).o();
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f4021a).p();
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4021a).y(1004, str);
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4021a).y(10001, str);
        }
    }

    @Override // s.h
    public int a() {
        return 1;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(final String str) {
        q.b bVarE2;
        if (this.f4022b == 2 || (bVarE2 = b0.r2(this.f4021a).E2(str)) == null) {
            return;
        }
        String str2 = "Current game： " + str + ", stopping strategy is frameInsert";
        if (bVarE2.b()) {
            str2 = str2 + " with bypass ";
            q.i.k(this.f4021a);
        }
        String str3 = f4019c;
        v0.b.a(str3, str2);
        v0.b.f(str3, str2);
        bVarE2.l(0);
        NovaTekEnhanceContext.getInstance(this.f4021a).setRealEnhancePackageName(null);
        this.f4022b = 2;
        q.g(this.f4021a, null, -1, 5);
        com.xiaomi.joyose.utils.k.j(this.f4021a, str);
        q.i.s(this.f4021a, str);
        q.i.v(this.f4021a, new Runnable() { // from class: s.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f4017a.p(str);
            }
        });
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(final String str) throws Throwable {
        int policy = NovaTekEnhanceContext.getInstance(this.f4021a).getPolicy();
        if (policy == 1 || policy == 2) {
            m(str, policy);
            return;
        }
        if (q.i.u(this.f4021a, str)) {
            l(str);
            return;
        }
        q.b bVarE2 = b0.r2(this.f4021a).E2(str);
        if (bVarE2 == null) {
            return;
        }
        q.a aVarA = bVarE2.a(1);
        if (aVarA.e() == -1 && aVarA.l() == -1) {
            v0.b.c(f4019c, "Current game： " + str + ", invalid index execute");
            return;
        }
        if (this.f4022b == (1 << (aVarA.d() + 3))) {
            return;
        }
        int iB = q.b(this.f4021a, str);
        if (aVarA.e() > iB) {
            String str2 = f4019c;
            v0.b.a(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + aVarA.e() + ", target fps:" + iB);
            v0.b.f(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + aVarA.e() + ", target fps:" + iB);
            bVarE2.k(true);
            b(str);
            q.i.l(this.f4021a);
            return;
        }
        int i2 = Settings.Secure.getInt(this.f4021a.getContentResolver(), "user_refresh_rate", 120);
        if (i2 < aVarA.l() && (q.i.f3892b != 144 || i2 != 120)) {
            String str3 = f4019c;
            v0.b.a(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVarA.l());
            v0.b.f(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVarA.l());
            bVarE2.k(true);
            b(str);
            q.i.l(this.f4021a);
            return;
        }
        String str4 = f4019c;
        v0.b.a(str4, "Current game： " + str + ", running strategy is frameInsert");
        v0.b.f(str4, "Current game： " + str + ", running strategy is frameInsert");
        bVarE2.l(1);
        NovaTekEnhanceContext.getInstance(this.f4021a).setRealEnhancePackageName(str);
        this.f4022b = 1 << (aVarA.d() + 3);
        t.k(this.f4021a).u(str);
        o.i(this.f4021a).m(str);
        q.e();
        q.f(this.f4021a, str, aVarA.j(), 4);
        com.xiaomi.joyose.utils.k.d(this.f4021a, str);
        com.xiaomi.joyose.utils.k.g(this.f4021a, str, aVarA.e(), iB);
        q.i.t(this.f4021a, str, aVarA.l() + "");
        q.i.v(this.f4021a, new Runnable() { // from class: s.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f4015a.o(str);
            }
        });
        q.i.r(this.f4021a, str, aVarA.i(), aVarA.l());
    }

    public void l(String str) throws Throwable {
        int i2 = i(this.f4021a, str, this.f4022b, 1, f4019c + "non play");
        if (i2 == 0) {
            return;
        }
        this.f4022b = i2;
    }

    public void m(String str, int i2) throws Throwable {
        int i3;
        String str2 = f4019c;
        v0.b.a(str2, "Current game： " + str + ", policy is " + i2);
        if (i2 == 1) {
            i3 = i(this.f4021a, str, this.f4022b, 2048, str2 + "_policy");
        } else if (i2 != 2) {
            i3 = 0;
        } else {
            i3 = i(this.f4021a, str, this.f4022b, 4096, str2 + "_policy");
        }
        if (i3 == 0) {
            return;
        }
        this.f4022b = i3;
    }
}
