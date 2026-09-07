package r;

import android.content.Context;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.enhance.novatek.NovaTekEnhanceContext;
import com.xiaomi.joyose.utils.x;
import s.k;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f3985b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3986a;

    private a(Context context) {
        this.f3986a = context;
    }

    public static a f(Context context) {
        if (f3985b == null) {
            synchronized (a.class) {
                if (f3985b == null) {
                    f3985b = new a(context);
                }
            }
        }
        return f3985b;
    }

    @Override // r.b
    public void a(String str, int i2) {
        x.o(this.f3986a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, i2);
    }

    @Override // r.b
    public int c(String str) {
        return x.c(this.f3986a, NovaTekEnhanceContext.PREF_KEY_ENHANCE_STATUS + str, 0);
    }

    @Override // r.b
    public f d(String str, int i2) {
        if (i2 == 1) {
            return s.f.n(this.f3986a);
        }
        if (i2 == 2) {
            return k.l(this.f3986a);
        }
        if (i2 != 4) {
            return null;
        }
        return s.c.n(this.f3986a);
    }

    @Override // r.b
    public int e(String str) {
        return c(str);
    }
}
