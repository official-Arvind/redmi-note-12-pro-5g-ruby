package g0;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2984c = "SmartPhoneTag_" + c.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<a, String> f2986b = new LinkedHashMap();

    public c(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.size() == 1) {
            this.f2985a = list.get(0);
            return;
        }
        this.f2985a = list.get(0);
        for (int i2 = 1; i2 < list.size(); i2++) {
            String[] strArrSplit = list.get(i2).split("=>");
            if (strArrSplit.length != 2) {
                v0.b.c(f2984c, "fstb cmd format error");
                return;
            }
            this.f2986b.put(new a(strArrSplit[0]), strArrSplit[1]);
        }
    }

    public Map<a, String> a() {
        return this.f2986b;
    }

    public String b() {
        return this.f2985a;
    }

    public String toString() {
        return "FstbRule{mDefaultCmd='" + this.f2985a + "', mCmdList=" + this.f2986b + '}';
    }
}
