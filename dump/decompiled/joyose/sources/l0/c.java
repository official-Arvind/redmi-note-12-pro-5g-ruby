package l0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Float, String> f3295a = new TreeMap();

    public static c c(String str) {
        c cVar = new c();
        if (str == null) {
            return cVar;
        }
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 2) {
                try {
                    cVar.f3295a.put(Float.valueOf(Float.parseFloat(strArrSplit[0].trim())), strArrSplit[1].trim());
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return cVar;
    }

    public String a(float f2) {
        Map<Float, String> map = this.f3295a;
        if (map == null) {
            return null;
        }
        float f3 = -1.0f;
        Iterator<Float> it = map.keySet().iterator();
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            if (f2 < fFloatValue) {
                break;
            }
            f3 = fFloatValue;
        }
        return this.f3295a.getOrDefault(Float.valueOf(f3), "");
    }

    public boolean b() {
        return this.f3295a.isEmpty();
    }

    public String toString() {
        return "DynamicResolutionTempConfig{mConfig=" + this.f3295a + '}';
    }
}
