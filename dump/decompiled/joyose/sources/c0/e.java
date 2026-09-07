package c0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.xiaomi.joyose.utils.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e implements h.c, u0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f191c = "SmartPhoneTag_" + e.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Map<String, Integer> f192d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ArrayList<String> f193e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static List<String> f194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile e f195g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f196b;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ActivityManager activityManager = (ActivityManager) e.this.f196b.getSystemService("activity");
                boolean z2 = false;
                int i2 = 0;
                while (!z2 && i2 < 10) {
                    Thread.sleep(1000L);
                    Iterator<ActivityManager.RunningServiceInfo> it = activityManager.getRunningServices(com.ot.pubsub.i.a.f691a).iterator();
                    while (it.hasNext()) {
                        if (it.next().service.toString().contains("PowerStateMachineService")) {
                            if (e.f194f != null) {
                                e.this.p();
                                v0.b.d(e.f191c, "Default_normal: get PK service");
                            } else {
                                v0.b.c(e.f191c, "Default_normal: found PK but list is empty...");
                            }
                            z2 = true;
                            break;
                        }
                    }
                    if (!z2) {
                        i2++;
                    }
                }
                if (z2) {
                    return;
                }
                e.this.p();
                v0.b.d(e.f191c, "normal: not found Pk service, but still try to send");
            } catch (Exception e2) {
                v0.b.c(e.f191c, "error on normal list: " + e2);
            }
        }
    }

    private e(Context context) {
        this.f196b = context;
        e.e.f(context.getApplicationContext()).a(this, "common_config");
    }

    private List<String> j() throws Throwable {
        JsonArray asJsonArray;
        JsonObject jsonObjectA = com.xiaomi.joyose.utils.d.a(this.f196b, "append_support_app_list.json");
        if (jsonObjectA == null || (asJsonArray = jsonObjectA.get("append_support_app_list").getAsJsonArray()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < asJsonArray.size(); i2++) {
            arrayList.add(asJsonArray.get(i2).getAsString());
        }
        return arrayList;
    }

    public static ArrayList<String> k() {
        return f193e;
    }

    public static e l(Context context) {
        if (f195g == null) {
            synchronized (e.class) {
                if (f195g == null) {
                    f195g = new e(context);
                }
            }
        }
        return f195g;
    }

    private List<String> m() throws Throwable {
        JsonArray asJsonArray;
        JsonObject jsonObjectA = com.xiaomi.joyose.utils.d.a(this.f196b, "top_game_list.json");
        if (jsonObjectA == null || (asJsonArray = jsonObjectA.get("top_game_list").getAsJsonArray()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < asJsonArray.size(); i2++) {
            arrayList.add(asJsonArray.get(i2).getAsString());
        }
        return arrayList;
    }

    public static List<String> n() {
        return f194f;
    }

    private String o(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            if (str != null) {
                sb.append(str);
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        int size = f194f.size();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < size) {
            int i3 = i2 + 50;
            String strO = o(f194f.subList(i2, i3 > size ? size : i3));
            if (!TextUtils.isEmpty(strO)) {
                Intent intent = new Intent("intent.action.TOP_GAME_LIST");
                intent.putExtra("gameList", strO);
                intent.putExtra("isAppend", z2);
                intent.setPackage("com.miui.powerkeeper");
                v0.b.d(f191c, "isAppend: " + z2 + ", totalSize: " + size);
                this.f196b.sendBroadcast(intent);
                if (!z2) {
                    z2 = true;
                }
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r13v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [org.json.JSONObject] */
    private void q(String str, String str2, long j2) throws Throwable {
        JSONArray jSONArray;
        int i2;
        JSONArray jSONArray2;
        String str3 = f191c;
        v0.b.d(str3, "update " + str2 + ", new config version: " + j2);
        try {
            b0 b0VarR2 = b0.r2(this.f196b);
            b0VarR2.H4();
            b0VarR2.I4();
            JSONObject jSONObject = new JSONObject(str);
            ?? r12 = 0;
            if (jSONObject.has("support_app")) {
                JSONArray jSONArray3 = jSONObject.getJSONArray("support_app");
                if (jSONArray3 != null) {
                    int length = jSONArray3.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        b0VarR2.S((String) jSONArray3.get(i3));
                    }
                }
                List<String> listJ = j();
                if (listJ != null && !listJ.isEmpty()) {
                    Iterator<String> it = listJ.iterator();
                    while (it.hasNext()) {
                        b0VarR2.S(it.next());
                    }
                }
            } else {
                v0.b.c(str3, "the config miss the support app list");
                b0VarR2.h5(false);
            }
            if (jSONObject.has("heavy_package_list")) {
                JSONArray jSONArray4 = jSONObject.getJSONArray("heavy_package_list");
                int length2 = jSONArray4.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    b0VarR2.x((String) jSONArray4.get(i4));
                }
            }
            Iterator<String> it2 = com.xiaomi.joyose.smartop.gamebooster.scenerecognize.b.f1514d.iterator();
            while (it2.hasNext()) {
                b0VarR2.x(it2.next());
            }
            if (jSONObject.has("game_list") && (jSONArray2 = jSONObject.getJSONArray("game_list")) != null) {
                int length3 = jSONArray2.length();
                for (int i5 = 0; i5 < length3; i5++) {
                    f194f.add((String) jSONArray2.get(i5));
                }
            }
            if (jSONObject.has("game_maxfps_config")) {
                JSONArray jSONArray5 = jSONObject.getJSONArray("game_maxfps_config");
                String strN = Utils.n();
                ArrayList arrayList = new ArrayList();
                int length4 = jSONArray5.length();
                new JSONArray();
                new JSONArray();
                int i6 = 0;
                while (i6 < length4) {
                    ?? jSONObject2 = jSONArray5.getJSONObject(i6);
                    if (jSONObject2 == 0) {
                        jSONArray = jSONArray5;
                        i2 = length4;
                    } else {
                        boolean zOptBoolean = jSONObject2.optBoolean("dynamic_refresh_enable", r12);
                        ?? jSONArray6 = jSONObject2.getJSONArray("game_name");
                        int iOptInt = jSONObject2.optInt("max_fps", r12);
                        for (?? r15 = r12; r15 < jSONArray6.length(); r15++) {
                            if (zOptBoolean) {
                                f192d.put(jSONArray6.getString(r15), Integer.valueOf(iOptInt));
                            }
                            arrayList.add(jSONArray6.getString(r15) + ":" + iOptInt);
                            jSONArray5 = jSONArray5;
                            length4 = length4;
                        }
                        jSONArray = jSONArray5;
                        i2 = length4;
                        JSONArray jSONArray7 = jSONObject2.getJSONArray("support_device_model");
                        for (int i7 = 0; i7 < jSONArray7.length(); i7++) {
                            if (Pattern.compile(jSONArray7.getString(i7)).matcher(strN).matches()) {
                                f193e.addAll(arrayList);
                            }
                        }
                        arrayList.clear();
                    }
                    i6++;
                    jSONArray5 = jSONArray;
                    length4 = i2;
                    r12 = 0;
                }
            }
            new Thread(new a()).start();
            if (jSONObject.has("debug_log_collect_config")) {
                k0.b.c().o(jSONObject.getString("debug_log_collect_config"));
            }
            com.xiaomi.joyose.smartop.gamebooster.control.t.c(this.f196b).j(z.p0(jSONObject, "common_TLC_T"));
            com.xiaomi.joyose.smartop.gamebooster.control.t.c(this.f196b).i(z.p0(jSONObject, "common_TLC_M"));
            b0.r2(this.f196b).U4(j2);
            v0.b.a(f191c, "update common config version: " + j2);
            a();
        } catch (Exception e2) {
            v0.b.c(f191c, "fail to parse config: " + e2);
        }
    }

    @Override // h.c
    public void b(String str, long j2, String str2) throws Throwable {
        String str3 = f191c;
        v0.b.d(str3, "onMIUICloudConfigUpdate, configName: " + str + ", version: " + j2);
        if ("common_config".equals(str)) {
            if (m() != null) {
                f194f = m();
            }
            v0.b.d(str3, "onMIUICloudConfigUpdate, LocalDefaultGameList size: " + f194f.size());
            q(str2, str, j2);
        }
    }

    @Override // h.c
    public void c(String str, String str2, f.b bVar, String str3) {
    }

    @Override // h.c
    public void d(String str, f.b bVar, String str2, boolean z2, int i2) throws Throwable {
        if ("common_config".equals(str)) {
            if (com.xiaomi.joyose.utils.x.b(this.f196b, "common_use_miui_cloud", false)) {
                v0.b.d(f191c, "onConfigUpdate, don't updateCommonConfig");
                return;
            }
            if (m() != null) {
                f194f = m();
            }
            v0.b.d(f191c, "onConfigUpdate, LocalDefaultGameList size: " + f194f.size());
            q(str2, str, (long) bVar.f2943d);
        }
    }
}
