package s;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.utils.q;
import p0.o;
import p0.t;

/* JADX INFO: loaded from: classes.dex */
public interface h extends com.xiaomi.joyose.enhance.f {
    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void f(Context context, String str) {
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(context).b0(str);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(context).y(1004, str);
    }

    int a();

    default int i(final Context context, final String str, int i2, int i3, String str2) throws Throwable {
        q.b bVarE2 = b0.r2(context).E2(str);
        q.b bVarG = q.i.g(context, str, bVarE2);
        if (bVarG == null || bVarE2 == null) {
            return 0;
        }
        int iA = a();
        q.a aVarI = q.i.i(context, str, bVarE2, iA);
        if (aVarI.e() == -1 && aVarI.l() == -1) {
            v0.b.c(str2, "Current game： " + str + " " + iA + ", invalid index execute");
            return 0;
        }
        if (i2 == i3) {
            return 0;
        }
        int iB = q.b(context, str);
        if (aVarI.e() > iB) {
            v0.b.a(str2, "Current game： " + str + " " + iA + ", target fps is lower than dynamic fps. dynamicFps: " + aVarI.e() + ", target fps:" + iB);
            v0.b.f(str2, "Current game： " + str + " " + iA + ", target fps is lower than dynamic fps. dynamicFps: " + aVarI.e() + ", target fps:" + iB);
            q.i.l(context);
            return 2;
        }
        int i4 = Settings.Secure.getInt(context.getContentResolver(), "user_refresh_rate", 120);
        if (i4 < aVarI.l() && (q.i.f3892b != 144 || i4 != 120)) {
            v0.b.a(str2, "Current game： " + str + " " + iA + ", userRefreshRate is too low: " + i4 + ",target refresh rate is: " + aVarI.l());
            v0.b.f(str2, "Current game： " + str + " " + iA + ", userRefreshRate is too low: " + i4 + ",target refresh rate is: " + aVarI.l());
            q.i.l(context);
            return 2;
        }
        v0.b.a(str2, "Current game： " + str + " " + iA + ", running strategy is frameInsert");
        v0.b.f(str2, "Current game： " + str + " " + iA + ", running strategy is frameInsert");
        bVarG.l(iA);
        NovaTekEnhanceContext.getInstance(context).setRealEnhancePackageName(str);
        bVarE2.l(iA);
        t.k(context).u(str);
        o.i(context).m(str);
        q.e();
        q.f(context, str, aVarI.j(), 4);
        com.xiaomi.joyose.utils.k.d(context, str);
        com.xiaomi.joyose.utils.k.g(context, str, aVarI.e(), iB);
        q.i.t(context, str, aVarI.l() + "");
        q.i.v(context, new Runnable() { // from class: s.g
            @Override // java.lang.Runnable
            public final void run() {
                h.f(context, str);
            }
        });
        q.i.r(context, str, q.i.d(context, str, aVarI.i(), aVarI.e()), aVarI.l());
        return i3;
    }
}
