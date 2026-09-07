package t0;

import android.content.Context;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.utils.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f4123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static y.c f4124e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f4126b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b0 f4127c;

    private a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f4125a = applicationContext;
        this.f4127c = b0.r2(applicationContext);
        f4124e = f.v(this.f4125a).s();
        c();
    }

    public static a a(Context context) {
        if (f4123d == null) {
            f4123d = new a(context);
        }
        return f4123d;
    }

    private void c() {
        this.f4126b.add("com.tencent.tmgp.sgame");
        this.f4126b.add("com.tencent.tmgp.pubgmhd");
        this.f4126b.add("com.tencent.ig");
        this.f4126b.add("com.miHoYo.GenshinImpact");
        this.f4126b.add("com.miHoYo.Yuanshen");
        this.f4126b.add("com.miHoYo.ys.mi");
        this.f4126b.add("com.miHoYo.ys.bilibili");
    }

    private String d(String str) {
        String strH = x.h(this.f4125a, str, null);
        if (strH != null) {
            return strH;
        }
        return null;
    }

    private void e(String str, StringBuilder sb) {
        x.t(this.f4125a, str, sb.toString());
    }

    public String b(String str) {
        String strD;
        if (str == null || (strD = d(str)) == null) {
            return null;
        }
        return strD;
    }

    public void f(String str, int i2, int i3, StringBuilder sb) {
        if (f4124e.b() / 3600 < 3600000 || i3 <= 45000) {
            return;
        }
        sb.append(i2);
        sb.append("#");
        sb.append(i3);
        sb.append("#");
        e(str, sb);
    }
}
