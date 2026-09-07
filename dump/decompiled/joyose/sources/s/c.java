package s;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.utils.q;
import p0.o;
import p0.t;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.xiaomi.joyose.enhance.f, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4011c = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static c f4012d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4014b = 2;

    private c(Context context) {
        this.f4013a = context;
    }

    public static c n(Context context) {
        if (f4012d == null) {
            synchronized (c.class) {
                if (f4012d == null) {
                    f4012d = new c(context);
                }
            }
        }
        return f4012d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4013a).b0(str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4013a).y(1004, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4013a).b0(str);
        if (q.i.o(this.f4013a, str)) {
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f4013a).o();
            com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f4013a).p();
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4013a).y(1004, str);
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4013a).y(10001, str);
        }
    }

    @Override // s.h
    public int a() {
        return 4;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(final String str) {
        q.b bVarE2;
        if (this.f4014b == 2 || (bVarE2 = b0.r2(this.f4013a).E2(str)) == null) {
            return;
        }
        String str2 = "Current game： " + str + ", stopping strategy is fiAndsr";
        if (bVarE2.b()) {
            str2 = str2 + " with bypass ";
            q.i.k(this.f4013a);
        }
        String str3 = f4011c;
        v0.b.a(str3, str2);
        v0.b.f(str3, str2);
        bVarE2.l(0);
        NovaTekEnhanceContext.getInstance(this.f4013a).setRealEnhancePackageName(null);
        this.f4014b = 2;
        q.g(this.f4013a, null, -1, 5);
        com.xiaomi.joyose.utils.k.j(this.f4013a, str);
        q.i.s(this.f4013a, str);
        q.i.v(this.f4013a, new Runnable() { // from class: s.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f4007a.p(str);
            }
        });
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(final String str) throws Throwable {
        int policy = NovaTekEnhanceContext.getInstance(this.f4013a).getPolicy();
        if (policy == 1 || policy == 2) {
            m(str, policy);
            return;
        }
        if (q.i.u(this.f4013a, str)) {
            l(str);
            return;
        }
        q.b bVarE2 = b0.r2(this.f4013a).E2(str);
        if (bVarE2 == null) {
            return;
        }
        q.a aVarA = bVarE2.a(4);
        if (aVarA.e() == -1 && aVarA.l() == -1) {
            v0.b.c(f4011c, "Current game： " + str + ", invalid index execute");
            return;
        }
        if (this.f4014b == (1 << (aVarA.d() + 3))) {
            return;
        }
        int iB = q.b(this.f4013a, str);
        if (aVarA.e() > iB) {
            String str2 = f4011c;
            v0.b.a(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + aVarA.e() + ", target fps:" + iB);
            v0.b.f(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + aVarA.e() + ", target fps:" + iB);
            bVarE2.k(true);
            b(str);
            q.i.l(this.f4013a);
            return;
        }
        int i2 = Settings.Secure.getInt(this.f4013a.getContentResolver(), "user_refresh_rate", 120);
        if (i2 < aVarA.l() && (q.i.f3892b != 144 || i2 != 120)) {
            String str3 = f4011c;
            v0.b.a(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVarA.l());
            v0.b.f(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVarA.l());
            bVarE2.k(true);
            b(str);
            q.i.l(this.f4013a);
            return;
        }
        String str4 = f4011c;
        v0.b.a(str4, "Current game： " + str + ", running strategy is fiAndsr");
        v0.b.f(str4, "Current game： " + str + ", running strategy is fiAndsr");
        bVarE2.l(4);
        NovaTekEnhanceContext.getInstance(this.f4013a).setRealEnhancePackageName(str);
        this.f4014b = 1 << (aVarA.d() + 3);
        t.k(this.f4013a).u(str);
        o.i(this.f4013a).m(str);
        q.e();
        q.f(this.f4013a, str, aVarA.j(), 4);
        com.xiaomi.joyose.utils.k.d(this.f4013a, str);
        com.xiaomi.joyose.utils.k.g(this.f4013a, str, aVarA.e(), iB);
        q.i.t(this.f4013a, str, aVarA.l() + "");
        q.i.v(this.f4013a, new Runnable() { // from class: s.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f4009a.o(str);
            }
        });
        q.i.r(this.f4013a, str, q.i.d(this.f4013a, str, aVarA.i(), aVarA.e()), aVarA.l());
    }

    public void l(String str) throws Throwable {
        int i2 = i(this.f4013a, str, this.f4014b, 1, f4011c + "non play");
        if (i2 == 0) {
            return;
        }
        this.f4014b = i2;
    }

    public void m(String str, int i2) throws Throwable {
        int i3;
        String str2 = f4011c;
        v0.b.a(str2, "Current game： " + str + ", policy is " + i2);
        if (i2 == 1) {
            i3 = i(this.f4013a, str, this.f4014b, 2048, str2 + "_policy");
        } else if (i2 != 2) {
            i3 = 0;
        } else {
            i3 = i(this.f4013a, str, this.f4014b, 4096, str2 + "_policy");
        }
        if (i3 == 0) {
            return;
        }
        this.f4014b = i3;
    }
}
