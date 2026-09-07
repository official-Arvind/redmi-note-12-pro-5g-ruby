package com.xiaomi.joyose.utils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p {
    public static Map<String, String> a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next) + "");
            }
            return map;
        } catch (JSONException e2) {
            v0.b.c("JSONUtils", "jsonToMap error : " + e2.getMessage());
            e2.printStackTrace();
            return null;
        }
    }
}
