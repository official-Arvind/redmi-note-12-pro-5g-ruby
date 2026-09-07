package com.xiaomi.joyose.smartop.gamebooster.control;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import com.xiaomi.joyose.utils.x;
import java.util.ArrayList;
import java.util.List;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile n f1445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f1446f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f1447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1450d;

    class a extends ContentObserver {
        public a(Context context) {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) throws Throwable {
            if (n.this.e()) {
                if (n.this.d()) {
                    v0.b.d("MPController", "airplane on");
                    n.this.p("AIRPLANEMODE_ON");
                    return;
                }
                v0.b.d("MPController", "airplane off");
                if (n.this.f1447a.contains(n.this.f1450d)) {
                    n.this.o("AIRPLANEMODE_OFF");
                } else {
                    n.this.n("AIRPLANEMODE_OFF");
                }
            }
        }
    }

    private n(Context context) {
        ArrayList arrayList = new ArrayList();
        this.f1447a = arrayList;
        this.f1450d = "";
        this.f1448b = context.getApplicationContext();
        this.f1449c = !Build.TYPE.equalsIgnoreCase("user") || y0.f.c("persist.sys.smartop.mp_force_enable", false).booleanValue();
        arrayList.addAll(y.b.f4261a);
        arrayList.addAll(y.b.f4262b);
    }

    public static n c(Context context) {
        if (f1445e == null) {
            synchronized (f1446f) {
                if (f1445e == null) {
                    f1445e = new n(context);
                }
            }
        }
        return f1445e;
    }

    public boolean d() {
        return Settings.Global.getInt(this.f1448b.getContentResolver(), "airplane_mode_on", 0) == 1;
    }

    public boolean e() {
        return x.b(this.f1448b, "mpam_enable", false) || this.f1449c;
    }

    public void f(ForegroundInfo foregroundInfo) {
        this.f1450d = foregroundInfo.mForegroundPackageName;
    }

    public void g() throws Throwable {
        boolean zE = c(this.f1448b).e();
        boolean z2 = Settings.Global.getInt(this.f1448b.getContentResolver(), "airplane_mode_on", 0) == 1;
        if (!zE || z2) {
            c(this.f1448b).p("APPLICATION_CREATE");
        } else {
            c(this.f1448b).n("APPLICATION_CREATE");
        }
    }

    public void h(boolean z2) throws Throwable {
        x.n(this.f1448b, "mpam_enable", z2);
        if (!c(this.f1448b).e()) {
            c(this.f1448b).p("CLOUD_DISABLE");
            return;
        }
        if (d()) {
            c(this.f1448b).p("CLOUD_ENABLE_AIRPLANEMODE_ON");
        } else if (this.f1447a.contains(this.f1450d)) {
            c(this.f1448b).o("CLOUD_ENABLE");
        } else {
            c(this.f1448b).n("CLOUD_ENABLE");
        }
    }

    public void i(ForegroundInfo foregroundInfo) throws Throwable {
        if (this.f1447a.contains(foregroundInfo.mLastForegroundPackageName) && e() && !d()) {
            c(this.f1448b).n("BACKGROUND");
        }
    }

    public void j(ForegroundInfo foregroundInfo) throws Throwable {
        if (this.f1447a.contains(foregroundInfo.mForegroundPackageName) && e() && !d()) {
            c(this.f1448b).o("FOREGROUND");
        }
    }

    public void k() throws Throwable {
        if (this.f1447a.contains(this.f1450d) && e() && !d()) {
            c(this.f1448b).n("SCREEN_OFF");
        }
    }

    public void l() throws Throwable {
        if (this.f1447a.contains(this.f1450d) && e() && !d()) {
            c(this.f1448b).o("SCREEN_ON");
        }
    }

    public void m(Context context) {
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("airplane_mode_on"), true, new a(context));
    }

    public void n(String str) throws Throwable {
        v0.b.d("MPController", "strategy0, reason: " + str);
        com.xiaomi.joyose.utils.j.l("/data/system/mcd/mpam", new String[]{"0"}, false);
    }

    public void o(String str) throws Throwable {
        v0.b.d("MPController", "strategy1, reason: " + str);
        com.xiaomi.joyose.utils.j.l("/data/system/mcd/mpam", new String[]{"1"}, false);
    }

    public void p(String str) throws Throwable {
        v0.b.d("MPController", "strategy2, reason: " + str);
        com.xiaomi.joyose.utils.j.l("/data/system/mcd/mpam", new String[]{"2"}, false);
    }
}
