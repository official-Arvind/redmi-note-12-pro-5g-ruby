package j;

import android.content.Context;
import android.text.TextUtils;
import c0.b0;
import com.xiaomi.joyose.smartop.gamebooster.control.SRGameStateController.SRGameStateClient;
import com.xiaomi.joyose.smartop.gamebooster.control.f;
import com.xiaomi.joyose.smartop.gamebooster.control.g;
import com.xiaomi.joyose.utils.x;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile e f3034h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3036b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f3040f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, a> f3037c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, k.a> f3038d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Boolean> f3039e = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3041g = false;

    private e(Context context) {
        this.f3035a = context;
        this.f3036b = b0.r2(context);
    }

    private void A(String str, String str2) {
        this.f3037c.computeIfAbsent(str, new Function() { // from class: j.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return e.u((String) obj);
            }
        }).g(str2);
    }

    private a f(String str) {
        if (TextUtils.isEmpty(str) || this.f3037c.isEmpty()) {
            return null;
        }
        a aVar = this.f3037c.get(str);
        if (aVar == null && (aVar = this.f3037c.get("OTHER")) != null) {
            if (!v.d.u(this.f3035a).p(str)) {
                return null;
            }
            this.f3037c.put(str, aVar);
        }
        return aVar;
    }

    public static e j(Context context) {
        if (f3034h == null) {
            synchronized (e.class) {
                if (f3034h == null) {
                    f3034h = new e(context);
                }
            }
        }
        return f3034h;
    }

    private boolean s(String str, String str2) {
        List<o.b> listD2 = this.f3036b.d2();
        if (listD2 == null) {
            return false;
        }
        for (o.b bVar : listD2) {
            if (bVar.e().contains(str) || bVar.e().contains("OTHER")) {
                return bVar.i().contains(str2);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a t(String str) {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a u(String str) {
        return new a();
    }

    private void z(String str, String str2) {
        this.f3037c.computeIfAbsent(str, new Function() { // from class: j.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return e.t((String) obj);
            }
        }).f(str2);
    }

    public boolean c(int i2, String str) {
        if (i2 == 1) {
            g.J(this.f3035a).y(1004, str);
            return false;
        }
        if (!y.d.f(this.f3035a) || !str.equals(f.v(this.f3035a).q())) {
            return false;
        }
        g.J(this.f3035a).y(1004, str);
        return true;
    }

    public void d(PrintWriter printWriter) {
        if (v0.b.e()) {
            for (Map.Entry<String, a> entry : this.f3037c.entrySet()) {
                printWriter.println(entry.getKey() + " " + entry.getValue().toString());
            }
        }
        printWriter.print(this.f3037c.size() + " ");
    }

    public a e(String str) {
        a aVarF = this.f3040f;
        if (aVarF == null) {
            aVarF = f(str);
        }
        if (aVarF == null) {
            v0.b.a("CustomizeUtil", str + " is not be supported enhance");
        }
        return aVarF;
    }

    public k.a g(String str, int i2) {
        String str2;
        if (i2 == 1) {
            str2 = "PQ_FIRST";
        } else {
            if (i2 != 2) {
                v0.b.a("CustomizeUtil", "error mode");
                return null;
            }
            str2 = "FPS_FIRST";
        }
        for (o.b bVar : this.f3036b.d2()) {
            if (bVar.e().contains(str) || bVar.e().contains("OTHER")) {
                if (!bVar.i().contains(str2)) {
                    v0.b.a("CustomizeUtil", "packageName no feature strategy: " + i2);
                    return null;
                }
                String strH = bVar.h(str2);
                if (!strH.contains("-")) {
                    k.a orDefault = this.f3038d.getOrDefault(strH, null);
                    if (orDefault != null) {
                        v0.b.a("CustomizeUtil", "getEnhanceStrategyByPolicy use finalStrategy: " + strH + " " + orDefault.a());
                    }
                    return orDefault;
                }
                HashMap map = new HashMap();
                for (String str3 : strH.split("-")) {
                    String strTrim = str3.trim();
                    if (this.f3038d.containsKey(strTrim)) {
                        v0.b.a("CustomizeUtil", "getEnhanceStrategyByPolicy use FreeEnhanceStrategy: part " + strTrim);
                        map.put(strTrim, this.f3038d.get(strTrim));
                    }
                }
                k.f.l(this.f3035a).o(map);
                return k.f.l(this.f3035a);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public k.a h(String str, int i2) {
        String str2;
        String strH;
        if (i2 == 0) {
            return null;
        }
        List<o.b> listD2 = this.f3036b.d2();
        int iK = o.d.g(this.f3035a).k();
        for (o.b bVar : listD2) {
            if (bVar.e().contains(str) || bVar.e().contains("OTHER")) {
                List<String> listI = bVar.i();
                if (i2 == 1) {
                    str2 = "FI";
                } else if (i2 != 2) {
                    str2 = i2 != 4 ? null : "FISR";
                } else {
                    str2 = "SR";
                }
                if (iK != -1) {
                    if (listI.contains("RE#" + str2)) {
                        strH = bVar.h("RE#" + str2);
                    } else if (listI.contains(str2)) {
                        strH = bVar.h(str2);
                    } else {
                        strH = null;
                    }
                } else if (listI.contains(str2)) {
                    strH = bVar.h(str2);
                } else {
                    strH = null;
                }
                if (strH == null) {
                    return null;
                }
                if (!strH.contains("-")) {
                    k.a orDefault = this.f3038d.getOrDefault(strH, null);
                    StringBuilder sb = new StringBuilder();
                    sb.append("getEnhanceStrategyByStatus use finalStrategy: ");
                    sb.append(strH);
                    sb.append(" ");
                    sb.append(orDefault == null);
                    v0.b.a("CustomizeUtil", sb.toString());
                    return orDefault;
                }
                HashMap map = new HashMap();
                for (String str3 : strH.split("-")) {
                    String strTrim = str3.trim();
                    if (this.f3038d.containsKey(strTrim)) {
                        v0.b.a("CustomizeUtil", "getEnhanceStrategyByStatus use FreeEnhanceStrategy: part " + strTrim);
                        map.put(strTrim, this.f3038d.get(strTrim));
                    }
                }
                k.f.l(this.f3035a).o(map);
                return k.f.l(this.f3035a);
            }
        }
        return null;
    }

    public int i(Context context) {
        int iK = o.d.g(context).k();
        if (iK == -1) {
            return 0;
        }
        return iK;
    }

    public int k(String str) {
        if (SRGameStateClient.f1217f.contains(str) || y.b.f4261a.contains(str)) {
            return Integer.parseInt(x.h(this.f3035a, "G_RenderResolution", "-1"));
        }
        return x.c(this.f3035a, "RAW_PICTURE_QUALITY_" + str, -1);
    }

    public void l() {
        this.f3038d.put("DMI", k.b.l(this.f3035a));
        this.f3038d.put("DPQ", k.c.k(this.f3035a));
        this.f3038d.put("MISR", k.g.k(this.f3035a));
    }

    public boolean m(String str) {
        boolean zS = s(str, "FI");
        v0.b.a("CustomizeUtil", str + " SupportFI ? " + zS);
        return zS;
    }

    public boolean n(String str) {
        boolean zS = s(str, "SR");
        v0.b.a("CustomizeUtil", str + " SupportSR ? " + zS);
        return zS;
    }

    public boolean o(String str) {
        boolean z2 = s(str, "FI") && s(str, "SR") && !s(str, "FISR");
        v0.b.a("CustomizeUtil", str + " isFISRExclusion ? " + z2);
        return z2;
    }

    public boolean p() {
        return this.f3041g;
    }

    public boolean q(String str) {
        return m(str) || n(str);
    }

    public boolean r(String str) {
        if (this.f3039e.containsKey(str)) {
            return Boolean.TRUE.equals(this.f3039e.get(str));
        }
        boolean z2 = s(str, "FPS_FIRST") && s(str, "PQ_FIRST");
        this.f3039e.put(str, Boolean.valueOf(z2));
        return z2;
    }

    public void v() {
        if (this.f3040f == null) {
            this.f3040f = f(f.v(this.f3035a).q());
        }
        this.f3037c.clear();
        this.f3039e.clear();
    }

    public void w(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String str;
        boolean z2;
        a aVar;
        if (jSONObject.has("customize_game_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("customize_game_params")) != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("dp_fi_config");
            String str2 = null;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                str = null;
                z2 = false;
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArrSplit = jSONArrayOptJSONArray.optString(i2).split("_");
                    if (strArrSplit.length == 2) {
                        z(strArrSplit[0], strArrSplit[1]);
                        if ("OTHER".equals(strArrSplit[0])) {
                            str = strArrSplit[1];
                            z2 = true;
                        }
                    }
                }
            } else {
                str = null;
                z2 = false;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("dp_sr_config");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    String[] strArrSplit2 = jSONArrayOptJSONArray2.optString(i3).split("_");
                    if (strArrSplit2.length == 2) {
                        A(strArrSplit2[0], strArrSplit2[1]);
                        if ("OTHER".equals(strArrSplit2[0])) {
                            str2 = strArrSplit2[1];
                            z2 = true;
                        }
                    }
                }
            }
            this.f3041g = z2;
            if (!z2 || (aVar = this.f3037c.get("OTHER")) == null) {
                return;
            }
            boolean zD = aVar.d(1);
            boolean zD2 = aVar.d(2);
            for (Map.Entry<String, a> entry : this.f3037c.entrySet()) {
                if (!entry.getKey().equals("OTHER")) {
                    if (!entry.getValue().d(1) && zD) {
                        z(entry.getKey(), str);
                    }
                    if (!entry.getValue().d(2) && zD2) {
                        A(entry.getKey(), str2);
                    }
                }
            }
        }
    }

    public void x() {
        this.f3040f = null;
    }

    public void y(int i2, int i3, int i4) {
        com.xiaomi.joyose.enhance.c.e().h(i2, i3, i4);
    }
}
