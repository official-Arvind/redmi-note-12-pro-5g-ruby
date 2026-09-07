package com.xiaomi.joyose.cloud.cloudAnalysis;

import android.content.Context;
import c0.b0;
import g.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PowerSaveDynamicFps extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f1014c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f1015b;

    public PowerSaveDynamicFps(Context context) {
        super(context);
        this.f1015b = b0.r2(context);
    }

    @Override // g.b
    public void a(JSONObject jSONObject) {
        try {
            boolean z2 = jSONObject.has("power_save_dynamic_fps_enable") && jSONObject.optBoolean("power_save_dynamic_fps_enable", false);
            f1014c = z2;
            if (z2 && jSONObject.has("power_save_dynamic_fps_config")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("power_save_dynamic_fps_config");
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject2.optString(next, null);
                    if (strOptString != null) {
                        String[] strArrSplit = strOptString.split(",");
                        TreeMap treeMap = new TreeMap();
                        for (String str : strArrSplit) {
                            String[] strArrSplit2 = str.split(":");
                            if (strArrSplit2.length == 2) {
                                treeMap.put(Float.valueOf(Float.parseFloat(strArrSplit2[0])), Integer.valueOf(Integer.parseInt(strArrSplit2[1])));
                            }
                        }
                        map.put(next, treeMap);
                    }
                }
                this.f1015b.E4("power_save_dynamic_fps_config", map);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            v0.b.c("PowerSaveDynamicFps", e2.getMessage());
        }
    }
}
