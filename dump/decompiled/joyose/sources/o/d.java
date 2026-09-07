package o;

import android.content.Context;
import android.provider.Settings;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.u;
import com.xiaomi.joyose.utils.q;
import com.xiaomi.joyose.utils.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import miui.process.ForegroundInfo;
import s.k;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static d f3445k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0 f3449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<b> f3450d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f3453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3454h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f3444j = "Enhance_" + d.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Map<String, com.xiaomi.joyose.enhance.f> f3446l = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3447a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3451e = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3455i = true;

    private d(Context context) {
        this.f3448b = context;
        b0 b0VarR2 = b0.r2(context);
        this.f3449c = b0VarR2;
        this.f3450d = b0VarR2.d2();
    }

    public static d g(Context context) {
        if (f3445k == null) {
            synchronized (d.class) {
                if (f3445k == null) {
                    f3445k = new d(context);
                }
            }
        }
        return f3445k;
    }

    public List<Integer> a(String str, int i2) {
        if (this.f3450d == null) {
            this.f3450d = this.f3449c.d2();
        }
        String strE = e(i2);
        for (b bVar : this.f3450d) {
            if (bVar.e().contains(str)) {
                return bVar.d(strE);
            }
        }
        return null;
    }

    public com.xiaomi.joyose.enhance.f b(String str, int i2) {
        String str2;
        if (i2 == 1) {
            str2 = "PQ_FIRST";
        } else {
            if (i2 != 2) {
                v0.b.a(f3444j, "error mode");
                return null;
            }
            str2 = "FPS_FIRST";
        }
        List<b> listD2 = this.f3449c.d2();
        this.f3450d = listD2;
        for (b bVar : listD2) {
            if (bVar.e().contains(str) || bVar.e().contains("OTHER")) {
                if (!bVar.i().contains(str2)) {
                    v0.b.a(f3444j, "packageName no feature strategy: " + i2);
                    return null;
                }
                String strH = bVar.h(str2);
                if (!strH.contains("-")) {
                    com.xiaomi.joyose.enhance.f orDefault = f3446l.getOrDefault(strH, null);
                    String str3 = f3444j;
                    StringBuilder sb = new StringBuilder();
                    sb.append("getEnhanceStrategyByPolicy use finalStrategy: ");
                    sb.append(strH);
                    sb.append(" ");
                    sb.append(orDefault == null);
                    v0.b.a(str3, sb.toString());
                    if (orDefault instanceof s.h) {
                        v0.b.a(str3, "getEnhanceStrategyByPolicy : " + ((s.h) orDefault).a());
                    }
                    return orDefault;
                }
                HashMap map = new HashMap();
                for (String str4 : strH.split("-")) {
                    String strTrim = str4.trim();
                    Map<String, com.xiaomi.joyose.enhance.f> map2 = f3446l;
                    if (map2.containsKey(strTrim)) {
                        v0.b.a(f3444j, "getEnhanceStrategyByPolicy use FreeEnhanceStrategy: part " + strTrim);
                        map.put(strTrim, map2.get(strTrim));
                    }
                }
                p.e.l(this.f3448b).p(map);
                return p.e.l(this.f3448b);
            }
        }
        return null;
    }

    public int c(String str) {
        int i2 = 60;
        if (this.f3450d == null) {
            return 60;
        }
        String strQ = z.p(this.f3448b).q();
        try {
            for (b bVar : this.f3450d) {
                if (bVar.e().contains(str)) {
                    i2 = Integer.parseInt(bVar.j(str, strQ));
                }
            }
        } catch (Exception e2) {
            v0.b.c(f3444j, "getSupportMaxFps fail");
            e2.printStackTrace();
        }
        return i2;
    }

    public String d(String str) {
        List<b> list = this.f3450d;
        if (list == null) {
            return null;
        }
        try {
            for (b bVar : list) {
                if (bVar.e().contains(str)) {
                    return bVar.h("RE");
                }
            }
        } catch (Exception e2) {
            v0.b.c(f3444j, "getFIStrategyWithRE fail");
            e2.printStackTrace();
        }
        return null;
    }

    public String e(int i2) {
        if (i2 == 1) {
            return "FI";
        }
        if (i2 != 2) {
            return i2 != 4 ? "NA" : "FISR";
        }
        return "SR";
    }

    public int f(l.b bVar) {
        String strF = bVar.f();
        if (strF == null) {
            return 60;
        }
        return com.xiaomi.joyose.utils.i.b(Math.min(q.b(this.f3448b, strF) * 2, l.d.c(this.f3448b, bVar)), this.f3449c.C3());
    }

    public com.xiaomi.joyose.enhance.f h(String str, int i2) {
        if (this.f3450d == null) {
            this.f3450d = this.f3449c.d2();
        }
        l.b bVar = this.f3449c.W1().get(str);
        com.xiaomi.joyose.enhance.f fVarK = null;
        for (b bVar2 : this.f3450d) {
            if (bVar2.e().contains(str)) {
                List<String> listI = bVar2.i();
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 4 && listI.contains("FISR")) {
                            String strH = bVar2.h("FISR");
                            if (strH.equals("FRC")) {
                                if (bVar != null) {
                                    bVar.o(4);
                                }
                                fVarK = m.a.k(this.f3448b);
                            } else if (strH.equals("FSR3")) {
                                fVarK = f3446l.getOrDefault("FSR3", null);
                            } else if (strH.contains("-")) {
                                HashMap map = new HashMap();
                                for (String str2 : strH.split("-")) {
                                    String strTrim = str2.trim();
                                    map.put(strTrim, f3446l.getOrDefault(strTrim, null));
                                }
                                p.e.l(this.f3448b).p(map);
                                fVarK = p.e.l(this.f3448b);
                            }
                        }
                    } else if (listI.contains("SR")) {
                        String strH2 = bVar2.h("SR");
                        Map<String, com.xiaomi.joyose.enhance.f> map2 = f3446l;
                        if (map2.containsKey(strH2)) {
                            if (strH2.equals("FRC") && bVar != null) {
                                bVar.o(2);
                            }
                            fVarK = map2.getOrDefault(strH2, null);
                        }
                    }
                } else if (listI.contains("FI")) {
                    fVarK = this.f3451e == -1 ? f3446l.getOrDefault(bVar2.h("FI"), null) : f3446l.getOrDefault(bVar2.h("RE"), null);
                }
            }
        }
        return fVarK;
    }

    public int i(String str) {
        if (str == null) {
            return 60;
        }
        String strQ = z.p(this.f3448b).q();
        int iC = c(str);
        boolean zR = r();
        int iB = q.b(this.f3448b, str);
        int i2 = zR ? iB * 2 : iB;
        int iMin = Math.min(i2, iC);
        this.f3447a = iMin;
        int iB2 = com.xiaomi.joyose.utils.i.b(iMin, this.f3449c.C3());
        v0.b.a(f3444j, "getBastRefreshRate, gameMode: " + strQ + ", targetFps: " + iB + ", fiFps: " + i2 + ", supportMaxFps: " + iC + ", bestRefreshRate: " + iB2);
        return iB2;
    }

    public int j() {
        return this.f3447a;
    }

    public int k() {
        return this.f3451e;
    }

    public List<String> l() {
        ArrayList arrayList = new ArrayList();
        List<b> list = this.f3450d;
        if (list == null) {
            return arrayList;
        }
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().e());
        }
        return arrayList;
    }

    public int m() {
        int i2 = Settings.Secure.getInt(this.f3448b.getContentResolver(), "user_refresh_rate", 120);
        v0.b.a(f3444j, "getUserRefreshRate: " + i2);
        return i2;
    }

    public void n() {
        Map<String, com.xiaomi.joyose.enhance.f> map = f3446l;
        map.put("AFME", p.a.j(this.f3448b));
        map.put("FRC", m.a.k(this.f3448b));
        map.put("FSR", p.f.j(this.f3448b));
        map.put("XAISR", p.g.j(this.f3448b));
        map.put("XFI", p.h.j(this.f3448b));
        map.put("FSR3", p.b.j(this.f3448b));
    }

    public void o() {
        Map<String, com.xiaomi.joyose.enhance.f> map = f3446l;
        map.put("NT#FI", s.f.n(this.f3448b));
        map.put("NT#SR", k.l(this.f3448b));
        map.put("NT#FISR", s.c.n(this.f3448b));
    }

    public boolean p() {
        return this.f3454h;
    }

    public boolean q(String str) {
        com.xiaomi.joyose.enhance.f fVarH = h(str, e.b(this.f3448b).c(str));
        if (fVarH == null) {
            return false;
        }
        return (fVarH instanceof p.a) || (fVarH instanceof p.h) || (fVarH instanceof p.b);
    }

    public boolean r() {
        return p.a.j(this.f3448b).k() || p.h.j(this.f3448b).k() || p.b.j(this.f3448b).k();
    }

    public boolean s() {
        Iterator<n0.q> it = this.f3449c.u2().values().iterator();
        while (it.hasNext()) {
            if (it.next().Z()) {
                return true;
            }
        }
        return false;
    }

    public boolean t(String str) {
        if (this.f3450d.isEmpty()) {
            this.f3450d = this.f3449c.d2();
        }
        for (b bVar : this.f3450d) {
            if (bVar.e().contains(str)) {
                return bVar.l();
            }
        }
        return false;
    }

    public boolean u(String str) {
        return y.b.f4261a.contains(str);
    }

    public boolean v(String str) {
        try {
            if (p() && this.f3455i) {
                Thread.sleep(2500L);
                this.f3455i = false;
            }
        } catch (InterruptedException unused) {
            v0.b.c(f3444j, "sleep error");
        }
        return com.xiaomi.joyose.smartop.gamebooster.scenerecognize.g.a(this.f3448b).b(str);
    }

    public void w(ForegroundInfo foregroundInfo) {
        this.f3454h = foregroundInfo.isColdStart();
        this.f3452f = foregroundInfo.mForegroundPackageName;
        this.f3453g = foregroundInfo.mLastForegroundPackageName;
        if (l().contains(this.f3452f)) {
            this.f3451e = u.b(this.f3448b).g(this.f3452f, q.i.f(this.f3448b, this.f3452f), this.f3454h);
            if (this.f3454h) {
                this.f3455i = true;
            }
            v0.b.a(f3444j, "isCloudStart: " + this.f3454h + " , update reMode: " + this.f3451e);
        }
    }

    public void x(l.b bVar) {
        int iM = m();
        int iC = l.d.c(this.f3448b, bVar);
        String strF = bVar.f();
        if (iM <= iC) {
            v0.b.a(f3444j, "game: " + strF + ", userRefreshRate is too low: " + iM + ",target refresh rate is: " + iC);
            return;
        }
        int iA = l.d.a(this.f3448b, bVar);
        int iB = q.b(this.f3448b, strF);
        int iF = f(bVar);
        q.e();
        q.g(this.f3448b, strF, iA, 2);
        com.xiaomi.joyose.utils.i.p(this.f3448b, strF, iF);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3448b).b0(strF);
        com.xiaomi.joyose.smartop.gamebooster.control.g.J(this.f3448b).y(10001, strF);
        v0.b.a(f3444j, "updateFrcOptimizationStrategy, pkgName: " + strF + ", FITargetFps: " + iC + ", dynamicFps: " + iA + ", realTargetFps: " + iB + ", frcBastRefreshRate: " + iF);
    }

    public void y(String str) {
        int i2 = i(str);
        com.xiaomi.joyose.utils.i.p(this.f3448b, str, i2);
        String strQ = z.p(this.f3448b).q();
        int iB = q.b(this.f3448b, str);
        String str2 = f3444j;
        v0.b.d(str2, "refreshRate update, pkgName: " + str + ", gameMode: " + strQ + ", targetFps: " + iB + ", bestRefreshRate: " + i2);
        v0.b.f(str2, " config update, pkgName: " + str + ", gameMode: " + strQ + ", targetFps: " + iB + ", bestRefreshRate: " + i2);
    }
}
