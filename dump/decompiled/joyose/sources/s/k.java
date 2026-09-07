package s;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.xiaomi.joyose.enhance.f, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4029c = "SmartPhoneTag_" + k.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static k f4030d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4032b = 2;

    private k(Context context) {
        this.f4031a = context;
    }

    public static k l(Context context) {
        if (f4030d == null) {
            synchronized (k.class) {
                if (f4030d == null) {
                    f4030d = new k(context);
                }
            }
        }
        return f4030d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4031a).b0(str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4031a).y(1004, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4031a).b0(str);
        if (q.i.o(this.f4031a, str)) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4031a).y(1004, str);
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f4031a).y(10001, str);
        }
    }

    @Override // s.h
    public int a() {
        return 2;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(final String str) {
        q.b bVarE2;
        if (this.f4032b == 2 || (bVarE2 = b0.r2(this.f4031a).E2(str)) == null) {
            return;
        }
        String str2 = "Current game： " + str + ", stopping strategy is super resolution";
        if (bVarE2.b()) {
            str2 = str2 + " with bypass ";
            q.i.k(this.f4031a);
        }
        String str3 = f4029c;
        v0.b.a(str3, str2);
        v0.b.f(str3, str2);
        bVarE2.l(0);
        NovaTekEnhanceContext.getInstance(this.f4031a).setRealEnhancePackageName(null);
        this.f4032b = 2;
        q.i.v(this.f4031a, new Runnable() { // from class: s.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f4025a.n(str);
            }
        });
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(final String str) throws Throwable {
        int policy = NovaTekEnhanceContext.getInstance(this.f4031a).getPolicy();
        if (policy == 1 || policy == 2) {
            String str2 = f4029c;
            v0.b.a(str2, "Current game： " + str + ", policy is " + policy);
            v0.b.f(str2, "Current game： " + str + ", policy is " + policy);
        }
        q.b bVarE2 = b0.r2(this.f4031a).E2(str);
        if (bVarE2 == null) {
            return;
        }
        q.a aVarA = bVarE2.a(2);
        if (aVarA == null || aVarA.i() == null || aVarA.i().isEmpty()) {
            v0.b.c(f4029c, "Current game： " + str + ", invalid index execute");
            return;
        }
        if (this.f4032b == 1) {
            return;
        }
        String str3 = f4029c;
        v0.b.a(str3, "Current game： " + str + ", running strategy is super resolution ");
        v0.b.f(str3, "Current game： " + str + ", running strategy is super resolution ");
        bVarE2.l(2);
        NovaTekEnhanceContext.getInstance(this.f4031a).setRealEnhancePackageName(str);
        this.f4032b = 1;
        int iJ = q.i.j(this.f4031a, str);
        v0.b.a(str3, "refreshrate: " + iJ);
        q.i.v(this.f4031a, new Runnable() { // from class: s.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f4027a.m(str);
            }
        });
        q.i.r(this.f4031a, str, q.i.d(this.f4031a, str, aVarA.i(), iJ), iJ);
    }
}
