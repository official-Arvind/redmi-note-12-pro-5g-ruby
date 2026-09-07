package com.xiaomi.joyose.predownload;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import c0.b0;
import com.google.gson.Gson;
import com.ot.pubsub.util.v;
import com.xiaomi.joyose.cloud.LocalCtrlActivity;
import com.xiaomi.joyose.utils.x;
import com.xiaomi.joyose.utils.y;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f1146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f1147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<String> f1148c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f1149d = null;

    static class a extends ContentObserver {
        public a(Context context) {
            super(new Handler());
            c.f1146a = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z2) {
            super.onChange(z2);
            int iA = y.a(c.f1146a, "predownload_cloud_enable", 0);
            c.h();
            v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "userAllowedList: " + c.f1148c.toString());
            if (b0.r2(c.f1146a).c3() && iA == 1 && c.m()) {
                if (PreDownloadJobScheduler.d(c.f1146a)) {
                    return;
                }
                PreDownloadJobScheduler.e(c.f1146a, v.f902c);
            } else if (PreDownloadJobScheduler.d(c.f1146a)) {
                PreDownloadJobScheduler.b(c.f1146a);
            }
        }
    }

    public static boolean e(String str) {
        v0.b.a("SmartPhoneTag_PreDownloadSwitchHelper", "checkIsOpenPreDownload");
        for (PreDownloadConfig preDownloadConfig : h()) {
            if (preDownloadConfig.getPkgName().equals(str) && preDownloadConfig.getPredownload()) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(String str) {
        if (!n(str)) {
            return false;
        }
        if (b0.r2(f1146a).E3().contains(str)) {
            return true;
        }
        v0.b.h("SmartPhoneTag_PreDownloadSwitchHelper", "Modification predownload switch is not supported, current packageName: " + str);
        return false;
    }

    public static c g(Context context) {
        f1146a = context;
        if (f1147b == null) {
            synchronized (PreDownloadManager.class) {
                if (f1147b == null) {
                    f1147b = new c();
                }
            }
        }
        return f1147b;
    }

    public static List<PreDownloadConfig> h() {
        String strB = y.b(f1146a, "predownload_ui_enable");
        v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "getConfig: " + strB);
        if (strB == null) {
            v0.b.c("SmartPhoneTag_PreDownloadSwitchHelper", "preDownload enable is null");
            return null;
        }
        x.t(f1146a, "PREDOWNLOAD_ENABLE", strB);
        f1148c.clear();
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strB);
            if (jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = new JSONObject(jSONArray.get(i2).toString().trim());
                    if (jSONObject.has("pkgName") && jSONObject.has("predownload")) {
                        String string = jSONObject.getString("pkgName");
                        boolean z2 = jSONObject.getBoolean("predownload");
                        PreDownloadConfig preDownloadConfig = new PreDownloadConfig(string, z2);
                        if (jSONObject.has("award")) {
                            preDownloadConfig.setAward(jSONObject.getBoolean("award"));
                        }
                        arrayList.add(preDownloadConfig);
                        if (z2) {
                            f1148c.add(string);
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_PreDownloadSwitchHelper", e2.getMessage());
        }
        return arrayList;
    }

    public static List<String> i() {
        if (f1148c.size() == 0) {
            h();
        }
        return f1148c;
    }

    private static void k() {
        List<String> listH3 = b0.r2(f1146a).H3();
        String strB = y.b(f1146a, "predownload_ui_enable");
        v0.b.a("SmartPhoneTag_PreDownloadSwitchHelper", "PreDownloadEnableConfig: " + strB);
        JSONArray jSONArray = new JSONArray();
        h();
        try {
            for (String str : listH3) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pkgName", str);
                if (strB == null || strB == "[]") {
                    jSONObject.put("predownload", false);
                } else {
                    jSONObject.put("predownload", f1148c.contains(str));
                }
                jSONArray.put(jSONObject);
            }
            y.d(f1146a, "predownload_ui_enable", jSONArray.toString());
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_PreDownloadSwitchHelper", e2.getMessage());
        }
    }

    public static void l(Context context) {
        int componentEnabledSetting;
        Context applicationContext = context.getApplicationContext();
        PackageManager packageManager = applicationContext.getPackageManager();
        ComponentName componentName = new ComponentName(applicationContext, (Class<?>) LocalCtrlActivity.class);
        if (packageManager != null && ((componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName)) == 0 || componentEnabledSetting == 1)) {
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        }
        applicationContext.getContentResolver().registerContentObserver(Settings.System.getUriFor("predownload_ui_enable"), true, new a(applicationContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m() {
        List<String> list = f1148c;
        return list != null && list.size() > 0;
    }

    private static boolean n(String str) {
        b0 b0VarR2 = b0.r2(f1146a);
        if (b0VarR2.c3() && b0VarR2.H3().contains(str)) {
            return true;
        }
        v0.b.h("SmartPhoneTag_PreDownloadSwitchHelper", "This device does not support preDownload");
        return false;
    }

    public static boolean o(String str, boolean z2) {
        v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "setPredownloadStatus, PackageName: " + str + " state: " + z2);
        if (!f(str)) {
            return false;
        }
        List<PreDownloadConfig> listH = h();
        for (PreDownloadConfig preDownloadConfig : listH) {
            boolean predownload = preDownloadConfig.getPredownload();
            if (preDownloadConfig.getPkgName().equals(str) && predownload != z2) {
                preDownloadConfig.setPredownload(z2);
            }
        }
        y.d(f1146a, "predownload_ui_enable", new Gson().toJson(listH).toString());
        return z2;
    }

    public static void p(boolean z2) {
        v0.b.a("SmartPhoneTag_PreDownloadSwitchHelper", "updatePreDownloadCloud");
        y.c(f1146a, "predownload_cloud_enable", z2 ? 1 : 2);
        if (z2) {
            k();
        }
        if (z2 || !PreDownloadJobScheduler.d(f1146a)) {
            return;
        }
        v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "cloud disable predownload");
        PreDownloadJobScheduler.b(f1146a);
    }

    public String j(String str, int i2, String str2) {
        v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "cmd: " + i2 + ", packageName: " + str + ", data: " + str2);
        if (str == null || i2 != 1006 || str2 == null) {
            return null;
        }
        f1149d = str;
        JSONObject jSONObject = new JSONObject();
        try {
            boolean zN = false;
            if (!f(str)) {
                jSONObject.put("state", false);
                v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "callback: " + jSONObject);
                return jSONObject.toString();
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            if (jSONObject2.has(com.xiaomi.onetrack.api.a.f1896a)) {
                String string = jSONObject2.getString(com.xiaomi.onetrack.api.a.f1896a);
                byte b2 = -1;
                int iHashCode = string.hashCode();
                if (iHashCode != 1404470607) {
                    if (iHashCode != 1860421445) {
                        if (iHashCode == 1965583067 && string.equals("getState")) {
                            b2 = 1;
                        }
                    } else if (string.equals("isSupport")) {
                        b2 = 0;
                    }
                } else if (string.equals("setState")) {
                    b2 = 2;
                }
                if (b2 == 0) {
                    zN = n(str);
                } else if (b2 == 1) {
                    zN = e(str);
                } else if (b2 != 2) {
                    v0.b.h("SmartPhoneTag_PreDownloadSwitchHelper", " unknown: " + str2);
                } else if (jSONObject2.has("state")) {
                    zN = o(str, jSONObject2.getBoolean("state"));
                }
                v0.b.d("SmartPhoneTag_PreDownloadSwitchHelper", "action: " + string + ", result: " + zN);
                jSONObject.put("state", zN);
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            v0.b.c("SmartPhoneTag_PreDownloadSwitchHelper", e2.getMessage());
        }
    }
}
