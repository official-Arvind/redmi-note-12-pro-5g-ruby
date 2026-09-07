package k;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile c f3088d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3090b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Integer> f3091c = new HashMap();

    private c(Context context) {
        this.f3089a = context;
    }

    private void j(String str, int i2, int i3) {
        j.a aVarE;
        if (this.f3090b == i2 || (aVarE = j.e.j(this.f3089a).e(str)) == null) {
            return;
        }
        String strI = aVarE.a(2).i();
        try {
            int i4 = Integer.parseInt(strI);
            this.f3091c.put(str, Integer.valueOf(i4));
            v0.b.a("DisplayPQSRStrategy", "Current game： " + str + ", super resolution to " + i3);
            v0.b.f("DisplayPQSRStrategy", "Current game： " + str + ", super resolution to " + i3);
            aVarE.i(i3 == 1 ? 2 : 0);
            this.f3090b = i2;
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3089a).b0(str);
            j.e.j(this.f3089a).c(i3, str);
            j.e.j(this.f3089a).y(5, i3, i4);
        } catch (Exception unused) {
            v0.b.c("DisplayPQSRStrategy", "parse params error:" + strI);
            v0.b.a("DisplayPQSRStrategy", str + " super resolution need goto 0");
            v0.b.f("DisplayPQSRStrategy", str + " super resolution need goto 0");
            aVarE.i(0);
            this.f3090b = 2;
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3089a).b0(str);
            j.e.j(this.f3089a).c(0, str);
            j.e.j(this.f3089a).y(5, 0, (!this.f3091c.containsKey(str) || this.f3091c.get(str) == null) ? 0 : this.f3091c.get(str).intValue());
        }
    }

    public static c k(Context context) {
        if (f3088d == null) {
            synchronized (c.class) {
                if (f3088d == null) {
                    f3088d = new c(context);
                }
            }
        }
        return f3088d;
    }

    @Override // k.a
    public int a() {
        return 2;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        j(str, 2, 0);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        j(str, 1, 1);
    }

    @Override // k.a
    public boolean e() {
        return this.f3090b == 1;
    }
}
