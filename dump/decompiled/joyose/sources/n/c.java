package n;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.i;
import java.util.Map;
import miui.util.FeatureParser;

/* JADX INFO: loaded from: classes.dex */
public class c implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f3340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static com.xiaomi.joyose.enhance.iris.b f3341f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, com.xiaomi.joyose.enhance.iris.a> f3343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f3345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3339d = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f3342g = 2;

    private c(Context context) {
        this.f3345c = context;
        f3341f = com.xiaomi.joyose.enhance.iris.b.a();
        this.f3343a = b0.r2(this.f3345c).h2();
        this.f3344b = FeatureParser.getInteger("support_max_fps", 120);
    }

    public static c j(Context context) {
        if (f3340e == null) {
            synchronized (c.class) {
                if (f3340e == null) {
                    f3340e = new c(context);
                }
            }
        }
        return f3340e;
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (f3342g == 2) {
            return;
        }
        String str2 = f3339d;
        v0.b.a(str2, "Current game： " + str + ", stopping strategy is sp");
        v0.b.f(str2, "Current game： " + str + ", stopping strategy is sp");
        f3342g = 2;
        if (f3341f.b(1) == 0) {
            v0.b.a(str2, "disable memc Iris start command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue start command");
        }
        if (f3341f.b(2) == 0) {
            v0.b.a(str2, "disable sdr2hdr Iris start command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue start command");
        }
        if (f3341f.b(5) == 0) {
            v0.b.a(str2, "switch pq mtk Iris start command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue start command");
        }
        if (f3341f.b(0) == 0) {
            v0.b.a(str2, "bypass Iris start command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue start command");
        }
        Context context = this.f3345c;
        i.o(context, str, i.c(str, context));
        Settings.System.putInt(this.f3345c.getContentResolver(), "game_iris_status", 0);
        g.J(this.f3345c).b0(str);
        g.J(this.f3345c).y(1004, str);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        if (f3342g == 1) {
            return;
        }
        f3342g = 1;
        com.xiaomi.joyose.enhance.iris.a aVar = this.f3343a.get(str);
        if (aVar != null) {
            int i2 = Settings.Secure.getInt(this.f3345c.getContentResolver(), "user_refresh_rate", 120);
            if (i2 < aVar.j() && (this.f3344b != 144 || i2 != 120)) {
                String str2 = f3339d;
                v0.b.d(str2, "current game: " + str + "userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVar.j());
                v0.b.f(str2, "current game: " + str + "userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVar.j());
                f3342g = 2;
                return;
            }
            String str3 = f3339d;
            v0.b.a(str3, "Current game： " + str + ", running strategy is sp");
            v0.b.f(str3, "Current game： " + str + ", running strategy is sp");
            Settings.System.putInt(this.f3345c.getContentResolver(), "game_iris_status", 3);
            i.p(this.f3345c, aVar.d(), aVar.j());
            g.J(this.f3345c).b0(str);
            g.J(this.f3345c).y(1004, str);
            if (f3341f.b(-1) == 0) {
                v0.b.a(str3, "pt Iris start command issued successfully");
            } else {
                v0.b.a(str3, "Iris Failed to issue start command");
            }
            if (f3341f.b(4) == 0) {
                v0.b.a(str3, "switch pq x7 Iris start command issued successfully");
            } else {
                v0.b.a(str3, "Iris Failed to issue start command");
            }
            if (f3341f.c(aVar.h()[0], aVar.h()) == 0) {
                v0.b.a(str3, "sdr2hdr Iris start command issued successfully");
            } else {
                v0.b.a(str3, "Iris Failed to issue start command");
            }
            if (f3341f.c(aVar.n()[0], aVar.n()) == 0) {
                v0.b.a(str3, "emv Iris start command issued successfully");
            } else {
                v0.b.a(str3, "Iris Failed to issue start command");
            }
        }
    }
}
