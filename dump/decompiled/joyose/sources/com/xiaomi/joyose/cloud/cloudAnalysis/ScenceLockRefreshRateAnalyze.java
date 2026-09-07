package com.xiaomi.joyose.cloud.cloudAnalysis;

import android.content.Context;
import c0.b0;
import g.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ScenceLockRefreshRateAnalyze extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f1016b;

    public ScenceLockRefreshRateAnalyze(Context context) {
        super(context);
        this.f1016b = b0.r2(context);
    }

    @Override // g.b
    public void a(JSONObject jSONObject) {
        try {
            if (jSONObject.has("low_display_refresh_rate_scenes_by_single_game")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("low_display_refresh_rate_scenes_by_single_game");
                Iterator<String> itKeys = jSONObject2.keys();
                HashMap map = new HashMap();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = jSONObject2.getJSONArray(next);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(Integer.valueOf(jSONArray.getInt(i2)));
                    }
                    map.put(next, arrayList);
                }
                this.f1016b.E4("low_display_refresh_rate_scenes_by_single_game", map);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            v0.b.c("ScenceLockRefreshRateAnalyze", e2.getMessage());
        }
    }
}
