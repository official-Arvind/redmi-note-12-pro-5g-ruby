package c0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap<Integer, Integer> f205h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, List<a>> f206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, List<a>> f207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<a> f208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<a> f209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<a> f210m;

    public e0(int i2, int i3, String str, int i4, boolean z2, boolean z3, boolean z4, Map<String, List<a>> map, Map<String, List<a>> map2, List<a> list, List<a> list2, List<a> list3) {
        this.f198a = i2;
        this.f199b = i3;
        this.f200c = str;
        this.f201d = i4;
        this.f202e = z2;
        this.f203f = z3;
        this.f204g = z4;
        this.f206i = map;
        this.f207j = map2;
        this.f208k = list;
        this.f209l = list2;
        this.f210m = list3;
    }

    public Map<String, List<a>> a() {
        return this.f206i;
    }

    public Map<String, List<a>> b() {
        return this.f207j;
    }

    public int c() {
        return this.f198a;
    }

    public int d() {
        return this.f199b;
    }

    public int e() {
        return this.f201d;
    }

    public boolean f() {
        return this.f203f;
    }

    public boolean g() {
        return this.f204g;
    }

    public void h(String str) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("#")) == null || strArrSplit.length <= 0) {
            return;
        }
        this.f205h.clear();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split(":");
            if (strArrSplit2 != null && strArrSplit2.length == 2) {
                this.f205h.put(Integer.valueOf(strArrSplit2[0]), Integer.valueOf(strArrSplit2[1]));
            }
        }
    }

    public int i(int i2) {
        Integer num = this.f205h.get(Integer.valueOf(i2));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public String toString() {
        Map<String, List<a>> map = this.f206i;
        String string = map != null ? map.toString() : null;
        Map<String, List<a>> map2 = this.f207j;
        String string2 = map2 != null ? map2.toString() : null;
        List<a> list = this.f208k;
        String string3 = list != null ? list.toString() : null;
        List<a> list2 = this.f209l;
        String string4 = list2 != null ? list2.toString() : null;
        List<a> list3 = this.f210m;
        return "the sceneid = " + this.f198a + " the scene name = " + this.f200c + " timeout = " + this.f201d + " default need = " + this.f202e + " change end = " + this.f203f + " mBoosterCmd is " + string + " mEndCmd is " + string2 + " mThermalHighCmd is " + string3 + " mThermalMiddleCmd is " + string4 + " mThermalNormalCmd is " + (list3 != null ? list3.toString() : null);
    }
}
