package p;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class g implements com.xiaomi.joyose.enhance.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f3542b = "Enhance_" + g.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f3543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g f3544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static o.d f3545e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3546a = 2;

    public g(Context context) {
        f3543c = context;
        f3545e = o.d.g(context);
    }

    public static g j(Context context) {
        f3543c = context;
        if (f3544d == null) {
            f3544d = new g(context);
        }
        return f3544d;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3546a == 2) {
            v0.b.a(f3542b, "already stop");
            return;
        }
        this.f3546a = 2;
        com.xiaomi.joyose.securitycenter.h.e().i(str, 0);
        String str2 = f3542b;
        v0.b.a(str2, "Current game: " + str + ", stopping strategy is sr ");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is sr ");
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (this.f3546a == 1) {
            v0.b.h(f3542b, "already enhance way");
            return;
        }
        String str2 = f3542b;
        v0.b.a(str2, "SuperResolutionStrategy enhanceWay");
        int iK = f3545e.k();
        if (iK != -1) {
            this.f3546a = 2;
            v0.b.h(str2, "RE mode " + iK + ", disable sr");
            v0.b.f(str2, "RE mode " + iK + ", disable sr");
            return;
        }
        this.f3546a = 1;
        com.xiaomi.joyose.securitycenter.h.e().i(str, 1);
        v0.b.a(str2, "Current game: " + str + ", running strategy is sr");
        v0.b.f(str2, "Current game: " + str + ", running strategy is sr ");
    }
}
