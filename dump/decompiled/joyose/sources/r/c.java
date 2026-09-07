package r;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.utils.x;
import s.k;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f3987b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3988a;

    private c(Context context) {
        this.f3988a = context;
    }

    public static c f(Context context) {
        if (f3987b == null) {
            synchronized (c.class) {
                if (f3987b == null) {
                    f3987b = new c(context);
                }
            }
        }
        return f3987b;
    }

    @Override // r.b
    public void a(String str, int i2) {
        if (i2 == 1) {
            x.o(this.f3988a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, 1);
            return;
        }
        if (i2 == 2 || i2 == 4) {
            if (b0.r2(this.f3988a).E2(str).i()) {
                x.o(this.f3988a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, 4);
                return;
            }
            x.o(this.f3988a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, 2);
        }
    }

    @Override // r.b
    public int c(String str) {
        return x.c(this.f3988a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, 1);
    }

    @Override // r.b
    public f d(String str, int i2) {
        if (i2 == 1) {
            return s.f.n(this.f3988a);
        }
        if (i2 == 2 || i2 == 4) {
            return b0.r2(this.f3988a).E2(str).i() ? s.c.n(this.f3988a) : k.l(this.f3988a);
        }
        return null;
    }

    @Override // r.b
    public int e(String str) {
        int iC = c(str);
        if (iC == 4) {
            return 2;
        }
        return iC;
    }
}
