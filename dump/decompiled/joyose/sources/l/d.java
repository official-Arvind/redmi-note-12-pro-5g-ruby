package l;

import android.content.Context;
import android.content.pm.PackageManager;
import com.xiaomi.joyose.utils.Utils;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.z;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3281a = "SmartPhoneTag_" + d.class.getSimpleName();

    public static int a(Context context, b bVar) {
        int iK = o.d.g(context).k();
        boolean zD = d(context, bVar);
        if (!e()) {
            boolean zF = f();
            if (y.b.f4261a.contains(bVar.f())) {
                return ((zF && iK == 4) || zD) ? bVar.m() : bVar.a();
            }
            return zF ? bVar.m() : bVar.a();
        }
        boolean zF2 = f();
        boolean zEquals = z.p(context).q().equals("MGAME");
        if (o.d.g(context).l().contains(bVar.f())) {
            return ((zF2 && iK > 1 && iK < 5) || zEquals || zD) ? bVar.m() : bVar.a();
        }
        return 0;
    }

    public static int b(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 1).uid;
        } catch (PackageManager.NameNotFoundException e2) {
            v0.b.c(f3281a, e2.getMessage());
            return -1;
        }
    }

    public static int c(Context context, b bVar) {
        int iK = o.d.g(context).k();
        boolean zD = d(context, bVar);
        if (!e()) {
            boolean zF = f();
            if (y.b.f4261a.contains(bVar.f())) {
                return ((zF && iK == 4) || zD) ? bVar.n() : bVar.b();
            }
            return zF ? bVar.n() : bVar.b();
        }
        boolean zF2 = f();
        boolean zEquals = z.p(context).q().equals("MGAME");
        if (o.d.g(context).l().contains(bVar.f())) {
            return ((zF2 && iK > 1 && iK < 5) || zEquals || zD) ? bVar.n() : bVar.b();
        }
        return 0;
    }

    public static boolean d(Context context, b bVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("config_super_resolution_");
        sb.append(bVar.f());
        return x.c(context, sb.toString(), 0) == 2;
    }

    public static boolean e() {
        return f.b("vendor.gpp.create_frc_extension", "0").equals("1");
    }

    public static boolean f() {
        return Utils.h().equals("WQHD");
    }
}
