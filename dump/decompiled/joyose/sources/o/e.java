package o;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.x;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3456e = "Enhance_" + e.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static e f3457f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f3461d;

    private e(Context context) {
        this.f3458a = context;
        b0 b0VarR2 = b0.r2(context);
        this.f3459b = b0VarR2;
        this.f3461d = b0VarR2.d2();
        this.f3460c = d.g(context);
    }

    public static e b(Context context) {
        if (f3457f == null) {
            synchronized (e.class) {
                if (f3457f == null) {
                    f3457f = new e(context);
                }
            }
        }
        return f3457f;
    }

    private boolean d(String str, int i2) {
        List<b> list = this.f3461d;
        if (list == null) {
            return false;
        }
        for (b bVar : list) {
            if (bVar.e().contains(str)) {
                List<String> listI = bVar.i();
                if (i2 == 1 && listI.contains("FI")) {
                    return true;
                }
                if (i2 == 2 && listI.contains("SR")) {
                    return true;
                }
                if (i2 == 4 && listI.contains("FISR")) {
                    return true;
                }
            }
        }
        return false;
    }

    public int[] a(String str) {
        int[] iArr = new int[2];
        if (this.f3461d == null) {
            return iArr;
        }
        if (e(str)) {
            iArr[0] = 1;
        }
        if (g(str)) {
            iArr[1] = 2;
        }
        return iArr;
    }

    public int c(String str) {
        return x.c(this.f3458a, "fisr_switch_" + str, 0);
    }

    public boolean e(String str) {
        boolean z2;
        boolean zD = d(str, 1);
        String strD = this.f3460c.d(str);
        if (this.f3460c.k() == -1 || !(strD == null || strD.equals("NA"))) {
            z2 = true;
        } else {
            String str2 = f3456e;
            v0.b.d(str2, "Re is open, does not support fi");
            v0.b.f(str2, "Re is open, does not support fi");
            z2 = false;
        }
        return zD && z2;
    }

    public boolean f(String str) {
        return d(str, 4);
    }

    public boolean g(String str) {
        boolean z2;
        boolean zD = d(str, 2);
        if (this.f3460c.k() != -1) {
            String str2 = f3456e;
            v0.b.d(str2, "Re is open, does not support sr");
            v0.b.f(str2, "Re is open, does not support sr");
            z2 = false;
        } else {
            z2 = true;
        }
        return zD && z2;
    }

    public void h(String str, int i2) {
        v0.b.a(f3456e, "saveStatus, forePkg: " + str + ", status: " + i2);
        Context context = this.f3458a;
        StringBuilder sb = new StringBuilder();
        sb.append("fisr_switch_");
        sb.append(str);
        x.o(context, sb.toString(), i2);
    }
}
