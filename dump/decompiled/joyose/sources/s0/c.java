package s0;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.utils.q;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static c f4084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f4085f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f4087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4088c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4089d = "";

    enum a {
        Invalid(0),
        Performance(1),
        Powersave(2),
        MultiWindow(3),
        Loading(4),
        GraphicsAPI(5),
        AnonymousMode1(6),
        AnonymousMode2(7),
        AnonymousMode3(8),
        AnonymousMode4(9),
        XfiMode(10),
        CurMaxModeNum(11),
        MaxModeNum(16);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f4104a;

        a(int i2) {
            this.f4104a = i2;
        }

        public int a() {
            return this.f4104a;
        }
    }

    private c(Context context) {
        this.f4086a = context;
        this.f4087b = b0.r2(context);
    }

    private String a(String str) {
        if (this.f4087b.m3() == null || this.f4087b.m3().isEmpty()) {
            v0.b.a("SmartGamingGameSpModeMonitor", "supportSceneIdGroupMap do not config.");
            return null;
        }
        for (Map.Entry<String, Set<String>> entry : this.f4087b.m3().entrySet()) {
            if (entry.getValue().contains(str)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private void b(String str) {
        if (!this.f4088c.isEmpty()) {
            d(this.f4088c);
        }
        this.f4088c = str;
        String strA = a(str);
        if (strA == null) {
            v0.b.a("SmartGamingGameSpModeMonitor", "sceneId " + str + " is not in sceneIdGroupMap.");
            return;
        }
        v0.b.a("SmartGamingGameSpModeMonitor", "sceneid " + str + " is belong to the group: " + strA);
        k(strA, 1);
    }

    public static c c(Context context) {
        if (f4084e == null) {
            synchronized (f4085f) {
                if (f4084e == null) {
                    f4084e = new c(context);
                }
            }
        }
        return f4084e;
    }

    private void d(String str) {
        String strA = a(str);
        if (strA == null) {
            v0.b.a("SmartGamingGameSpModeMonitor", "lastSceneId " + str + " is not in sceneIdGroupMap.");
            return;
        }
        v0.b.a("SmartGamingGameSpModeMonitor", "lastSceneId " + str + " is belong to the group: " + strA);
        k(strA, 0);
    }

    private void k(String str, int i2) {
        String str2;
        str.hashCode();
        switch (str) {
            case "multiWindow":
                str2 = "SpMode:" + a.MultiWindow.a() + "-" + i2;
                break;
            case "sp1":
                str2 = "SpMode:" + a.AnonymousMode1.a() + "-" + i2;
                break;
            case "sp2":
                str2 = "SpMode:" + a.AnonymousMode2.a() + "-" + i2;
                break;
            case "sp3":
                str2 = "SpMode:" + a.AnonymousMode3.a() + "-" + i2;
                break;
            case "sp4":
                str2 = "SpMode:" + a.AnonymousMode4.a() + "-" + i2;
                break;
            case "loading":
                str2 = "SpMode:" + a.Loading.a() + "-" + i2;
                break;
            default:
                return;
        }
        if (str2.equals(this.f4089d)) {
            return;
        }
        b.n(this.f4086a).q(b.EnumC0044b.SpMode, str2);
        this.f4089d = str2;
    }

    public void e(String str, int i2) {
        if (b0.r2(this.f4086a).v3()) {
            v0.b.a("SmartGamingGameSpModeMonitor", "onEnhanceStatusUpdate, forePkg: " + str + ", status: " + i2);
            b.n(this.f4086a).q(b.EnumC0044b.Xfi, i2 == 1 ? "Xfi:1" : "Xfi:0");
        }
    }

    public void f(String str) {
        if (b0.r2(this.f4086a).v3()) {
            v0.b.a("SmartGamingGameSpModeMonitor", "onMultiWindowActionUpdate, actionName: " + str);
            b(str);
        }
    }

    public void g(int i2) {
        if (b0.r2(this.f4086a).v3()) {
            v0.b.a("SmartGamingGameSpModeMonitor", "onSceneIdUpdate sceneId: " + i2);
            b(String.valueOf(i2));
        }
    }

    public void h(String str) {
        String str2;
        if (b0.r2(this.f4086a).v3()) {
            v0.b.a("SmartGamingGameSpModeMonitor", "onThermalConfigUpdate, thermalConfig: " + str);
            if (str.equals("TGAME")) {
                str2 = "SpMode:" + a.Performance.a() + "-1,SpMode:" + a.Powersave.a() + "-0";
            } else {
                str2 = "";
            }
            if (str.equals("MGAME")) {
                str2 = "SpMode:" + a.Performance.a() + "-0,SpMode:" + a.Powersave.a() + "-0";
            }
            b.n(this.f4086a).q(b.EnumC0044b.SpMode, str2);
        }
    }

    public void i() {
        if (this.f4087b.v3()) {
            float fC = q.c(this.f4086a);
            String strT3 = this.f4087b.T3();
            float[] fArrS3 = this.f4087b.S3();
            if (strT3.isEmpty() || fArrS3 == null || fArrS3.length != 2) {
                v0.b.c("SmartGamingGameSpModeMonitor", "Invalid temperature config.");
                return;
            }
            v0.b.a("SmartGamingGameSpModeMonitor", "onThermalTemperatureUpdate, temperature: " + fC + ", tempSpmode: " + strT3 + ", tempRange: " + fArrS3[0] + "," + fArrS3[1]);
            if (fC < fArrS3[0] || fC > fArrS3[1]) {
                k(strT3, 0);
            } else {
                k(strT3, 1);
            }
        }
    }

    public void j() {
        this.f4089d = "";
    }
}
