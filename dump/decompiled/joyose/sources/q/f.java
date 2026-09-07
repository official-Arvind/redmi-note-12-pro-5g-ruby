package q;

import android.os.IBinder;
import com.android.server.ui.IUiService;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3884a = "SmartPhoneTag_" + f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f3885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static IUiService f3886c;

    static class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f3887a;

        a(IBinder iBinder) {
            this.f3887a = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            f.f3886c = null;
            IBinder iBinder = this.f3887a;
            if (iBinder != null) {
                iBinder.unlinkToDeath(this, 0);
            }
            v0.b.a(f.f3884a, "binderDied");
        }
    }

    private f() {
        c();
    }

    private void c() {
        if (f3886c == null) {
            try {
                IUiService iUiServiceAsInterface = IUiService.Stub.asInterface(y0.e.b("uiservice"));
                f3886c = iUiServiceAsInterface;
                if (iUiServiceAsInterface != null) {
                    f3886c.asBinder().linkToDeath(new a(iUiServiceAsInterface.asBinder()), 0);
                    v0.b.a(f3884a, "bind service success");
                } else {
                    v0.b.c(f3884a, "bind service fail, object is null");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                f3886c = null;
                v0.b.c(f3884a, "checkService error");
            }
        }
    }

    public static f d() {
        if (f3885b == null) {
            synchronized (f.class) {
                if (f3885b == null) {
                    f3885b = new f();
                }
            }
        }
        return f3885b;
    }

    public void e(String str, String str2, int i2, boolean z2) {
        c();
        IUiService iUiService = f3886c;
        if (iUiService != null) {
            try {
                iUiService.setNTParamters(str, str2, i2, z2);
                v0.b.a(f3884a, "setParametersSafely: " + str + " {" + str2 + "} " + i2 + " " + z2);
            } catch (Exception e2) {
                v0.b.c(f3884a, "callService Exception " + e2.getMessage());
            }
        }
    }

    public void f(String str, int i2) {
        c();
        IUiService iUiService = f3886c;
        if (iUiService != null) {
            try {
                iUiService.setPerformancePolicy(str, i2);
                v0.b.a(f3884a, "setPerformancePolicy: " + str + " " + i2);
            } catch (Exception e2) {
                v0.b.c(f3884a, "setPerformancePolicy Exception " + e2.getMessage());
            }
        }
    }
}
