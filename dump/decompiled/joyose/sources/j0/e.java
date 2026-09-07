package j0;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.i;
import com.xiaomi.joyose.utils.z;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f3052c = "SmartPhoneTag_" + e.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e f3053d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3054a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3055b;

    private e(Context context) {
        this.f3055b = context;
    }

    public static e a(Context context) {
        if (f3053d == null) {
            synchronized (e.class) {
                if (f3053d == null) {
                    f3053d = new e(context);
                }
            }
        }
        return f3053d;
    }

    @Override // j0.a
    public void onScenarioChanged(String str, boolean z2) {
        v0.b.a(f3052c, "onStatusChanged: " + z2);
        if (!z2 || !"MGAME".equals(z.p(this.f3055b).q())) {
            if (this.f3054a) {
                this.f3054a = false;
                i.l(this.f3055b, "com.tencent.tmgp.sgame", -1);
                return;
            }
            return;
        }
        if (this.f3054a) {
            return;
        }
        this.f3054a = true;
        i.l(this.f3055b, "com.tencent.tmgp.sgame", b0.r2(this.f3055b).p3());
    }
}
