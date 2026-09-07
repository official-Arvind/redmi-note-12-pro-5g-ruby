package n;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.gpuprofile.manager.ProfileManager;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.i;
import com.xiaomi.joyose.utils.k;
import com.xiaomi.joyose.utils.q;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import miui.util.FeatureParser;
import p0.t;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f3332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static com.xiaomi.joyose.enhance.iris.b f3333g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, com.xiaomi.joyose.enhance.iris.a> f3336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3337c = "120";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f3338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f3331e = "SmartPhoneTag_" + b.class.getSimpleName();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f3334h = 2;

    private b(Context context) {
        this.f3338d = context;
        this.f3336b = b0.r2(context).h2();
        f3333g = com.xiaomi.joyose.enhance.iris.b.a();
        this.f3335a = FeatureParser.getInteger("support_max_fps", 120);
    }

    public static b j(Context context) {
        if (f3332f == null) {
            synchronized (b.class) {
                if (f3332f == null) {
                    f3332f = new b(context);
                }
            }
        }
        return f3332f;
    }

    private void k(String str, String str2) {
        List<HashMap<String, String>> listG = ProfileManager.g(this.f3338d, str);
        if (listG == null) {
            return;
        }
        v0.b.a(f3331e, listG.toString());
        for (HashMap<String, String> map : listG) {
            if (map.containsKey("FPSCap")) {
                this.f3337c = map.get("FPSCap");
                map.put("FPSCap", str2);
            }
            if (map.containsKey("ro.vendor.qcom.adreno.qgl.FPSCap")) {
                this.f3337c = map.get("ro.vendor.qcom.adreno.qgl.FPSCap");
                map.put("ro.vendor.qcom.adreno.qgl.FPSCap", str2);
            }
        }
        ProfileManager.k(this.f3338d, str, listG);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (f3334h == 2) {
            return;
        }
        f3334h = 2;
        com.xiaomi.joyose.enhance.iris.a aVar = this.f3336b.get(str);
        if (aVar == null) {
            return;
        }
        String str2 = f3331e;
        v0.b.a(str2, "Current game： " + str + ", stopping strategy is fi");
        v0.b.f(str2, "Current game： " + str + ", stopping strategy is fi");
        if (f3333g.b(1) == 0) {
            v0.b.a(str2, "disable memc command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue memc command");
        }
        if (aVar.r()) {
            if (f3333g.b(2) == 0) {
                v0.b.a(str2, "disable sdr2hdr command issued successfully");
            } else {
                v0.b.a(str2, "Iris Failed to issue sdr2hdr command");
            }
        }
        if (f3333g.b(0) == 0) {
            v0.b.a(str2, "bypass command issued successfully");
        } else {
            v0.b.a(str2, "Iris Failed to issue bypass command");
        }
        q.g(this.f3338d, null, -1, 5);
        k.i(this.f3338d, str);
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3338d).p();
        k(str, this.f3337c);
        Context context = this.f3338d;
        i.p(context, str, i.c(str, context));
        Settings.System.putInt(this.f3338d.getContentResolver(), "game_iris_status", 0);
        g.J(this.f3338d).b0(str);
        g.J(this.f3338d).y(1004, str);
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        com.xiaomi.joyose.enhance.iris.a aVar;
        if (f3334h == 1 || (aVar = this.f3336b.get(str)) == null) {
            return;
        }
        int iB = q.b(this.f3338d, str);
        if (aVar.a() - 1 > iB) {
            String str2 = f3331e;
            v0.b.d(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + (aVar.a() - 1) + ", target fps:" + iB);
            v0.b.f(str2, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + (aVar.a() - 1) + ", target fps:" + iB);
            f3334h = 2;
            return;
        }
        f3334h = 1;
        int i2 = Settings.Secure.getInt(this.f3338d.getContentResolver(), "user_refresh_rate", 120);
        if (i2 < aVar.j() && (this.f3335a != 144 || i2 != 120)) {
            String str3 = f3331e;
            v0.b.d(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVar.j());
            v0.b.f(str3, "Current game： " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + aVar.j());
            f3334h = 2;
            return;
        }
        String str4 = f3331e;
        v0.b.a(str4, "Current game： " + str + ", running strategy is fi");
        v0.b.f(str4, "Current game： " + str + ", running strategy is fi");
        f3334h = 1;
        t.k(this.f3338d).u(str);
        q.e();
        q.g(this.f3338d, str, aVar.a(), 4);
        k.c(this.f3338d, str);
        k.f(this.f3338d, str, aVar.a() - 1, iB);
        i.p(this.f3338d, aVar.d(), aVar.j());
        k(str, aVar.j() + "");
        Settings.System.putInt(this.f3338d.getContentResolver(), "game_iris_status", 1);
        g.J(this.f3338d).b0(str);
        g.J(this.f3338d).y(1004, str);
        if (f3333g.b(-1) == 0) {
            v0.b.a(str4, "pt Iris start command issued successfully");
        } else {
            v0.b.a(str4, "Iris Failed to issue start command");
        }
        if (!aVar.r()) {
            v0.b.a(str4, "Does not support sdr2hdr");
        } else if (f3333g.c(aVar.h()[0], aVar.h()) == 0) {
            v0.b.a(str4, "sdr2hdr Iris start command issued successfully");
        } else {
            v0.b.a(str4, "Iris Failed to issue start command");
        }
        if (f3333g.c(aVar.o()[0], aVar.o()) == 0) {
            v0.b.a(str4, "frameInsert Iris start command issued successfully");
        } else {
            v0.b.a(str4, "Iris Failed to issue start command");
        }
    }
}
