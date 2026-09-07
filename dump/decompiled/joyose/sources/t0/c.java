package t0;

import com.xiaomi.joyose.utils.j;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import y0.f;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, b> f4137a = new HashMap();

    c() {
        if (v0.b.e() && f.c("persist.sys.smartop.xlntfps.debug", false).booleanValue()) {
            v0.b.a("SmartPhoneTag_ExcellentFpsDebug", "check debug path...");
            if (new File("/data/system/mcd/xlntfps").exists()) {
                b();
            } else {
                v0.b.a("SmartPhoneTag_ExcellentFpsDebug", "debug file isn't exist.");
            }
        }
    }

    private void b() {
        v0.b.a("SmartPhoneTag_ExcellentFpsDebug", "parse debug configs...");
        try {
            JSONArray jSONArray = new JSONArray(j.h("/data/system/mcd/xlntfps"));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                b bVar = new b(jSONArray.optJSONObject(i2));
                if (bVar.g()) {
                    this.f4137a.put(bVar.d(), bVar);
                }
            }
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_ExcellentFpsDebug", e2.toString());
        }
    }

    b a(String str) {
        Map<String, b> map = this.f4137a;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return this.f4137a.get(str);
    }
}
