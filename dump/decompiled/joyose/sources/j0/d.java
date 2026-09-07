package j0;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f3050b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3051a;

    private d(Context context) {
        this.f3051a = context;
    }

    public static d a(Context context) {
        if (f3050b == null) {
            synchronized (c.class) {
                if (f3050b == null) {
                    f3050b = new d(context);
                }
            }
        }
        return f3050b;
    }

    @Override // j0.a
    public void onScenarioChanged(String str, boolean z2) {
        if (z2) {
            com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3051a).y(7, str);
        }
    }
}
