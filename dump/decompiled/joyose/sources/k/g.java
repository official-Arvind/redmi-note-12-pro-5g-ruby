package k;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile g f3099c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3101b = 2;

    private g(Context context) {
        this.f3100a = context;
        t.e.g();
    }

    private void j(String str, int i2, int i3) {
        j.a aVarE;
        if (this.f3101b == i2 || (aVarE = j.e.j(this.f3100a).e(str)) == null) {
            return;
        }
        v0.b.a("MISRStrategy", "Current game： " + str + ", super resolution to " + i3);
        v0.b.f("MISRStrategy", "Current game： " + str + ", super resolution to " + i3);
        aVarE.i(i3 == 1 ? 2 : 0);
        this.f3101b = i2;
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3100a).b0(str);
        j.e.j(this.f3100a).c(i3, str);
        t.e.h(str, i3);
    }

    public static g k(Context context) {
        if (f3099c == null) {
            synchronized (g.class) {
                if (f3099c == null) {
                    f3099c = new g(context);
                }
            }
        }
        return f3099c;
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
        return this.f3101b == 1;
    }
}
