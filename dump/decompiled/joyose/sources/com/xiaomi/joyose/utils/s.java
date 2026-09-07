package com.xiaomi.joyose.utils;

import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class s {
    public static String a(Context context, String str, int i2) {
        if (!c0.b0.r2(context).y2()) {
            v0.b.a("SmartPhoneTag_MiVKUtil", "cloud control disable MiVK");
            return null;
        }
        Map<String, o0.f> mapX2 = c0.b0.r2(context).x2();
        Iterator<String> it = mapX2.keySet().iterator();
        while (it.hasNext()) {
            o0.f fVar = mapX2.get(it.next());
            if (fVar != null && fVar.f().contains(str)) {
                fVar.p();
                fVar.z();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("configs", fVar.f3518s);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                v0.b.a("SmartPhoneTag_MiVKUtil", "querySettingsByAppName: " + jSONObject.toString());
                return jSONObject.toString();
            }
        }
        return null;
    }

    public static void b(Context context, boolean z2, JSONArray jSONArray, c0.b0 b0Var) {
        v0.b.a("SmartPhoneTag_MiVKUtil", "updateMiVKSettings, enable: " + z2 + ", mivkSettings: " + jSONArray);
        b0Var.P0();
        p0.l.g(context).f();
        if (!z2) {
            b0Var.P0();
            v0.b.d("SmartPhoneTag_MiVKUtil", "mivk-1.0 disable");
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                String string = jSONObject.getString("app");
                JSONArray jSONArray2 = jSONObject.getJSONArray("app_cmdlines");
                String[] strArr = new String[jSONArray2.length()];
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    String strTrim = ((String) jSONArray2.get(i3)).trim();
                    v0.b.a("SmartPhoneTag_MiVKUtil", "app_cmdline: " + strTrim);
                    strArr[i3] = strTrim;
                }
                List<String> listAsList = Arrays.asList(strArr);
                p0.l.g(context).m(listAsList);
                try {
                    o0.f fVar = new o0.f(listAsList, context);
                    fVar.u();
                    if (jSONObject.has("xrender_config")) {
                        fVar.y(jSONObject.getJSONObject("xrender_config"));
                        p0.s.w(context).d0();
                    }
                    if (jSONObject.has("vrs")) {
                        fVar.x(jSONObject.getJSONObject("vrs"));
                    }
                    if (jSONObject.has("alr")) {
                        fVar.v(jSONObject.getJSONObject("alr"));
                    }
                    if (jSONObject.has("misr")) {
                        fVar.w(jSONObject.getJSONObject("misr"));
                    }
                    try {
                        b0Var.C4(string, fVar);
                    } catch (JSONException e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                } catch (JSONException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (JSONException e4) {
                e = e4;
            }
        }
    }
}
