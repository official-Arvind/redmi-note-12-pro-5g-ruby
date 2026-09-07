package n;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile d f3347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static com.xiaomi.joyose.enhance.iris.b f3348e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.xiaomi.joyose.enhance.iris.a> f3350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3346c = "SmartPhoneTag_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f3349f = 2;

    private d(Context context) {
        this.f3351b = context;
        f3348e = com.xiaomi.joyose.enhance.iris.b.a();
        this.f3350a = b0.r2(this.f3351b).h2();
    }

    public static d j(Context context) {
        if (f3347d == null) {
            synchronized (d.class) {
                if (f3347d == null) {
                    f3347d = new d(context);
                }
            }
        }
        return f3347d;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (f3349f == 2) {
            return;
        }
        String str2 = f3346c;
        v0.b.a(str2, "Current game： " + str + ", stopping strategy is sr");
        v0.b.f(str2, "Current game： " + str + ", stopping strategy is sr");
        f3349f = 2;
        if (f3348e.b(3) == 0) {
            v0.b.a(str2, "disable sr command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue sr command");
        }
        if (f3348e.b(2) == 0) {
            v0.b.a(str2, "disable sdr2hdr command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue sdr2hdr command");
        }
        if (f3348e.b(0) == 0) {
            v0.b.a(str2, "bypass command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue bypass command");
        }
        Settings.System.putInt(this.f3351b.getContentResolver(), "game_iris_status", 0);
        g.J(this.f3351b).b0(str);
        g.J(this.f3351b).y(1004, str);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (f3349f == 1) {
            return;
        }
        f3349f = 1;
        Settings.System.putInt(this.f3351b.getContentResolver(), "game_iris_status", 2);
        com.xiaomi.joyose.enhance.iris.a aVar = this.f3350a.get(str);
        g.J(this.f3351b).b0(str);
        g.J(this.f3351b).y(1004, str);
        if (aVar != null) {
            String str2 = f3346c;
            v0.b.a(str2, "Current game： " + str + ", running strategy is sr");
            v0.b.f(str2, "Current game： " + str + ", running strategy is sr");
            if (f3348e.b(-1) == 0) {
                v0.b.a(str2, "pt Iris start command issued successfully");
            } else {
                v0.b.a(str2, "Iris Failed to issue start command");
            }
            if (f3348e.c(aVar.h()[0], aVar.h()) == 0) {
                v0.b.a(str2, "sdr2hdr Iris start command issued successfully");
            } else {
                v0.b.a(str2, "Iris Failed to issue start command");
            }
            if (f3348e.c(aVar.i()[0], aVar.i()) == 0) {
                v0.b.a(str2, "Iris command issued successfully");
            } else {
                v0.b.a(str2, "Iris Failed to issue command");
            }
        }
    }
}
