package m;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.enhance.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.smartop.gamebooster.control.u;
import com.xiaomi.joyose.utils.i;
import com.xiaomi.joyose.utils.q;
import java.util.List;
import l.d;
import miui.util.FeatureParser;
import p0.o;
import p0.t;
import y.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3296d = "SmartPhoneTag_" + a.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f3297e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3299b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3300c;

    private a(Context context) {
        this.f3300c = false;
        this.f3298a = context;
        this.f3300c = "1".equals(y0.f.b("vendor.gpp.create_frc_extension", "0"));
    }

    private boolean j(String[] strArr) {
        return ("0".equals(strArr[0]) || "0".equals(strArr[1]) || y0.f.d("persist.sys.muiltdisplay_type", 0) != 2) ? false : true;
    }

    public static a k(Context context) {
        if (f3297e == null) {
            f3297e = new a(context);
        }
        return f3297e;
    }

    private boolean l(String str, String[] strArr) {
        return ("0".equals(strArr[0]) || "0".equals(strArr[1]) || "com.miHoYo.hkrpg".equals(str) || b.f4261a.contains(str)) ? false : true;
    }

    private boolean m(String str) {
        return d.f() && ("com.miHoYo.hkrpg".equals(str) || (b.f4261a.contains(str) && u.b(this.f3298a).h(str, d.b(this.f3298a, str)) == 5));
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void b(String str) {
        if (this.f3299b == 2) {
            return;
        }
        this.f3299b = 2;
        l.b bVar = b0.r2(this.f3298a).W1().get(str);
        if (bVar == null) {
            return;
        }
        String str2 = f3296d;
        v0.b.a(str2, "Current game: " + str + ", stopping strategy is frameInsert");
        v0.b.f(str2, "Current game: " + str + ", stopping strategy is frameInsert");
        bVar.o(0);
        q.g(this.f3298a, null, -1, 3);
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3298a).o();
        com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3298a).p();
        Context context = this.f3298a;
        i.p(context, str, i.c(str, context));
        g.J(this.f3298a).b0(str);
        if (y.d.f(this.f3298a) && com.xiaomi.joyose.smartop.gamebooster.control.f.v(this.f3298a).q().equals(str)) {
            g.J(this.f3298a).y(1004, str);
        }
        if (this.f3300c) {
            y0.f.e("vendor.gpp.frc.interp.factor", "0");
            y0.f.e("vendor.gpp.frc.upscale.ratio", "0");
        }
        y0.f.e("vendor.gpp.maxw", "");
        y0.f.e("vendor.gpp.maxh", "");
        y0.f.e("vendor.gpp.frc.enable", "0x21");
    }

    @Override // com.xiaomi.joyose.enhance.f
    public void c(String str) {
        String str2;
        String str3 = f3296d;
        v0.b.a(str3, "enhanceWay : " + this.f3299b);
        if (this.f3299b == 1) {
            return;
        }
        l.b bVar = b0.r2(this.f3298a).W1().get(str);
        v0.b.a(str3, "Enhance: frcBean " + bVar);
        if (bVar == null) {
            return;
        }
        int iB = q.b(this.f3298a, str);
        List<Integer> listQ1 = b0.r2(this.f3298a).Q1(str);
        int iA = d.a(this.f3298a, bVar);
        if (listQ1 != null && !listQ1.contains(Integer.valueOf(iB))) {
            v0.b.a(str3, str + " use V2 targetfps logic， target fps does meet");
            v0.b.f(str3, str + " use V2 targetfps logic， target fps does meet");
            this.f3299b = 2;
            bVar.o(0);
            return;
        }
        if (listQ1 == null && iB < iA) {
            v0.b.a(str3, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + iA + ", target fps:" + iB);
            v0.b.f(str3, "Current game： " + str + ", target fps is lower than what needs to dynamic fps. dynamicFps: " + iA + ", target fps:" + iB);
            this.f3299b = 2;
            bVar.o(0);
            return;
        }
        int i2 = Settings.Secure.getInt(this.f3298a.getContentResolver(), "user_refresh_rate", 120);
        int iC = d.c(this.f3298a, bVar);
        if (i2 < iC) {
            v0.b.a(str3, "Current game: " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + iC);
            v0.b.f(str3, "Current game: " + str + ", userRefreshRate is too low: " + i2 + ",target refresh rate is: " + iC);
            this.f3299b = 2;
            bVar.o(0);
            return;
        }
        v0.b.a(str3, "Current game: " + str + ", running strategy is frameInsert");
        v0.b.f(str3, "Current game: " + str + ", running strategy is frameInsert");
        this.f3299b = 1;
        if (!"game_enhance_fisr".equals(FeatureParser.getString("game_enhance_feature_name"))) {
            bVar.o(1);
        }
        t.k(this.f3298a).u(str);
        o.i(this.f3298a).m(str);
        q.e();
        q.g(this.f3298a, str, iA, 2);
        int iF = o.d.g(this.f3298a).f(bVar);
        if (this.f3300c) {
            iC = iF;
        }
        i.p(this.f3298a, str, iC);
        g.J(this.f3298a).b0(str);
        g.J(this.f3298a).y(1004, str);
        String[] strArrSplit = bVar.g().split("x");
        String str4 = "";
        if (strArrSplit.length == 2 && (m(str) || l(str, strArrSplit) || j(strArrSplit))) {
            v0.b.a(str3, "change scale size");
            str4 = strArrSplit[0];
            str2 = strArrSplit[1];
        } else {
            str2 = "";
        }
        String strC = bVar.c() == null ? "1" : bVar.c();
        v0.b.a(str3, "set scale: " + str4 + "x" + str2 + ", factor: " + strC);
        v0.b.f(str3, "set scale: " + str4 + "x" + str2 + ", factor: " + strC);
        int iK = o.d.g(this.f3298a).k();
        if (bVar.l() != null && iK == -1 && (bVar.h() == 4 || bVar.h() == 2)) {
            v0.b.d(str3, "set ratio: " + bVar.l());
            y0.f.e("vendor.gpp.frc.upscale.ratio", bVar.l());
        }
        if (this.f3300c) {
            y0.f.e("vendor.gpp.frc.interp.factor", strC);
        }
        y0.f.e("vendor.gpp.maxw", str4);
        y0.f.e("vendor.gpp.maxh", str2);
        y0.f.e("vendor.gpp.frc.enable", "0x22");
    }
}
