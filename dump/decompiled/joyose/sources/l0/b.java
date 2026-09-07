package l0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f3294a = new HashMap();

    public static b c(String str) {
        b bVar = new b();
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 2) {
                try {
                    bVar.f3294a.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return bVar;
    }

    public String a(String str) {
        Map<String, String> map = this.f3294a;
        if (map == null) {
            return null;
        }
        String str2 = map.get(str);
        return str2 == null ? this.f3294a.get("default") : str2;
    }

    public boolean b() {
        return this.f3294a.isEmpty();
    }

    public String toString() {
        return "DynamicResolutionSceneConfig{mConfig=" + this.f3294a + '}';
    }
}
