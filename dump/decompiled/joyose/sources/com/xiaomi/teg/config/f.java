package com.xiaomi.teg.config;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2819a = "cloud/app/getData";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2820b = "cloud/app/uploadData";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f2821c = "http://staging.mcc.inf.miui.com/";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f2822d = "https://mcc.inf.miui.com/";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2823e = "https://mcc.intl.inf.miui.com/";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f2824f = "https://mcc.india.inf.miui.com/";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f2825g = "https://mcc.russia.inf.miui.com/";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2826h = "IN";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f2827i = "RU";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f2828j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f2829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f2830l;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2831a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2832b = false;
    }

    public static a a() {
        long jE = com.xiaomi.teg.config.c.f.e();
        com.xiaomi.teg.config.c.e.c("update with local version " + jE);
        a aVar = new a();
        try {
            String strB = com.xiaomi.teg.config.c.c.b(b(), a(jE));
            if (strB == null) {
                return aVar;
            }
            com.xiaomi.teg.config.c.e.c(strB);
            JSONObject jSONObject = new JSONObject(strB);
            int i2 = jSONObject.getInt("code");
            if (i2 != 200) {
                com.xiaomi.teg.config.c.e.e("update failed, error code " + i2);
                return aVar;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (jSONObject2 != null) {
                long j2 = jSONObject2.getLong("maxVersion");
                if (jE == j2) {
                    com.xiaomi.teg.config.c.e.c("data is up to date");
                    aVar.f2831a = true;
                    return aVar;
                }
                ArrayList<com.xiaomi.teg.config.b.b> arrayList = new ArrayList<>();
                ArrayList<com.xiaomi.teg.config.b.b> arrayList2 = new ArrayList<>();
                JSONArray jSONArray = jSONObject2.getJSONArray(com.xiaomi.teg.config.b.c.f2761b);
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject3 = (JSONObject) jSONArray.get(i3);
                    int i4 = jSONObject3.getInt("status");
                    long j3 = jSONObject3.getLong("ruleId");
                    long j4 = jSONObject3.getLong("version");
                    String string = jSONObject3.getString("moduleKey");
                    if (i4 == 0) {
                        arrayList.add(new com.xiaomi.teg.config.b.b(i4, j3, j4, string, null));
                    } else if (i4 == 1) {
                        arrayList2.add(new com.xiaomi.teg.config.b.b(i4, j3, j4, string, jSONObject3.getString("content")));
                    }
                }
                if ((arrayList.size() != 0 || arrayList2.size() != 0) && com.xiaomi.teg.config.b.d.a().a(arrayList, arrayList2)) {
                    com.xiaomi.teg.config.c.f.b(j2);
                    com.xiaomi.teg.config.c.e.c("save max version " + j2);
                    aVar.f2831a = true;
                    aVar.f2832b = true;
                    ArrayList arrayList3 = new ArrayList(arrayList2);
                    arrayList3.addAll(arrayList);
                    a((ArrayList<com.xiaomi.teg.config.b.b>) arrayList3);
                }
            }
            return aVar;
        } catch (IOException e2) {
            com.xiaomi.teg.config.c.e.e("update failed with " + e2.getMessage());
        } catch (JSONException e3) {
            com.xiaomi.teg.config.c.e.e("update failed with " + e3.getMessage());
        }
    }

    private static String b() {
        return d() + f2819a;
    }

    private static String c() {
        return d() + f2820b;
    }

    private static String d() {
        boolean zJ = com.xiaomi.teg.config.c.a.g() ? com.xiaomi.teg.config.c.a.j() : com.xiaomi.teg.config.c.f.g();
        if (com.xiaomi.teg.config.c.f.f()) {
            return f2821c;
        }
        return zJ ? e() : f2822d;
    }

    private static String e() {
        String strC = com.xiaomi.teg.config.c.a.c();
        if (TextUtils.equals(strC, f2826h)) {
            return f2824f;
        }
        return TextUtils.equals(strC, "RU") ? f2825g : f2823e;
    }

    private static Map<String, String> f() {
        HashMap map = new HashMap(6);
        Context contextA = g.a();
        String packageName = contextA.getPackageName();
        map.put("packageName", packageName);
        String strB = g.b();
        if (!TextUtils.isEmpty(strB)) {
            map.put("channel", strB);
        }
        if (!f2828j) {
            f2828j = true;
            try {
                PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(packageName, 0);
                f2829k = packageInfo.versionCode;
                f2830l = packageInfo.versionName;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        map.put("appVersion", String.valueOf(f2829k));
        if (!TextUtils.isEmpty(f2830l)) {
            map.put("versionName", f2830l);
        }
        String strG = g();
        if (!TextUtils.isEmpty(strG)) {
            map.put("deviceInfo", strG);
        }
        return map;
    }

    private static String g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ihash", com.xiaomi.teg.config.c.a.l());
            jSONObject.put("uid", com.xiaomi.teg.config.c.a.m());
            jSONObject.put("d", Build.DEVICE);
            jSONObject.put("r", com.xiaomi.teg.config.c.a.c());
            jSONObject.put("l", com.xiaomi.teg.config.c.a.d());
            jSONObject.put("v", com.xiaomi.teg.config.c.a.e());
            if (com.xiaomi.teg.config.c.a.g()) {
                jSONObject.put("bv", com.xiaomi.teg.config.c.a.f());
                jSONObject.put("t", com.xiaomi.teg.config.c.a.h());
            }
            jSONObject.put("av", com.xiaomi.teg.config.c.a.b());
            jSONObject.put("p", com.xiaomi.teg.config.c.a.a());
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    private static Map<String, String> b(ArrayList<com.xiaomi.teg.config.b.b> arrayList) {
        Map<String, String> mapF = f();
        JSONArray jSONArray = new JSONArray();
        for (com.xiaomi.teg.config.b.b bVar : arrayList) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("s", bVar.f2755a);
                jSONObject.put("d", bVar.f2756b);
                jSONObject.put("m", bVar.f2758d);
                jSONObject.put("v", bVar.f2757c);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        mapF.put("ar", jSONArray.toString());
        return mapF;
    }

    private static void a(ArrayList<com.xiaomi.teg.config.b.b> arrayList) {
        try {
            com.xiaomi.teg.config.c.c.b(c(), b(arrayList));
        } catch (IOException e2) {
            com.xiaomi.teg.config.c.e.b("send analytic back to server failed with " + e2.getMessage());
        }
    }

    private static Map<String, String> a(long j2) {
        Map<String, String> mapF = f();
        mapF.put("version", String.valueOf(j2));
        return mapF;
    }
}
