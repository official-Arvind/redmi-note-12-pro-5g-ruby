package com.xiaomi.joyose.cloud.cloudAnalysis;

import android.content.Context;
import c0.b0;
import c0.z;
import g.b;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SmallWindowParamParse extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f1020c = "SmartPhoneTag_" + SmallWindowParamParse.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f1021b;

    public SmallWindowParamParse(Context context) {
        super(context);
        this.f1021b = b0.r2(context);
    }

    @Override // g.b
    public void a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (jSONObject.has("multi_windows_group_mapping_config") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("multi_windows_group_mapping_config")) != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    String strOptString = jSONObject2.optString("action_name");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("package_list");
                    if (jSONArrayOptJSONArray2 != null) {
                        HashSet hashSet = new HashSet();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            hashSet.add(jSONArrayOptJSONArray2.getString(i3));
                        }
                        this.f1021b.Q(strOptString, hashSet);
                    }
                    if (!strOptString.isEmpty()) {
                        int iO = z.O("leave");
                        z.y(strOptString, iO);
                        v0.b.a(f1020c, "register actionKey : " + strOptString + " index: " + iO);
                    }
                }
            }
            if (jSONObject.has("multi_windows_v2")) {
                this.f1021b.r5(jSONObject.optBoolean("multi_windows_v2", false));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            v0.b.c(f1020c, "analysisParams error: " + e2.toString());
        }
    }
}
